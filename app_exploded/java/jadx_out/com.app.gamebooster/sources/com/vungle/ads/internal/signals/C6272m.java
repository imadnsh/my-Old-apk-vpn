package com.vungle.ads.internal.signals;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.AbstractC9028Gz0;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.signals.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6272m {
    public static final C6271l Companion = new C6271l();

    /* renamed from: a */
    public final Long f42566a;

    /* renamed from: b */
    public final long f42567b;

    /* renamed from: c */
    public String f42568c;

    /* renamed from: d */
    public final long f42569d;

    /* renamed from: e */
    public String f42570e;

    /* renamed from: f */
    public long f42571f;

    /* renamed from: g */
    public int f42572g;

    /* renamed from: h */
    public long f42573h;

    /* renamed from: i */
    public long f42574i;

    public /* synthetic */ C6272m(int i, String str, long j, String str2, long j2, int i2) {
        if (2 != (i & 2)) {
            AbstractC9028Gz0.m2870a0(i, 2, C6270k.f42564a.getDescriptor());
            throw null;
        }
        this.f42566a = 0L;
        this.f42567b = 0L;
        if ((i & 1) == 0) {
            this.f42568c = null;
        } else {
            this.f42568c = str;
        }
        this.f42569d = j;
        if ((i & 4) == 0) {
            this.f42570e = null;
        } else {
            this.f42570e = str2;
        }
        if ((i & 8) == 0) {
            this.f42571f = 0L;
        } else {
            this.f42571f = j2;
        }
        if ((i & 16) == 0) {
            this.f42572g = 0;
        } else {
            this.f42572g = i2;
        }
        this.f42573h = 0L;
        this.f42574i = 0L;
        this.f42569d = m28355a(0L, 0L);
    }

    /* renamed from: a */
    public static final void m28356a(C6272m c6272m, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6272m, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6272m.f42568c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, C13488v12.f58779a, c6272m.f42568c);
        }
        interfaceC7592lC.mo3510g(c9009Gp1, 1, c6272m.f42569d);
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6272m.f42570e != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6272m.f42570e);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6272m.f42571f != 0) {
            interfaceC7592lC.mo3510g(c9009Gp1, 3, c6272m.f42571f);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6272m.f42572g == 0) {
            return;
        }
        interfaceC7592lC.mo3502B(4, c6272m.f42572g, c9009Gp1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6272m)) {
            return false;
        }
        C6272m c6272m = (C6272m) obj;
        return AbstractC10379bz0.m10859k(this.f42566a, c6272m.f42566a) && this.f42567b == c6272m.f42567b;
    }

    public final int hashCode() {
        Long l = this.f42566a;
        return Long.hashCode(this.f42567b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("SignaledAd(lastAdLoadTime=");
        m17298a.append(this.f42566a);
        m17298a.append(", loadAdTime=");
        return AbstractC8432xM.m35721g(m17298a, this.f42567b, ')');
    }

    public C6272m(Long l, long j) {
        this.f42566a = l;
        this.f42567b = j;
        this.f42569d = m28355a(l, j);
    }

    /* renamed from: a */
    public final void m28359a(String str) {
        this.f42570e = str;
    }

    /* renamed from: a */
    public final void m28357a(int i) {
        this.f42572g = i;
    }

    /* renamed from: a */
    public final void m28358a(long j) {
        this.f42573h = j;
    }

    /* renamed from: a */
    public static long m28355a(Long l, long j) {
        if (l == null) {
            return -1L;
        }
        long longValue = j - l.longValue();
        if (longValue < 0) {
            return -1L;
        }
        return longValue;
    }
}
