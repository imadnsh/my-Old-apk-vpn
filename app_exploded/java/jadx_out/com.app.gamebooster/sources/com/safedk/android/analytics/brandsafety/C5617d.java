package com.safedk.android.analytics.brandsafety;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;

/* renamed from: com.safedk.android.analytics.brandsafety.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5617d {

    /* renamed from: j */
    private static final String f40309j = "AdInfoKey";

    /* renamed from: a */
    String f40310a;

    /* renamed from: b */
    String f40311b;

    /* renamed from: c */
    String f40312c;

    /* renamed from: d */
    String f40313d;

    /* renamed from: e */
    String f40314e;

    /* renamed from: f */
    BrandSafetyUtils.AdType f40315f;

    /* renamed from: g */
    String f40316g = null;

    /* renamed from: h */
    String f40317h = null;

    /* renamed from: i */
    boolean f40318i = false;

    public C5617d(String str, String str2, String str3, String str4, String str5, BrandSafetyUtils.AdType adType) {
        this.f40310a = str;
        this.f40311b = str2;
        this.f40312c = str3;
        this.f40313d = str4;
        this.f40314e = str5;
        this.f40315f = adType;
    }

    /* renamed from: a */
    private boolean m26473a(BrandSafetyUtils.AdType adType) {
        return (adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC) ? false : true;
    }

    public boolean equals(Object o) {
        Logger.m26788d(f40309j, "equals started with this: ", this, " and that: ", o);
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        C5617d c5617d = (C5617d) o;
        boolean equals = this.f40310a.equals(c5617d.f40310a);
        boolean z = this.f40311b != null && this.f40311b.equals(c5617d.f40311b);
        boolean z2 = equals && this.f40313d.equals(c5617d.f40313d) && ((this.f40314e != null && this.f40314e.equals(c5617d.f40314e)) || (this.f40314e == null && c5617d.f40314e == null));
        if (this.f40312c != null) {
            z2 &= this.f40312c.equals(c5617d.f40312c);
            String m25870a = CreativeInfoManager.m25870a(this.f40313d, AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "");
            if (m25870a != null && m25870a.contains(this.f40314e) && !m26473a(this.f40315f)) {
                Logger.m26788d(f40309j, "not using placement id - equals result is: ", Boolean.valueOf(z2));
                return z2;
            }
        }
        return z2 && z;
    }

    public int hashCode() {
        int hashCode = this.f40310a.hashCode() * this.f40313d.hashCode();
        String m25870a = CreativeInfoManager.m25870a(this.f40313d, AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "");
        if (m26473a(this.f40315f) || this.f40314e == null || m25870a == null || !m25870a.contains(this.f40314e)) {
            hashCode *= this.f40311b.hashCode();
        }
        if (this.f40312c != null) {
            return hashCode * this.f40312c.hashCode();
        }
        return hashCode;
    }

    public String toString() {
        return "AdInfoKey{adUnitId=" + this.f40310a + ", placementId=" + this.f40311b + ", eventId=" + C5672n.m26983b((Object) this.f40312c) + ", sdk=" + this.f40313d + ", maxNetwork=" + C5672n.m26983b((Object) this.f40314e) + "}";
    }

    /* renamed from: a */
    public String m26474a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f40310a != null ? this.f40310a : "");
        sb.append("_");
        sb.append(this.f40311b != null ? this.f40311b : "");
        sb.append("_");
        sb.append(this.f40312c != null ? this.f40312c : "");
        sb.append("_");
        sb.append(this.f40313d != null ? this.f40313d : "");
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m26475a(C5617d c5617d, CreativeInfo creativeInfo) {
        if (c5617d.equals(this)) {
            if (TextUtils.isEmpty(this.f40311b)) {
                creativeInfo.m26391j(c5617d.f40311b);
                this.f40311b = c5617d.f40311b;
                return true;
            }
            return true;
        }
        return false;
    }
}
