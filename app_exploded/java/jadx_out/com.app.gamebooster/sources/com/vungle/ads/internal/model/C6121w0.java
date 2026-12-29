package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.w0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6121w0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6121w0 f42217a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42218b;

    static {
        C6121w0 c6121w0 = new C6121w0();
        f42217a = c6121w0;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", c6121w0, 2);
        c9009Gp1.m2796k("w", false);
        c9009Gp1.m2796k("h", false);
        f42218b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        return new InterfaceC14014yF0[]{c8916Ex0, c8916Ex0};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42218b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                i2 = mo2187c.mo2197l(c9009Gp1, 0);
                i |= 1;
            } else {
                if (mo4084x != 1) {
                    throw new UnknownFieldException(mo4084x);
                }
                i3 = mo2187c.mo2197l(c9009Gp1, 1);
                i |= 2;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6131y0(i, i2, i3);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42218b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6131y0 c6131y0 = (C6131y0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6131y0, "value");
        C9009Gp1 c9009Gp1 = f42218b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6131y0.m28058a(c6131y0, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
