package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EP1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f3339f;

    /* renamed from: g */
    public final /* synthetic */ C0844Mb f3340g;

    /* renamed from: h */
    public final /* synthetic */ long f3341h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EP1(C0844Mb c0844Mb, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3340g = c0844Mb;
        this.f3341h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new EP1(this.f3340g, this.f3341h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EP1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3339f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13089sd1 c13089sd1 = new C13089sd1(this.f3341h);
            MY1 my1 = GP1.f4965d;
            this.f3339f = 1;
            if (C0844Mb.m4753c(this.f3340g, c13089sd1, my1, this) == enumC1281TG) {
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
