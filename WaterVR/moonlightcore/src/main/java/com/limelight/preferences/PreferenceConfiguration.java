package com.limelight.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.Display;
import com.limelight.nvstream.jni.MoonBridge;
import com.limelight.profiles.ProfilesManager;

/* JADX INFO: loaded from: classes7.dex */
public class PreferenceConfiguration {
    private static final String ABSOLUTE_MOUSE_MODE_PREF_STRING = "checkbox_absolute_mouse_mode";
    private static final String ANALOG_SCROLLING_PREF_STRING = "analog_scrolling";
    static final String AUDIO_CONFIG_PREF_STRING = "list_audio_config";
    private static final String AUTO_INVERT_VIDEO_RESOLUTION_PREF_STRING = "checkbox_auto_invert_video_resolution";
    private static final String BALANCE_SHIFT = "balance_shift";
    private static final String BIND_ALL_USB_STRING = "checkbox_usb_bind_all";
    private static final String BITRATE_PREF_OLD_STRING = "seekbar_bitrate";
    static final String BITRATE_PREF_STRING = "seekbar_bitrate_kbps";
    private static final String CHECKBOX_AUTO_ORIENTATION = "checkbox_auto_orientation";
    private static final String CHECKBOX_BACK_AS_GUIDE = "checkbox_back_as_guide";
    private static final String CHECKBOX_BACK_AS_META = "checkbox_back_as_meta";
    private static final String CHECKBOX_CHECKBOX_ENABLE_ANALOG_STICK_NEW = "checkbox_enable_analog_stick_new";
    private static final String CHECKBOX_ENABLE_BATTERY_REPORT = "checkbox_gamepad_enable_battery_report";
    private static final String CHECKBOX_ENABLE_COMMIT_TEXT = "checkbox_enable_commit_text";
    private static final String CHECKBOX_ENABLE_FLOATING_BUTTON = "checkbox_enable_floating_button";
    private static final String CHECKBOX_ENABLE_KEYBOARD = "checkbox_enable_keyboard";
    private static final String CHECKBOX_ENABLE_KEYBOARD_VIBRATE = "checkbox_vibrate_keyboard";
    private static final String CHECKBOX_ENABLE_QUIT_DIALOG = "checkbox_enable_quit_dialog";
    private static final String CHECKBOX_ENABLE_STICKY_MODIFIER_KEY_VIRTUAL_KEYBOARD = "checkbox_enable_sticky_modifier_key_virtual_keyboard";
    private static final String CHECKBOX_FORCE_QWERTY = "checkbox_force_qwerty";
    private static final String CHECKBOX_HIDE_CLIPBOARD_CONTENT = "checkbox_hide_clipboard_content";
    private static final String CHECKBOX_HIDE_OSC_WHEN_HAS_GAMEPAD = "checkbox_hide_osc_when_has_gamepad";
    private static final String CHECKBOX_IGNORE_SYNTH_EVENTS = "checkbox_ignore_synth_events";
    private static final String CHECKBOX_REMEMBER_ZOOM_PAN = "checkbox_remember_zoom_pan";
    private static final String CHECKBOX_RIGHT_ALT_AS_META = "checkbox_right_alt_as_meta";
    private static final String CHECKBOX_SHOW_OVERLAY_ZOOM_TOGGLE_BUTTON = "checkbox_show_overlay_zoom_toggle_button";
    private static final String CHECKBOX_SMART_CLIPBOARD_SYNC = "checkbox_smart_clipboard_sync";
    private static final String CHECKBOX_SMART_CLIPBOARD_SYNC_TOAST = "checkbox_smart_clipboard_sync_toast";
    private static final String CHECKBOX_TRACKPAD_DRAG_DROP_VIBRATION = "checkbox_trackpad_drag_drop_vibration";
    private static final String CHECKBOX_TRACKPAD_SWAP_AXIS = "checkbox_trackpad_swap_axis";
    private static final String CONVERGENCE_RATIO = "convergence_ratio";
    public static final String CUSTOM_BITRATE_PREF_STRING = "edit_diy_bitrate";
    public static final String CUSTOM_REFRESH_RATE_PREF_STRING = "custom_refresh_rate";
    public static final String CUSTOM_RESOLUTION_PREF_STRING = "edit_diy_w_h";
    private static final String DEADZONE_PREF_STRING = "seekbar_deadzone";
    private static final boolean DEFAULT_ABSOLUTE_MOUSE_MODE = false;
    private static final String DEFAULT_ANALOG_STICK_FOR_SCROLLING = "right";
    private static final String DEFAULT_AUDIO_CONFIG = "2";
    private static final boolean DEFAULT_AUTO_INVERT_VIDEO_RESOLUTION = true;
    private static final boolean DEFAULT_BACK_AS_GUIDE = false;
    private static final boolean DEFAULT_BIND_ALL_USB = false;
    private static final int DEFAULT_DEADZONE = 5;
    private static final boolean DEFAULT_DISABLE_TOASTS = false;
    private static final boolean DEFAULT_ENABLE_AUDIO_FX = false;
    private static final boolean DEFAULT_ENABLE_COMMIT_TEXT = false;
    private static final boolean DEFAULT_ENABLE_FLOATING_BUTTON = false;
    private static final boolean DEFAULT_ENABLE_HDR = false;
    private static final boolean DEFAULT_ENABLE_PERF_LOGGING = false;
    private static final boolean DEFAULT_ENABLE_PERF_OVERLAY = false;
    private static final boolean DEFAULT_ENABLE_PIP = false;
    private static final boolean DEFAULT_ENABLE_RUMBLE = true;
    private static final boolean DEFAULT_ENABLE_STICKY_MODIFIER_KEY_VIRTUAL_KEYBOARD = true;
    private static final boolean DEFAULT_ENABLE_ULTRA_LOW_LATENCY = false;
    private static final boolean DEFAULT_ENFORCE_DISPLAY_MODE = false;
    private static final boolean DEFAULT_FLIP_FACE_BUTTONS = false;
    private static final boolean DEFAULT_FORCE_MOTION_SENSORS_FALLBACK = false;
    private static final boolean DEFAULT_FORCE_QWERTY = true;
    static final String DEFAULT_FPS = "60";
    private static final String DEFAULT_FRAME_PACING = "latency";
    private static final boolean DEFAULT_FULL_RANGE = false;
    private static final boolean DEFAULT_FULL_SCREEN = true;
    private static final boolean DEFAULT_GAMEPAD_ENABLE_BATTERY_REPORT = true;
    private static final boolean DEFAULT_GAMEPAD_MOTION_FALLBACK = false;
    private static final boolean DEFAULT_GAMEPAD_MOTION_SENSORS = true;
    private static final boolean DEFAULT_GAMEPAD_TOUCHPAD_AS_MOUSE = false;
    private static final boolean DEFAULT_HIDE_CLIPBOARD_CONTENT = true;
    private static final boolean DEFAULT_HIDE_OSC_WHEN_HAS_GAMEPAD = true;
    private static final boolean DEFAULT_HOST_AUDIO = false;
    private static final boolean DEFAULT_IGNORE_SYNTH_EVENTS = false;
    public static final String DEFAULT_LANGUAGE = "default";
    private static final boolean DEFAULT_LATENCY_TOAST = false;
    private static final boolean DEFAULT_MOUSE_EMULATION = true;
    private static final boolean DEFAULT_MOUSE_NAV_BUTTONS = false;
    private static final boolean DEFAULT_MULTI_CONTROLLER = true;
    private static final boolean DEFAULT_ONSCREEN_CONTROLLER = false;
    private static final String DEFAULT_ONSCREEN_KEYBOARD_ALIGN_MODE = "center";
    private static final int DEFAULT_OPACITY = 90;
    private static final float DEFAULT_PAN_OFFSET = 0.0f;
    private static final boolean DEFAULT_PERF_OVERLAY_BOTTOM = false;
    private static final boolean DEFAULT_PREVENT_PACKET_LOSS = false;
    private static final boolean DEFAULT_REDUCE_REFRESH_RATE = false;
    private static final boolean DEFAULT_REMEMBER_MOUSE_MODE = false;
    private static final boolean DEFAULT_REMEMBER_ZOOM_PAN = false;
    static final String DEFAULT_RESOLUTION = "1280x720";
    private static final int DEFAULT_RESOLUTION_SCALE_FACTOR = 100;
    private static final boolean DEFAULT_RESUME_WITHOUT_CONFIRM = false;
    private static final boolean DEFAULT_RIGHT_ALT_AS_META = false;
    private static final boolean DEFAULT_SEND_META_ON_PHYSICAL_BACK = false;
    private static final boolean DEFAULT_SHOW_OVERLAY_TOGGLE_BUTTON = false;
    private static final boolean DEFAULT_SMART_CLIPBOARD_SYNC = false;
    private static final boolean DEFAULT_SMART_CLIPBOARD_SYNC_TOAST = true;
    private static final boolean DEFAULT_SOPS = true;
    private static final boolean DEFAULT_TOUCHSCREEN_TRACKPAD = true;
    private static final int DEFAULT_TRACKPAD_DRAG_DROP_THRESHOLD = 250;
    private static final boolean DEFAULT_TRACKPAD_DRAG_DROP_VIBRATION = false;
    private static final int DEFAULT_TRACKPAD_SENSITIVITY_X = 100;
    private static final int DEFAULT_TRACKPAD_SENSITIVITY_Y = 100;
    private static final boolean DEFAULT_TRACKPAD_SWAP_AXIS = false;
    private static final boolean DEFAULT_UNLOCK_FPS = false;
    private static final boolean DEFAULT_USB_DRIVER = true;
    private static final boolean DEFAULT_USE_VIRTUAL_DISPLAY = false;
    private static final boolean DEFAULT_VIBRATE_FALLBACK = false;
    private static final int DEFAULT_VIBRATE_FALLBACK_STRENGTH = 100;
    private static final boolean DEFAULT_VIBRATE_OSC = true;
    private static final String DEFAULT_VIDEO_FORMAT = "auto";
    private static final String DEFAULT_VIDEO_SCALE_MODE = "fit";
    private static final float DEFAULT_ZOOM_SCALE = 1.0f;
    private static final String DISABLE_TOASTS_PREF_STRING = "checkbox_disable_warnings";
    private static final String ENABLE_AUDIO_FX_PREF_STRING = "checkbox_enable_audiofx";
    private static final String ENABLE_HDR_PREF_STRING = "checkbox_enable_hdr";
    private static final String ENABLE_PERF_LOGGING = "checkbox_enable_perf_logging";
    private static final String ENABLE_PERF_OVERLAY_STRING = "checkbox_enable_perf_overlay";
    private static final String ENABLE_PIP_PREF_STRING = "checkbox_enable_pip";
    private static final String ENABLE_RUMBLE_PREF_STRING = "checkbox_enable_rumble";
    private static final String ENABLE_ULTRA_LOW_LATENCY_PREF_STRING = "checkbox_ultra_low_latency";
    private static final String ENFORCE_DISPLAY_MODE_PREF_STRING = "checkbox_enforce_display_mode";
    private static final String FLIP_FACE_BUTTONS_PREF_STRING = "checkbox_flip_face_buttons";
    private static final String FORCE_MOTION_SENSORS_FALLBACK_PREF_STRING = "checkbox_force_device_motion";
    static final String FPS_PREF_STRING = "list_fps";
    public static final int FRAME_PACING_BALANCED = 1;
    public static final int FRAME_PACING_CAP_FPS = 2;
    public static final int FRAME_PACING_MAX_SMOOTHNESS = 3;
    public static final int FRAME_PACING_MIN_LATENCY = 0;
    private static final String FRAME_PACING_PREF_STRING = "frame_pacing";
    private static final String FULL_RANGE_PREF_STRING = "checkbox_full_range";
    private static final String FULL_SCREEN_PREF_STRING = "checkbox_full_screen";
    private static final String GAMEPAD_MOTION_FALLBACK_PREF_STRING = "checkbox_gamepad_motion_fallback";
    private static final String GAMEPAD_MOTION_SENSORS_PREF_STRING = "checkbox_gamepad_motion_sensors";
    private static final String GAMEPAD_TOUCHPAD_AS_MOUSE_PREF_STRING = "checkbox_gamepad_touchpad_as_mouse";
    private static final String HOST_AUDIO_PREF_STRING = "checkbox_host_audio";
    private static final String LANGUAGE_PREF_STRING = "list_languages";
    private static final String LATENCY_TOAST_PREF_STRING = "checkbox_enable_post_stream_toast";
    private static final String LEGACY_DISABLE_FRAME_DROP_PREF_STRING = "checkbox_disable_frame_drop";
    private static final String LEGACY_ENABLE_51_SURROUND_PREF_STRING = "checkbox_51_surround";
    private static final String LEGACY_ENFORCE_REFRESH_RATE_STRING = "checkbox_enforce_refresh_rate";
    private static final String LEGACY_RES_FPS_PREF_STRING = "list_resolution_fps";
    private static final String LEGACY_STRETCH_PREF_STRING = "checkbox_stretch_video";
    private static final String LIST_ONSCREEN_KEYBOARD_ALIGN_MODE = "list_onscreen_keyboard_align_mode";
    private static final String LOW_LATENCY_FRAME_BALANCE_PREF_STRING = "pref_low_latency_frame_balance";
    private static final String METERED_BITRATE_PREF_STRING = "seekbar_metered_bitrate_kbps";
    private static final String MOUSE_EMULATION_STRING = "checkbox_mouse_emulation";
    private static final String MOUSE_NAV_BUTTONS_STRING = "checkbox_mouse_nav_buttons";
    private static final String MULTI_CONTROLLER_PREF_STRING = "checkbox_multi_controller";
    private static final String NUMBER_PAN_OFFSET_X = "number_pan_offset_x";
    private static final String NUMBER_PAN_OFFSET_Y = "number_pan_offset_y";
    private static final String NUMBER_ZOOM_SCALE = "number_zoom_scale";
    private static final boolean ONLY_L3_R3_DEFAULT = false;
    private static final String ONLY_L3_R3_PREF_STRING = "checkbox_only_show_L3R3";
    private static final String ONSCREEN_CONTROLLER_PREF_STRING = "checkbox_show_onscreen_controls";
    private static final String OSC_OPACITY_PREF_STRING = "seekbar_osc_opacity";
    private static final String PARALLAX_DEPTH = "parallax_depth";
    private static final String PREVENT_PACKET_LOSS_PREF_STRING = "checkbox_prevent_packet_loss";
    private static final String REDUCE_REFRESH_RATE_PREF_STRING = "checkbox_reduce_refresh_rate";
    private static final String REMEMBER_MOUSE_MODE_PREF_STRING = "checkbox_remember_mouse_mode";
    static final String RESOLUTION_PREF_STRING = "list_resolution";
    private static final String RESOLUTION_SCALE_FACTOR_PREF_STRING = "seekbar_resolution_scale_factor";
    private static final String RESUME_WITHOUT_CONFIRM_PREF_STRING = "checkbox_resume_without_confirm";
    public static final String RES_1080P = "1920x1080";
    public static final String RES_1440P = "2560x1440";
    public static final String RES_360P = "640x360";
    public static final String RES_480P = "854x480";
    public static final String RES_4K = "3840x2160";
    public static final String RES_720P = "1280x720";
    public static final String RES_NATIVE = "Native";
    private static final String SEEKBAR_TOUCH_SENSITIVITY = "seekbar_touch_sensitivity_opacity_x";
    private static final String SEEKBAR_TRACKPAD_DRAG_DROP_THRESHOLD = "seekbar_trackpad_drag_drop_threshold";
    private static final String SEEKBAR_TRACKPAD_SENSITIVITY_X = "seekbar_trackpad_sensitivity_x";
    private static final String SEEKBAR_TRACKPAD_SENSITIVITY_Y = "seekbar_trackpad_sensitivity_y";
    private static final boolean SHOW_GUIDE_BUTTON_DEFAULT = true;
    private static final String SHOW_GUIDE_BUTTON_PREF_STRING = "checkbox_show_guide_button";
    private static final String SMALL_ICONS_PREF_STRING = "checkbox_small_icon_mode";
    private static final String SOPS_PREF_STRING = "checkbox_enable_sops";
    static final String UNLOCK_FPS_STRING = "checkbox_unlock_fps";
    private static final String USB_DRIVER_PREF_SRING = "checkbox_usb_driver";
    private static final String USE_VIRTUAL_DISPLAY_PREF_STRING = "checkbox_use_virtual_display";
    private static final String VIBRATE_FALLBACK_PREF_STRING = "checkbox_vibrate_fallback";
    private static final String VIBRATE_FALLBACK_STRENGTH_PREF_STRING = "seekbar_vibrate_fallback_strength";
    private static final String VIBRATE_OSC_PREF_STRING = "checkbox_vibrate_osc";
    private static final String VIDEO_FORMAT_PREF_STRING = "video_format";
    private static final String VIDEO_SCALE_MODE_PREF_STRING = "list_video_scale_mode";
    public boolean absoluteMouseMode;
    public boolean alignDisplayTopCenter;
    public AnalogStickForScrolling analogStickForScrolling;
    public MoonBridge.AudioConfiguration audioConfiguration;
    public boolean autoInvertVideoResolution;
    public boolean autoOrientation;
    public boolean backAsGuide;
    public boolean backAsMeta;
    public float balance_shift;
    public boolean bindAllUsb;
    public int bitrate;
    public float convergence_ratio;
    public String customRefreshRate;
    public String customResolution;
    public int deadzonePercentage;
    public boolean disableDefaultExtraKeys;
    public boolean disableWarnings;
    public boolean enableAudioFx;
    public boolean enableBackMenu;
    public boolean enableBatteryReport;
    public boolean enableCommitText;
    public boolean enableDeviceRumble;
    public boolean enableFloatingButton;
    public boolean enableFullExDisplay;
    public boolean enableHdr;
    public boolean enableJoyConFix;
    public boolean enableKeyboard;
    public boolean enableKeyboardSquare;
    public boolean enableKeyboardVibrate;
    public boolean enableLatencyToast;
    public boolean enableMouseLocalCursor;
    public boolean enableMultiTouchGestures;
    public boolean enableMultiTouchScreen;
    public boolean enableNewAnalogStick;
    public int enableNewAnalogStickOpacity;
    public boolean enableOnScreenStyleOfficial;
    public boolean enablePerfLogging;
    public boolean enablePerfOverlay;
    public boolean enablePerfOverlayBottom;
    public boolean enablePerfOverlayLite;
    public boolean enablePerfOverlayLiteDialog;
    public boolean enablePip;
    public boolean enableRumble;
    public boolean enableSops;
    public boolean enableTouchSensitivity;
    public boolean enableUltraLowLatency;
    public boolean enforceDisplayMode;
    public boolean flipFaceButtons;
    public boolean forceMotionSensorsFallbackToDevice;
    public boolean forceQwerty;
    public float fps;
    public int framePacing;
    public boolean fullRange;
    public boolean fullScreen;
    public boolean gamepadMotionSensors;
    public boolean gamepadMotionSensorsFallbackToDevice;
    public boolean gamepadTouchpadAsMouse;
    public int height;
    public boolean hideClipboardContent;
    public boolean hideOSCWhenHasGamepad;
    public boolean ignoreSynthEvents;
    public String language;
    public int meteredBitrate;
    public boolean mouseEmulation;
    public boolean mouseNavButtons;
    public boolean multiController;
    public boolean onlyL3R3;
    public boolean onscreenController;
    public String onscreenKeyboardAlignMode;
    public boolean onscreenKeyboardAutoFitDisabled;
    public int onscreenKeyboardHeight;
    public int onscreenKeyboardWidth;
    public int oscKeyboardOpacity;
    public int oscOpacity;
    public float panOffsetX;
    public float panOffsetY;
    public float parallax_depth;
    public boolean playHostAudio;
    public boolean preferLowerDelays;
    public boolean preventPacketLoss;
    public boolean reduceRefreshRate;
    public boolean rememberMouseMode;
    public boolean rememberZoomPan;
    public int renderMode;
    public int resolutionScaleFactor;
    public boolean resumeWithoutConfirm;
    public boolean rightAltAsMeta;
    public boolean showGuideButton;
    public boolean showOverlayZoomToggleButton;
    public boolean smallIconMode;
    public boolean smartClipboardSync;
    public boolean smartClipboardSyncToast;
    public boolean stickyModifierKey;
    public int touchPadSensitivity;
    public int touchPadYSensitity;
    public boolean touchSensitivityGlobal;
    public boolean touchSensitivityRotationAuto;
    public int touchSensitivityX;
    public int touchSensitivityY;
    public boolean touchscreenTrackpad;
    public int trackpadDragDropThreshold;
    public boolean trackpadDragDropVibration;
    public int trackpadSensitivityX;
    public int trackpadSensitivityY;
    public boolean trackpadSwapAxis;
    public boolean unlockFps;
    public boolean usbDriver;
    public boolean useVirtualDisplay;
    public boolean vibrateFallbackToDevice;
    public int vibrateFallbackToDeviceStrength;
    public boolean vibrateOsc;
    public FormatOption videoFormat;
    public ScaleMode videoScaleMode;
    public int width;
    public float zoomScale;
    public boolean forceTightThresholds = false;
    public int framePacingWarpFactor = 0;

