package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: la1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11936la1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f51652f;

    /* renamed from: g */
    public final /* synthetic */ C12754qa1 f51653g;

    /* renamed from: h */
    public final /* synthetic */ C12757qb1 f51654h;

    /* renamed from: i */
    public final /* synthetic */ TE1 f51655i;

    /* renamed from: j */
    public final /* synthetic */ H91 f51656j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11936la1(C12754qa1 c12754qa1, C12757qb1 c12757qb1, TE1 te1, H91 h91, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51653g = c12754qa1;
        this.f51654h = c12757qb1;
        this.f51655i = te1;
        this.f51656j = h91;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11936la1(this.f51653g, this.f51654h, this.f51655i, this.f51656j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11936la1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f51652f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C14217zZ1 m4356L = LV1.m4356L(new C11773ka1(this.f51653g, this.f51654h, this.f51655i, this.f51656j, null));
            this.f51652f = 1;
            if (m4356L.mo8850C(this) == enumC1281TG) {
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
