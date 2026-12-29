package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.u3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6114u3 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6114u3 f42206a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42207b;

    static {
        C6114u3 c6114u3 = new C6114u3();
        f42206a = c6114u3;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.Placement", c6114u3, 3);
        c9009Gp1.m2796k("placement_ref_id", false);
        c9009Gp1.m2796k("is_hb", true);
        c9009Gp1.m2796k("type", true);
        f42207b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{c13488v12, C8125sp.f57232a, AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42207b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
        String str = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                str = mo2187c.mo2194i(c9009Gp1, 0);
                i |= 1;
            } else if (mo4084x == 1) {
                z2 = mo2187c.mo2180D(c9009Gp1, 1);
                i |= 2;
            } else {
                if (mo4084x != 2) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj);
                i |= 4;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6124w3(i, str, z2, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42207b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6124w3 c6124w3 = (C6124w3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6124w3, "value");
        C9009Gp1 c9009Gp1 = f42207b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6124w3.m28045a(c6124w3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
