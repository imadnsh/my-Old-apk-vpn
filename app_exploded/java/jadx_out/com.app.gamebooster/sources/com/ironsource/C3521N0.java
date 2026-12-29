package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.N0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3521N0 {

    /* renamed from: a */
    private final EnumC3356Df f28994a;

    /* renamed from: b */
    private final String f28995b;

    /* renamed from: c */
    private final String f28996c;

    /* renamed from: d */
    private final EnumC5051i8 f28997d;

    /* renamed from: e */
    private final String f28998e;

    public C3521N0(EnumC3356Df enumC3356Df, String str, String str2, EnumC5051i8 enumC5051i8, String str3) {
        AbstractC10379bz0.m10865q(enumC3356Df, "recordType");
        AbstractC10379bz0.m10865q(str, "advertiserBundleId");
        AbstractC10379bz0.m10865q(str2, "networkInstanceId");
        AbstractC10379bz0.m10865q(enumC5051i8, "adProvider");
        AbstractC10379bz0.m10865q(str3, "adInstanceId");
        this.f28994a = enumC3356Df;
        this.f28995b = str;
        this.f28996c = str2;
        this.f28997d = enumC5051i8;
        this.f28998e = str3;
    }

    /* renamed from: a */
    public final String m19084a() {
        return this.f28998e;
    }

    /* renamed from: b */
    public final EnumC5051i8 m19085b() {
        return this.f28997d;
    }

    /* renamed from: c */
    public final String m19086c() {
        return this.f28995b;
    }

    /* renamed from: d */
    public final String m19087d() {
        return this.f28996c;
    }

    /* renamed from: e */
    public final EnumC3356Df m19088e() {
        return this.f28994a;
    }

    /* renamed from: a */
    public final C3515Mc m19083a(InterfaceC4938cc<C3521N0, C3515Mc> interfaceC4938cc) {
        AbstractC10379bz0.m10865q(interfaceC4938cc, "mapper");
        return interfaceC4938cc.mo17801a(this);
    }
}