    public enum AnalogStickForScrolling {
        NONE,
        RIGHT,
        LEFT
    }

    public enum FormatOption {
        AUTO,
        FORCE_AV1,
        FORCE_HEVC,
        FORCE_H264
    }

    public enum ScaleMode {
        FIT,
        FILL,
        STRETCH
    }

    public static boolean isNativeResolution(int width, int height) {
        if (width == 640 && height == 360) {
            return false;
        }
        if (width == 854 && height == 480) {
            return false;
        }
        if (width == 1280 && height == 720) {
            return false;
        }
        if (width == 1920 && height == 1080) {
            return false;
        }
        if (width == 2560 && height == 1440) {
            return false;
        }
        return (width == 3840 && height == 2160) ? false : true;
    }

    public static boolean isSquarishScreen(int width, int height) {
        float longDim = Math.max(width, height);
        float shortDim = Math.min(width, height);
        return longDim / shortDim < 1.3f;
    }

    public static boolean isSquarishScreen(Display display) {
        int width = display.getMode().getPhysicalWidth();
        int height = display.getMode().getPhysicalHeight();
        return isSquarishScreen(width, height);
    }

    private static String convertFromLegacyResolutionString(String resString) {
        if (resString.equalsIgnoreCase("360p")) {
            return RES_360P;
        }
        if (resString.equalsIgnoreCase("480p")) {
            return RES_480P;
        }
        if (resString.equalsIgnoreCase("720p")) {
            return "1280x720";
        }
        if (resString.equalsIgnoreCase("1080p")) {
            return RES_1080P;
        }
        if (resString.equalsIgnoreCase("1440p")) {
            return RES_1440P;
        }
        return resString.equalsIgnoreCase("4K") ? RES_4K : "1280x720";
    }

