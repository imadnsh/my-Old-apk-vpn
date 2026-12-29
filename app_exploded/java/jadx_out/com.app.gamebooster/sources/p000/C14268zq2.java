package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14268zq2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f62057f;

    /* renamed from: g */
    public final /* synthetic */ Nq2 f62058g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14268zq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f62058g = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14268zq2(this.f62058g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14268zq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f62057f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f62057f = 1;
        Nq2.m5041c(this.f62058g, this);
        return enumC1281TG;
    }
}
