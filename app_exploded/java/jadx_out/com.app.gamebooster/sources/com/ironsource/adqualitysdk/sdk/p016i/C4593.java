package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ṛ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4593 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4592 f33490;

    /* renamed from: ｋ */
    public final /* synthetic */ C4635 f33491;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4135 f33492;

    public C4593(C4592 c4592, InterfaceC4135 interfaceC4135, C4635 c4635) {
        this.f33490 = c4592;
        this.f33492 = interfaceC4135;
        this.f33491 = c4635;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        InterfaceC4135 interfaceC4135 = this.f33492;
        C4635 c4635 = this.f33491;
        C4535 c4535 = this.f33490.f33489;
        synchronized (c4535) {
            z = c4535.f33283;
        }
        if (!z) {
            m20887(interfaceC4135, c4635);
            return;
        }
        try {
            C4413 m20927 = AbstractC4638.m20927(c4635.f33626, c4635.f33625, c4635.f33624, c4635.f33623, c4635.f33622);
            if (m20927 == null) {
                AbstractC3865n.m20532(new C4618(m20927, interfaceC4135));
                return;
            }
            String str = m20927.f32805;
            AbstractC4050.m20619(StringFog.decrypt("xxf7fCfJe7XoHO5sLck=\n", "iXKPC0i7EPg=\n"), StringFog.decrypt("E2LqDOVWlsk3bvtf91aX2Sd98UL3E8XaJmLzDPcTl8oxf75b7QKNnDBs6k2+Vg==\n", "VA2eLIR25bw=\n") + str);
            AbstractC3865n.m20532(new C4619(m20927, interfaceC4135));
        } catch (Exception e) {
            interfaceC4135.mo20662(null, StringFog.decrypt("vUxG0ga4MC+HAlTVBLkwOJ1RU98H/WI+mVdCwx79\n", "6CInsGrdEFs=\n") + e.getLocalizedMessage());
        }
    }

    /* renamed from: ﾒ */
    public final void m20887(InterfaceC4135 interfaceC4135, C4635 c4635) {
        C4535 c4535 = this.f33490.f33489;
        C4611 c4611 = new C4611(this, interfaceC4135, c4635);
        synchronized (c4535) {
            c4535.f33282.add(c4611);
        }
    }
}
