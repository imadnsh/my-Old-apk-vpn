package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ya2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14058ya2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f61257f;

    /* renamed from: g */
    public final /* synthetic */ C14220za2 f61258g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14058ya2(C14220za2 c14220za2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61258g = c14220za2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14058ya2(this.f61258g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14058ya2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61257f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        WE1 we1 = new WE1();
        C14220za2 c14220za2 = this.f61258g;
        C12577pT1 c12577pT1 = ((C13167t31) c14220za2.f61884a).f57524a;
        Q90 q90 = new Q90(11, we1, c14220za2);
        this.f61257f = 1;
        c12577pT1.collect(q90, this);
        return enumC1281TG;
    }
}
