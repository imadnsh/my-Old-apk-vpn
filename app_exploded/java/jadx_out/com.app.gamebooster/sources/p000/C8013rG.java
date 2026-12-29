package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: rG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8013rG extends P32 implements Function2 {

    /* renamed from: f */
    public int f56030f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f56031g;

    /* renamed from: h */
    public final /* synthetic */ B72 f56032h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8013rG(InterfaceC9981Yp1 interfaceC9981Yp1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f56031g = interfaceC9981Yp1;
        this.f56032h = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8013rG(this.f56031g, this.f56032h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8013rG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f56030f;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f56030f = 1;
            Object m8934m = AbstractC1676ZI.m8934m(new LT0(this.f56031g, this.f56032h, null), this);
            if (m8934m != enumC1281TG) {
                m8934m = ti2;
            }
            if (m8934m == enumC1281TG) {
                return enumC1281TG;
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
