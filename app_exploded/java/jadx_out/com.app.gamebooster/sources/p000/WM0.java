package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WM0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16876f;

    /* renamed from: g */
    public final /* synthetic */ XM0 f16877g;

    /* renamed from: h */
    public final /* synthetic */ C1011P9 f16878h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WM0(XM0 xm0, C1011P9 c1011p9, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16877g = xm0;
        this.f16878h = c1011p9;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WM0(this.f16877g, this.f16878h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((WM0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16876f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            throw new KotlinNothingValueException();
        }
        AbstractC13426uh0.m34954S(obj);
        this.f16876f = 1;
        AbstractC9709To1.m7103a(this.f16877g, this.f16878h, this);
        return enumC1281TG;
    }
}
