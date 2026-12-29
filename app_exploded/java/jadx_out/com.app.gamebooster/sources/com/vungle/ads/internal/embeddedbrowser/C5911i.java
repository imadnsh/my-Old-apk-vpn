package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.util.C6362u;
import p000.AbstractC10379bz0;
import p000.GD0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5911i {

    /* renamed from: a */
    public final String f41743a;

    /* renamed from: b */
    public final C5928x f41744b;

    /* renamed from: c */
    public final C6362u f41745c;

    /* renamed from: d */
    public final EnumC5906f0 f41746d;

    /* renamed from: e */
    public final int f41747e;

    /* renamed from: f */
    public final InterfaceC13254te0 f41748f;

    public C5911i(String str, C5928x c5928x, C6362u c6362u, EnumC5906f0 enumC5906f0, int i, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        this.f41743a = str;
        this.f41744b = c5928x;
        this.f41745c = c6362u;
        this.f41746d = enumC5906f0;
        this.f41747e = i;
        this.f41748f = interfaceC13254te0;
    }

    /* renamed from: a */
    public static C5911i m27730a(C5911i c5911i) {
        String str = c5911i.f41743a;
        C5928x c5928x = c5911i.f41744b;
        C6362u c6362u = c5911i.f41745c;
        EnumC5906f0 enumC5906f0 = c5911i.f41746d;
        int i = c5911i.f41747e;
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5928x, "policy");
        AbstractC10379bz0.m10865q(enumC5906f0, "source");
        return new C5911i(str, c5928x, c6362u, enumC5906f0, i, null);
    }

    /* renamed from: b */
    public final InterfaceC13254te0 m27732b() {
        return this.f41748f;
    }

    /* renamed from: c */
    public final C5928x m27733c() {
        return this.f41744b;
    }

    /* renamed from: d */
    public final int m27734d() {
        return this.f41747e;
    }

    /* renamed from: e */
    public final EnumC5906f0 m27735e() {
        return this.f41746d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5911i)) {
            return false;
        }
        C5911i c5911i = (C5911i) obj;
        return AbstractC10379bz0.m10859k(this.f41743a, c5911i.f41743a) && AbstractC10379bz0.m10859k(this.f41744b, c5911i.f41744b) && AbstractC10379bz0.m10859k(this.f41745c, c5911i.f41745c) && this.f41746d == c5911i.f41746d && this.f41747e == c5911i.f41747e && AbstractC10379bz0.m10859k(this.f41748f, c5911i.f41748f);
    }

    /* renamed from: f */
    public final String m27736f() {
        return this.f41743a;
    }

    public final int hashCode() {
        int hashCode = (this.f41744b.hashCode() + (this.f41743a.hashCode() * 31)) * 31;
        C6362u c6362u = this.f41745c;
        int m2519a = GD0.m2519a(this.f41747e, (this.f41746d.hashCode() + ((hashCode + (c6362u == null ? 0 : c6362u.hashCode())) * 31)) * 31, 31);
        InterfaceC13254te0 interfaceC13254te0 = this.f41748f;
        return m2519a + (interfaceC13254te0 != null ? interfaceC13254te0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Request(url=");
        m17298a.append(this.f41743a);
        m17298a.append(", policy=");
        m17298a.append(this.f41744b);
        m17298a.append(", logEntry=");
        m17298a.append(this.f41745c);
        m17298a.append(", source=");
        m17298a.append(this.f41746d);
        m17298a.append(", requestedOrientation=");
        m17298a.append(this.f41747e);
        m17298a.append(", onAppOpened=");
        m17298a.append(this.f41748f);
        m17298a.append(')');
        return m17298a.toString();
    }

    /* renamed from: a */
    public final C6362u m27731a() {
        return this.f41745c;
    }
}
