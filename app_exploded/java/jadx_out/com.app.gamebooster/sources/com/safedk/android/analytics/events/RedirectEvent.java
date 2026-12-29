package com.safedk.android.analytics.events;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.C5630q;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RedirectEvent extends StatsEvent {

    /* renamed from: a */
    public static final int f40723a = 120000;

    /* renamed from: b */
    public static final String f40724b = "redirect";

    /* renamed from: c */
    public static final String f40725c = "redirect_url";

    /* renamed from: d */
    public static final String f40726d = "redirect_type";

    /* renamed from: e */
    public static final String f40727e = "foreground_activity";

    /* renamed from: f */
    public static final String f40728f = "max_events";

    /* renamed from: g */
    public static final String f40729g = "touch_ts";

    /* renamed from: h */
    public static final String f40730h = "external";

    /* renamed from: i */
    public static final String f40731i = "internal";

    /* renamed from: j */
    public static final String f40732j = "customtab";

    /* renamed from: k */
    public static final String f40733k = "suspected_store_kit";

    /* renamed from: l */
    private static final String f40734l = "RedirectEvent";
    private static final long serialVersionUID = 0;

    /* renamed from: m */
    private String f40735m;

    /* renamed from: n */
    private String f40736n;

    /* renamed from: o */
    private String f40737o;

    /* renamed from: p */
    private String f40738p;

    /* renamed from: q */
    private MaxEvents f40739q;

    /* renamed from: r */
    private long f40740r;

    public RedirectEvent() {
        this.f40739q = null;
    }

    public RedirectEvent(String sdk, String redirectUrl, String redirectType, String foregroundActivity, long timestamp, long touchTs) {
        super(sdk, StatsCollector.EventType.redirect);
        this.f40739q = null;
        Logger.m26788d(f40734l, "RedirectEvent ctor started, sdk=", sdk, ", redirectUrl=", redirectUrl, ", redirectType=", redirectType, ", foregroundActivity=", foregroundActivity, " ,timestamp=", Long.valueOf(timestamp), ", touchTs=", Long.valueOf(touchTs));
        Logger.m26788d(f40734l, "RedirectEvent ctor SdksMapping.getSdkNameByPackage()=", SdksMapping.getSdkNameByPackage(sdk));
        Logger.m26788d(f40734l, "RedirectEvent ctor SdksMapping.getSdkPackageByClass()=", SdksMapping.getSdkPackageByClass(sdk));
        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(sdk);
        if (sdkUUIDByPackage != null && SdksMapping.getAllSdkVersionsMap() != null && SdksMapping.getAllSdkVersionsMap().get(sdkUUIDByPackage) != null) {
            this.f40735m = SdksMapping.getAllSdkVersionsMap().get(sdkUUIDByPackage);
            Logger.m26788d(f40734l, "RedirectEvent ctor sdkVersion=", this.f40735m);
        } else {
            Logger.m26788d(f40734l, "RedirectEvent ctor cannot find version for sdk ", sdk, " , SdkVersionsMap=", SdksMapping.getAllSdkVersionsMap());
        }
        this.f40736n = redirectUrl;
        this.f40737o = redirectType;
        this.f40738p = foregroundActivity;
        this.f40740r = C5672n.m26980b(touchTs);
        this.f40768I = false;
    }

    /* renamed from: a */
    public void m26616a(MaxEvents maxEvents) {
        synchronized (C5630q.m26545a()) {
            this.f40739q = (MaxEvents) maxEvents.clone();
            Logger.m26788d(f40734l, "setMaxEvents , added ", Integer.valueOf(this.f40739q.size()), " items. content : ", this.f40739q);
        }
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public StatsCollector.EventType mo26601a() {
        return StatsCollector.EventType.redirect;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: b */
    public String mo26604b() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(StatsCollector.EventType.redirect + "_");
        if (this.f40736n == null) {
            str = "_";
        } else {
            str = this.f40736n + "_";
        }
        sb.append(str);
        sb.append(this.f40766G);
        Logger.m26788d(f40734l, "Getting key from object : ", sb.toString());
        return sb.toString();
    }

    /* renamed from: b */
    public static String m26615b(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        sb.append(StatsCollector.EventType.redirect + "_");
        if (bundle.getString("redirect_url") == null) {
            sb.append("_");
        } else {
            sb.append(bundle.getString("redirect_url") + "_");
        }
        sb.append(bundle.getLong("timestamp"));
        Logger.m26788d(f40734l, "Getting key from bundle : ", sb.toString());
        return sb.toString();
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public void mo26602a(StatsEvent statsEvent) {
        RedirectEvent redirectEvent = (RedirectEvent) statsEvent;
        if (redirectEvent.f40768I) {
            this.f40768I = true;
        }
        if (redirectEvent.m26619f() != null && m26619f() == null) {
            m26617a(redirectEvent.m26619f());
        }
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: d */
    public Bundle mo26606d() {
        Bundle mo26606d = super.mo26606d();
        mo26606d.putString("sdk_version", this.f40735m);
        mo26606d.putString("redirect_url", this.f40736n);
        mo26606d.putString("redirect_type", this.f40737o);
        mo26606d.putString("foreground_activity", this.f40738p);
        mo26606d.putLong(f40729g, this.f40740r);
        if (this.f40739q != null && this.f40739q.size() > 0) {
            synchronized (C5630q.m26545a()) {
                mo26606d.putParcelableArrayList(f40728f, this.f40739q.m26612a());
            }
        }
        Logger.m26788d(f40734l, "Redirect Event toBundle : ", mo26606d.toString());
        return mo26606d;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a_ */
    public boolean mo26618a_() {
        return System.currentTimeMillis() - this.f40766G > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS || this.f40736n != null || this.f40768I;
    }

    /* renamed from: f */
    public String m26619f() {
        return this.f40736n;
    }

    /* renamed from: a */
    public void m26617a(String str) {
        this.f40736n = str;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("touchTs", this.f40740r);
        if (!TextUtils.isEmpty(this.f40735m)) {
            jSONObject.put("sdkVersion", this.f40735m);
        }
        if (!TextUtils.isEmpty(this.f40736n)) {
            jSONObject.put("redirectUrl", this.f40736n);
        }
        if (!TextUtils.isEmpty(this.f40737o)) {
            jSONObject.put("redirectType", this.f40737o);
        }
        if (!TextUtils.isEmpty(this.f40738p)) {
            jSONObject.put("foregroundActivity", this.f40738p);
        }
        if (this.f40739q != null) {
            jSONObject.put("maxEvents", this.f40739q.mo25502i());
        }
        return jSONObject;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f40740r = jSONObject.optLong("touchTs", 0L);
            this.f40735m = jSONObject.optString("sdkVersion", "");
            this.f40736n = jSONObject.optString("redirectUrl", "");
            this.f40737o = jSONObject.optString("redirectType", "");
            this.f40738p = jSONObject.optString("foregroundActivity", "");
            JSONObject optJSONObject = jSONObject.optJSONObject("maxEvents");
            if (optJSONObject != null) {
                this.f40739q = new MaxEvents();
                this.f40739q.mo25494a(optJSONObject);
            }
        }
    }
}
