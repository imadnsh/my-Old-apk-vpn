package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1974bn implements InterfaceC12199n72 {

    /* renamed from: a */
    public final C8352wB f22032a;

    /* renamed from: b */
    public final C11048g41 f22033b = new C11048g41();

    /* renamed from: c */
    public final C9433Ol1 f22034c = AbstractC11621je0.m31648I(null);

    public C1974bn(C8352wB c8352wB) {
        this.f22032a = c8352wB;
    }

    @Override // p000.InterfaceC12199n72
    /* renamed from: a */
    public final Object mo8640a(InterfaceC10405c72 interfaceC10405c72, P32 p32) {
        C1778an c1778an = new C1778an(this, new C1707Zm(interfaceC10405c72), null);
        Z31 z31 = Z31.f18970a;
        C11048g41 c11048g41 = this.f22033b;
        c11048g41.getClass();
        Object m8934m = AbstractC1676ZI.m8934m(new C10559d41(z31, c11048g41, c1778an, null), p32);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }

    /* renamed from: b */
    public final void m10727b(final InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, final int i) {
        final InterfaceC13254te0 interfaceC13254te02;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(723898654);
        int i2 = (c6548fC.m29349f(this) ? 32 : 16) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            C1707Zm c1707Zm = (C1707Zm) this.f22034c.getValue();
            if (c1707Zm == null) {
                ND1 m29369r = c6548fC.m29369r();
                if (m29369r != null) {
                    final int i3 = 0;
                    m29369r.f9985d = new Function2(this, interfaceC13254te0, i, i3) { // from class: Ym

                        /* renamed from: a */
                        public final /* synthetic */ int f18806a;

                        /* renamed from: b */
                        public final /* synthetic */ C1974bn f18807b;

                        /* renamed from: c */
                        public final /* synthetic */ InterfaceC13254te0 f18808c;

                        {
                            this.f18806a = i3;
                            this.f18807b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i4 = this.f18806a;
                            InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                            ((Integer) obj2).getClass();
                            switch (i4) {
                                case 0:
                                    this.f18807b.m10727b(this.f18808c, interfaceC1537XB2, Cg2.m1345r0(7));
                                    break;
                                default:
                                    this.f18807b.m10727b(this.f18808c, interfaceC1537XB2, Cg2.m1345r0(7));
                                    break;
                            }
                            return Ti2.f14964a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC13254te02 = interfaceC13254te0;
            this.f22032a.invoke(c1707Zm, c1707Zm.f19575a, interfaceC13254te02, c6548fC, 384);
        } else {
            interfaceC13254te02 = interfaceC13254te0;
            c6548fC.m29330R();
        }
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 != null) {
            final int i4 = 1;
            m29369r2.f9985d = new Function2(this, interfaceC13254te02, i, i4) { // from class: Ym

                /* renamed from: a */
                public final /* synthetic */ int f18806a;

                /* renamed from: b */
                public final /* synthetic */ C1974bn f18807b;

                /* renamed from: c */
                public final /* synthetic */ InterfaceC13254te0 f18808c;

                {
                    this.f18806a = i4;
                    this.f18807b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i42 = this.f18806a;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    ((Integer) obj2).getClass();
                    switch (i42) {
                        case 0:
                            this.f18807b.m10727b(this.f18808c, interfaceC1537XB2, Cg2.m1345r0(7));
                            break;
                        default:
                            this.f18807b.m10727b(this.f18808c, interfaceC1537XB2, Cg2.m1345r0(7));
                            break;
                    }
                    return Ti2.f14964a;
                }
            };
        }
    }
}
