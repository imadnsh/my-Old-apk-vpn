package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ze */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3750Ze {

    /* renamed from: b */
    private static Boolean f30346b;

    /* renamed from: a */
    public static final C3750Ze f30345a = new C3750Ze();

    /* renamed from: c */
    private static EnumC3732Ye f30347c = EnumC3732Ye.f30279a;

    private C3750Ze() {
    }

    /* renamed from: a */
    public final synchronized EnumC3732Ye m20358a() {
        return f30347c;
    }

    /* renamed from: b */
    public final EnumC3732Ye m20361b() {
        Boolean bool = f30346b;
        if (bool == null || bool.equals(Boolean.FALSE)) {
            return EnumC3732Ye.f30279a;
        }
        if (bool.equals(Boolean.TRUE)) {
            return f30347c;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: a */
    public final synchronized void m20359a(EnumC3732Ye enumC3732Ye) {
        AbstractC10379bz0.m10865q(enumC3732Ye, "<set-?>");
        f30347c = enumC3732Ye;
    }

    /* renamed from: a */
    public final void m20360a(boolean z) {
        f30346b = Boolean.valueOf(z);
    }
}
