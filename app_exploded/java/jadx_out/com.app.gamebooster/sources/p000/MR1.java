package p000;

import androidx.glance.session.SessionWorker;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f9357f;

    /* renamed from: g */
    public final /* synthetic */ SessionWorker f9358g;

    /* renamed from: h */
    public final /* synthetic */ C1437Vg f9359h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MR1(SessionWorker sessionWorker, C1437Vg c1437Vg, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9358g = sessionWorker;
        this.f9359h = c1437Vg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new MR1(this.f9358g, this.f9359h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MR1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9357f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC12899rR1 interfaceC12899rR1 = this.f9358g.f21146b;
            LR1 lr1 = new LR1(this.f9359h, null);
            this.f9357f = 1;
            if (((C13714wR1) interfaceC12899rR1).m35395a(lr1, this) == enumC1281TG) {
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
