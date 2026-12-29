package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C8125sp;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.d3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6026d3 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6026d3 f41974a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41975b;

    static {
        C6026d3 c6026d3 = new C6026d3();
        f41974a = c6026d3;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", c6026d3, 2);
        c9009Gp1.m2796k("error_log_level", true);
        c9009Gp1.m2796k("metrics_is_enabled", true);
        f41975b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(C8916Ex0.f3867a), AbstractC10379bz0.m10824G(C8125sp.f57232a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f41975b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 0, C8916Ex0.f3867a, obj2);
                i |= 1;
            } else {
                if (mo4084x != 1) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 1, C8125sp.f57232a, obj);
                i |= 2;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6038f3(i, (Integer) obj2, (Boolean) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41975b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6038f3 c6038f3 = (C6038f3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6038f3, "value");
        C9009Gp1 c9009Gp1 = f41975b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6038f3.m27896a(c6038f3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
