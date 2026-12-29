package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import java.util.Set;
import p000.AbstractC10379bz0;
import p000.C10428cG1;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.x */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5928x {

    /* renamed from: a */
    public final C10428cG1 f41779a;

    /* renamed from: b */
    public final String f41780b;

    /* renamed from: c */
    public final String f41781c;

    /* renamed from: d */
    public final Set f41782d;

    /* renamed from: e */
    public final C10428cG1 f41783e;

    public C5928x(C10428cG1 c10428cG1, String str, String str2, Set set, C10428cG1 c10428cG12) {
        AbstractC10379bz0.m10865q(set, "schemeWhitelist");
        this.f41779a = c10428cG1;
        this.f41780b = str;
        this.f41781c = str2;
        this.f41782d = set;
        this.f41783e = c10428cG12;
    }

    /* renamed from: a */
    public final C10428cG1 m27765a() {
        return this.f41783e;
    }

    /* renamed from: b */
    public final String m27766b() {
        return this.f41780b;
    }

    /* renamed from: c */
    public final Set m27767c() {
        return this.f41782d;
    }

    /* renamed from: d */
    public final C10428cG1 m27768d() {
        return this.f41779a;
    }

    /* renamed from: e */
    public final String m27769e() {
        return this.f41781c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5928x)) {
            return false;
        }
        C5928x c5928x = (C5928x) obj;
        return AbstractC10379bz0.m10859k(this.f41779a, c5928x.f41779a) && AbstractC10379bz0.m10859k(this.f41780b, c5928x.f41780b) && AbstractC10379bz0.m10859k(this.f41781c, c5928x.f41781c) && AbstractC10379bz0.m10859k(this.f41782d, c5928x.f41782d) && AbstractC10379bz0.m10859k(this.f41783e, c5928x.f41783e);
    }

    public final int hashCode() {
        C10428cG1 c10428cG1 = this.f41779a;
        int hashCode = (c10428cG1 == null ? 0 : c10428cG1.hashCode()) * 31;
        String str = this.f41780b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f41781c;
        int hashCode3 = (this.f41782d.hashCode() + ((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        C10428cG1 c10428cG12 = this.f41783e;
        return hashCode3 + (c10428cG12 != null ? c10428cG12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("EmbeddedBrowserPolicy(storeViewPattern=");
        m17298a.append(this.f41779a);
        m17298a.append(", iiUrl=");
        m17298a.append(this.f41780b);
        m17298a.append(", storeViewPatternInvalid=");
        m17298a.append(this.f41781c);
        m17298a.append(", schemeWhitelist=");
        m17298a.append(this.f41782d);
        m17298a.append(", appStoreUrlPattern=");
        m17298a.append(this.f41783e);
        m17298a.append(')');
        return m17298a.toString();
    }
}
