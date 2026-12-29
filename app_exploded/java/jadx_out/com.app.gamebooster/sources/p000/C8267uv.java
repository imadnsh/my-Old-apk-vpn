package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: uv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8267uv extends P32 implements Function2 {

    /* renamed from: f */
    public int f58715f;

    /* renamed from: g */
    public /* synthetic */ Object f58716g;

    /* renamed from: h */
    public final /* synthetic */ A90 f58717h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC8398wv f58718i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8267uv(A90 a90, AbstractC8398wv abstractC8398wv, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58717h = a90;
        this.f58718i = abstractC8398wv;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8267uv c8267uv = new C8267uv(this.f58717h, this.f58718i, interfaceC8489yF);
        c8267uv.f58716g = obj;
        return c8267uv;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8267uv) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58715f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C13786ws1 mo929h = this.f58718i.mo929h((InterfaceC1218SG) this.f58716g);
        this.f58715f = 1;
        Object m8527i = AbstractC1609YI.m8527i(this.f58717h, mo929h, true, this);
        if (m8527i != enumC1281TG) {
            m8527i = ti2;
        }
        return m8527i == enumC1281TG ? enumC1281TG : ti2;
    }
}
