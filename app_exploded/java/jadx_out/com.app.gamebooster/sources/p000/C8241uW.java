package p000;

/* renamed from: uW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8241uW extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f58495f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8241uW(int i, InterfaceC8489yF interfaceC8489yF, int i2) {
        super(i, interfaceC8489yF);
        this.f58495f = i2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f58495f) {
            case 0:
                long j = ((C13089sd1) obj2).f57104a;
                C8241uW c8241uW = new C8241uW(3, (InterfaceC8489yF) obj3, 0);
                Ti2 ti2 = Ti2.f14964a;
                c8241uW.invokeSuspend(ti2);
                return ti2;
            case 1:
                ((Number) obj2).floatValue();
                C8241uW c8241uW2 = new C8241uW(3, (InterfaceC8489yF) obj3, 1);
                Ti2 ti22 = Ti2.f14964a;
                c8241uW2.invokeSuspend(ti22);
                return ti22;
            default:
                long j2 = ((C13089sd1) obj2).f57104a;
                C8241uW c8241uW3 = new C8241uW(3, (InterfaceC8489yF) obj3, 2);
                Ti2 ti23 = Ti2.f14964a;
                c8241uW3.invokeSuspend(ti23);
                return ti23;
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f58495f;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                AbstractC13426uh0.m34954S(obj);
                break;
            case 1:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                AbstractC13426uh0.m34954S(obj);
                break;
            default:
                EnumC1281TG enumC1281TG3 = EnumC1281TG.f14601a;
                AbstractC13426uh0.m34954S(obj);
                break;
        }
        return ti2;
    }
}
