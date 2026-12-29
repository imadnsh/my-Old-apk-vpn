package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class InMobiCreativeInfo extends CreativeInfo {

    /* renamed from: a */
    private static final String f40261a = "advertised_content";

    /* renamed from: aa */
    private static final String f40262aa = "InMobiCreativeInfo";
    private static final long serialVersionUID = 0;

    /* renamed from: E */
    private int f40263E;

    /* renamed from: Y */
    private String f40264Y;

    /* renamed from: Z */
    private String f40265Z;

    public InMobiCreativeInfo() {
    }

    public InMobiCreativeInfo(String id, String creativeId, String placementId, String sdkVersion, BrandSafetyUtils.AdType adType, int multiAds, BrandSafetyEvent.AdFormatType adFormat, String eventId, String advertisedContent) {
        super(adType, C5666h.f41170i, id, creativeId, null, null, null, sdkVersion);
        this.f40204K = placementId;
        this.f40264Y = id;
        this.f40263E = multiAds;
        if (adFormat != null) {
            m26332a(adFormat);
        } else if (adType != null) {
            BrandSafetyEvent.AdFormatType adFormat2 = BrandSafetyUtils.m25360a(adType);
            if (adFormat2 != null) {
                m26332a(adFormat2);
            }
            m26387h(eventId);
            this.f40265Z = advertisedContent;
        }
        m26387h(eventId);
        this.f40265Z = advertisedContent;
    }

    /* renamed from: as */
    public String m26426as() {
        return this.f40264Y;
    }

    /* renamed from: at */
    public int m26427at() {
        return this.f40263E;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (this.f40250bg != null && !this.f40250bg.isEmpty()) {
            synchronized (this.f40250bg) {
                mo26290b.putStringArrayList(BrandSafetyEvent.f40653u, new ArrayList<>(this.f40250bg));
            }
        }
        if (!TextUtils.isEmpty(this.f40265Z)) {
            mo26290b.putString(f40261a, this.f40265Z);
        }
        return mo26290b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    protected boolean mo26288b(String str) {
        if (str == null) {
            return false;
        }
        return super.mo26288b(str.split(C5126m4.j.f36035c)[0]);
    }

    /* renamed from: au */
    public InMobiCreativeInfo m26428au() {
        return new InMobiCreativeInfo(m26313L(), m26315N(), this.f40204K, this.f40208Q, m26312K(), this.f40263E, BrandSafetyEvent.AdFormatType.valueOf(m26309I()), m26398n(), this.f40265Z);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40264Y)) {
            mo25502i.put("impressionId", this.f40264Y);
        }
        mo25502i.put("multiAds", this.f40263E);
        if (!TextUtils.isEmpty(this.f40265Z)) {
            mo25502i.put("advertisedContent", this.f40265Z);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40264Y = jSONObject.optString("impressionId", "");
            this.f40263E = jSONObject.optInt("multiAds", 0);
            this.f40265Z = jSONObject.optString("advertisedContent", "");
        }
    }
}
