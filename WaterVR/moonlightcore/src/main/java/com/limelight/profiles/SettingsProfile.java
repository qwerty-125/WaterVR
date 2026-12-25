package com.limelight.profiles;

import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public class SettingsProfile {
    private long createdUtc;
    private transient boolean isActive;
    private long modifiedUtc;
    private String name;
    private Map<String, Object> options;
    private UUID uuid;

    public SettingsProfile(UUID uuid, String name, long createdUtc, long modifiedUtc, Map<String, Object> options) {
        this.uuid = uuid;
        this.name = name;
        this.createdUtc = createdUtc;
        this.modifiedUtc = modifiedUtc;
        this.options = options;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCreatedUtc() {
        return this.createdUtc;
    }

    public long getModifiedUtc() {
        return this.modifiedUtc;
    }

    public void setModifiedUtc(long modifiedUtc) {
        this.modifiedUtc = modifiedUtc;
    }

    public Map<String, Object> getOptions() {
        return this.options;
    }

    public void setOptions(Map<String, Object> options) {
        this.options = options;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }
}
