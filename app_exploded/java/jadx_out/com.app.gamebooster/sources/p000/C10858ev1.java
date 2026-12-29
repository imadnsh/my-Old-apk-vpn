package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ev1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10858ev1 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f44471i;

    /* renamed from: j */
    public final /* synthetic */ long f44472j;

    /* renamed from: k */
    public final /* synthetic */ Object f44473k;

    /* renamed from: l */
    public final /* synthetic */ Function2 f44474l;

    /* renamed from: m */
    public final /* synthetic */ int f44475m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10858ev1(long j, Object obj, Function2 function2, int i, int i2) {
        super(2);
        this.f44471i = i2;
        this.f44472j = j;
        this.f44473k = obj;
        this.f44474l = function2;
        this.f44475m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f44471i;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC12937rh0.m33911e(this.f44472j, (F92) this.f44473k, this.f44474l, interfaceC1537XB, Cg2.m1345r0(this.f44475m | 1));
                break;
            case 1:
                S72.m6647b(this.f44472j, (F92) this.f44473k, this.f44474l, interfaceC1537XB, Cg2.m1345r0(this.f44475m | 1));
                break;
            default:
                AbstractC11188gw2.m29896d(this.f44475m | 1, this.f44472j, interfaceC1537XB, (InterfaceC13885xV1) this.f44473k, this.f44474l);
                break;
        }
        return Ti2.f14964a;
    }
}
