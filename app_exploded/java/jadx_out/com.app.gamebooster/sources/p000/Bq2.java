package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Bq2 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f1324f;

    /* renamed from: g */
    public final /* synthetic */ Nq2 f1325g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1325g = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Bq2 bq2 = new Bq2(this.f1325g, interfaceC8489yF);
        bq2.f1324f = obj;
        return bq2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Bq2 bq2 = (Bq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        bq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f1324f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Nq2 nq2 = this.f1325g;
        ExecutorC0554IO executorC0554IO = nq2.f10474f;
        AbstractC13263th0.m34687G(interfaceC1218SG, executorC0554IO, null, new C14268zq2(nq2, null), 2);
        AbstractC13263th0.m34687G(interfaceC1218SG, executorC0554IO, null, new Aq2(nq2, null), 2);
        return Ti2.f14964a;
    }
}
