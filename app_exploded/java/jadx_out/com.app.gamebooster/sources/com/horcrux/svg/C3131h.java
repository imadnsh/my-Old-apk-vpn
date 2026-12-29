package com.horcrux.svg;

import android.graphics.Bitmap;
import com.horcrux.svg.events.SvgLoadEvent;
import p000.AbstractC13498v50;
import p000.AbstractC7759nm;
import p000.AbstractC8140t0;
import p000.C0025AN;
import p000.C0091BN;
import p000.InterfaceC0890NJ;
import p000.InterfaceC1654Yy;
import p000.LV1;

/* renamed from: com.horcrux.svg.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3131h extends AbstractC7759nm {

    /* renamed from: a */
    public final /* synthetic */ C3132i f27527a;

    public C3131h(C3132i c3132i) {
        this.f27527a = c3132i;
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: d */
    public final void mo16839d(InterfaceC0890NJ interfaceC0890NJ) {
        this.f27527a.f27537j.set(false);
        AbstractC13498v50.m35076v(((AbstractC8140t0) interfaceC0890NJ).m34530c(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: e */
    public final void mo16840e(AbstractC8140t0 abstractC8140t0) {
        if (abstractC8140t0.m34533f()) {
            C0025AN c0025an = (C0025AN) abstractC8140t0.getResult();
            try {
                m16841f((c0025an == null || !(c0025an.m169p() instanceof InterfaceC1654Yy)) ? null : ((C0091BN) ((InterfaceC1654Yy) c0025an.m169p())).f1012e);
            } finally {
                C0025AN.m164h(c0025an);
            }
        }
    }

    /* renamed from: f */
    public final void m16841f(Bitmap bitmap) {
        C3132i c3132i = this.f27527a;
        LV1.m4412z(c3132i.mContext, c3132i.getId()).mo85g(new SvgLoadEvent(LV1.m4350F(c3132i), c3132i.getId(), c3132i.mContext, c3132i.f27532e, bitmap.getWidth(), bitmap.getHeight()));
        c3132i.f27537j.set(false);
        SvgView svgView = c3132i.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
    }
}
