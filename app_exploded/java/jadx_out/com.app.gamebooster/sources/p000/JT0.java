package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JT0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f7172f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f7173g;

    /* renamed from: h */
    public final /* synthetic */ B72 f7174h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JT0(InterfaceC9981Yp1 interfaceC9981Yp1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7173g = interfaceC9981Yp1;
        this.f7174h = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new JT0(this.f7173g, this.f7174h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JT0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7172f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f7172f = 1;
        Object m7255n = U51.m7255n(this.f7173g, new MT0(this.f7174h, null), this);
        if (m7255n != enumC1281TG) {
            m7255n = ti2;
        }
        return m7255n == enumC1281TG ? enumC1281TG : ti2;
    }
}
