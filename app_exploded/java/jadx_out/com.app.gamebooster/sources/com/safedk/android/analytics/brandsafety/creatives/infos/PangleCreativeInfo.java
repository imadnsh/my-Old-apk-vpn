package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class PangleCreativeInfo extends CreativeInfo {

    /* renamed from: E */
    public static final String f40274E = "non-app";

    /* renamed from: Y */
    public static final String f40275Y = "/playable";

    /* renamed from: Z */
    public static final String f40276Z = "/dynamic_";

    /* renamed from: a */
    public static final String f40277a = "app";

    /* renamed from: aa */
    public static final String f40278aa = "/dpa_count_";

    /* renamed from: ab */
    public static final String f40279ab = "/dpa";

    /* renamed from: ac */
    public static final String f40280ac = "/dpa_related_products_count_";
    private static final long serialVersionUID = 0;

    /* renamed from: ae */
    private String f40281ae;

    /* renamed from: af */
    private int f40282af;

    /* renamed from: ag */
    private boolean f40283ag;

    public PangleCreativeInfo() {
    }

    public PangleCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String videoUrl, String endCardUrl, boolean isPlayable, String placementId, String sdkVersion, String packageName, String downstreamStruct) {
        super(adType, C5666h.f41182u, id, creativeId, clickUrl, videoUrl, downstreamStruct, sdkVersion);
        this.f40204K = placementId;
        this.f40211W = isPlayable;
        this.f40238at = endCardUrl;
        this.f40205M = packageName;
        this.f40281ae = null;
        this.f40282af = 0;
        this.f40283ag = false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40281ae)) {
            mo25502i.put("commonMultiAdUuid", this.f40281ae);
        }
        mo25502i.put("dynamicCreativesCount", this.f40282af);
        mo25502i.put("isDpa", this.f40283ag);
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40281ae = jSONObject.optString("commonMultiAdUuid", "");
            this.f40282af = jSONObject.optInt("dynamicCreativesCount", 0);
            this.f40283ag = jSONObject.optBoolean("isDpa", false);
        }
    }

    /* renamed from: a */
    public void m26435a(String str) {
        this.f40281ae = str;
    }

    /* renamed from: as */
    public String m26436as() {
        return this.f40281ae;
    }

    /* renamed from: at */
    public int m26437at() {
        return this.f40282af;
    }

    /* renamed from: b */
    public void m26440b(int i) {
        this.f40282af = i;
    }

    /* renamed from: au */
    public void m26438au() {
        this.f40283ag = true;
    }

    /* renamed from: av */
    public boolean m26439av() {
        return this.f40283ag;
    }
}
