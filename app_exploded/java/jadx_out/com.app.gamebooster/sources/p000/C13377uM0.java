package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: uM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13377uM0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f58385f;

    /* renamed from: g */
    public /* synthetic */ Object f58386g;

    /* renamed from: h */
    public final /* synthetic */ C13866xM0 f58387h;

    /* renamed from: i */
    public final /* synthetic */ int f58388i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13377uM0(C13866xM0 c13866xM0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58387h = c13866xM0;
        this.f58388i = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C13377uM0 c13377uM0 = new C13377uM0(this.f58387h, this.f58388i, interfaceC8489yF);
        c13377uM0.f58386g = obj;
        return c13377uM0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13377uM0) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58385f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            FN1 fn1 = (FN1) this.f58386g;
            C13866xM0 c13866xM0 = this.f58387h;
            C12888rM0 c12888rM0 = new C12888rM0(fn1, c13866xM0, 0);
            InterfaceC2015cR interfaceC2015cR = ((C12398oM0) c13866xM0.f60305f.getValue()).f53939i;
            this.f58385f = 1;
            if (YL0.m8591a(c12888rM0, this.f58388i, 100, interfaceC2015cR, this) == enumC1281TG) {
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