    private static int getWidthFromResolutionString(String resString) {
        return Integer.parseInt(resString.split("x")[0]);
    }

    private static int getHeightFromResolutionString(String resString) {
        return Integer.parseInt(resString.split("x")[1]);
    }

    private static String getResolutionString(int width, int height) {
        switch (height) {
            case 360:
                return RES_360P;
            case 480:
                return RES_480P;
            case 1080:
                return RES_1080P;
            case 1440:
                return RES_1440P;
            case 2160:
                return RES_4K;
            default:
                return "1280x720";
        }
    }

    public static int getDefaultBitrate(String resString, String fpsString) {
        int width = getWidthFromResolutionString(resString);
        int height = getHeightFromResolutionString(resString);
        int fps = Math.round(Float.parseFloat(fpsString));
        double frameRateFactor = (fps <= 60 ? fps : Math.sqrt(fps / 60.0f) * 60.0d) / 30.0d;
        int[] pixelVals = {230400, 409920, 921600, 2073600, 3686400, 8294400, -1};
        int[] factorVals = {1, 2, 5, 10, 20, 40, -1};
        int pixels = width * height;
        float resolutionFactor;
        int i = 0;
        while (true) {
            if (pixels == pixelVals[i]) {
                resolutionFactor = factorVals[i];
                break;
            }
            if (pixels < pixelVals[i]) {
                if (i == 0) {
                    resolutionFactor = factorVals[i];
                } else {
                    resolutionFactor = ((((float) (pixels - pixelVals[i - 1])) / ((float) (pixelVals[i] - pixelVals[i - 1]))) * ((float) (factorVals[i] - factorVals[i - 1]))) + ((float) factorVals[i - 1]);
                }
                break;
            }
            if (pixelVals[i] == -1) {
                resolutionFactor = factorVals[i - 1];
                break;
            }
            i++;
        }
        return ((int) Math.round(((double) resolutionFactor) * frameRateFactor)) * 1000;
    }

