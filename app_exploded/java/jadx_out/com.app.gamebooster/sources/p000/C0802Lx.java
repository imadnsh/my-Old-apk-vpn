package p000;

/* renamed from: Lx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0802Lx implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9072Hu0 f9035a;

    /* renamed from: b */
    public final /* synthetic */ boolean f9036b;

    /* renamed from: c */
    public final /* synthetic */ C12720qJ1 f9037c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC13254te0 f9038d;

    public C0802Lx(InterfaceC9072Hu0 interfaceC9072Hu0, boolean z, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0) {
        this.f9035a = interfaceC9072Hu0;
        this.f9036b = z;
        this.f9037c = c12720qJ1;
        this.f9038d = interfaceC13254te0;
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
        InterfaceC11202h11 then = AbstractC9180Ju0.m3926a(C10713e11.f43760a, interfaceC13004s31, this.f9035a).then(new C0735Kx(interfaceC13004s31, null, false, this.f9036b, null, this.f9037c, this.f9038d));
        c6548fC.m29367p(false);
        return then;
    }
}
