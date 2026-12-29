package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Vg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9801Vg1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f16434f;

    /* renamed from: g */
    public final /* synthetic */ C10326bh1 f16435g;

    /* renamed from: h */
    public final /* synthetic */ C9531Qg1 f16436h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9801Vg1(C10326bh1 c10326bh1, C9531Qg1 c9531Qg1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f16435g = c10326bh1;
        this.f16436h = c9531Qg1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9801Vg1(this.f16435g, this.f16436h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9801Vg1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16434f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC10509co0 interfaceC10509co0 = this.f16435g.f21935b;
        this.f16434f = 1;
        StringBuilder sb = new StringBuilder("OutcomeEventsCache.saveUniqueOutcomeEventParams(eventParams: ");
        C9531Qg1 c9531Qg1 = this.f16436h;
        sb.append(c9531Qg1);
        sb.append(')');
        PS0.m5634a(sb.toString(), null);
        Object m34711c0 = AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new C12283nh1(c9531Qg1, (C12448oh1) interfaceC10509co0, null), this);
        if (m34711c0 != enumC1281TG) {
            m34711c0 = ti2;
        }
        return m34711c0 == enumC1281TG ? enumC1281TG : ti2;
    }
}
