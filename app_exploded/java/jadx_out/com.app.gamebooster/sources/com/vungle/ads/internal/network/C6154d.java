package com.vungle.ads.internal.network;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3378F1;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9028Gz0;
import p000.C13488v12;
import p000.C8726Bj0;
import p000.C9009Gp1;
import p000.GD0;
import p000.InterfaceC7592lC;

/* renamed from: com.vungle.ads.internal.network.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6154d {
    public static final C6148c Companion = new C6148c();

    /* renamed from: a */
    public final EnumC6160g f42277a;

    /* renamed from: b */
    public final Map f42278b;

    /* renamed from: c */
    public final String f42279c;

    /* renamed from: d */
    public int f42280d;

    /* renamed from: e */
    public int f42281e;

    /* renamed from: f */
    public String f42282f;

    public /* synthetic */ C6154d(int i, EnumC6160g enumC6160g, Map map, String str, int i2, int i3, String str2) {
        if (16 != (i & 16)) {
            AbstractC9028Gz0.m2870a0(i, 16, C6146b.f42271a.getDescriptor());
            throw null;
        }
        this.f42277a = (i & 1) == 0 ? EnumC6160g.GET : enumC6160g;
        if ((i & 2) == 0) {
            this.f42278b = null;
        } else {
            this.f42278b = map;
        }
        if ((i & 4) == 0) {
            this.f42279c = null;
        } else {
            this.f42279c = str;
        }
        if ((i & 8) == 0) {
            this.f42280d = 0;
        } else {
            this.f42280d = i2;
        }
        this.f42281e = i3;
        if ((i & 32) == 0) {
            this.f42282f = null;
        } else {
            this.f42282f = str2;
        }
    }

    /* renamed from: a */
    public static final void m28102a(C6154d c6154d, InterfaceC7592lC interfaceC7592lC, C9009Gp1 c9009Gp1) {
        AbstractC10379bz0.m10865q(c6154d, C3378F1.f28376o);
        if (AbstractC13186t92.m34603u(interfaceC7592lC, "output", c9009Gp1, "serialDesc", c9009Gp1) || c6154d.f42277a != EnumC6160g.GET) {
            interfaceC7592lC.mo3512k(c9009Gp1, 0, C6156e.f42284a, c6154d.f42277a);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6154d.f42278b != null) {
            C13488v12 c13488v12 = C13488v12.f58779a;
            interfaceC7592lC.mo3517q(c9009Gp1, 1, new C8726Bj0(c13488v12, c13488v12, 1), c6154d.f42278b);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6154d.f42279c != null) {
            interfaceC7592lC.mo3517q(c9009Gp1, 2, C13488v12.f58779a, c6154d.f42279c);
        }
        if (interfaceC7592lC.mo3509e(c9009Gp1) || c6154d.f42280d != 0) {
            interfaceC7592lC.mo3502B(3, c6154d.f42280d, c9009Gp1);
        }
        interfaceC7592lC.mo3502B(4, c6154d.f42281e, c9009Gp1);
        if (!interfaceC7592lC.mo3509e(c9009Gp1) && c6154d.f42282f == null) {
            return;
        }
        interfaceC7592lC.mo3517q(c9009Gp1, 5, C13488v12.f58779a, c6154d.f42282f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6154d)) {
            return false;
        }
        C6154d c6154d = (C6154d) obj;
        return this.f42277a == c6154d.f42277a && AbstractC10379bz0.m10859k(this.f42278b, c6154d.f42278b) && AbstractC10379bz0.m10859k(this.f42279c, c6154d.f42279c) && this.f42280d == c6154d.f42280d && this.f42281e == c6154d.f42281e && AbstractC10379bz0.m10859k(this.f42282f, c6154d.f42282f);
    }

    public final int hashCode() {
        int hashCode = this.f42277a.hashCode() * 31;
        Map map = this.f42278b;
        int hashCode2 = (hashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.f42279c;
        int m2519a = GD0.m2519a(this.f42281e, GD0.m2519a(this.f42280d, (hashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.f42282f;
        return m2519a + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("FailedTpat(method=");
        m17298a.append(this.f42277a);
        m17298a.append(", headers=");
        m17298a.append(this.f42278b);
        m17298a.append(", body=");
        m17298a.append(this.f42279c);
        m17298a.append(", retryAttempt=");
        m17298a.append(this.f42280d);
        m17298a.append(", retryCount=");
        m17298a.append(this.f42281e);
        m17298a.append(", tpatKey=");
        return AbstractC5857c.m27631a(m17298a, this.f42282f, ')');
    }

    public C6154d(EnumC6160g enumC6160g, Map map, String str, int i, int i2, String str2) {
        AbstractC10379bz0.m10865q(enumC6160g, "method");
        this.f42277a = enumC6160g;
        this.f42278b = map;
        this.f42279c = str;
        this.f42280d = i;
        this.f42281e = i2;
        this.f42282f = str2;
    }

    /* renamed from: a */
    public static C6154d m28101a(C6154d c6154d, int i) {
        EnumC6160g enumC6160g = c6154d.f42277a;
        Map map = c6154d.f42278b;
        String str = c6154d.f42279c;
        int i2 = c6154d.f42281e;
        String str2 = c6154d.f42282f;
        AbstractC10379bz0.m10865q(enumC6160g, "method");
        return new C6154d(enumC6160g, map, str, i, i2, str2);
    }

    /* renamed from: a */
    public final int m28103a() {
        return this.f42280d;
    }
}
