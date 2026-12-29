package com.vungle.ads.internal.network;

import java.util.Map;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8726Bj0;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.network.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6146b implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6146b f42271a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42272b;

    static {
        C6146b c6146b = new C6146b();
        f42271a = c6146b;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.network.FailedTpat", c6146b, 6);
        c9009Gp1.m2796k("method", true);
        c9009Gp1.m2796k("headers", true);
        c9009Gp1.m2796k("body", true);
        c9009Gp1.m2796k("retryAttempt", true);
        c9009Gp1.m2796k("retryCount", false);
        c9009Gp1.m2796k("tpatKey", true);
        f42272b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(new C8726Bj0(c13488v12, c13488v12, 1));
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G3 = AbstractC10379bz0.m10824G(c13488v12);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        return new InterfaceC14014yF0[]{C6156e.f42284a, m10824G, m10824G2, c8916Ex0, c8916Ex0, m10824G3};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42272b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj4 = mo2187c.mo2209z(c9009Gp1, 0, C6156e.f42284a, obj4);
                    i |= 1;
                    break;
                case 1:
                    C13488v12 c13488v12 = C13488v12.f58779a;
                    obj3 = mo2187c.mo2199o(c9009Gp1, 1, new C8726Bj0(c13488v12, c13488v12, 1), obj3);
                    i |= 2;
                    break;
                case 2:
                    obj2 = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj2);
                    i |= 4;
                    break;
                case 3:
                    i2 = mo2187c.mo2197l(c9009Gp1, 3);
                    i |= 8;
                    break;
                case 4:
                    i3 = mo2187c.mo2197l(c9009Gp1, 4);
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
        return new C6154d(i, (EnumC6160g) obj4, (Map) obj3, (String) obj2, i2, i3, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42272b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6154d c6154d = (C6154d) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6154d, "value");
        C9009Gp1 c9009Gp1 = f42272b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6154d.m28102a(c6154d, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
