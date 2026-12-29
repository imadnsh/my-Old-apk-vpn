package com.unity3d.ads.core.data.datasource;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.protobuf.AbstractC3086e;
import com.ironsource.C5047i4;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.utils.GetExternalStorageDirKt;
import com.unity3d.ads.core.utils.GetMemoryValueFromStringKt;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.AbstractC8978Ga2;
import p000.C0102BY;
import p000.C10987fk0;
import p000.C11037g02;
import p000.C11574jI1;
import p000.C12505p00;
import p000.C13157t00;
import p000.C8130st;
import p000.C8243uY;
import p000.C8375wY;
import p000.C8444xY;
import p000.C8512yY;
import p000.EnumC6392cr;
import p000.EnumC8309vY;
import p000.InterfaceC13999y90;
import p000.InterfaceC7607lR;
import p000.L71;
import p000.M71;
import p000.W31;

@Metadata(m32049d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0091\u00012\u00020\u0001:\u0002\u0091\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0019H\u0007¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010)\u001a\u00020&H\u0001¢\u0006\u0004\b'\u0010(J\u0011\u0010-\u001a\u0004\u0018\u00010*H\u0001¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u0019H\u0016¢\u0006\u0004\b/\u0010\u001bJ\u0011\u00102\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b0\u00101J\u0011\u00104\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b3\u00101J\r\u00105\u001a\u00020&¢\u0006\u0004\b5\u0010(J\r\u00106\u001a\u00020&¢\u0006\u0004\b6\u0010(J\u0019\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001107¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010\u0013J\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010\u0013J\u000f\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b?\u0010\u001bJ\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00110@H\u0016¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0019¢\u0006\u0004\bC\u0010\u001bJ\r\u0010D\u001a\u00020\f¢\u0006\u0004\bD\u0010;J\r\u0010E\u001a\u00020\f¢\u0006\u0004\bE\u0010;J\r\u0010G\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020&¢\u0006\u0004\bI\u0010(J\r\u0010J\u001a\u00020&¢\u0006\u0004\bJ\u0010(J\u000f\u0010L\u001a\u00020KH\u0007¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020KH\u0007¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\u0019H\u0007¢\u0006\u0004\bO\u0010\u001bJ\u000f\u0010P\u001a\u00020\fH\u0007¢\u0006\u0004\bP\u0010;J\u000f\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010\u0013J\u000f\u0010U\u001a\u00020&H\u0002¢\u0006\u0004\bU\u0010(J\u000f\u0010V\u001a\u00020\fH\u0002¢\u0006\u0004\bV\u0010;J\u000f\u0010W\u001a\u00020\u0019H\u0003¢\u0006\u0004\bW\u0010\u001bJ\u000f\u0010X\u001a\u00020\fH\u0002¢\u0006\u0004\bX\u0010;J\u000f\u0010Y\u001a\u00020\u0011H\u0002¢\u0006\u0004\bY\u0010\u0013J\u000f\u0010Z\u001a\u00020\fH\u0002¢\u0006\u0004\bZ\u0010;J\u000f\u0010[\u001a\u00020\fH\u0002¢\u0006\u0004\b[\u0010;J\u0017\u0010\\\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\\\u0010$J\u0019\u0010^\u001a\u00020&2\b\u0010]\u001a\u0004\u0018\u00010*H\u0003¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u00020&2\b\u0010]\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b`\u0010_J\u0017\u0010c\u001a\u00020&2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\fH\u0002¢\u0006\u0004\be\u0010;J\u000f\u0010f\u001a\u00020\fH\u0002¢\u0006\u0004\bf\u0010;J\u000f\u0010g\u001a\u00020\fH\u0002¢\u0006\u0004\bg\u0010;J\u000f\u0010h\u001a\u00020&H\u0002¢\u0006\u0004\bh\u0010(J\u000f\u0010i\u001a\u00020&H\u0002¢\u0006\u0004\bi\u0010(J\u000f\u0010j\u001a\u00020\fH\u0002¢\u0006\u0004\bj\u0010;J\u000f\u0010k\u001a\u00020\fH\u0002¢\u0006\u0004\bk\u0010;J\u000f\u0010l\u001a\u00020&H\u0002¢\u0006\u0004\bl\u0010(J\u0011\u0010n\u001a\u0004\u0018\u00010mH\u0002¢\u0006\u0004\bn\u0010oJ\u0011\u0010q\u001a\u0004\u0018\u00010pH\u0002¢\u0006\u0004\bq\u0010rJ\u0011\u0010t\u001a\u0004\u0018\u00010sH\u0002¢\u0006\u0004\bt\u0010uJ\u0011\u0010w\u001a\u0004\u0018\u00010vH\u0002¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\fH\u0002¢\u0006\u0004\by\u0010;J\u000f\u0010z\u001a\u00020\fH\u0003¢\u0006\u0004\bz\u0010;J\u000f\u0010{\u001a\u00020\fH\u0002¢\u0006\u0004\b{\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010|R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010}R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010~R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u007fR*\u0010\u0081\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f070\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0084\u0001R'\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0090\u0001\u001a\u0004\u0018\u00010*8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010,¨\u0006\u0092\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidDynamicDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/DynamicDeviceInfoDataSource;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;", "accelerometerRepository", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;)V", "", "drainAccelerometerSamples", "LBY;", RemoteConfigComponent.FETCH_FILE_NAME, "(Z)LBY;", "", "getLanguage", "()Ljava/lang/String;", "LvY;", "getConnectionType", "()LvY;", "getNetworkOperator", "getNetworkCountryISO", "", "getScreenWidth", "()I", "getScreenHeight", "getRingerMode", "", "getVolume", "()D", "getMaxVolume", "streamType", "getStreamMaxVolume", "(I)D", "getScreenBrightness", "", "getFreeDiskSpaceInternal$unity_ads_defaultRelease", "()J", "getFreeDiskSpaceInternal", "Ljava/io/File;", "getCachedExternalStorageDir$unity_ads_defaultRelease", "()Ljava/io/File;", "getCachedExternalStorageDir", "getBatteryLevel", "getBatteryStatus", "isPowerSaveMode$unity_ads_defaultRelease", "()Ljava/lang/Boolean;", "isPowerSaveMode", "readPowerSaveMode$unity_ads_defaultRelease", "readPowerSaveMode", "getTotalMemory", "getFreeMemory", "", "getProcessInfo", "()Ljava/util/Map;", C5126m4.j.f36018M, "()Z", "hasInternet", "getOrientation", "getConnectionTypeStr", "getCurrentUiTheme", "", "getLocaleList", "()Ljava/util/List;", "getChargingType", "getStayOnWhilePluggedIn", "getIsSdCardPresent", "LM71;", "getNetworkCapabilityTransports", "()LM71;", "getJvmFreeMemory", "getJvmTotalMemory", "", "getFontScale", "()F", "getAnimatorScale", "getAccessibilityDisplayDaltonizer", "getDisplayInversionEnabled", "LxY;", "fetchAndroidDynamicDeviceInfo", "()LxY;", "getTimeZone", "getTimeZoneOffset", "isUsingWifi", "getNetworkType", "getNetworkMetered", "getNetworkOperatorName", "isActiveNetworkConnected", "isWiredHeadsetOn", "getStreamVolume", "file", "getFreeSpace", "(Ljava/io/File;)J", "getUsableSpace", "Lcom/unity3d/services/core/device/Device$MemoryInfoType;", "infoType", "getMemoryInfo", "(Lcom/unity3d/services/core/device/Device$MemoryInfoType;)J", "isAdbEnabled", "adbStatus", "isUSBConnected", "getUptime", "getElapsedRealtime", "isLimitOpenAdTrackingEnabled", "isAppActive", "getEventTimeStamp", "Landroid/telephony/TelephonyManager;", "getTelephonyManager", "()Landroid/telephony/TelephonyManager;", "Landroid/net/ConnectivityManager;", "getConnectivityManager", "()Landroid/net/ConnectivityManager;", "Landroid/media/AudioManager;", "getAudioManager", "()Landroid/media/AudioManager;", "Landroid/os/PowerManager;", "getPowerManager", "()Landroid/os/PowerManager;", "hasInternetConnection", "hasInternetConnectionM", "getAirplaneMode", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;", "LW31;", "reportedWarning", "LW31;", "cachedExternalStorageDir", "Ljava/io/File;", "", "externalStorageDirLock", "Ljava/lang/Object;", "cachedFilesDir", "Ly90;", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "volumeSettingsChange", "Ly90;", "getVolumeSettingsChange", "()Ly90;", "getFilesDir", "filesDir", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidDynamicDeviceInfoDataSource implements DynamicDeviceInfoDataSource {
    public static final String DIRECTORY_MEM_INFO = "/proc/meminfo";
    public static final String DIRECTORY_MODE_READ = "r";
    public static final String DIRECTORY_PROCESS_INFO = "/proc/self/stat";
    public static final String INTENT_USB_STATE = "android.hardware.usb.action.USB_STATE";
    public static final String KEY_STAT_CONTENT = "stat";
    public static final String SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER = "accessibility_display_daltonizer";
    public static final String SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER_ENABLED = "accessibility_display_daltonizer_enabled";
    public static final String SETTING_ACCESSIBILITY_DISPLAY_INVERSION_ENABLED = "accessibility_display_inversion_enabled";
    public static final String USB_EXTRA_CONNECTED = "connected";
    private final AccelerometerRepository accelerometerRepository;
    private volatile File cachedExternalStorageDir;
    private volatile File cachedFilesDir;
    private final ApplicationContextProvider contextProvider;
    private final Object externalStorageDirLock;
    private final LifecycleDataSource lifecycleDataSource;
    private final Logger logger;
    private final W31 reportedWarning;
    private final InterfaceC13999y90 volumeSettingsChange;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Device.MemoryInfoType.values().length];
            try {
                iArr[Device.MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Device.MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC8309vY.values().length];
            try {
                iArr2[1] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[2] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[0] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public AndroidDynamicDeviceInfoDataSource(ApplicationContextProvider applicationContextProvider, LifecycleDataSource lifecycleDataSource, Logger logger, AccelerometerRepository accelerometerRepository) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(accelerometerRepository, "accelerometerRepository");
        this.contextProvider = applicationContextProvider;
        this.lifecycleDataSource = lifecycleDataSource;
        this.logger = logger;
        this.accelerometerRepository = accelerometerRepository;
        this.reportedWarning = AbstractC8978Ga2.m2690d(C13157t00.f57499a);
        this.externalStorageDirLock = new Object();
        this.volumeSettingsChange = new C8130st(new AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1(this, null), C12505p00.f54523a, -2, EnumC6392cr.f42842a);
    }

    private final boolean adbStatus() {
        Boolean bool;
        Context applicationContext;
        ContentResolver contentResolver;
        try {
            applicationContext = this.contextProvider.getApplicationContext();
        } catch (Exception e) {
            this.logger.error("Problems fetching adb enabled status", e);
            bool = null;
        }
        if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
            boolean z = true;
            if (1 != Settings.Global.getInt(contentResolver, "adb_enabled", 0)) {
                z = false;
            }
            bool = Boolean.valueOf(z);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }

    private final C8444xY fetchAndroidDynamicDeviceInfo() {
        C8375wY m35775B = C8444xY.m35775B();
        AbstractC10379bz0.m10864p(m35775B, "newBuilder(...)");
        m35775B.m35452p(isActiveNetworkConnected());
        m35775B.m35454r(getNetworkType());
        m35775B.m35453q(getNetworkMetered());
        m35775B.m35458v(getNetworkType());
        m35775B.m35439c(isAdbEnabled());
        m35775B.m35459w(isUSBConnected());
        m35775B.m35460x(getVolume());
        m35775B.m35450n(getMaxVolume());
        m35775B.m35443g(getElapsedRealtime());
        m35775B.m35444h(getUptime());
        m35775B.m35440d(getAirplaneMode());
        m35775B.m35442f(getChargingType());
        m35775B.m35447k(getFreeDiskSpaceInternal$unity_ads_defaultRelease());
        int screenBrightness = getScreenBrightness();
        Integer valueOf = Integer.valueOf(screenBrightness);
        if (screenBrightness < 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            m35775B.m35455s(valueOf.intValue());
        }
        m35775B.m35457u(getStayOnWhilePluggedIn());
        m35775B.m35456t(getIsSdCardPresent());
        M71 networkCapabilityTransports = getNetworkCapabilityTransports();
        AbstractC10379bz0.m10865q(networkCapabilityTransports, "value");
        m35775B.m35451o(networkCapabilityTransports);
        m35775B.m35448l(getJvmFreeMemory());
        m35775B.m35449m(getJvmTotalMemory());
        m35775B.m35446j(getFontScale());
        m35775B.m35441e(getAnimatorScale());
        m35775B.m35438b(getAccessibilityDisplayDaltonizer());
        m35775B.m35445i(getDisplayInversionEnabled());
        AbstractC3086e build = m35775B.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C8444xY) build;
    }

    private final boolean getAirplaneMode() {
        ContentResolver contentResolver;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                return Settings.Global.getInt(contentResolver, "airplane_mode_on", 0) != 0;
            }
            return false;
        } catch (Throwable th) {
            this.logger.error("Problems fetching airplane mode status", th);
            return false;
        }
    }

    private final AudioManager getAudioManager() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("audio") : null;
        if (systemService instanceof AudioManager) {
            return (AudioManager) systemService;
        }
        return null;
    }

    private final ConnectivityManager getConnectivityManager() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("connectivity") : null;
        if (systemService instanceof ConnectivityManager) {
            return (ConnectivityManager) systemService;
        }
        return null;
    }

    private final long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    private final long getEventTimeStamp() {
        return System.currentTimeMillis() / 1000;
    }

    private final File getFilesDir() {
        File filesDir;
        File file = this.cachedFilesDir;
        if (file != null) {
            return file;
        }
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (filesDir = applicationContext.getFilesDir()) == null) {
            return null;
        }
        this.cachedFilesDir = filesDir;
        return filesDir;
    }

    @InterfaceC7607lR
    private final long getFreeSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return C10987fk0.m29576l0(file.getFreeSpace() / 1024);
    }

    private final long getMemoryInfo(Device.MemoryInfoType infoType) {
        int i = WhenMappings.$EnumSwitchMapping$0[infoType.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = -1;
            }
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(DIRECTORY_MEM_INFO, DIRECTORY_MODE_READ);
        String str = null;
        for (int i3 = 0; i3 < i2; i3++) {
            try {
                str = randomAccessFile.readLine();
            } finally {
            }
        }
        randomAccessFile.close();
        return GetMemoryValueFromStringKt.getMemoryValueFromString(str);
    }

    private final boolean getNetworkMetered() {
        ConnectivityManager connectivityManager = getConnectivityManager();
        return connectivityManager != null && connectivityManager.isActiveNetworkMetered();
    }

    private final String getNetworkOperatorName() {
        String networkOperatorName;
        TelephonyManager telephonyManager = getTelephonyManager();
        return (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) ? "" : networkOperatorName;
    }

    @InterfaceC7607lR
    @SuppressLint({"MissingPermission"})
    private final int getNetworkType() {
        C11037g02 c11037g02;
        Object value;
        TelephonyManager telephonyManager = getTelephonyManager();
        if (telephonyManager != null) {
            try {
                return telephonyManager.getNetworkType();
            } catch (SecurityException unused) {
                if (!AbstractC10379bz0.m10859k(((Map) ((C11037g02) this.reportedWarning).getValue()).get("getNetworkType"), Boolean.TRUE)) {
                    W31 w31 = this.reportedWarning;
                    do {
                        c11037g02 = (C11037g02) w31;
                        value = c11037g02.getValue();
                    } while (!c11037g02.m29680i(value, AbstractC10949fW0.m29442o0((Map) value, new Pair("getNetworkType", Boolean.TRUE))));
                    this.logger.info("Unity Ads was not able to get current network type due to missing permission");
                }
            }
        }
        return -1;
    }

    private final PowerManager getPowerManager() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("power") : null;
        if (systemService instanceof PowerManager) {
            return (PowerManager) systemService;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double getStreamVolume(int streamType) {
        return getAudioManager() != null ? r0.getStreamVolume(streamType) : -2;
    }

    private final TelephonyManager getTelephonyManager() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("phone") : null;
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }

    private final String getTimeZone() {
        try {
            String displayName = TimeZone.getDefault().getDisplayName(false, 0, Locale.US);
            AbstractC10379bz0.m10862n(displayName);
            return displayName;
        } catch (AssertionError e) {
            Logger.DefaultImpls.error$default(this.logger, "Could not read timeZone information: " + e.getMessage(), null, 2, null);
            return "";
        }
    }

    private final long getTimeZoneOffset() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 1000;
    }

    private final long getUptime() {
        return SystemClock.uptimeMillis();
    }

    private final long getUsableSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return C10987fk0.m29576l0(file.getUsableSpace() / 1024);
    }

    private final boolean hasInternetConnection() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = getConnectivityManager();
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    private final boolean hasInternetConnectionM() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = getConnectivityManager();
        return connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }

    private final boolean isActiveNetworkConnected() {
        ConnectivityManager connectivityManager = getConnectivityManager();
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private final boolean isAdbEnabled() {
        return adbStatus();
    }

    private final boolean isAppActive() {
        return this.lifecycleDataSource.appIsForeground();
    }

    private final boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }

    private final boolean isUSBConnected() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Intent registerReceiver = applicationContext != null ? applicationContext.registerReceiver(null, new IntentFilter(INTENT_USB_STATE)) : null;
        if (registerReceiver != null) {
            return registerReceiver.getBooleanExtra(USB_EXTRA_CONNECTED, false);
        }
        return false;
    }

    private final boolean isUsingWifi() {
        ConnectivityManager connectivityManager = getConnectivityManager();
        if (connectivityManager == null) {
            return false;
        }
        TelephonyManager telephonyManager = getTelephonyManager();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && connectivityManager.getBackgroundDataSetting() && activeNetworkInfo.isConnected() && telephonyManager != null && activeNetworkInfo.getType() == 1 && activeNetworkInfo.isConnected();
    }

    private final boolean isWiredHeadsetOn() {
        AudioManager audioManager = getAudioManager();
        return audioManager != null && audioManager.isWiredHeadsetOn();
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public C0102BY fetch(boolean drainAccelerometerSamples) {
        C8512yY m686y = C0102BY.m686y();
        AbstractC10379bz0.m10864p(m686y, "newBuilder(...)");
        if (this.contextProvider.getApplicationContext() == null) {
            Logger.DefaultImpls.error$default(this.logger, "fetch: ApplicationContext not initialized", null, 2, null);
        } else {
            String language = getLanguage();
            AbstractC10379bz0.m10865q(language, "value");
            m686y.m36148k(language);
            String networkOperator = getNetworkOperator();
            AbstractC10379bz0.m10865q(networkOperator, "value");
            m686y.m36152o(networkOperator);
            String networkOperatorName = getNetworkOperatorName();
            AbstractC10379bz0.m10865q(networkOperatorName, "value");
            m686y.m36153p(networkOperatorName);
            m686y.m36146i(getUsableSpace(getCachedExternalStorageDir$unity_ads_defaultRelease()));
            m686y.m36147j(getFreeMemory());
            m686y.m36158u(isWiredHeadsetOn());
            String timeZone = getTimeZone();
            AbstractC10379bz0.m10865q(timeZone, "value");
            m686y.m36156s(timeZone);
            m686y.m36157t(getTimeZoneOffset());
            m686y.m36150m(isLimitAdTrackingEnabled());
            m686y.m36149l(isLimitOpenAdTrackingEnabled());
            m686y.m36143f(getBatteryLevel());
            m686y.m36144g(getBatteryStatus());
            Boolean isPowerSaveMode$unity_ads_defaultRelease = isPowerSaveMode$unity_ads_defaultRelease();
            if (isPowerSaveMode$unity_ads_defaultRelease != null) {
                m686y.m36151n(isPowerSaveMode$unity_ads_defaultRelease.booleanValue());
            }
            EnumC8309vY connectionType = getConnectionType();
            AbstractC10379bz0.m10865q(connectionType, "value");
            m686y.m36145h(connectionType);
            C8444xY fetchAndroidDynamicDeviceInfo = fetchAndroidDynamicDeviceInfo();
            AbstractC10379bz0.m10865q(fetchAndroidDynamicDeviceInfo, "value");
            m686y.m36141d(fetchAndroidDynamicDeviceInfo);
            m686y.m36142e(isAppActive());
            m686y.m36155r(getScreenWidth());
            m686y.m36154q(getScreenHeight());
            if (drainAccelerometerSamples) {
                AbstractC10379bz0.m10864p(m686y.m36140c(), "getAccelerometerSamplesList(...)");
                List<C8243uY> drainSamples = this.accelerometerRepository.drainSamples();
                AbstractC10379bz0.m10865q(drainSamples, AdaptyCustomAssetTypeAdapterFactory.VALUES);
                m686y.m36139b(drainSamples);
            }
        }
        AbstractC3086e build = m686y.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C0102BY) build;
    }

    public final int getAccessibilityDisplayDaltonizer() {
        ContentResolver contentResolver;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                Integer valueOf = Integer.valueOf(Settings.Secure.getInt(contentResolver, SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER_ENABLED, 0));
                if (valueOf.intValue() == 0) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    return Settings.Secure.getInt(contentResolver, SETTING_ACCESSIBILITY_DISPLAY_DALTONIZER, -1);
                }
            }
            return -1;
        } catch (Throwable th) {
            this.logger.error("Problems fetching accessibility display daltonizer", th);
            return -1;
        }
    }

    public final float getAnimatorScale() {
        ContentResolver contentResolver;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
            }
            return 1.0f;
        } catch (Throwable th) {
            this.logger.error("Problems fetching animator scale", th);
            return 1.0f;
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public double getBatteryLevel() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        if ((applicationContext != null ? applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) : null) != null) {
            return r1.getIntExtra("level", 0) / r1.getIntExtra("scale", 0);
        }
        return -1.0d;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public int getBatteryStatus() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Intent registerReceiver = applicationContext != null ? applicationContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) : null;
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("status", 0);
        }
        return -1;
    }

    public final File getCachedExternalStorageDir$unity_ads_defaultRelease() {
        File file = this.cachedExternalStorageDir;
        if (file != null) {
            return file;
        }
        Context applicationContext = this.contextProvider.getApplicationContext();
        File file2 = null;
        if (applicationContext == null) {
            return null;
        }
        synchronized (this.externalStorageDirLock) {
            File file3 = this.cachedExternalStorageDir;
            if (file3 == null) {
                File externalStorageDir = GetExternalStorageDirKt.getExternalStorageDir(applicationContext);
                if (externalStorageDir != null) {
                    this.cachedExternalStorageDir = externalStorageDir;
                    file2 = externalStorageDir;
                }
            } else {
                file2 = file3;
            }
        }
        return file2;
    }

    public final int getChargingType() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Context applicationContext = this.contextProvider.getApplicationContext();
        Intent registerReceiver = applicationContext != null ? applicationContext.registerReceiver(null, intentFilter) : null;
        if (registerReceiver != null) {
            return registerReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public EnumC8309vY getConnectionType() {
        return isUsingWifi() ? EnumC8309vY.CONNECTION_TYPE_WIFI : isActiveNetworkConnected() ? EnumC8309vY.CONNECTION_TYPE_CELLULAR : EnumC8309vY.CONNECTION_TYPE_UNSPECIFIED;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public String getConnectionTypeStr() {
        int i = WhenMappings.$EnumSwitchMapping$1[getConnectionType().ordinal()];
        return i != 1 ? i != 2 ? "none" : C5047i4.f35230g : C5047i4.f35225b;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public int getCurrentUiTheme() {
        Resources resources;
        Configuration configuration;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return -1;
        }
        return configuration.uiMode;
    }

    public final boolean getDisplayInversionEnabled() {
        ContentResolver contentResolver;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                return Settings.Secure.getInt(contentResolver, SETTING_ACCESSIBILITY_DISPLAY_INVERSION_ENABLED, 0) != 0;
            }
            return false;
        } catch (Throwable th) {
            this.logger.error("Problems fetching display inversion enabled status", th);
            return false;
        }
    }

    public final float getFontScale() {
        Resources resources;
        Configuration configuration;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return 1.0f;
        }
        return configuration.fontScale;
    }

    public final long getFreeDiskSpaceInternal$unity_ads_defaultRelease() {
        return getUsableSpace(getFilesDir());
    }

    public final long getFreeMemory() {
        return getMemoryInfo(Device.MemoryInfoType.FREE_MEMORY);
    }

    public final boolean getIsSdCardPresent() {
        return AbstractC10379bz0.m10859k(Environment.getExternalStorageState(), "mounted");
    }

    public final long getJvmFreeMemory() {
        return Runtime.getRuntime().freeMemory();
    }

    public final long getJvmTotalMemory() {
        return Runtime.getRuntime().totalMemory();
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public String getLanguage() {
        String locale = Locale.getDefault().toString();
        AbstractC10379bz0.m10864p(locale, "toString(...)");
        return locale;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public List<String> getLocaleList() {
        Resources resources;
        Configuration configuration;
        LocaleList locales;
        Context applicationContext = this.contextProvider.getApplicationContext();
        int i = 0;
        if (applicationContext != null && (resources = applicationContext.getResources()) != null && (configuration = resources.getConfiguration()) != null && (locales = configuration.getLocales()) != null) {
            int size = locales.size();
            ArrayList arrayList = new ArrayList(size);
            while (i < size) {
                arrayList.add(locales.get(i).toString());
                i++;
            }
            return arrayList;
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        AbstractC10379bz0.m10864p(availableLocales, "getAvailableLocales(...)");
        ArrayList arrayList2 = new ArrayList(availableLocales.length);
        int length = availableLocales.length;
        while (i < length) {
            arrayList2.add(availableLocales[i].toString());
            i++;
        }
        return arrayList2;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public double getMaxVolume() {
        return getStreamMaxVolume(3);
    }

    public final M71 getNetworkCapabilityTransports() {
        Network activeNetwork;
        L71 m4643l = M71.m4643l();
        if (Build.VERSION.SDK_INT < 31) {
            AbstractC3086e build = m4643l.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            return (M71) build;
        }
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("connectivity") : null;
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null) {
            AbstractC3086e build2 = m4643l.build();
            AbstractC10379bz0.m10864p(build2, "build(...)");
            return (M71) build2;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            AbstractC3086e build3 = m4643l.build();
            AbstractC10379bz0.m10864p(build3, "build(...)");
            return (M71) build3;
        }
        m4643l.m4281g(networkCapabilities.hasTransport(1));
        m4643l.m4277c(networkCapabilities.hasTransport(0));
        m4643l.m4280f(networkCapabilities.hasTransport(4));
        m4643l.m4278d(networkCapabilities.hasTransport(3));
        m4643l.m4282h(networkCapabilities.hasTransport(5));
        m4643l.m4279e(networkCapabilities.hasTransport(6));
        m4643l.m4276b(networkCapabilities.hasTransport(2));
        AbstractC3086e build4 = m4643l.build();
        AbstractC10379bz0.m10864p(build4, "build(...)");
        return (M71) build4;
    }

    public final String getNetworkCountryISO() {
        String networkCountryIso;
        TelephonyManager telephonyManager = getTelephonyManager();
        return (telephonyManager == null || (networkCountryIso = telephonyManager.getNetworkCountryIso()) == null) ? "" : networkCountryIso;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public String getNetworkOperator() {
        String networkOperator;
        TelephonyManager telephonyManager = getTelephonyManager();
        return (telephonyManager == null || (networkOperator = telephonyManager.getNetworkOperator()) == null) ? "" : networkOperator;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public String getOrientation() {
        return getScreenHeight() > getScreenWidth() ? C5126m4.i.f35924G : C5126m4.i.f35922F;
    }

    public final Map<String, String> getProcessInfo() {
        HashMap hashMap = new HashMap();
        RandomAccessFile randomAccessFile = new RandomAccessFile(DIRECTORY_PROCESS_INFO, DIRECTORY_MODE_READ);
        try {
            hashMap.put(KEY_STAT_CONTENT, randomAccessFile.readLine());
            randomAccessFile.close();
            return hashMap;
        } finally {
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public int getRingerMode() {
        AudioManager audioManager = getAudioManager();
        if (audioManager != null) {
            return audioManager.getRingerMode();
        }
        return -2;
    }

    public final int getScreenBrightness() {
        Object m34972o;
        Context applicationContext;
        ContentResolver contentResolver;
        try {
            applicationContext = this.contextProvider.getApplicationContext();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
            m34972o = Integer.valueOf(Settings.System.getInt(contentResolver, "screen_brightness", -1));
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                this.logger.error("Problems fetching screen brightness", m31478a);
                m34972o = -1;
            }
            return ((Number) m34972o).intValue();
        }
        return -1;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public int getScreenHeight() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.heightPixels;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public int getScreenWidth() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.widthPixels;
    }

    public final boolean getStayOnWhilePluggedIn() {
        ContentResolver contentResolver;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                return Settings.Global.getInt(contentResolver, "stay_on_while_plugged_in", 0) != 0;
            }
            return false;
        } catch (Throwable th) {
            this.logger.error("Problems fetching stay on while plugged in status", th);
            return false;
        }
    }

    public final double getStreamMaxVolume(int streamType) {
        return getAudioManager() != null ? r0.getStreamMaxVolume(streamType) : -2;
    }

    public final long getTotalMemory() {
        return getMemoryInfo(Device.MemoryInfoType.TOTAL_MEMORY);
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public double getVolume() {
        return getStreamVolume(3);
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public InterfaceC13999y90 getVolumeSettingsChange() {
        return this.volumeSettingsChange;
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public boolean hasInternet() {
        return hasInternetConnectionM();
    }

    @Override // com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
    public boolean isLimitAdTrackingEnabled() {
        return AdvertisingId.getLimitedAdTracking();
    }

    public final Boolean isPowerSaveMode$unity_ads_defaultRelease() {
        return readPowerSaveMode$unity_ads_defaultRelease();
    }

    public final Boolean readPowerSaveMode$unity_ads_defaultRelease() {
        Object m34972o;
        Object obj = null;
        try {
            PowerManager powerManager = getPowerManager();
            m34972o = powerManager != null ? Boolean.valueOf(powerManager.isPowerSaveMode()) : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            this.logger.error("Problems fetching power save mode", m31478a);
        }
        return (Boolean) obj;
    }
}
