package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: be2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10318be2 extends P32 implements Function2 {

    /* renamed from: f */
    public float f21904f;

    /* renamed from: g */
    public int f21905g;

    /* renamed from: h */
    public /* synthetic */ Object f21906h;

    /* renamed from: i */
    public final /* synthetic */ C10645de2 f21907i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10318be2(C10645de2 c10645de2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21907i = c10645de2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10318be2 c10318be2 = new C10318be2(this.f21907i, interfaceC8489yF);
        c10318be2.f21906h = obj;
        return c10318be2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10318be2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        float m29043L;
        InterfaceC1218SG interfaceC1218SG;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f21905g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG2 = (InterfaceC1218SG) this.f21906h;
            m29043L = AbstractC6490eM.m29043L(interfaceC1218SG2.getCoroutineContext());
            interfaceC1218SG = interfaceC1218SG2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m29043L = this.f21904f;
            interfaceC1218SG = (InterfaceC1218SG) this.f21906h;
            AbstractC13426uh0.m34954S(obj);
        }
        while (AbstractC1676ZI.m8906F(interfaceC1218SG)) {
            C9751Ui1 c9751Ui1 = new C9751Ui1(m29043L, 2, this.f21907i);
            this.f21906h = interfaceC1218SG;
            this.f21904f = m29043L;
            this.f21905g = 1;
            if (IK1.m3480e0(get$context()).mo4880i(c9751Ui1, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
