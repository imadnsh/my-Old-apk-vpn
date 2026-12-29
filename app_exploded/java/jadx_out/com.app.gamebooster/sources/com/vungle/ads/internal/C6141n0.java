package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.n0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6141n0 {

    /* renamed from: a */
    public C6183o0 f42251a;

    /* renamed from: b */
    public C6183o0 f42252b;

    public C6141n0(C6183o0 c6183o0, C6183o0 c6183o02) {
        AbstractC10379bz0.m10865q(c6183o0, "downCoordinate");
        AbstractC10379bz0.m10865q(c6183o02, "upCoordinate");
        this.f42251a = c6183o0;
        this.f42252b = c6183o02;
    }

    /* renamed from: a */
    public final C6183o0 m28070a() {
        return this.f42251a;
    }

    /* renamed from: b */
    public final C6183o0 m28072b() {
        return this.f42252b;
    }

    /* renamed from: c */
    public final boolean m28074c() {
        C6183o0 c6183o0 = this.f42251a;
        if (c6183o0.f42342a == Integer.MIN_VALUE || c6183o0.f42343b == Integer.MIN_VALUE) {
            return false;
        }
        C6183o0 c6183o02 = this.f42252b;
        return (c6183o02.f42342a == Integer.MIN_VALUE || c6183o02.f42343b == Integer.MIN_VALUE) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6141n0)) {
            return false;
        }
        C6141n0 c6141n0 = (C6141n0) obj;
        return AbstractC10379bz0.m10859k(this.f42251a, c6141n0.f42251a) && AbstractC10379bz0.m10859k(this.f42252b, c6141n0.f42252b);
    }

    public final int hashCode() {
        return this.f42252b.hashCode() + (this.f42251a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("ClickCoordinate(downCoordinate=");
        m17298a.append(this.f42251a);
        m17298a.append(", upCoordinate=");
        m17298a.append(this.f42252b);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final void m28071a(C6183o0 c6183o0) {
        AbstractC10379bz0.m10865q(c6183o0, "<set-?>");
        this.f42251a = c6183o0;
    }

    /* renamed from: b */
    public final void m28073b(C6183o0 c6183o0) {
        AbstractC10379bz0.m10865q(c6183o0, "<set-?>");
        this.f42252b = c6183o0;
    }
}
