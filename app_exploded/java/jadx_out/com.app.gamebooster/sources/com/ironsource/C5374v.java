package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5374v {

    /* renamed from: a */
    private final EnumC3356Df f38022a;

    /* renamed from: b */
    private final String f38023b;

    /* renamed from: c */
    private final String f38024c;

    /* renamed from: d */
    private final String f38025d;

    /* renamed from: e */
    private final EnumC5051i8 f38026e;

    /* renamed from: f */
    private final String f38027f;

    public C5374v(EnumC3356Df enumC3356Df, String str, String str2, String str3, EnumC5051i8 enumC5051i8, String str4) {
        AbstractC10379bz0.m10865q(enumC3356Df, "recordType");
        AbstractC10379bz0.m10865q(str, "advertiserBundleId");
        AbstractC10379bz0.m10865q(str2, "networkInstanceId");
        AbstractC10379bz0.m10865q(str3, "adUnitId");
        AbstractC10379bz0.m10865q(enumC5051i8, "adProvider");
        AbstractC10379bz0.m10865q(str4, "adInstanceId");
        this.f38022a = enumC3356Df;
        this.f38023b = str;
        this.f38024c = str2;
        this.f38025d = str3;
        this.f38026e = enumC5051i8;
        this.f38027f = str4;
    }

    /* renamed from: a */
    public final String m24422a() {
        return this.f38027f;
    }

    /* renamed from: b */
    public final EnumC5051i8 m24423b() {
        return this.f38026e;
    }

    /* renamed from: c */
    public final String m24424c() {
        return this.f38025d;
    }

    /* renamed from: d */
    public final String m24425d() {
        return this.f38023b;
    }

    /* renamed from: e */
    public final String m24426e() {
        return this.f38024c;
    }

    /* renamed from: f */
    public final EnumC3356Df m24427f() {
        return this.f38022a;
    }

    /* renamed from: a */
    public final C3521N0 m24421a(InterfaceC4938cc<C5374v, C3521N0> interfaceC4938cc) {
        AbstractC10379bz0.m10865q(interfaceC4938cc, "mapper");
        return interfaceC4938cc.mo17801a(this);
    }
}
