package com.ironsource;

import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.N3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3524N3 {

    /* renamed from: a */
    private String f28999a;

    /* renamed from: b */
    private String f29000b;

    /* renamed from: c */
    private String f29001c;

    public C3524N3(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "cachedAppKey");
        AbstractC10379bz0.m10865q(str2, "cachedUserId");
        AbstractC10379bz0.m10865q(str3, "cachedSettings");
        this.f28999a = str;
        this.f29000b = str2;
        this.f29001c = str3;
    }

    /* renamed from: a */
    public final String m19091a() {
        return this.f28999a;
    }

    /* renamed from: b */
    public final String m19093b() {
        return this.f29000b;
    }

    /* renamed from: c */
    public final String m19095c() {
        return this.f29001c;
    }

    /* renamed from: d */
    public final String m19097d() {
        return this.f28999a;
    }

    /* renamed from: e */
    public final String m19098e() {
        return this.f29001c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3524N3)) {
            return false;
        }
        C3524N3 c3524n3 = (C3524N3) obj;
        return AbstractC10379bz0.m10859k(this.f28999a, c3524n3.f28999a) && AbstractC10379bz0.m10859k(this.f29000b, c3524n3.f29000b) && AbstractC10379bz0.m10859k(this.f29001c, c3524n3.f29001c);
    }

    /* renamed from: f */
    public final String m19099f() {
        return this.f29000b;
    }

    public int hashCode() {
        return this.f29001c.hashCode() + AbstractC13186t92.m34585c(this.f28999a.hashCode() * 31, 31, this.f29000b);
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.f29001c, ")", AbstractC13186t92.m34593k("CachedResponse(cachedAppKey=", this.f28999a, ", cachedUserId=", this.f29000b, ", cachedSettings="));
    }

    /* renamed from: a */
    public final C3524N3 m19090a(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "cachedAppKey");
        AbstractC10379bz0.m10865q(str2, "cachedUserId");
        AbstractC10379bz0.m10865q(str3, "cachedSettings");
        return new C3524N3(str, str2, str3);
    }

    /* renamed from: b */
    public final void m19094b(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f29001c = str;
    }

    /* renamed from: c */
    public final void m19096c(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f29000b = str;
    }

    /* renamed from: a */
    public static /* synthetic */ C3524N3 m19089a(C3524N3 c3524n3, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3524n3.f28999a;
        }
        if ((i & 2) != 0) {
            str2 = c3524n3.f29000b;
        }
        if ((i & 4) != 0) {
            str3 = c3524n3.f29001c;
        }
        return c3524n3.m19090a(str, str2, str3);
    }

    /* renamed from: a */
    public final void m19092a(String str) {
        AbstractC10379bz0.m10865q(str, "<set-?>");
        this.f28999a = str;
    }
}
