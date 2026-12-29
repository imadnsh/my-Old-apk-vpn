package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Mc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3515Mc {

    /* renamed from: a */
    private final EnumC3356Df f28986a;

    /* renamed from: b */
    private final String f28987b;

    /* renamed from: c */
    private final EnumC5051i8 f28988c;

    /* renamed from: d */
    private final String f28989d;

    public C3515Mc(EnumC3356Df enumC3356Df, String str, EnumC5051i8 enumC5051i8, String str2) {
        AbstractC10379bz0.m10865q(enumC3356Df, "recordType");
        AbstractC10379bz0.m10865q(str, "advertiserBundleId");
        AbstractC10379bz0.m10865q(enumC5051i8, "adProvider");
        AbstractC10379bz0.m10865q(str2, "adInstanceId");
        this.f28986a = enumC3356Df;
        this.f28987b = str;
        this.f28988c = enumC5051i8;
        this.f28989d = str2;
    }

    /* renamed from: a */
    public final String m19053a() {
        return this.f28989d;
    }

    /* renamed from: b */
    public final EnumC5051i8 m19054b() {
        return this.f28988c;
    }

    /* renamed from: c */
    public final String m19055c() {
        return this.f28987b;
    }

    /* renamed from: d */
    public final EnumC3356Df m19056d() {
        return this.f28986a;
    }

    /* renamed from: a */
    public final C5227p1 m19052a(InterfaceC4938cc<C3515Mc, C5227p1> interfaceC4938cc) {
        AbstractC10379bz0.m10865q(interfaceC4938cc, "mapper");
        return interfaceC4938cc.mo17801a(this);
    }
}
