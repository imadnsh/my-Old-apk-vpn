package com.vungle.ads.internal.model;

import com.ironsource.C4933c7;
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

/* renamed from: com.vungle.ads.internal.model.k3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6064k3 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6064k3 f42072a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42073b;

    static {
        C6064k3 c6064k3 = new C6064k3();
        f42072a = c6064k3;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.DeviceNode", c6064k3, 11);
        c9009Gp1.m2796k(C4933c7.f34732t, false);
        c9009Gp1.m2796k(C4933c7.f34604B, false);
        c9009Gp1.m2796k(C4933c7.f34619G, false);
        c9009Gp1.m2796k(C4933c7.f34692f1, true);
        c9009Gp1.m2796k(C4933c7.f34616F, false);
        c9009Gp1.m2796k("w", false);
        c9009Gp1.m2796k("h", false);
        c9009Gp1.m2796k(C4933c7.f34685d0, true);
        c9009Gp1.m2796k("ifa", true);
        c9009Gp1.m2796k("lmt", true);
        c9009Gp1.m2796k("ext", true);
        f42073b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(c13488v12);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        return new InterfaceC14014yF0[]{c13488v12, c13488v12, c13488v12, m10824G, c13488v12, c8916Ex0, c8916Ex0, AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(C6074m3.f42100a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42073b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = mo2187c.mo2194i(c9009Gp1, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = mo2187c.mo2194i(c9009Gp1, 1);
                    i |= 2;
                    break;
                case 2:
                    str3 = mo2187c.mo2194i(c9009Gp1, 2);
                    i |= 4;
                    break;
                case 3:
                    obj5 = mo2187c.mo2199o(c9009Gp1, 3, C13488v12.f58779a, obj5);
                    i |= 8;
                    break;
                case 4:
                    str4 = mo2187c.mo2194i(c9009Gp1, 4);
                    i |= 16;
                    break;
                case 5:
                    i2 = mo2187c.mo2197l(c9009Gp1, 5);
                    i |= 32;
                    break;
                case 6:
                    i3 = mo2187c.mo2197l(c9009Gp1, 6);
                    i |= 64;
                    break;
                case 7:
                    obj4 = mo2187c.mo2199o(c9009Gp1, 7, C13488v12.f58779a, obj4);
                    i |= 128;
                    break;
                case 8:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 8, C13488v12.f58779a, obj3);
                    i |= 256;
                    break;
                case 9:
                    obj2 = mo2187c.mo2199o(c9009Gp1, 9, C8916Ex0.f3867a, obj2);
                    i |= 512;
                    break;
                case 10:
                    obj = mo2187c.mo2199o(c9009Gp1, 10, C6074m3.f42100a, obj);
                    i |= 1024;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6089p3(i, str, str2, str3, (String) obj5, str4, i2, i3, (String) obj4, (String) obj3, (Integer) obj2, (C6084o3) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42073b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6089p3 c6089p3 = (C6089p3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6089p3, "value");
        C9009Gp1 c9009Gp1 = f42073b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6089p3.m28012a(c6089p3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
