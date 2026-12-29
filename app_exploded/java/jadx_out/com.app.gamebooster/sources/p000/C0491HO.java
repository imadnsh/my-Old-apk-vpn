package p000;

/* renamed from: HO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0491HO implements InterfaceC11440iX0 {

    /* renamed from: a */
    public final /* synthetic */ int f5688a;

    /* renamed from: b */
    public final InterfaceC9674Sy0 f5689b;

    /* renamed from: c */
    public final Enum f5690c;

    /* renamed from: d */
    public final Enum f5691d;

    public /* synthetic */ C0491HO(InterfaceC9674Sy0 interfaceC9674Sy0, Enum r2, Enum r3, int i) {
        this.f5688a = i;
        this.f5689b = interfaceC9674Sy0;
        this.f5690c = r2;
        this.f5691d = r3;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: E */
    public final int mo932E(int i) {
        switch (this.f5688a) {
        }
        return this.f5689b.mo932E(i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: L */
    public final int mo934L(int i) {
        switch (this.f5688a) {
        }
        return this.f5689b.mo934L(i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: N */
    public final int mo935N(int i) {
        switch (this.f5688a) {
        }
        return this.f5689b.mo935N(i);
    }

    @Override // p000.InterfaceC11440iX0
    /* renamed from: P */
    public final AbstractC10837eo1 mo936P(long j) {
        switch (this.f5688a) {
            case 0:
                EnumC9782Uy0 enumC9782Uy0 = (EnumC9782Uy0) this.f5690c;
                EnumC9998Yy0 enumC9998Yy0 = (EnumC9998Yy0) this.f5691d;
                EnumC9998Yy0 enumC9998Yy02 = EnumC9998Yy0.f18933a;
                InterfaceC9674Sy0 interfaceC9674Sy0 = this.f5689b;
                if (enumC9998Yy0 == enumC9998Yy02) {
                    return new C14158z80(enumC9782Uy0 == EnumC9782Uy0.f15897b ? interfaceC9674Sy0.mo935N(C7945qE.m33512g(j)) : interfaceC9674Sy0.mo934L(C7945qE.m33512g(j)), C7945qE.m33508c(j) ? C7945qE.m33512g(j) : 32767, 0);
                }
                return new C14158z80(C7945qE.m33509d(j) ? C7945qE.m33513h(j) : 32767, enumC9782Uy0 == EnumC9782Uy0.f15897b ? interfaceC9674Sy0.mo937c(C7945qE.m33513h(j)) : interfaceC9674Sy0.mo932E(C7945qE.m33513h(j)), 0);
            case 1:
                BX0 bx0 = (BX0) this.f5690c;
                CX0 cx0 = (CX0) this.f5691d;
                CX0 cx02 = CX0.f1981a;
                InterfaceC9674Sy0 interfaceC9674Sy02 = this.f5689b;
                if (cx0 == cx02) {
                    return new C14158z80(bx0 == BX0.f1127b ? interfaceC9674Sy02.mo935N(C7945qE.m33512g(j)) : interfaceC9674Sy02.mo934L(C7945qE.m33512g(j)), C7945qE.m33508c(j) ? C7945qE.m33512g(j) : 32767, 1);
                }
                return new C14158z80(C7945qE.m33509d(j) ? C7945qE.m33513h(j) : 32767, bx0 == BX0.f1127b ? interfaceC9674Sy02.mo937c(C7945qE.m33513h(j)) : interfaceC9674Sy02.mo932E(C7945qE.m33513h(j)), 1);
            default:
                EnumC12367o91 enumC12367o91 = (EnumC12367o91) this.f5690c;
                EnumC12533p91 enumC12533p91 = (EnumC12533p91) this.f5691d;
                EnumC12533p91 enumC12533p912 = EnumC12533p91.f54610a;
                InterfaceC9674Sy0 interfaceC9674Sy03 = this.f5689b;
                if (enumC12533p91 == enumC12533p912) {
                    return new C14158z80(enumC12367o91 == EnumC12367o91.f53786b ? interfaceC9674Sy03.mo935N(C7945qE.m33512g(j)) : interfaceC9674Sy03.mo934L(C7945qE.m33512g(j)), C7945qE.m33508c(j) ? C7945qE.m33512g(j) : 32767, 2);
                }
                return new C14158z80(C7945qE.m33509d(j) ? C7945qE.m33513h(j) : 32767, enumC12367o91 == EnumC12367o91.f53786b ? interfaceC9674Sy03.mo937c(C7945qE.m33513h(j)) : interfaceC9674Sy03.mo932E(C7945qE.m33513h(j)), 2);
        }
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: c */
    public final int mo937c(int i) {
        switch (this.f5688a) {
        }
        return this.f5689b.mo937c(i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: t */
    public final Object mo3081t() {
        switch (this.f5688a) {
        }
        return this.f5689b.mo3081t();
    }
}
