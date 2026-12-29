package com.vungle.ads.internal.model;

import com.safedk.android.analytics.events.RedirectEvent;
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
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6118v2 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6118v2 f42212a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42213b;

    static {
        C6118v2 c6118v2 = new C6118v2();
        f42212a = c6118v2;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload.IlrdSettings.Batch", c6118v2, 2);
        c9009Gp1.m2796k(RedirectEvent.f40728f, true);
        c9009Gp1.m2796k("flush_interval_s", true);
        f42213b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(C8916Ex0.f3867a), AbstractC10379bz0.m10824G(QT0.f12489a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42213b;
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
                obj = mo2187c.mo2199o(c9009Gp1, 1, QT0.f12489a, obj);
                i |= 2;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6128x2(i, (Integer) obj2, (Long) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42213b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6128x2 c6128x2 = (C6128x2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6128x2, "value");
        C9009Gp1 c9009Gp1 = f42213b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6128x2.m28057a(c6128x2, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