    public static boolean getDefaultSmallMode(Context context) {
        PackageManager manager = context.getPackageManager();
        return (manager == null || !(manager.hasSystemFeature("android.hardware.type.television") || manager.hasSystemFeature("android.software.leanback"))) && context.getResources().getConfiguration().smallestScreenWidthDp < 500;
    }

    public static int getDefaultBitrate(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        return getDefaultBitrate(prefs.getString(RESOLUTION_PREF_STRING, "1280x720"), prefs.getString(FPS_PREF_STRING, DEFAULT_FPS));
    }

    private static FormatOption getVideoFormatValue(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        String str = prefs.getString(VIDEO_FORMAT_PREF_STRING, "auto");
        if (str.equals("auto")) {
            return FormatOption.AUTO;
        }
        if (str.equals("forceav1")) {
            return FormatOption.FORCE_AV1;
        }
        if (str.equals("forceh265")) {
            return FormatOption.FORCE_HEVC;
        }
        if (str.equals("neverh265")) {
            return FormatOption.FORCE_H264;
        }
        return FormatOption.AUTO;
    }

    private static ScaleMode getVideoScaleMode(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        String str = prefs.getString(VIDEO_SCALE_MODE_PREF_STRING, DEFAULT_VIDEO_SCALE_MODE);
        if (str.equals(DEFAULT_VIDEO_SCALE_MODE)) {
            return ScaleMode.FIT;
        }
        if (str.equals("fill")) {
            return ScaleMode.FILL;
        }
        if (str.equals("stretch")) {
            return ScaleMode.STRETCH;
        }
        return ScaleMode.FIT;
    }

