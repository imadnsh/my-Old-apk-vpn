package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: GK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0413GK extends P32 implements Function1 {

    /* renamed from: f */
    public int f4884f;

    /* renamed from: g */
    public final /* synthetic */ C9076Hw0 f4885g;

    /* renamed from: h */
    public final /* synthetic */ C10037Zq1 f4886h;

    /* renamed from: i */
    public final /* synthetic */ C0323Ew f4887i;

    /* renamed from: j */
    public final /* synthetic */ C10037Zq1 f4888j;

    /* renamed from: k */
    public final /* synthetic */ C10037Zq1 f4889k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0413GK(C9076Hw0 c9076Hw0, C10037Zq1 c10037Zq1, C0323Ew c0323Ew, C10037Zq1 c10037Zq12, C10037Zq1 c10037Zq13, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f4885g = c9076Hw0;
        this.f4886h = c10037Zq1;
        this.f4887i = c0323Ew;
        this.f4888j = c10037Zq12;
        this.f4889k = c10037Zq13;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0413GK(this.f4885g, this.f4886h, this.f4887i, this.f4888j, this.f4889k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0413GK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4884f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1284TJ interfaceC1284TJ = (InterfaceC1284TJ) this.f4885g.f6091c;
        C0349FK c0349fk = new C0349FK(this.f4886h, this.f4887i, this.f4888j, this.f4889k, null);
        this.f4884f = 1;
        Object mo142a = interfaceC1284TJ.mo142a(new C10683dr1(c0349fk, null), this);
        return mo142a == enumC1281TG ? enumC1281TG : mo142a;
    }
}
