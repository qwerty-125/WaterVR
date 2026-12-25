package com.limelight.profiles;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.limelight.LimeLog;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public class ProfilesManager {
    private static final String PROFILES_DIR = "profiles";
    private static final String PROFILES_FILE = "profiles.json";
    static ProfilesManager instance;
    private UUID activeProfileId;
    private Context appContext;
    private final Map<UUID, SettingsProfile> profiles = new LinkedHashMap();
    private final List<ProfileChangeListener> listeners = new ArrayList();

    public interface ProfileChangeListener {
        void onProfilesChanged();
    }

    private ProfilesManager() {
    }

    public static synchronized ProfilesManager getInstance() {
        if (instance == null) {
            instance = new ProfilesManager();
        }
        return instance;
    }

    public boolean load(Context context) {
        LimeLog.info("ArtemisProfile: Loading profile...");
        if (context == null) {
            return false;
        }
        try {
            this.appContext = context.getApplicationContext();
        } catch (Exception e) {
            this.appContext = context;
        }
        if (this.appContext == null) {
            return false;
        }
        try {
            File dir = new File(this.appContext.getFilesDir(), PROFILES_DIR);
            if (!dir.exists() && !dir.mkdirs()) {
                return false;
            }
            File file = new File(dir, PROFILES_FILE);
            if (!file.exists()) {
                return true;
            }
            try {
                Reader reader = new FileReader(file);
                try {
                    Gson gson = new Gson();
                    Type type = new TypeToken<ProfilesData>() { // from class: com.limelight.profiles.ProfilesManager.1
                    }.getType();
                    ProfilesData data = (ProfilesData) gson.fromJson(reader, type);
                    if (data != null && data.profiles != null) {
                        this.profiles.clear();
                        for (SettingsProfile p : data.profiles) {
                            this.profiles.put(p.getUuid(), p);
                        }
                        this.activeProfileId = data.activeProfileId;
                    }
                    reader.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        reader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e2) {
                LimeLog.warning("ArtemisProfile: Failed to load profiles from file:" + e2);
                e2.printStackTrace();
                return false;
            }
        } catch (Exception e3) {
            LimeLog.warning("ArtemisProfile: Failed to load profiles:" + e3);
            e3.printStackTrace();
            return false;
        }
    }

    public boolean save(Context context) {
        if (context == null) {
            return false;
        }
        try {
            File dir = new File(context.getFilesDir(), PROFILES_DIR);
            if (!dir.exists() && !dir.mkdirs()) {
                return false;
            }
            File file = new File(dir, PROFILES_FILE);
            try {
                Writer writer = new FileWriter(file);
                try {
                    Gson gson = new Gson();
                    ProfilesData data = new ProfilesData();
                    data.profiles = new ArrayList(this.profiles.values());
                    data.activeProfileId = this.activeProfileId;
                    gson.toJson(data, writer);
                    writer.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        writer.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                LimeLog.warning("ArtemisProfile: Failed to save profiles to file:" + e);
                e.printStackTrace();
                return false;
            }
        } catch (Exception e2) {
            LimeLog.warning("ArtemisProfile: Failed to save profiles:" + e2);
            e2.printStackTrace();
            return false;
        }
    }

    public List<SettingsProfile> getProfiles() {
        return new ArrayList(this.profiles.values());
    }

    public void add(SettingsProfile profile) {
        this.profiles.put(profile.getUuid(), profile);
        notifyListeners();
        saveIfPossible();
    }

    public void update(SettingsProfile profile) {
        this.profiles.put(profile.getUuid(), profile);
        notifyListeners();
        saveIfPossible();
    }

    public void delete(UUID uuid) {
        this.profiles.remove(uuid);
        if (uuid.equals(this.activeProfileId)) {
            this.activeProfileId = null;
        }
        notifyListeners();
        saveIfPossible();
    }

    public void setActive(UUID uuid) {
        this.activeProfileId = uuid;
        notifyListeners();
        saveIfPossible();
    }

    public SettingsProfile getActive() {
        if (this.activeProfileId == null) {
            return null;
        }
        return this.profiles.get(this.activeProfileId);
    }

    public String getActiveName() {
        SettingsProfile active = getActive();
        return active == null ? "" : active.getName();
    }

    public void addListener(ProfileChangeListener listener) {
        this.listeners.add(listener);
    }

    public void removeListener(ProfileChangeListener listener) {
        this.listeners.remove(listener);
    }

    private void notifyListeners() {
        for (ProfileChangeListener listener : this.listeners) {
            listener.onProfilesChanged();
        }
    }

    private static class ProfilesData {
        UUID activeProfileId;
        List<SettingsProfile> profiles;

        private ProfilesData() {
        }
    }

    public SharedPreferences getOverlayingSharedPreferences(Context context) {
        SharedPreferences base = PreferenceManager.getDefaultSharedPreferences(context);
        SettingsProfile active = getActive();
        if (active == null || active.getOptions() == null) {
            return base;
        }
        return new OverlaySharedPreferences(base, active.getOptions());
    }

    private static class OverlaySharedPreferences implements SharedPreferences {
        private final SharedPreferences base;
        private final Map<String, Object> patch;

        OverlaySharedPreferences(SharedPreferences base, Map<String, Object> patch) {
            this.base = base;
            this.patch = patch;
        }

        @Override // android.content.SharedPreferences
        public Map<String, ?> getAll() {
            Map<String, Object> combined = new LinkedHashMap<>(this.base.getAll());
            combined.putAll(this.patch);
            return combined;
        }

        @Override // android.content.SharedPreferences
        public String getString(String key, String defValue) {
            return this.patch.containsKey(key) ? (String) this.patch.get(key) : this.base.getString(key, defValue);
        }

        @Override // android.content.SharedPreferences
        public int getInt(String key, int defValue) {
            return this.patch.containsKey(key) ? ((Number) this.patch.get(key)).intValue() : this.base.getInt(key, defValue);
        }

        @Override // android.content.SharedPreferences
        public long getLong(String key, long defValue) {
            return this.patch.containsKey(key) ? ((Number) this.patch.get(key)).longValue() : this.base.getLong(key, defValue);
        }

        @Override // android.content.SharedPreferences
        public float getFloat(String key, float defValue) {
            return this.patch.containsKey(key) ? ((Number) this.patch.get(key)).floatValue() : this.base.getFloat(key, defValue);
        }

        @Override // android.content.SharedPreferences
        public boolean getBoolean(String key, boolean defValue) {
            return this.patch.containsKey(key) ? ((Boolean) this.patch.get(key)).booleanValue() : this.base.getBoolean(key, defValue);
        }

        @Override // android.content.SharedPreferences
        public Set<String> getStringSet(String key, Set<String> defValues) {
            return this.patch.containsKey(key) ? (Set) this.patch.get(key) : this.base.getStringSet(key, defValues);
        }

        @Override // android.content.SharedPreferences
        public boolean contains(String key) {
            return this.patch.containsKey(key) || this.base.contains(key);
        }

        @Override // android.content.SharedPreferences
        public SharedPreferences.Editor edit() {
            return this.base.edit();
        }

        @Override // android.content.SharedPreferences
        public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
            this.base.registerOnSharedPreferenceChangeListener(listener);
        }

        @Override // android.content.SharedPreferences
        public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
            this.base.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }

    private boolean saveIfPossible() {
        if (this.appContext != null) {
            return save(this.appContext);
        }
        return false;
    }
}
