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
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.p1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6087p1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6087p1 f42134a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42135b;

    static {
        C6087p1 c6087p1 = new C6087p1();
        f42134a = c6087p1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.RequestExt", c6087p1, 3);
        c9009Gp1.m2796k("config_extension", true);
        c9009Gp1.m2796k("signals", true);
        c9009Gp1.m2796k("config_last_validated_ts", true);
        f42135b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(QT0.f12489a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42135b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj3 = mo2187c.mo2199o(c9009Gp1, 0, C13488v12.f58779a, obj3);
                i |= 1;
            } else if (mo4084x == 1) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 1, C13488v12.f58779a, obj2);
                i |= 2;
            } else {
                if (mo4084x != 2) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 2, QT0.f12489a, obj);
                i |= 4;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6097r1(i, (String) obj3, (String) obj2, (Long) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42135b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6097r1 c6097r1 = (C6097r1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6097r1, "value");
        C9009Gp1 c9009Gp1 = f42135b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6097r1.m28026a(c6097r1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
