package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RD1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f12956f;

    /* renamed from: g */
    public /* synthetic */ Object f12957g;

    /* renamed from: h */
    public final /* synthetic */ UD1 f12958h;

    /* renamed from: i */
    public final /* synthetic */ N11 f12959i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RD1(UD1 ud1, N11 n11, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12958h = ud1;
        this.f12959i = n11;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        RD1 rd1 = new RD1(this.f12958h, this.f12959i, interfaceC8489yF);
        rd1.f12957g = obj;
        return rd1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RD1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f12956f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f12957g;
        this.f12956f = 1;
        this.f12958h.invoke(interfaceC1218SG, this.f12959i, this);
        return enumC1281TG;
    }
}
