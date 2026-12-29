package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: xW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8442xW extends P32 implements Function2 {

    /* renamed from: f */
    public int f60417f;

    /* renamed from: g */
    public /* synthetic */ Object f60418g;

    /* renamed from: h */
    public final /* synthetic */ C8575zW f60419h;

    /* renamed from: i */
    public final /* synthetic */ long f60420i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8442xW(C8575zW c8575zW, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60419h = c8575zW;
        this.f60420i = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8442xW c8442xW = new C8442xW(this.f60419h, this.f60420i, interfaceC8489yF);
        c8442xW.f60418g = obj;
        return c8442xW;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8442xW) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f60417f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f60418g;
            InterfaceC9040He0 interfaceC9040He0 = this.f60419h.f61857x;
            C13089sd1 c13089sd1 = new C13089sd1(this.f60420i);
            this.f60417f = 1;
            if (interfaceC9040He0.invoke(interfaceC1218SG, c13089sd1, this) == enumC1281TG) {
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
