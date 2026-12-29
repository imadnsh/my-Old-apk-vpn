package com.ironsource;

import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.r9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5273r9 {

    /* renamed from: a */
    private final String f37172a;

    /* renamed from: b */
    private final String f37173b;

    /* renamed from: c */
    private InterfaceC3681W f37174c;

    /* renamed from: d */
    private boolean f37175d;

    /* renamed from: e */
    private String f37176e;

    /* renamed from: f */
    private String f37177f;

    public C5273r9(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(str2, "userId");
        this.f37172a = str;
        this.f37173b = str2;
    }

    /* renamed from: a */
    public final String m23555a() {
        return this.f37172a;
    }

    /* renamed from: b */
    public final String m23559b() {
        return this.f37173b;
    }

    /* renamed from: c */
    public final boolean m23561c() {
        return this.f37175d;
    }

    /* renamed from: d */
    public final String m23562d() {
        return this.f37172a;
    }

    /* renamed from: e */
    public final InterfaceC3681W m23563e() {
        return this.f37174c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5273r9)) {
            return false;
        }
        C5273r9 c5273r9 = (C5273r9) obj;
        return AbstractC10379bz0.m10859k(this.f37172a, c5273r9.f37172a) && AbstractC10379bz0.m10859k(this.f37173b, c5273r9.f37173b);
    }

    /* renamed from: f */
    public final String m23564f() {
        return this.f37177f;
    }

    /* renamed from: g */
    public final String m23565g() {
        return this.f37176e;
    }

    /* renamed from: h */
    public final String m23566h() {
        return this.f37173b;
    }

    public int hashCode() {
        return this.f37173b.hashCode() + (this.f37172a.hashCode() * 31);
    }

    public String toString() {
        return AbstractC0804Lz.m4594k("InitConfig(appKey=", this.f37172a, ", userId=", this.f37173b, ")");
    }

    /* renamed from: a */
    public final C5273r9 m23553a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(str2, "userId");
        return new C5273r9(str, str2);
    }

    /* renamed from: b */
    public final void m23560b(String str) {
        this.f37176e = str;
    }

    /* renamed from: a */
    public static /* synthetic */ C5273r9 m23552a(C5273r9 c5273r9, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5273r9.f37172a;
        }
        if ((i & 2) != 0) {
            str2 = c5273r9.f37173b;
        }
        return c5273r9.m23553a(str, str2);
    }

    /* renamed from: a */
    public final void m23556a(InterfaceC3681W interfaceC3681W) {
        this.f37174c = interfaceC3681W;
    }

    /* renamed from: a */
    public final void m23558a(boolean z) {
        this.f37175d = z;
    }

    /* renamed from: a */
    public final void m23557a(String str) {
        this.f37177f = str;
    }

    /* renamed from: a */
    public final <T> T m23554a(InterfaceC4938cc<C5273r9, T> interfaceC4938cc) {
        AbstractC10379bz0.m10865q(interfaceC4938cc, "mapper");
        return interfaceC4938cc.mo17801a(this);
    }
}
