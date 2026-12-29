package p000;

import kotlin.jvm.functions.Function1;
import p000.C10780eT0;

/* renamed from: Pe1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9473Pe1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f11730f;

    /* renamed from: g */
    public final /* synthetic */ C9149Je1 f11731g;

    /* renamed from: h */
    public final /* synthetic */ C10780eT0.C6499a f11732h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9473Pe1(C9149Je1 c9149Je1, C10780eT0.C6499a c6499a, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f11731g = c9149Je1;
        this.f11732h = c6499a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9473Pe1(this.f11731g, this.f11732h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9473Pe1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11730f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C10780eT0 c10780eT0 = (C10780eT0) this.f11731g.f7308w.getValue();
            this.f11730f = 1;
            if (c10780eT0.m29114a(this.f11732h, this) == enumC1281TG) {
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
