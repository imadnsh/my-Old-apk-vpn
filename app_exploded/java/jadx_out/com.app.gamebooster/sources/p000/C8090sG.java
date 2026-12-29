package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: sG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8090sG extends P32 implements Function2 {

    /* renamed from: f */
    public int f56834f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f56835g;

    /* renamed from: h */
    public final /* synthetic */ C12694q82 f56836h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8090sG(InterfaceC9981Yp1 interfaceC9981Yp1, C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f56835g = interfaceC9981Yp1;
        this.f56836h = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8090sG(this.f56835g, this.f56836h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8090sG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f56834f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1941bG c1941bG = new C1941bG(this.f56836h, 1);
            this.f56834f = 1;
            if (AbstractC10402c62.m10987d(this.f56835g, null, null, c1941bG, this, 7) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
