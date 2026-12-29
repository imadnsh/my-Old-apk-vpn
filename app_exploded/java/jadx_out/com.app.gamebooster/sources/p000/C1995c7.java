package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: c7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1995c7 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f22265i = 1;

    /* renamed from: j */
    public final /* synthetic */ int f22266j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC11202h11 f22267k;

    /* renamed from: l */
    public final /* synthetic */ Object f22268l;

    /* renamed from: m */
    public final /* synthetic */ Object f22269m;

    /* renamed from: n */
    public final /* synthetic */ Object f22270n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1995c7(C1546XK c1546xk, Long l, int i, C1946bL c1946bL, InterfaceC11202h11 interfaceC11202h11, int i2) {
        super(2);
        this.f22268l = c1546xk;
        this.f22269m = l;
        this.f22266j = i;
        this.f22270n = c1946bL;
        this.f22267k = interfaceC11202h11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22265i) {
            case 0:
                ((Number) obj2).intValue();
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f22268l;
                C0164CT c0164ct = (C0164CT) this.f22269m;
                C8352wB c8352wB = (C8352wB) this.f22270n;
                AbstractC6411d7.m28729d(interfaceC13254te0, this.f22267k, c0164ct, c8352wB, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f22266j | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C1546XK c1546xk = (C1546XK) this.f22268l;
                Long l = (Long) this.f22269m;
                C1946bL c1946bL = (C1946bL) this.f22270n;
                c1546xk.m8191a(l, this.f22266j, c1946bL, this.f22267k, (InterfaceC1537XB) obj, Cg2.m1345r0(27649));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1995c7(InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, C0164CT c0164ct, C8352wB c8352wB, int i) {
        super(2);
        this.f22268l = interfaceC13254te0;
        this.f22267k = interfaceC11202h11;
        this.f22269m = c0164ct;
        this.f22270n = c8352wB;
        this.f22266j = i;
    }
}
