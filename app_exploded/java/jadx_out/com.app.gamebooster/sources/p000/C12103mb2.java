package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: mb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12103mb2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f52597i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13899xb2 f52598j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC11202h11 f52599k;

    /* renamed from: l */
    public final /* synthetic */ C9896Xa2 f52600l;

    /* renamed from: m */
    public final /* synthetic */ int f52601m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12103mb2(InterfaceC11202h11 interfaceC11202h11, InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, int i, int i2) {
        super(2);
        this.f52597i = i2;
        this.f52599k = interfaceC11202h11;
        this.f52598j = interfaceC13899xb2;
        this.f52600l = c9896Xa2;
        this.f52601m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52597i) {
            case 0:
                ((Number) obj2).intValue();
                int m1345r0 = Cg2.m1345r0(this.f52601m | 1);
                AbstractC13573vb2.m35155d(this.f52599k, this.f52598j, this.f52600l, (InterfaceC1537XB) obj, m1345r0);
                break;
            case 1:
                ((Number) obj2).intValue();
                int m1345r02 = Cg2.m1345r0(9);
                AbstractC13573vb2.m35158g(this.f52598j, this.f52599k, this.f52600l, this.f52601m, (InterfaceC1537XB) obj, m1345r02);
                break;
            default:
                ((Number) obj2).intValue();
                int m1345r03 = Cg2.m1345r0(this.f52601m | 1);
                AbstractC13573vb2.m35161j(this.f52599k, this.f52598j, this.f52600l, (InterfaceC1537XB) obj, m1345r03);
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12103mb2(InterfaceC13899xb2 interfaceC13899xb2, InterfaceC11202h11 interfaceC11202h11, C9896Xa2 c9896Xa2, int i, int i2) {
        super(2);
        this.f52597i = 1;
        this.f52598j = interfaceC13899xb2;
        this.f52599k = interfaceC11202h11;
        this.f52600l = c9896Xa2;
        this.f52601m = i;
    }
}
