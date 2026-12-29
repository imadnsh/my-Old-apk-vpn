package com.vungle.ads.internal.signals;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.signals.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6270k implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6270k f42564a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42565b;

    static {
        C6270k c6270k = new C6270k();
        f42564a = c6270k;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.signals.SignaledAd", c6270k, 5);
        c9009Gp1.m2796k("500", true);
        c9009Gp1.m2796k("109", false);
        c9009Gp1.m2796k("107", true);
        c9009Gp1.m2796k("110", true);
        c9009Gp1.m2796k("108", true);
        f42565b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(c13488v12);
        QT0 qt0 = QT0.f12489a;
        return new InterfaceC14014yF0[]{m10824G, qt0, m10824G2, qt0, C8916Ex0.f3867a};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42565b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        int i = 0;
        int i2 = 0;
        long j = 0;
        long j2 = 0;
        boolean z = true;
        Object obj2 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 0, C13488v12.f58779a, obj2);
                i |= 1;
            } else if (mo4084x == 1) {
                j = mo2187c.mo2202r(c9009Gp1, 1);
                i |= 2;
            } else if (mo4084x == 2) {
                obj = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj);
                i |= 4;
            } else if (mo4084x == 3) {
                j2 = mo2187c.mo2202r(c9009Gp1, 3);
                i |= 8;
            } else {
                if (mo4084x != 4) {
                    throw new UnknownFieldException(mo4084x);
                }
                i2 = mo2187c.mo2197l(c9009Gp1, 4);
                i |= 16;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6272m(i, (String) obj2, j, (String) obj, j2, i2);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42565b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6272m c6272m = (C6272m) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6272m, "value");
        C9009Gp1 c9009Gp1 = f42565b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6272m.m28356a(c6272m, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
