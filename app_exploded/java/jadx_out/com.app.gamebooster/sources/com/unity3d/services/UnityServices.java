package com.unity3d.services;

import android.content.Context;
import com.ironsource.C3447Ig;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.AndroidMissingContextInitFailure;
import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.p020di.ServiceKey;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p000.AbstractC10379bz0;
import p000.IF1;
import p000.InterfaceC7607lR;
import p000.LV1;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u000f\u0010\u0012R \u0010\u0013\u001a\u00020\b8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010 ¨\u0006#"}, m32050d2 = {"Lcom/unity3d/services/UnityServices;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", AndroidGetAdPlayerContext.KEY_GAME_ID, "", "testMode", "Lcom/unity3d/ads/InitializationConfiguration;", "initializationConfiguration", "Lcom/unity3d/ads/IUnityAdsInitializationListener;", "initializationListener", "LTi2;", "initialize", "(Landroid/content/Context;Ljava/lang/String;ZLcom/unity3d/ads/InitializationConfiguration;Lcom/unity3d/ads/IUnityAdsInitializationListener;)V", "Lcom/unity3d/ads/InitializationListener;", "(Landroid/content/Context;Ljava/lang/String;ZLcom/unity3d/ads/InitializationConfiguration;Lcom/unity3d/ads/InitializationListener;)V", "isSupported", "Z", "()Z", "isSupported$annotations", "isInitialized", "isInitialized$annotations", C3447Ig.f28626b, "()Ljava/lang/String;", "getVersion$annotations", "version", "debugMode", "getDebugMode", "setDebugMode", "(Z)V", "getDebugMode$annotations", "UnityServicesError", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UnityServices {
    public static final UnityServices INSTANCE = new UnityServices();
    private static final boolean isSupported = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/unity3d/services/UnityServices$UnityServicesError;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID_ARGUMENT", "INIT_SANITY_CHECK_FAIL", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class UnityServicesError {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ UnityServicesError[] $VALUES;
        public static final UnityServicesError INVALID_ARGUMENT = new UnityServicesError("INVALID_ARGUMENT", 0);
        public static final UnityServicesError INIT_SANITY_CHECK_FAIL = new UnityServicesError("INIT_SANITY_CHECK_FAIL", 1);

        private static final /* synthetic */ UnityServicesError[] $values() {
            return new UnityServicesError[]{INVALID_ARGUMENT, INIT_SANITY_CHECK_FAIL};
        }

        static {
            UnityServicesError[] $values = $values();
            $VALUES = $values;
            $ENTRIES = LV1.m4405s($values);
        }

        private UnityServicesError(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static UnityServicesError valueOf(String str) {
            return (UnityServicesError) Enum.valueOf(UnityServicesError.class, str);
        }

        public static UnityServicesError[] values() {
            return (UnityServicesError[]) $VALUES.clone();
        }
    }

    private UnityServices() {
    }

    public static final boolean getDebugMode() {
        return SdkProperties.getDebugMode();
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getDebugMode$annotations() {
    }

    public static final String getVersion() {
        String versionName = SdkProperties.getVersionName();
        AbstractC10379bz0.m10864p(versionName, "getVersionName(...)");
        return versionName;
    }

    public static /* synthetic */ void getVersion$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final synchronized void initialize(Context context, String gameId, boolean testMode, InitializationConfiguration initializationConfiguration, IUnityAdsInitializationListener initializationListener) {
        synchronized (UnityServices.class) {
            DeviceLog.entered();
            int i = 1;
            String str = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (ClientProperties.getApplicationContext() == null) {
                ((AndroidMissingContextInitFailure) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(str, IF1.f6249a.mo3768b(AndroidMissingContextInitFailure.class), i, objArr3 == true ? 1 : 0))).invoke(initializationListener);
                return;
            }
            SdkProperties.addInitializationListener(initializationListener);
            SdkProperties.setTestMode(testMode);
            SdkProperties.setDebugMode(SdkProperties.getDebugMode());
            CachedLifecycle.register();
            UnityAdsSDK.initialize$default(new UnityAdsSDK(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0), gameId, null, initializationConfiguration, 2, null);
        }
    }

    public static final boolean isInitialized() {
        return SdkProperties.isInitialized();
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    public static final boolean isSupported() {
        return isSupported;
    }

    @InterfaceC7607lR
    public static /* synthetic */ void isSupported$annotations() {
    }

    public static final void setDebugMode(boolean z) {
        SdkProperties.setDebugMode(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final synchronized void initialize(Context context, String gameId, boolean testMode, InitializationConfiguration initializationConfiguration, InitializationListener initializationListener) {
        synchronized (UnityServices.class) {
            DeviceLog.entered();
            int i = 1;
            String str = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (ClientProperties.getApplicationContext() == null) {
                ((AndroidMissingContextInitFailure) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(str, IF1.f6249a.mo3768b(AndroidMissingContextInitFailure.class), i, objArr3 == true ? 1 : 0))).invoke(initializationListener);
                return;
            }
            SdkProperties.addInitializationListener(initializationListener);
            SdkProperties.setTestMode(testMode);
            SdkProperties.setDebugMode(SdkProperties.getDebugMode());
            CachedLifecycle.register();
            UnityAdsSDK.initialize$default(new UnityAdsSDK(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0), gameId, null, initializationConfiguration, 2, null);
        }
    }
}
