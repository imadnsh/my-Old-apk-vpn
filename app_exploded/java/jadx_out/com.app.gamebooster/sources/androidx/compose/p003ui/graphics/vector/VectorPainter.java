package androidx.compose.p003ui.graphics.vector;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0262Dz;
import p000.AbstractC11317hl1;
import p000.AbstractC11621je0;
import p000.C0495HS;
import p000.C12417oV1;
import p000.C7684ma;
import p000.C9210Ki0;
import p000.C9433Ol1;
import p000.EnumC10270bJ0;
import p000.InterfaceC0562IW;
import p000.Q71;
import p000.Ti2;
import p000.Wl2;
import p000.Y81;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Lhl1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class VectorPainter extends AbstractC11317hl1 {

    /* renamed from: e */
    public final C9433Ol1 f20635e = AbstractC11621je0.m31648I(new C12417oV1(0));

    /* renamed from: f */
    public final C9433Ol1 f20636f = AbstractC11621je0.m31648I(Boolean.FALSE);

    /* renamed from: g */
    public final Wl2 f20637g;

    /* renamed from: h */
    public final C9433Ol1 f20638h;

    /* renamed from: i */
    public float f20639i;

    /* renamed from: j */
    public AbstractC0262Dz f20640j;

    public VectorPainter(C9210Ki0 c9210Ki0) {
        Wl2 wl2 = new Wl2(c9210Ki0);
        wl2.f17170f = new C7684ma(this, 29);
        this.f20637g = wl2;
        this.f20638h = new C9433Ol1(Ti2.f14964a, Y81.f18282g);
        this.f20639i = 1.0f;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: a */
    public final void mo9452a(float f) {
        this.f20639i = f;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: b */
    public final void mo9453b(AbstractC0262Dz abstractC0262Dz) {
        this.f20640j = abstractC0262Dz;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: d */
    public final long mo9454d() {
        return ((C12417oV1) this.f20635e.getValue()).f54032a;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: e */
    public final void mo9455e(InterfaceC0562IW interfaceC0562IW) {
        AbstractC0262Dz abstractC0262Dz = this.f20640j;
        Wl2 wl2 = this.f20637g;
        if (abstractC0262Dz == null) {
            abstractC0262Dz = (AbstractC0262Dz) wl2.f17171g.getValue();
        }
        if (((Boolean) this.f20636f.getValue()).booleanValue() && interfaceC0562IW.getLayoutDirection() == EnumC10270bJ0.f21743b) {
            long mo3595k0 = interfaceC0562IW.mo3595k0();
            C0495HS mo3594h0 = interfaceC0562IW.mo3594h0();
            long m3158G = mo3594h0.m3158G();
            mo3594h0.m3155B().mo28761n();
            try {
                ((Q71) mo3594h0.f5793a).m5909y(-1.0f, 1.0f, mo3595k0);
                wl2.m8013e(interfaceC0562IW, this.f20639i, abstractC0262Dz);
            } finally {
                mo3594h0.m3155B().mo28755h();
                mo3594h0.m3172V(m3158G);
            }
        } else {
            wl2.m8013e(interfaceC0562IW, this.f20639i, abstractC0262Dz);
        }
        this.f20638h.getValue();
    }
}
