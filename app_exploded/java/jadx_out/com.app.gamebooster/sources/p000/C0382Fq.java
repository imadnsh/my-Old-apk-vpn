package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0382Fq extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f4539f;

    /* renamed from: g */
    public final /* synthetic */ C0453Gq f4540g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC11715k91 f4541h;

    /* renamed from: i */
    public final /* synthetic */ C6539f3 f4542i;

    /* renamed from: j */
    public final /* synthetic */ C8058rl f4543j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0382Fq(C0453Gq c0453Gq, AbstractC11715k91 abstractC11715k91, C6539f3 c6539f3, C8058rl c8058rl, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4540g = c0453Gq;
        this.f4541h = abstractC11715k91;
        this.f4542i = c6539f3;
        this.f4543j = c8058rl;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0382Fq c0382Fq = new C0382Fq(this.f4540g, this.f4541h, this.f4542i, this.f4543j, interfaceC8489yF);
        c0382Fq.f4539f = obj;
        return c0382Fq;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0382Fq) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f4539f;
        AbstractC11715k91 abstractC11715k91 = this.f4541h;
        C6539f3 c6539f3 = this.f4542i;
        C0453Gq c0453Gq = this.f4540g;
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C0253Dq(c0453Gq, abstractC11715k91, c6539f3, null), 3);
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C0317Eq(c0453Gq, this.f4543j, null), 3);
    }
}
