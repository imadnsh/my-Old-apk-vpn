package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13236tX0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f57796f;

    /* renamed from: g */
    public final /* synthetic */ C13725wX0 f57797g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13236tX0(C13725wX0 c13725wX0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57797g = c13725wX0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13236tX0(this.f57797g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13236tX0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f57796f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        AX0 ax0 = this.f57797g.f59767a;
        this.f57796f = 1;
        Object m201c = ax0.m201c(this);
        return m201c == enumC1281TG ? enumC1281TG : m201c;
    }
}
