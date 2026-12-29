package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class NetworkSettings {

    /* renamed from: r */
    private static final String f36479r = "customNetwork";

    /* renamed from: s */
    private static final String f36480s = "customNetworkPackage";

    /* renamed from: t */
    private static final String f36481t = "customNetworkAdapterName";

    /* renamed from: a */
    private String f36482a;

    /* renamed from: b */
    private String f36483b;

    /* renamed from: c */
    private JSONObject f36484c;

    /* renamed from: d */
    private JSONObject f36485d;

    /* renamed from: e */
    private JSONObject f36486e;

    /* renamed from: f */
    private JSONObject f36487f;

    /* renamed from: g */
    private JSONObject f36488g;

    /* renamed from: h */
    private String f36489h;

    /* renamed from: i */
    private String f36490i;

    /* renamed from: j */
    private boolean f36491j;

    /* renamed from: k */
    private String f36492k;

    /* renamed from: l */
    private int f36493l;

    /* renamed from: m */
    private int f36494m;

    /* renamed from: n */
    private int f36495n;

    /* renamed from: o */
    private int f36496o;

    /* renamed from: p */
    private String f36497p;

    /* renamed from: q */
    private String f36498q;

    public NetworkSettings(String str) {
        this.f36482a = str;
        this.f36492k = str;
        this.f36483b = str;
        this.f36497p = str;
        this.f36498q = str;
        this.f36485d = IronSourceNetworkBridge.jsonObjectInit();
        this.f36486e = IronSourceNetworkBridge.jsonObjectInit();
        this.f36487f = IronSourceNetworkBridge.jsonObjectInit();
        this.f36488g = IronSourceNetworkBridge.jsonObjectInit();
        this.f36484c = IronSourceNetworkBridge.jsonObjectInit();
        this.f36493l = -1;
        this.f36494m = -1;
        this.f36495n = -1;
        this.f36496o = -1;
    }

    public String getAdSourceNameForEvents() {
        return this.f36490i;
    }

    public JSONObject getApplicationSettings() {
        return this.f36484c;
    }

    public int getBannerPriority() {
        return this.f36495n;
    }

    public JSONObject getBannerSettings() {
        return this.f36487f;
    }

    public String getCustomNetwork() {
        JSONObject jSONObject = this.f36484c;
        if (jSONObject != null) {
            return jSONObject.optString("customNetwork");
        }
        return null;
    }

    public String getCustomNetworkAdapterName(IronSource.EnumC5137a enumC5137a) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        if (enumC5137a == null && (jSONObject5 = this.f36484c) != null) {
            return jSONObject5.optString(f36481t);
        }
        if (enumC5137a.equals(IronSource.EnumC5137a.REWARDED_VIDEO) && (jSONObject4 = this.f36485d) != null) {
            return jSONObject4.optString(f36481t);
        }
        if (enumC5137a.equals(IronSource.EnumC5137a.INTERSTITIAL) && (jSONObject3 = this.f36486e) != null) {
            return jSONObject3.optString(f36481t);
        }
        if (enumC5137a.equals(IronSource.EnumC5137a.BANNER) && (jSONObject2 = this.f36487f) != null) {
            return jSONObject2.optString(f36481t);
        }
        if (!enumC5137a.equals(IronSource.EnumC5137a.NATIVE_AD) || (jSONObject = this.f36488g) == null) {
            return null;
        }
        return jSONObject.optString(f36481t);
    }

    public String getCustomNetworkPackage() {
        JSONObject jSONObject = this.f36484c;
        return jSONObject != null ? jSONObject.optString(f36480s, "") : "";
    }

    public int getInstanceType(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return getRewardedVideoSettings().optInt("instanceType");
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return getInterstitialSettings().optInt("instanceType");
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return getBannerSettings().optInt("instanceType");
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return getNativeAdSettings().optInt("instanceType");
        }
        return 1;
    }

    public int getInterstitialPriority() {
        return this.f36494m;
    }

    public JSONObject getInterstitialSettings() {
        return this.f36486e;
    }

    public int getMaxAdsPerSession(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return getRewardedVideoSettings().optInt("maxAdsPerSession", 99);
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return getInterstitialSettings().optInt("maxAdsPerSession", 99);
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return getBannerSettings().optInt("maxAdsPerSession", 99);
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return getNativeAdSettings().optInt("maxAdsPerSession", 99);
        }
        return 99;
    }

    public int getNativeAdPriority() {
        return this.f36496o;
    }

    public JSONObject getNativeAdSettings() {
        return this.f36488g;
    }

    public String getProviderDefaultInstance() {
        return this.f36497p;
    }

    public String getProviderInstanceName() {
        return this.f36492k;
    }

    public String getProviderName() {
        return this.f36482a;
    }

    public String getProviderNetworkKey() {
        return this.f36498q;
    }

    public String getProviderTypeForReflection() {
        return this.f36483b;
    }

    public int getRewardedVideoPriority() {
        return this.f36493l;
    }

    public JSONObject getRewardedVideoSettings() {
        return this.f36485d;
    }

    public String getSubProviderId() {
        return this.f36489h;
    }

    public boolean isBidder(IronSource.EnumC5137a enumC5137a) {
        return !isCustomNetwork() && getInstanceType(enumC5137a) == 2;
    }

    public boolean isCustomNetwork() {
        return !TextUtils.isEmpty(getCustomNetwork());
    }

    public boolean isIronSource() {
        return getProviderTypeForReflection().equalsIgnoreCase("IronSource");
    }

    public boolean isMultipleInstances() {
        return this.f36491j;
    }

    public void setAdSourceNameForEvents(String str) {
        this.f36490i = str;
    }

    public void setApplicationSettings(JSONObject jSONObject) {
        this.f36484c = jSONObject;
    }

    public void setBannerPriority(int i) {
        this.f36495n = i;
    }

    public void setBannerSettings(JSONObject jSONObject) {
        this.f36487f = jSONObject;
    }

    public void setInterstitialPriority(int i) {
        this.f36494m = i;
    }

    public void setInterstitialSettings(JSONObject jSONObject) {
        this.f36486e = jSONObject;
    }

    public void setIsMultipleInstances(boolean z) {
        this.f36491j = z;
    }

    public void setNativeAdPriority(int i) {
        this.f36496o = i;
    }

    public void setNativeAdSettings(JSONObject jSONObject) {
        this.f36488g = jSONObject;
    }

    public void setProviderNetworkKey(String str) {
        this.f36498q = str;
    }

    public void setRewardedVideoPriority(int i) {
        this.f36493l = i;
    }

    public void setRewardedVideoSettings(JSONObject jSONObject) {
        this.f36485d = jSONObject;
    }

    public void setSubProviderId(String str) {
        this.f36489h = str;
    }

    public boolean shouldEarlyInit(boolean z) {
        JSONObject jSONObject = this.f36484c;
        return (jSONObject == null || !jSONObject.has(IronSourceConstants.EARLY_INIT_FIELD)) ? z : this.f36484c.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
    }

    public void setBannerSettings(String str, Object obj) {
        try {
            this.f36487f.put(str, obj);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void setInterstitialSettings(String str, Object obj) {
        try {
            this.f36486e.put(str, obj);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void setNativeAdSettings(String str, Object obj) {
        try {
            this.f36488g.put(str, obj);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public void setRewardedVideoSettings(String str, Object obj) {
        try {
            this.f36485d.put(str, obj);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public NetworkSettings(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        this.f36482a = str;
        this.f36492k = str;
        this.f36483b = str2;
        this.f36497p = str3;
        this.f36498q = str4;
        this.f36485d = jSONObject2;
        this.f36486e = jSONObject3;
        this.f36487f = jSONObject4;
        this.f36488g = jSONObject5;
        this.f36484c = jSONObject;
        this.f36493l = -1;
        this.f36494m = -1;
        this.f36495n = -1;
        this.f36496o = -1;
    }

    public NetworkSettings(NetworkSettings networkSettings) {
        this.f36482a = networkSettings.getProviderName();
        this.f36492k = networkSettings.getProviderName();
        this.f36483b = networkSettings.getProviderTypeForReflection();
        this.f36485d = networkSettings.getRewardedVideoSettings();
        this.f36486e = networkSettings.getInterstitialSettings();
        this.f36487f = networkSettings.getBannerSettings();
        this.f36488g = networkSettings.getNativeAdSettings();
        this.f36484c = networkSettings.getApplicationSettings();
        this.f36493l = networkSettings.getRewardedVideoPriority();
        this.f36494m = networkSettings.getInterstitialPriority();
        this.f36495n = networkSettings.getBannerPriority();
        this.f36496o = networkSettings.getNativeAdPriority();
        this.f36497p = networkSettings.getProviderDefaultInstance();
        this.f36498q = networkSettings.getProviderNetworkKey();
    }
}
