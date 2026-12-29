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

/* renamed from: com.vungle.ads.internal.model.o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6081o0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6081o0 f42108a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42109b;

    static {
        C6081o0 c6081o0 = new C6081o0();
        f42108a = c6081o0;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.AppNode", c6081o0, 3);
        c9009Gp1.m2796k("bundle", false);
        c9009Gp1.m2796k("ver", false);
        c9009Gp1.m2796k("id", false);
        f42109b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{c13488v12, c13488v12, c13488v12};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42109b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        String str = null;
        boolean z = true;
        int i = 0;
        String str2 = null;
        String str3 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                str = mo2187c.mo2194i(c9009Gp1, 0);
                i |= 1;
            } else if (mo4084x == 1) {
                str2 = mo2187c.mo2194i(c9009Gp1, 1);
                i |= 2;
            } else {
                if (mo4084x != 2) {
                    throw new UnknownFieldException(mo4084x);
                }
                str3 = mo2187c.mo2194i(c9009Gp1, 2);
                i |= 4;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6091q0(i, str, str2, str3);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42109b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6091q0 c6091q0 = (C6091q0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6091q0, "value");
        C9009Gp1 c9009Gp1 = f42109b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6091q0.m28023a(c6091q0, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
