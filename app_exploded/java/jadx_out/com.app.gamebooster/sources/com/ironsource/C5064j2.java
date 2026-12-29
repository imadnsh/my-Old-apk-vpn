package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.GD0;

/* renamed from: com.ironsource.j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5064j2 {

    /* renamed from: a */
    private final C3503M0 f35298a;

    public C5064j2(C3503M0 c3503m0) {
        this.f35298a = c3503m0;
    }

    /* renamed from: a */
    public void m22075a(Double d) {
        HashMap hashMap;
        if (d != null) {
            hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "flooring=" + d);
        } else {
            hashMap = null;
        }
        this.f35298a.m18985a(EnumC3449J0.AUCTION_REQUEST, hashMap);
    }

    /* renamed from: b */
    public void m22077b(String str) {
        this.f35298a.m18985a(EnumC3449J0.AUCTION_REQUEST_WATERFALL, AbstractC13186t92.m34594l(IronSourceConstants.EVENTS_EXT1, str));
    }

    /* renamed from: c */
    public void m22078c(String str) {
        this.f35298a.m18985a(EnumC3449J0.AUCTION_RESULT_WATERFALL, AbstractC13186t92.m34594l(IronSourceConstants.EVENTS_EXT1, str));
    }

    /* renamed from: a */
    public String m22070a(int i, int i2, int i3, int i4) {
        StringBuilder m2533o = GD0.m2533o(i, "interstitial=", i2, ";rewarded=", ";banner=");
        m2533o.append(i3);
        m2533o.append(";native=");
        m2533o.append(i4);
        return m2533o.toString();
    }

    /* renamed from: a */
    public void m22072a(long j, int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.f35298a.m18985a(EnumC3449J0.AUCTION_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m22071a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.f35298a.m18985a(EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, hashMap);
    }

    /* renamed from: a */
    public void m22073a(long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
        this.f35298a.m18985a(EnumC3449J0.AUCTION_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m22074a(long j, String str, int i, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("auctionId", str);
        hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i));
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap.put("genericParams", jSONObject);
        }
        this.f35298a.m18985a(EnumC3449J0.AUCTION_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m22076a(String str) {
        this.f35298a.m18985a(EnumC3449J0.AD_FORMAT_CAPPED, AbstractC13186t92.m34594l("auctionId", str));
    }
}
