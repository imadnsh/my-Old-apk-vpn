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

/* renamed from: com.vungle.ads.internal.model.k2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6063k2 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6063k2 f42070a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42071b;

    static {
        C6063k2 c6063k2 = new C6063k2();
        f42070a = c6063k2;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload.Endpoints", c6063k2, 6);
        c9009Gp1.m2796k("ads", true);
        c9009Gp1.m2796k("ri", true);
        c9009Gp1.m2796k("error_logs", true);
        c9009Gp1.m2796k("metrics", true);
        c9009Gp1.m2796k("csb", true);
        c9009Gp1.m2796k("ilrd", true);
        f42071b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42071b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj6 = mo2187c.mo2199o(c9009Gp1, 0, C13488v12.f58779a, obj6);
                    i |= 1;
                    break;
                case 1:
                    obj5 = mo2187c.mo2199o(c9009Gp1, 1, C13488v12.f58779a, obj5);
                    i |= 2;
                    break;
                case 2:
                    obj4 = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj4);
                    i |= 4;
                    break;
                case 3:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 3, C13488v12.f58779a, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj2 = mo2187c.mo2199o(c9009Gp1, 4, C13488v12.f58779a, obj2);
                    i |= 16;
                    break;
                case 5:
                    obj = mo2187c.mo2199o(c9009Gp1, 5, C13488v12.f58779a, obj);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6073m2(i, (String) obj6, (String) obj5, (String) obj4, (String) obj3, (String) obj2, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42071b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6073m2 c6073m2 = (C6073m2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6073m2, "value");
        C9009Gp1 c9009Gp1 = f42071b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6073m2.m27974a(c6073m2, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
