package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Vt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9826Vt0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f16552f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f16553g;

    /* renamed from: h */
    public final /* synthetic */ C9986Ys0 f16554h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9826Vt0(C9502Pt0 c9502Pt0, C9986Ys0 c9986Ys0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f16553g = c9502Pt0;
        this.f16554h = c9986Ys0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9826Vt0(this.f16553g, this.f16554h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9826Vt0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16552f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f16552f = 1;
            if (this.f16553g.m5736G(this.f16554h, false, this) == enumC1281TG) {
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
