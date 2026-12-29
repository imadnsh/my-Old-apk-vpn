package com.applovin.sdk;

import android.content.Context;
import android.net.Uri;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.mediation.MaxMediatedNetworkInfoImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxSegmentCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AppLovinSdk {
    private static final String TAG = "AppLovinSdk";
    private static AppLovinSdk instance;
    private final C2782l coreSdk;
    public static final String VERSION = getVersion();
    public static final int VERSION_CODE = getVersionCode();
    private static final Object instanceLock = new Object();

    public interface SdkInitializationListener {
        void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration);
    }

    private AppLovinSdk(C2782l c2782l) {
        this.coreSdk = c2782l;
    }

    public static AppLovinSdk getInstance(Context context) {
        AppLovinSdk appLovinSdk;
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        synchronized (instanceLock) {
            try {
                if (instance == null) {
                    C2782l c2782l = new C2782l(new AppLovinSdkSettings(context), context);
                    AppLovinSdk appLovinSdk2 = new AppLovinSdk(c2782l);
                    c2782l.m14660a(appLovinSdk2);
                    instance = appLovinSdk2;
                }
                appLovinSdk = instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return appLovinSdk;
    }

    private static String getVersion() {
        return "13.6.3";
    }

    private static int getVersionCode() {
        return 13060399;
    }

    /* renamed from: a */
    public C2782l m15979a() {
        return this.coreSdk;
    }

    public AppLovinAdService getAdService() {
        return this.coreSdk.m14693l();
    }

    public List<MaxMediatedNetworkInfo> getAvailableMediatedNetworks() {
        JSONArray m11543b = AbstractC2501a4.m11543b(this.coreSdk);
        ArrayList arrayList = new ArrayList(m11543b.length());
        for (int i = 0; i < m11543b.length(); i++) {
            arrayList.add(new MaxMediatedNetworkInfoImpl(JsonUtils.getJSONObject(m11543b, i, (JSONObject) null)));
        }
        return arrayList;
    }

    public AppLovinCmpService getCmpService() {
        return this.coreSdk.m14707t();
    }

    public AppLovinSdkConfiguration getConfiguration() {
        return this.coreSdk.m14713w();
    }

    public AppLovinEventService getEventService() {
        return this.coreSdk.m14621G();
    }

    public String getSdkKey() {
        return this.coreSdk.m14692k0();
    }

    public MaxSegmentCollection getSegmentCollection() {
        return this.coreSdk.m14694l0();
    }

    public AppLovinSdkSettings getSettings() {
        return this.coreSdk.m14700p0();
    }

    public void initialize(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, SdkInitializationListener sdkInitializationListener) {
        this.coreSdk.m14661a(appLovinSdkInitializationConfiguration, sdkInitializationListener);
    }

    public boolean isInitialized() {
        return this.coreSdk.m14616D0();
    }

    public void processDeepLink(Uri uri) {
        this.coreSdk.m14658a(uri);
    }

    public void reinitialize(Boolean bool, Boolean bool2) {
        if (this.coreSdk.m14620F0()) {
            this.coreSdk.m14641T0();
        }
        this.coreSdk.m14639S0();
        if (bool != null) {
            this.coreSdk.m14635Q();
            if (C2803p.m15039a()) {
                this.coreSdk.m14635Q().m15054d(TAG, "Toggled 'huc' to " + bool);
            }
            getEventService().trackEvent("huc", CollectionUtils.map("value", bool.toString()));
        }
        if (bool2 != null) {
            this.coreSdk.m14635Q();
            if (C2803p.m15039a()) {
                this.coreSdk.m14635Q().m15054d(TAG, "Toggled 'dns' to " + bool2);
            }
            getEventService().trackEvent("dns", CollectionUtils.map("value", bool2.toString()));
        }
    }

    public void showCreativeDebugger() {
        this.coreSdk.m14648X0();
    }

    public void showMediationDebugger() {
        this.coreSdk.m14649Y0();
    }

    public String toString() {
        return "AppLovinSdk{sdkKey='" + getSdkKey() + "', isInitialized=" + isInitialized() + ", isFirstSession=" + this.coreSdk.m14618E0() + '}';
    }

    public void showMediationDebugger(Map<String, List<?>> map) {
        this.coreSdk.m14663a(map);
    }
}
