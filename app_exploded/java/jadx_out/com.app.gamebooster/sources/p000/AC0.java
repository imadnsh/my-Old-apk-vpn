package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AC0 extends AbstractC11248hI1 implements InterfaceC9040He0 {

    /* renamed from: f */
    public int f107f;

    /* renamed from: g */
    public /* synthetic */ C1024PM f108g;

    /* renamed from: h */
    public final /* synthetic */ C6454dm f109h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AC0(C6454dm c6454dm, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f109h = c6454dm;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AC0 ac0 = new AC0(this.f109h, (InterfaceC8489yF) obj3);
        ac0.f108g = (C1024PM) obj;
        return ac0.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C6454dm c6454dm = this.f109h;
        AbstractC1989c1 abstractC1989c1 = (AbstractC1989c1) c6454dm.f43602c;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f107f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1024PM c1024pm = this.f108g;
            byte m10924y = abstractC1989c1.m10924y();
            if (m10924y == 1) {
                return c6454dm.m28888B(true);
            }
            if (m10924y == 0) {
                return c6454dm.m28888B(false);
            }
            if (m10924y != 6) {
                if (m10924y == 8) {
                    return c6454dm.m28908z();
                }
                AbstractC1989c1.m10894q(abstractC1989c1, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f107f = 1;
            obj = C6454dm.m28886a(c6454dm, c1024pm, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return (OB0) obj;
    }
}
