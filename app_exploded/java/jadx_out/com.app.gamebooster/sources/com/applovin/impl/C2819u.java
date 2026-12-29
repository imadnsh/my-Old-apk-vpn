package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C2819u {

    /* renamed from: e */
    private static final Map f26015e = new HashMap();

    /* renamed from: f */
    private static final Object f26016f = new Object();

    /* renamed from: a */
    private JSONObject f26017a;

    /* renamed from: b */
    private final String f26018b;

    /* renamed from: c */
    private AppLovinAdSize f26019c;

    /* renamed from: d */
    private AppLovinAdType f26020d;

    private C2819u(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z, boolean z2) {
        String lowerCase;
        if (TextUtils.isEmpty(str) && (appLovinAdType == null || appLovinAdSize == null)) {
            throw new IllegalArgumentException("No zone identifier or type or size specified");
        }
        this.f26019c = appLovinAdSize;
        this.f26020d = appLovinAdType;
        if (StringUtils.isValidString(str)) {
            lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        } else {
            lowerCase = (appLovinAdSize.getLabel() + "_" + appLovinAdType.getLabel()).toLowerCase(Locale.ENGLISH);
        }
        lowerCase = z ? AbstractC0804Lz.m4593j(lowerCase, "_bidding") : lowerCase;
        this.f26018b = z2 ? AbstractC0804Lz.m4593j(lowerCase, "_direct_sold") : lowerCase;
    }

    /* renamed from: a */
    public static C2819u m15254a(String str) {
        return m15252a(null, null, str);
    }

    /* renamed from: b */
    public static C2819u m15258b(String str) {
        return m15252a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, str);
    }

    /* renamed from: c */
    public static C2819u m15259c() {
        return m15251a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    /* renamed from: h */
    public static C2819u m15260h() {
        return m15251a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    /* renamed from: j */
    public static C2819u m15261j() {
        return m15251a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    /* renamed from: k */
    public static C2819u m15262k() {
        return m15251a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    /* renamed from: l */
    public static C2819u m15263l() {
        return m15251a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    /* renamed from: m */
    public static C2819u m15264m() {
        return m15251a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    /* renamed from: d */
    public MaxAdFormat m15265d() {
        AppLovinAdSize m15267f = m15267f();
        if (m15267f == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (m15267f == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (m15267f == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (m15267f != AppLovinAdSize.INTERSTITIAL) {
            if (m15267f == AppLovinAdSize.NATIVE) {
                return MaxAdFormat.NATIVE;
            }
            return null;
        }
        if (m15268g() == AppLovinAdType.REGULAR) {
            return MaxAdFormat.INTERSTITIAL;
        }
        if (m15268g() == AppLovinAdType.APP_OPEN) {
            return MaxAdFormat.APP_OPEN;
        }
        if (m15268g() == AppLovinAdType.INCENTIVIZED) {
            return MaxAdFormat.REWARDED;
        }
        return null;
    }

    /* renamed from: e */
    public String m15266e() {
        return this.f26018b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2819u.class != obj.getClass()) {
            return false;
        }
        return this.f26018b.equalsIgnoreCase(((C2819u) obj).f26018b);
    }

    /* renamed from: f */
    public AppLovinAdSize m15267f() {
        if (this.f26019c == null && JsonUtils.valueExists(this.f26017a, "ad_size")) {
            this.f26019c = AppLovinAdSize.fromString(JsonUtils.getString(this.f26017a, "ad_size", null));
        }
        return this.f26019c;
    }

    /* renamed from: g */
    public AppLovinAdType m15268g() {
        if (this.f26020d == null && JsonUtils.valueExists(this.f26017a, "ad_type")) {
            this.f26020d = AppLovinAdType.fromString(JsonUtils.getString(this.f26017a, "ad_type", null));
        }
        return this.f26020d;
    }

    public int hashCode() {
        return this.f26018b.hashCode();
    }

    /* renamed from: i */
    public boolean m15269i() {
        return m15255a().contains(this);
    }

    public String toString() {
        return "AdZone{id=" + this.f26018b + ", zoneObject=" + this.f26017a + '}';
    }

    /* renamed from: a */
    public static C2819u m15251a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return m15252a(appLovinAdSize, appLovinAdType, null);
    }

    /* renamed from: b */
    public static C2819u m15257b() {
        return m15251a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    /* renamed from: a */
    public static C2819u m15252a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str) {
        return m15253a(appLovinAdSize, appLovinAdType, str, false, false);
    }

    /* renamed from: a */
    public static C2819u m15253a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String str, boolean z, boolean z2) {
        C2819u c2819u = new C2819u(appLovinAdSize, appLovinAdType, str, z, z2);
        synchronized (f26016f) {
            try {
                String str2 = c2819u.f26018b;
                Map map = f26015e;
                if (map.containsKey(str2)) {
                    c2819u = (C2819u) map.get(str2);
                } else {
                    map.put(str2, c2819u);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2819u;
    }

    /* renamed from: a */
    public static void m15256a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size") && jSONObject.has("ad_type")) {
            synchronized (f26016f) {
                try {
                    C2819u c2819u = (C2819u) f26015e.get(JsonUtils.getString(jSONObject, BrandSafetyEvent.f40638f, ""));
                    if (c2819u != null) {
                        c2819u.f26019c = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                        c2819u.f26020d = AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", ""));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public static Collection m15255a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Collections.addAll(linkedHashSet, m15259c(), m15262k(), m15261j(), m15264m(), m15257b(), m15260h(), m15263l());
        return Collections.unmodifiableSet(linkedHashSet);
    }
}
