package p000;

/* renamed from: cK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2008cK extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f22382f = 1;

    /* renamed from: g */
    public int f22383g;

    /* renamed from: h */
    public /* synthetic */ Object f22384h;

    public /* synthetic */ C2008cK(int i, InterfaceC8489yF interfaceC8489yF) {
        super(i, interfaceC8489yF);
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f22382f) {
            case 0:
                return new C2008cK((C0022AK) this.f22384h, (InterfaceC8489yF) obj3).invokeSuspend(Ti2.f14964a);
            default:
                ((Boolean) obj2).getClass();
                C2008cK c2008cK = new C2008cK(3, (InterfaceC8489yF) obj3);
                c2008cK.f22384h = (C12360o70) obj;
                return c2008cK.invokeSuspend(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        switch (this.f22382f) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.f22383g;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    C0022AK c0022ak = (C0022AK) this.f22384h;
                    this.f22383g = 1;
                    if (C0022AK.m137b(c0022ak, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                return Ti2.f14964a;
            default:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                int i2 = this.f22383g;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    return obj;
                }
                AbstractC13426uh0.m34954S(obj);
                C12360o70 c12360o70 = (C12360o70) this.f22384h;
                this.f22383g = 1;
                c12360o70.getClass();
                Object m32944a = C12360o70.m32944a(c12360o70, this);
                return m32944a == enumC1281TG2 ? enumC1281TG2 : m32944a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2008cK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f22384h = c0022ak;
    }
}