    public static String getSelectedFramePacingName(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        return prefs.getString(FRAME_PACING_PREF_STRING, DEFAULT_FRAME_PACING);
    }

    public static boolean getPreferLowerDelays(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        return prefs.getBoolean(LOW_LATENCY_FRAME_BALANCE_PREF_STRING, false);
    }

    private static int getFramePacingValue(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        if (prefs.contains(LEGACY_DISABLE_FRAME_DROP_PREF_STRING)) {
            boolean legacyNeverDropFrames = prefs.getBoolean(LEGACY_DISABLE_FRAME_DROP_PREF_STRING, false);
            prefs.edit().remove(LEGACY_DISABLE_FRAME_DROP_PREF_STRING).putString(FRAME_PACING_PREF_STRING, legacyNeverDropFrames ? "balanced" : DEFAULT_FRAME_PACING).apply();
        }
        String str = prefs.getString(FRAME_PACING_PREF_STRING, DEFAULT_FRAME_PACING);
        if (str.equals(DEFAULT_FRAME_PACING)) {
            return 0;
        }
        if (str.equals("balanced")) {
            return 1;
        }
        if (str.equals("cap-fps")) {
            return 2;
        }
        return str.equals("smoothness") ? 3 : 0;
    }

    private static AnalogStickForScrolling getAnalogStickForScrollingValue(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        String str = prefs.getString(ANALOG_SCROLLING_PREF_STRING, DEFAULT_ANALOG_STICK_FOR_SCROLLING);
        if (str.equals(DEFAULT_ANALOG_STICK_FOR_SCROLLING)) {
            return AnalogStickForScrolling.RIGHT;
        }
        if (str.equals("left")) {
            return AnalogStickForScrolling.LEFT;
        }
        return AnalogStickForScrolling.NONE;
    }

    public static void resetStreamingSettings(Context context) {
        SharedPreferences prefs = ProfilesManager.getInstance().getOverlayingSharedPreferences(context);
        prefs.edit().remove(BITRATE_PREF_STRING).remove(BITRATE_PREF_OLD_STRING).remove(LEGACY_RES_FPS_PREF_STRING).remove(RESOLUTION_PREF_STRING).remove(FPS_PREF_STRING).remove(VIDEO_FORMAT_PREF_STRING).remove(ENABLE_HDR_PREF_STRING).remove(UNLOCK_FPS_STRING).remove(FULL_RANGE_PREF_STRING).apply();
    }

    public static boolean isShieldAtvFirmwareWithBrokenHdr() {
        return Build.MANUFACTURER.equalsIgnoreCase("NVIDIA") && Build.FINGERPRINT.contains("PPR1.180610.011/4079208_2235.1395");
    }

    public static PreferenceConfiguration readPreferences(Context context) {
        return readPreferences(context, null);
    }

