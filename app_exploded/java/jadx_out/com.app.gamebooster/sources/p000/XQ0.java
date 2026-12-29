package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XQ0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f17648f;

    /* renamed from: g */
    public final /* synthetic */ ZQ0 f17649g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQ0(ZQ0 zq0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f17649g = zq0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new XQ0(this.f17649g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((XQ0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17648f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f17648f = 1;
            if (ZQ0.m8961d(this.f17649g, this) == enumC1281TG) {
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
