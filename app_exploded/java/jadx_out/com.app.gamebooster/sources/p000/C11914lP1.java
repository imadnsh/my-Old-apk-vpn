package p000;

/* renamed from: lP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11914lP1 implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9072Hu0 f51552a;

    /* renamed from: b */
    public final /* synthetic */ boolean f51553b;

    /* renamed from: c */
    public final /* synthetic */ boolean f51554c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC13254te0 f51555d;

    public C11914lP1(InterfaceC9072Hu0 interfaceC9072Hu0, boolean z, boolean z2, InterfaceC13254te0 interfaceC13254te0) {
        this.f51552a = interfaceC9072Hu0;
        this.f51553b = z;
        this.f51554c = z2;
        this.f51555d = interfaceC13254te0;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        C6548fC c6548fC = (C6548fC) ((InterfaceC1537XB) obj2);
        c6548fC.m29337Y(-1525724089);
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = AbstractC8323vk.m35193d(c6548fC);
        }
        InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
        InterfaceC11202h11 then = AbstractC9180Ju0.m3926a(C10713e11.f43760a, interfaceC13004s31, this.f51552a).then(new C11751kP1(this.f51553b, interfaceC13004s31, null, this.f51554c, this.f51555d));
        c6548fC.m29367p(false);
        return then;
    }
}
