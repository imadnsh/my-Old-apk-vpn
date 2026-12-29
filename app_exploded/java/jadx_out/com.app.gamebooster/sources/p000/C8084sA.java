package p000;

/* renamed from: sA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8084sA extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public int f56752f;

    /* renamed from: g */
    public /* synthetic */ C8851Dr1 f56753g;

    /* renamed from: h */
    public /* synthetic */ long f56754h;

    /* renamed from: i */
    public final /* synthetic */ C8154tA f56755i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8084sA(C8154tA c8154tA, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f56755i = c8154tA;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((C13089sd1) obj2).f57104a;
        C8084sA c8084sA = new C8084sA(this.f56755i, (InterfaceC8489yF) obj3);
        c8084sA.f56753g = (C8851Dr1) obj;
        c8084sA.f56754h = j;
        return c8084sA.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f56752f;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C8851Dr1 c8851Dr1 = this.f56753g;
            long j = this.f56754h;
            C8154tA c8154tA = this.f56755i;
            if (c8154tA.f49688h) {
                this.f56752f = 1;
                InterfaceC13004s31 interfaceC13004s31 = c8154tA.f49683c;
                if (interfaceC13004s31 == null || (obj2 = AbstractC1676ZI.m8934m(new C1525X(c8851Dr1, j, interfaceC13004s31, c8154tA, null), this)) != enumC1281TG) {
                    obj2 = ti2;
                }
                if (obj2 == enumC1281TG) {
                    return enumC1281TG;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return ti2;
    }
}
