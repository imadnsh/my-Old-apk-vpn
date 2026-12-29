package p000;

import java.util.UUID;

/* renamed from: Wa2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9842Wa2 extends AbstractC8540z {

    /* renamed from: e */
    public final AbstractC9788Va2 f17027e;

    public C9842Wa2(C9410Oa2 c9410Oa2) {
        super(8, c9410Oa2);
        if (c9410Oa2.f10981d == null) {
            c9410Oa2.f10981d = 0;
        }
        int intValue = c9410Oa2.f10981d.intValue();
        if (intValue == 1) {
            this.f17027e = new C9518Qa2(this.f3089b, this.f61579d);
            return;
        }
        if (intValue != 2) {
            this.f17027e = new C9464Pa2(this.f3089b, this.f61579d);
            return;
        }
        InterfaceC0130C interfaceC0130C = this.f3089b;
        C8403x c8403x = this.f61579d;
        if (c9410Oa2.f10982e == null) {
            c9410Oa2.f10982e = 4294967295L;
        }
        Long l = c9410Oa2.f10982e;
        l.getClass();
        this.f17027e = new C9734Ua2(interfaceC0130C, c8403x, l);
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        UUID apply = this.f17027e.apply(null);
        return m33080b(apply.getMostSignificantBits(), apply.getLeastSignificantBits());
    }
}