    public static PreferenceConfiguration readPreferences(Context context, SharedPreferences prefs) {
        SharedPreferences prefs2 = prefs == null ? ProfilesManager.getInstance().getOverlayingSharedPreferences(context) : prefs;
        PreferenceConfiguration config = new PreferenceConfiguration();
        if (prefs2.contains(LEGACY_ENABLE_51_SURROUND_PREF_STRING) && prefs2.getBoolean(LEGACY_ENABLE_51_SURROUND_PREF_STRING, false)) {
            prefs2.edit().remove(LEGACY_ENABLE_51_SURROUND_PREF_STRING).putString(AUDIO_CONFIG_PREF_STRING, "51").apply();
        }
        String str = prefs2.getString(LEGACY_RES_FPS_PREF_STRING, null);
        if (str != null) {
            if (str.equals("360p30")) {
                config.width = 640;
                config.height = 360;
                config.fps = 30.0f;
            } else if (str.equals("360p60")) {
                config.width = 640;
                config.height = 360;
                config.fps = 60.0f;
            } else if (str.equals("720p30")) {
                config.width = 1280;
                config.height = 720;
                config.fps = 30.0f;
            } else if (str.equals("720p60")) {
                config.width = 1280;
                config.height = 720;
                config.fps = 60.0f;
            } else if (str.equals("1080p30")) {
                config.width = 1920;
                config.height = 1080;
                config.fps = 30.0f;
            } else if (str.equals("1080p60")) {
                config.width = 1920;
                config.height = 1080;
                config.fps = 60.0f;
            } else if (str.equals("4K30")) {
                config.width = MoonBridge.VIDEO_FORMAT_MASK_H265;
                config.height = 2160;
                config.fps = 30.0f;
            } else if (str.equals("4K60")) {
                config.width = MoonBridge.VIDEO_FORMAT_MASK_H265;
                config.height = 2160;
                config.fps = 60.0f;
            } else {
                config.width = 1280;
                config.height = 720;
                config.fps = 60.0f;
            }
            prefs2.edit().remove(LEGACY_RES_FPS_PREF_STRING).putString(RESOLUTION_PREF_STRING, getResolutionString(config.width, config.height)).putString(FPS_PREF_STRING, "" + config.fps).apply();
        } else {
            String resStr = prefs2.getString(RESOLUTION_PREF_STRING, "1280x720");
            if (!resStr.contains("x")) {
                resStr = convertFromLegacyResolutionString(resStr);
                prefs2.edit().putString(RESOLUTION_PREF_STRING, resStr).apply();
            }
            config.width = getWidthFromResolutionString(resStr);
            config.height = getHeightFromResolutionString(resStr);
            config.fps = Float.parseFloat(prefs2.getString(FPS_PREF_STRING, DEFAULT_FPS));
        }
        if (prefs2.contains(LEGACY_STRETCH_PREF_STRING)) {
            boolean stretch = prefs2.getBoolean(LEGACY_STRETCH_PREF_STRING, false);
            prefs2.edit().remove(LEGACY_STRETCH_PREF_STRING).putString(VIDEO_SCALE_MODE_PREF_STRING, stretch ? "stretch" : DEFAULT_VIDEO_SCALE_MODE).apply();
        }
        if (prefs2.contains(LEGACY_ENFORCE_REFRESH_RATE_STRING)) {
            boolean enforce = prefs2.getBoolean(LEGACY_ENFORCE_REFRESH_RATE_STRING, false);
            prefs2.edit().remove(LEGACY_ENFORCE_REFRESH_RATE_STRING).putBoolean(ENFORCE_DISPLAY_MODE_PREF_STRING, enforce).apply();
        }
        if (!prefs2.contains(SMALL_ICONS_PREF_STRING)) {
            prefs2.edit().putBoolean(SMALL_ICONS_PREF_STRING, getDefaultSmallMode(context)).apply();
        }
        if (!prefs2.contains(GAMEPAD_MOTION_SENSORS_PREF_STRING) && Build.VERSION.SDK_INT == 31) {
            prefs2.edit().putBoolean(GAMEPAD_MOTION_SENSORS_PREF_STRING, false).apply();
        }
        config.bitrate = prefs2.getInt(BITRATE_PREF_STRING, prefs2.getInt(BITRATE_PREF_OLD_STRING, 0) * 1000);
        if (config.bitrate == 0) {
            config.bitrate = getDefaultBitrate(context);
        }
        config.meteredBitrate = prefs2.getInt(METERED_BITRATE_PREF_STRING, 0);
        if (config.meteredBitrate == 0) {
            config.meteredBitrate = config.bitrate / 4;
            prefs2.edit().putInt(METERED_BITRATE_PREF_STRING, 0).apply();
        }
        String audioConfig = prefs2.getString(AUDIO_CONFIG_PREF_STRING, DEFAULT_AUDIO_CONFIG);
        if (audioConfig.equals("71")) {
            config.audioConfiguration = MoonBridge.AUDIO_CONFIGURATION_71_SURROUND;
        } else if (audioConfig.equals("51")) {
            config.audioConfiguration = MoonBridge.AUDIO_CONFIGURATION_51_SURROUND;
        } else {
            config.audioConfiguration = MoonBridge.AUDIO_CONFIGURATION_STEREO;
        }
        config.videoScaleMode = getVideoScaleMode(context);
        config.videoFormat = getVideoFormatValue(context);
        config.framePacing = getFramePacingValue(context);
        config.preferLowerDelays = getPreferLowerDelays(context);
        String warpFactorStr = prefs2.getString(FRAME_PACING_PREF_STRING, "");
        if (warpFactorStr.equals("warp")) {
            config.framePacingWarpFactor = 2;
        } else if (warpFactorStr.equals("warp2")) {
            config.framePacingWarpFactor = 4;
        }
        config.analogStickForScrolling = getAnalogStickForScrollingValue(context);
        config.deadzonePercentage = prefs2.getInt(DEADZONE_PREF_STRING, 5);
        config.oscOpacity = prefs2.getInt(OSC_OPACITY_PREF_STRING, 90);
        config.language = prefs2.getString(LANGUAGE_PREF_STRING, DEFAULT_LANGUAGE);
        config.disableWarnings = prefs2.getBoolean(DISABLE_TOASTS_PREF_STRING, false);
        config.enforceDisplayMode = prefs2.getBoolean(ENFORCE_DISPLAY_MODE_PREF_STRING, false);
        config.useVirtualDisplay = prefs2.getBoolean(USE_VIRTUAL_DISPLAY_PREF_STRING, false);
        config.enableUltraLowLatency = prefs2.getBoolean(ENABLE_ULTRA_LOW_LATENCY_PREF_STRING, false);
        config.enableSops = prefs2.getBoolean(SOPS_PREF_STRING, true);
        config.playHostAudio = prefs2.getBoolean(HOST_AUDIO_PREF_STRING, false);
        config.smallIconMode = prefs2.getBoolean(SMALL_ICONS_PREF_STRING, getDefaultSmallMode(context));
        config.multiController = prefs2.getBoolean(MULTI_CONTROLLER_PREF_STRING, true);
        config.usbDriver = prefs2.getBoolean(USB_DRIVER_PREF_SRING, true);
        config.fullScreen = prefs2.getBoolean(FULL_SCREEN_PREF_STRING, true);
        String renderMode = prefs2.getString("render_mode_list", "0");
        int renderModeInt = Integer.parseInt(renderMode);
        config.renderMode = renderModeInt;
        String mouseMode = prefs2.getString("mouse_mode_list", "0");
        int mouseModeInt = Integer.parseInt(mouseMode);
        switch (mouseModeInt) {
            case 0:
                config.enableMultiTouchScreen = true;
                config.touchscreenTrackpad = false;
                break;
            case 1:
            case 5:
                config.enableMultiTouchScreen = false;
                config.touchscreenTrackpad = false;
                break;
            case 2:
            case 3:
                config.enableMultiTouchScreen = false;
                config.touchscreenTrackpad = true;
                break;
            case 4:
                config.enableMultiTouchScreen = false;
                config.touchscreenTrackpad = false;
                break;
        }
        config.onscreenController = prefs2.getBoolean(ONSCREEN_CONTROLLER_PREF_STRING, false);
        config.hideOSCWhenHasGamepad = prefs2.getBoolean(CHECKBOX_HIDE_OSC_WHEN_HAS_GAMEPAD, true);
        config.onlyL3R3 = prefs2.getBoolean(ONLY_L3_R3_PREF_STRING, false);
        config.showGuideButton = prefs2.getBoolean(SHOW_GUIDE_BUTTON_PREF_STRING, true);
        config.enableHdr = prefs2.getBoolean(ENABLE_HDR_PREF_STRING, false) && !isShieldAtvFirmwareWithBrokenHdr();
        config.enablePip = prefs2.getBoolean(ENABLE_PIP_PREF_STRING, false);
        config.enablePerfOverlay = prefs2.getBoolean(ENABLE_PERF_OVERLAY_STRING, false);
        config.enablePerfLogging = prefs2.getBoolean(ENABLE_PERF_LOGGING, false);
        config.enablePerfOverlayLite = prefs2.getBoolean("checkbox_enable_perf_overlay_lite", false);
        config.enablePerfOverlayBottom = prefs2.getBoolean("checkbox_enable_perf_overlay_bottom", false);
        config.bindAllUsb = prefs2.getBoolean(BIND_ALL_USB_STRING, false);
        config.mouseEmulation = prefs2.getBoolean(MOUSE_EMULATION_STRING, true);
        config.mouseNavButtons = prefs2.getBoolean(MOUSE_NAV_BUTTONS_STRING, false);
        config.rememberMouseMode = prefs2.getBoolean(REMEMBER_MOUSE_MODE_PREF_STRING, false);
        config.unlockFps = prefs2.getBoolean(UNLOCK_FPS_STRING, false);
        config.vibrateOsc = prefs2.getBoolean(VIBRATE_OSC_PREF_STRING, true);
        config.vibrateFallbackToDevice = prefs2.getBoolean(VIBRATE_FALLBACK_PREF_STRING, false);
        config.vibrateFallbackToDeviceStrength = prefs2.getInt(VIBRATE_FALLBACK_STRENGTH_PREF_STRING, 100);
        config.flipFaceButtons = prefs2.getBoolean(FLIP_FACE_BUTTONS_PREF_STRING, false);
        config.enableLatencyToast = prefs2.getBoolean(LATENCY_TOAST_PREF_STRING, false);
        config.enableBackMenu = prefs2.getBoolean(CHECKBOX_ENABLE_QUIT_DIALOG, true);
        config.enableFloatingButton = prefs2.getBoolean(CHECKBOX_ENABLE_FLOATING_BUTTON, false);
        config.showOverlayZoomToggleButton = prefs2.getBoolean(CHECKBOX_SHOW_OVERLAY_ZOOM_TOGGLE_BUTTON, false);
        config.autoOrientation = prefs2.getBoolean(CHECKBOX_AUTO_ORIENTATION, false);
        config.autoInvertVideoResolution = prefs2.getBoolean(AUTO_INVERT_VIDEO_RESOLUTION_PREF_STRING, true);
        config.resolutionScaleFactor = prefs2.getInt(RESOLUTION_SCALE_FACTOR_PREF_STRING, 100);
        config.resumeWithoutConfirm = prefs2.getBoolean(RESUME_WITHOUT_CONFIRM_PREF_STRING, false);
        config.enableKeyboard = prefs2.getBoolean(CHECKBOX_ENABLE_KEYBOARD, false);
        config.enableKeyboardVibrate = prefs2.getBoolean(CHECKBOX_ENABLE_KEYBOARD_VIBRATE, false);
        config.enableJoyConFix = prefs2.getBoolean("checkbox_joycon_fix", false);
        config.oscKeyboardOpacity = prefs2.getInt("seekbar_keyboard_axi_opacity", 90);
        config.enableOnScreenStyleOfficial = prefs2.getBoolean("checkbox_onscreen_style_official", false);
        config.enableNewAnalogStickOpacity = prefs2.getInt("seekbar_osc_free_analog_stick_opacity", 20);
        config.onscreenKeyboardHeight = prefs2.getInt("seekbar_onscreen_keyboard_height", 200);
        config.onscreenKeyboardAutoFitDisabled = prefs2.getBoolean("onscreen_keyboard_autofit", false);
        config.onscreenKeyboardWidth = prefs2.getInt("seekbar_onscreen_keyboard_width", 1000);
        config.onscreenKeyboardAlignMode = prefs2.getString(LIST_ONSCREEN_KEYBOARD_ALIGN_MODE, DEFAULT_ONSCREEN_KEYBOARD_ALIGN_MODE);
        config.enableNewAnalogStick = prefs2.getBoolean(CHECKBOX_CHECKBOX_ENABLE_ANALOG_STICK_NEW, false);
        config.enableFullExDisplay = prefs2.getBoolean("checkbox_enable_fullexdisplay", false);
        config.alignDisplayTopCenter = prefs2.getBoolean("checkbox_enable_view_top_center", false);
        config.touchSensitivityX = prefs2.getInt(SEEKBAR_TOUCH_SENSITIVITY, 100);
        config.touchSensitivityY = prefs2.getInt("seekbar_touch_sensitivity_opacity_y", 100);
        config.touchSensitivityRotationAuto = prefs2.getBoolean("checkbox_enable_touch_sensitivity_rotation_auto", true);
        config.touchSensitivityGlobal = prefs2.getBoolean("checkbox_enable_global_touch_sensitivity", false);
        config.enableTouchSensitivity = prefs2.getBoolean("checkbox_enable_touch_sensitivity", false);
        config.enableMouseLocalCursor = prefs2.getBoolean("checkbox_mouse_local_cursor", false);
        config.enableMultiTouchGestures = prefs2.getBoolean("checkbox_multi_touch_gestures", false);
        config.enablePerfOverlayLiteDialog = prefs2.getBoolean("checkbox_enable_perf_overlay_lite_dialog", false);
        config.disableDefaultExtraKeys = prefs2.getBoolean("checkbox_enable_clear_default_special_button", false);
        config.enableDeviceRumble = prefs2.getBoolean("checkbox_enable_device_rumble", false);
        config.enableCommitText = prefs2.getBoolean(CHECKBOX_ENABLE_COMMIT_TEXT, false);
        config.enableKeyboardSquare = prefs2.getBoolean("checkbox_enable_keyboard_square", false);
        config.touchPadSensitivity = prefs2.getInt("seekbar_touchpad_sensitivity_opacity", 100);
        config.touchPadYSensitity = prefs2.getInt("seekbar_touchpad_sensitivity_y_opacity", 100);
        config.trackpadSensitivityX = prefs2.getInt(SEEKBAR_TRACKPAD_SENSITIVITY_X, 100);
        config.trackpadSensitivityY = prefs2.getInt(SEEKBAR_TRACKPAD_SENSITIVITY_Y, 100);
        config.trackpadDragDropVibration = prefs2.getBoolean(CHECKBOX_TRACKPAD_DRAG_DROP_VIBRATION, false);
        config.trackpadDragDropThreshold = prefs2.getInt(SEEKBAR_TRACKPAD_DRAG_DROP_THRESHOLD, 250);
        config.trackpadSwapAxis = prefs2.getBoolean(CHECKBOX_TRACKPAD_SWAP_AXIS, false);
        config.absoluteMouseMode = prefs2.getBoolean(ABSOLUTE_MOUSE_MODE_PREF_STRING, false);
        config.enableBatteryReport = prefs2.getBoolean(CHECKBOX_ENABLE_BATTERY_REPORT, true);
        config.forceQwerty = prefs2.getBoolean(CHECKBOX_FORCE_QWERTY, true);
        config.backAsMeta = prefs2.getBoolean(CHECKBOX_BACK_AS_META, false);
        config.rightAltAsMeta = prefs2.getBoolean(CHECKBOX_RIGHT_ALT_AS_META, false);
        config.ignoreSynthEvents = prefs2.getBoolean(CHECKBOX_IGNORE_SYNTH_EVENTS, false);
        config.backAsGuide = prefs2.getBoolean(CHECKBOX_BACK_AS_GUIDE, false);
        config.smartClipboardSync = prefs2.getBoolean(CHECKBOX_SMART_CLIPBOARD_SYNC, false);
        config.smartClipboardSyncToast = prefs2.getBoolean(CHECKBOX_SMART_CLIPBOARD_SYNC_TOAST, true);
        config.hideClipboardContent = prefs2.getBoolean(CHECKBOX_HIDE_CLIPBOARD_CONTENT, true);
        config.stickyModifierKey = prefs2.getBoolean(CHECKBOX_ENABLE_STICKY_MODIFIER_KEY_VIRTUAL_KEYBOARD, true);
        config.enableAudioFx = prefs2.getBoolean(ENABLE_AUDIO_FX_PREF_STRING, false);
        config.reduceRefreshRate = prefs2.getBoolean(REDUCE_REFRESH_RATE_PREF_STRING, false);
        config.fullRange = prefs2.getBoolean(FULL_RANGE_PREF_STRING, false);
        config.gamepadTouchpadAsMouse = prefs2.getBoolean(GAMEPAD_TOUCHPAD_AS_MOUSE_PREF_STRING, false);
        config.gamepadMotionSensors = prefs2.getBoolean(GAMEPAD_MOTION_SENSORS_PREF_STRING, true);
        config.gamepadMotionSensorsFallbackToDevice = prefs2.getBoolean(GAMEPAD_MOTION_FALLBACK_PREF_STRING, false);
        config.forceMotionSensorsFallbackToDevice = prefs2.getBoolean(FORCE_MOTION_SENSORS_FALLBACK_PREF_STRING, false);
        config.enableRumble = prefs2.getBoolean(ENABLE_RUMBLE_PREF_STRING, true);
        config.preventPacketLoss = prefs2.getBoolean(PREVENT_PACKET_LOSS_PREF_STRING, false);
        config.customResolution = prefs2.getString(CUSTOM_RESOLUTION_PREF_STRING, null);
        config.customRefreshRate = prefs2.getString(CUSTOM_REFRESH_RATE_PREF_STRING, null);
        config.rememberZoomPan = prefs2.getBoolean(CHECKBOX_REMEMBER_ZOOM_PAN, false);
        config.zoomScale = prefs2.getFloat(NUMBER_ZOOM_SCALE, 1.0f);
        config.panOffsetX = prefs2.getFloat(NUMBER_PAN_OFFSET_X, 0.0f);
        config.panOffsetY = prefs2.getFloat(NUMBER_PAN_OFFSET_Y, 0.0f);
        config.parallax_depth = prefs2.getInt(PARALLAX_DEPTH, 50) / 100.0f;
        config.convergence_ratio = prefs2.getInt(CONVERGENCE_RATIO, 50) / 100.0f;
        config.balance_shift = prefs2.getInt(BALANCE_SHIFT, 50) / 100.0f;
        return config;
    }
}
