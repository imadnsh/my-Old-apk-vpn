package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: hu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11343hu0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f46683f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f46684g;

    /* renamed from: h */
    public final /* synthetic */ C9986Ys0 f46685h;

    /* renamed from: i */
    public final /* synthetic */ List f46686i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11343hu0(C9502Pt0 c9502Pt0, C9986Ys0 c9986Ys0, List<? extends AbstractC11992lt0> list, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f46684g = c9502Pt0;
        this.f46685h = c9986Ys0;
        this.f46686i = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11343hu0(this.f46684g, this.f46685h, this.f46686i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11343hu0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46683f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f46683f = 1;
            if (this.f46684g.m5741L(this.f46685h, this.f46686i, this) == enumC1281TG) {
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
