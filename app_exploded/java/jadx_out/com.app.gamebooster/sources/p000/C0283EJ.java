package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: EJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0283EJ extends P32 implements Function1 {

    /* renamed from: f */
    public int f3282f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC0087BJ f3283g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0283EJ(InterfaceC0087BJ interfaceC0087BJ, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f3283g = interfaceC0087BJ;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0283EJ(this.f3283g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0283EJ) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3282f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f3282f = 1;
            if (this.f3283g.cleanUp(this) == enumC1281TG) {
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
