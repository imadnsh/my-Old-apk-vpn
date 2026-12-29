package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: pV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12581pV1 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f54855i = 1;

    /* renamed from: j */
    public final /* synthetic */ Function2 f54856j;

    /* renamed from: k */
    public final /* synthetic */ long f54857k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC13885xV1 f54858l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12581pV1(InterfaceC13885xV1 interfaceC13885xV1, long j, Function2 function2, int i) {
        super(2);
        this.f54858l = interfaceC13885xV1;
        this.f54857k = j;
        this.f54856j = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f54855i) {
            case 0:
                ((Number) obj2).intValue();
                Function2 function2 = this.f54856j;
                AbstractC11188gw2.m29892b(1, this.f54857k, (InterfaceC1537XB) obj, this.f54858l, function2);
                return Ti2.f14964a;
            default:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        return Ti2.f14964a;
                    }
                }
                C12907rV1 c12907rV1 = C12907rV1.f56182b;
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                c6548fC2.m29338Z(578571862);
                c6548fC2.m29338Z(-548224868);
                if (!(c6548fC2.f44765a instanceof C8453xh)) {
                    AbstractC12937rh0.m33894B();
                    throw null;
                }
                c6548fC2.m29335W();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c12907rV1);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, new C0625JV(this.f54857k), C11089gK1.f45519G);
                C90.m1074Z(c6548fC2, this.f54858l, C11089gK1.f45520H);
                this.f54856j.invoke(c6548fC2, 0);
                c6548fC2.m29367p(true);
                c6548fC2.m29367p(false);
                c6548fC2.m29367p(false);
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12581pV1(Function2 function2, long j, InterfaceC13885xV1 interfaceC13885xV1) {
        super(2);
        this.f54856j = function2;
        this.f54857k = j;
        this.f54858l = interfaceC13885xV1;
    }
}
