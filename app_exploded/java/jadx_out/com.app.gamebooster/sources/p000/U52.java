package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15189f;

    /* renamed from: g */
    public final /* synthetic */ C8851Dr1 f15190g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U52(C8851Dr1 c8851Dr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15190g = c8851Dr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new U52(this.f15190g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((U52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15189f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f15189f = 1;
            if (this.f15190g.m1655f(this) == enumC1281TG) {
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
