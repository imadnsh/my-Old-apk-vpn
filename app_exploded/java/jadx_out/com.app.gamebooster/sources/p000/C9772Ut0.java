package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Ut0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9772Ut0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f15784f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f15785g;

    /* renamed from: h */
    public final /* synthetic */ C9986Ys0 f15786h;

    /* renamed from: i */
    public final /* synthetic */ C11340ht0 f15787i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9772Ut0(C9502Pt0 c9502Pt0, C9986Ys0 c9986Ys0, C11340ht0 c11340ht0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f15785g = c9502Pt0;
        this.f15786h = c9986Ys0;
        this.f15787i = c11340ht0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9772Ut0(this.f15785g, this.f15786h, this.f15787i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9772Ut0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15784f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f15784f = 1;
            if (C9502Pt0.m5726B(this.f15785g, this.f15786h, this.f15787i, this) == enumC1281TG) {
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
