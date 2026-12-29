package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: OE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0950OE extends P32 implements Function2 {

    /* renamed from: f */
    public int f10732f;

    /* renamed from: g */
    public /* synthetic */ Object f10733g;

    /* renamed from: h */
    public final /* synthetic */ C12293nk2 f10734h;

    /* renamed from: i */
    public final /* synthetic */ C1083QE f10735i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC0657Jq f10736j;

    /* renamed from: k */
    public final /* synthetic */ long f10737k;

    /* renamed from: l */
    public final /* synthetic */ ZA0 f10738l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0950OE(C12293nk2 c12293nk2, C1083QE c1083qe, InterfaceC0657Jq interfaceC0657Jq, long j, ZA0 za0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10734h = c12293nk2;
        this.f10735i = c1083qe;
        this.f10736j = interfaceC0657Jq;
        this.f10737k = j;
        this.f10738l = za0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0950OE c0950oe = new C0950OE(this.f10734h, this.f10735i, this.f10736j, this.f10737k, this.f10738l, interfaceC8489yF);
        c0950oe.f10733g = obj;
        return c0950oe;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0950OE) create((C11423iO1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10732f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11423iO1 c11423iO1 = (C11423iO1) this.f10733g;
            long j = this.f10737k;
            C1083QE c1083qe = this.f10735i;
            InterfaceC0657Jq interfaceC0657Jq = this.f10736j;
            float m5943r0 = C1083QE.m5943r0(c1083qe, interfaceC0657Jq, j);
            C12293nk2 c12293nk2 = this.f10734h;
            c12293nk2.f53431e = m5943r0;
            C0567Ib c0567Ib = new C0567Ib(c1083qe, c12293nk2, this.f10738l, c11423iO1);
            C8058rl c8058rl = new C8058rl(c1083qe, c12293nk2, interfaceC0657Jq, 3);
            this.f10732f = 1;
            if (c12293nk2.m32807a(c0567Ib, c8058rl, this) == enumC1281TG) {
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
