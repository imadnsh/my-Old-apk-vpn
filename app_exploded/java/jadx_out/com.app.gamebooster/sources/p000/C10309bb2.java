package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10309bb2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f21875i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13899xb2 f21876j;

    /* renamed from: k */
    public final /* synthetic */ C9896Xa2 f21877k;

    /* renamed from: l */
    public final /* synthetic */ int f21878l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10309bb2(InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, int i, int i2) {
        super(2);
        this.f21875i = i2;
        this.f21876j = interfaceC13899xb2;
        this.f21877k = c9896Xa2;
        this.f21878l = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f21875i;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC13573vb2.m35152a(this.f21876j, this.f21877k, interfaceC1537XB, Cg2.m1345r0(this.f21878l | 1));
                break;
            case 1:
                AbstractC13573vb2.m35154c(this.f21876j, this.f21877k, interfaceC1537XB, Cg2.m1345r0(this.f21878l | 1));
                break;
            default:
                AbstractC13573vb2.m35160i(this.f21876j, this.f21877k, interfaceC1537XB, Cg2.m1345r0(this.f21878l | 1));
                break;
        }
        return Ti2.f14964a;
    }
}
