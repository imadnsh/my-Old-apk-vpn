package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z72 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public int f19024f;

    /* renamed from: g */
    public /* synthetic */ C8851Dr1 f19025g;

    /* renamed from: h */
    public /* synthetic */ long f19026h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1218SG f19027i;

    /* renamed from: j */
    public final /* synthetic */ V31 f19028j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC13004s31 f19029k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z72(InterfaceC1218SG interfaceC1218SG, V31 v31, InterfaceC13004s31 interfaceC13004s31, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f19027i = interfaceC1218SG;
        this.f19028j = v31;
        this.f19029k = interfaceC13004s31;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((C13089sd1) obj2).f57104a;
        V31 v31 = this.f19028j;
        InterfaceC13004s31 interfaceC13004s31 = this.f19029k;
        Z72 z72 = new Z72(this.f19027i, v31, interfaceC13004s31, (InterfaceC8489yF) obj3);
        z72.f19025g = (C8851Dr1) obj;
        z72.f19026h = j;
        return z72.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19024f;
        InterfaceC1218SG interfaceC1218SG = this.f19027i;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C8851Dr1 c8851Dr1 = this.f19025g;
            AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new X72(this.f19028j, this.f19026h, this.f19029k, null), 3);
            this.f19024f = 1;
            obj = c8851Dr1.m1659j(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new Y72(this.f19028j, ((Boolean) obj).booleanValue(), this.f19029k, null), 3);
        return Ti2.f14964a;
    }
}
