package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C9009Gp1;
import p000.InterfaceC7592lC;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.u1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6112u1 {
    public static final C6107t1 Companion = new C6107t1();

    /* renamed from: a */
    public final List f42196a;

    /* renamed from: b */
    public C6131y0 f42197b;

    /* renamed from: c */
    public final String f42198c;

    /* renamed from: d */
    public final Long f42199d;

    /* renamed from: e */
    public final String f42200e;

    /* renamed from: f */
    public final String f42201f;

    /* renamed from: g */
    public final String f42202g;

    /* renamed from: h */
    public final C6047h1 f42203h;

    public /* synthetic */ C6112u1(int i, List list, C6131y0 c6131y0, String str, Long l, String str2, String str3, String str4, C6047h1 c6047h1) {
        if ((i & 1) == 0) {
            this.f42196a = null;
        } else {
            this.f42196a = list;
        }
        if ((i & 2) == 0) {
            this.f42197b = null;
        } else {
            this.f42197b = c6131y0;
        }
        if ((i & 4) == 0) {
            this.f42198c = null;
        } else {
            this.f42198c = str;
        }
        if ((i & 8) == 0) {
            this.f42199d = null;
        } else {
            this.f42199d = l;
        }
        if ((i & 16) == 0) {
            this.f42200e = null;
        } else {
            this.f42200e = str2;
        }
        if ((i & 32) == 0) {
            this.f42201f = null;
        } else {
            this.f42201f = str3;
        }
        if ((i & 64) == 0) {
            this.f42202g = null;
        } else {
            this.f42202g = str4;
        }
        if ((i & 128) == 0) {
            this.f42203h = null;
        } else {
            this.f42203h = c6047h1;
        }
    }

    /* renamed from: a */
    public static final void m28041a(C6112u1 c6112u1, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6112u1, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6112u1.f42196a != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 0, new C1372Uh(C13488v12.f58779a, 0), c6112u1.f42196a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42197b != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 1, C6121w0.f42217a, c6112u1.f42197b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42198c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6112u1.f42198c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42199d != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 3, QT0.f12489a, c6112u1.f42199d);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42200e != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 4, C13488v12.f58779a, c6112u1.f42200e);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42201f != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 5, C13488v12.f58779a, c6112u1.f42201f);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6112u1.f42202g != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 6, C13488v12.f58779a, c6112u1.f42202g);
        }
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6112u1.f42203h == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 7, C6036f1.f41983a, c6112u1.f42203h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6112u1)) {
            return false;
        }
        C6112u1 c6112u1 = (C6112u1) obj;
        return AbstractC10379bz0.m10859k(this.f42196a, c6112u1.f42196a) && AbstractC10379bz0.m10859k(this.f42197b, c6112u1.f42197b) && AbstractC10379bz0.m10859k(this.f42198c, c6112u1.f42198c) && AbstractC10379bz0.m10859k(this.f42199d, c6112u1.f42199d) && AbstractC10379bz0.m10859k(this.f42200e, c6112u1.f42200e) && AbstractC10379bz0.m10859k(this.f42201f, c6112u1.f42201f) && AbstractC10379bz0.m10859k(this.f42202g, c6112u1.f42202g) && AbstractC10379bz0.m10859k(this.f42203h, c6112u1.f42203h);
    }

    public final int hashCode() {
        List list = this.f42196a;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        C6131y0 c6131y0 = this.f42197b;
        int hashCode2 = (hashCode + (c6131y0 == null ? 0 : c6131y0.hashCode())) * 31;
        String str = this.f42198c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f42199d;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.f42200e;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42201f;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42202g;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C6047h1 c6047h1 = this.f42203h;
        return hashCode7 + (c6047h1 != null ? c6047h1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("RequestParam(placements=");
        m17298a.append(this.f42196a);
        m17298a.append(", adSize=");
        m17298a.append(this.f42197b);
        m17298a.append(", mediationName=");
        m17298a.append(this.f42198c);
        m17298a.append(", adStartTime=");
        m17298a.append(this.f42199d);
        m17298a.append(", advAppId=");
        m17298a.append(this.f42200e);
        m17298a.append(", placementReferenceId=");
        m17298a.append(this.f42201f);
        m17298a.append(", user=");
        m17298a.append(this.f42202g);
        m17298a.append(", csb=");
        m17298a.append(this.f42203h);
        m17298a.append(')');
        return m17298a.toString();
    }

    public C6112u1(List list, C6131y0 c6131y0, String str, Long l, String str2, String str3, String str4, C6047h1 c6047h1) {
        this.f42196a = list;
        this.f42197b = c6131y0;
        this.f42198c = str;
        this.f42199d = l;
        this.f42200e = str2;
        this.f42201f = str3;
        this.f42202g = str4;
        this.f42203h = c6047h1;
    }

    /* renamed from: a */
    public final List m28042a() {
        return this.f42196a;
    }

    /* renamed from: a */
    public final void m28043a(C6131y0 c6131y0) {
        this.f42197b = c6131y0;
    }

    public /* synthetic */ C6112u1(List list, String str, Long l, String str2, String str3, String str4, C6047h1 c6047h1, int i) {
        this((i & 1) != 0 ? null : list, (C6131y0) null, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : c6047h1);
    }
}
