package com.safedk.android.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.safedk.android.C5507a;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.utils.C5668j;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class DeviceData implements AppLovinCommunicatorSubscriber {

    /* renamed from: A */
    private static final String f40800A = "init_success";

    /* renamed from: a */
    public static final String f40801a = "sdk_key";

    /* renamed from: j */
    private static final String f40802j = "DeviceData";

    /* renamed from: k */
    private static final String f40803k = "values";

    /* renamed from: l */
    private static final String f40804l = "operator";

    /* renamed from: m */
    private static final String f40805m = "lte";

    /* renamed from: n */
    private static final String f40806n = "gte";

    /* renamed from: o */
    private static final String f40807o = "deactivationPercentage";

    /* renamed from: p */
    private static final String f40808p = "device_type";

    /* renamed from: q */
    private static final String f40809q = "device_brand";

    /* renamed from: r */
    private static final String f40810r = "device_model";

    /* renamed from: s */
    private static final String f40811s = "device_revision";

    /* renamed from: t */
    private static final String f40812t = "os_version";

    /* renamed from: u */
    private static final String f40813u = "safedk_version";

    /* renamed from: v */
    private static final String f40814v = "applovin_version";

    /* renamed from: w */
    private static final String f40815w = "from_store";

    /* renamed from: x */
    private static final String f40816x = "is_ad_tracking_enabled";

    /* renamed from: y */
    private static final String f40817y = "app_version_name";

    /* renamed from: z */
    private static final String f40818z = "app_version";

    /* renamed from: B */
    private C5668j f40819B;

    /* renamed from: b */
    String f40820b;

    /* renamed from: c */
    String f40821c;

    /* renamed from: d */
    int f40822d;

    /* renamed from: e */
    int f40823e;

    /* renamed from: f */
    String f40824f;

    /* renamed from: g */
    String f40825g;

    /* renamed from: h */
    String f40826h;

    /* renamed from: i */
    boolean f40827i = false;

    private enum CriteriaField {
        deviceModel,
        manufacturer,
        country,
        appVersionCode,
        androidVersion,
        osVersion,
        appDeviceIDs,
        age,
        region
    }

    private DeviceData() {
    }

    public DeviceData(final Context context, C5668j prefs) {
        Logger.m26788d(f40802j, "DeviceData started");
        this.f40819B = prefs;
        this.f40820b = Build.MODEL;
        this.f40821c = Build.MANUFACTURER.toLowerCase();
        this.f40823e = Build.VERSION.SDK_INT;
        try {
            new Thread(new Runnable() { // from class: com.safedk.android.internal.DeviceData.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DeviceData.this.f40827i = DeviceData.this.m26655a(context);
                    } catch (Throwable th) {
                    }
                }
            }).start();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f40824f = packageInfo.versionName;
            this.f40822d = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m26790e(f40802j, "Error getting device data", e);
        } catch (Throwable th) {
            Logger.m26790e(f40802j, "Error getting device data", th);
        }
        AppLovinBridge.registerToReceiveSafeDKSettings(this);
    }

    /* renamed from: a */
    public String m26657a() {
        if (this.f40826h != null) {
            return this.f40826h;
        }
        if (this.f40819B != null && this.f40819B.m26902n() == this.f40822d) {
            return this.f40819B.m26901m();
        }
        return null;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        Logger.m26788d(f40802j, "message received ", message.getMessageData());
        Bundle messageData = message.getMessageData();
        if (messageData.containsKey(f40800A)) {
            if (this.f40819B != null) {
                this.f40826h = messageData.getString("sdk_key");
                this.f40819B.m26885a(this.f40822d, this.f40826h);
                this.f40825g = messageData.getString(f40808p);
                SdksMapping.setMaxAdapterVersions(messageData);
                if (Boolean.parseBoolean(messageData.getString(f40800A))) {
                    Logger.m26788d(f40802j, "AppLovinSdk reported success to retrieve settings");
                    SafeDK.getInstance().m25117a(messageData, true);
                } else {
                    SafeDK.getInstance().m25119a(true);
                    Logger.m26788d(f40802j, "AppLovinSdk reported a failure to retrieve settings. The saved settings from a previous session will be used.");
                }
            } else {
                Logger.m26788d(f40802j, "AppLovinSdk prefs is null");
            }
        }
        SafeDK.m25066ac();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.f38617a;
    }

    /* renamed from: a */
    public static float m26654a(String str, String str2) {
        return (Math.abs((str + str2).hashCode()) % 100000) / 1000;
    }

    /* renamed from: b */
    public Bundle m26658b() {
        Bundle bundle = new Bundle();
        bundle.putString("package", SafeDK.getInstance().m25140m().getPackageName());
        bundle.putString("platform", "android");
        bundle.putString(f40814v, C5672n.m26950a());
        bundle.putString("safedk_version", C5507a.f38566a);
        bundle.putString(f40808p, this.f40825g);
        bundle.putString(f40810r, Build.MODEL);
        bundle.putString(f40809q, Build.MANUFACTURER);
        bundle.putString(f40811s, Build.DEVICE);
        bundle.putString(f40812t, Build.VERSION.RELEASE);
        bundle.putString(f40818z, String.valueOf(this.f40822d));
        bundle.putString(f40817y, this.f40824f);
        SafeDK.getInstance();
        bundle.putBoolean(f40815w, SafeDK.m25064a());
        bundle.putBoolean(f40816x, this.f40827i);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m26655a(Context context) {
        try {
            if (AdvertisingIdClient.getAdvertisingIdInfo(context) != null) {
                return !r1.isLimitAdTrackingEnabled();
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }
}
