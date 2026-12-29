package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.d4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6027d4 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6027d4 f41976a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41977b;

    static {
        C6027d4 c6027d4 = new C6027d4();
        f41976a = c6027d4;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.UnclosedAd", c6027d4, 2);
        c9009Gp1.m2796k("107", false);
        c9009Gp1.m2796k("101", true);
        f41977b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{c13488v12, c13488v12};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f41977b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        String str = null;
        boolean z = true;
        int i = 0;
        String str2 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                str = mo2187c.mo2194i(c9009Gp1, 0);
                i |= 1;
            } else {
                if (mo4084x != 1) {
                    throw new UnknownFieldException(mo4084x);
                }
                str2 = mo2187c.mo2194i(c9009Gp1, 1);
                i |= 2;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6039f4(i, str, str2);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41977b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6039f4 c6039f4 = (C6039f4) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6039f4, "value");
        C9009Gp1 c9009Gp1 = f41977b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6039f4.m27897a(c6039f4, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
