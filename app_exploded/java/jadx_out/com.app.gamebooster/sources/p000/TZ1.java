package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TZ1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f14806f;

    /* renamed from: g */
    public /* synthetic */ Object f14807g;

    /* renamed from: h */
    public final /* synthetic */ C12513p22 f14808h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TZ1(C12513p22 c12513p22, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f14808h = c12513p22;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        TZ1 tz1 = new TZ1(this.f14808h, interfaceC8489yF);
        tz1.f14807g = obj;
        return tz1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((TZ1) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f14806f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            throw new KotlinNothingValueException();
        }
        AbstractC13426uh0.m34954S(obj);
        int i2 = 10;
        Q90 q90 = new Q90(i2, new TE1(), (A90) this.f14807g);
        this.f14806f = 1;
        this.f14808h.collect(q90, this);
        return enumC1281TG;
    }
}
