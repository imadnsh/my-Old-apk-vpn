package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KT0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f7962f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f7963g;

    /* renamed from: h */
    public final /* synthetic */ B72 f7964h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KT0(InterfaceC9981Yp1 interfaceC9981Yp1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7963g = interfaceC9981Yp1;
        this.f7964h = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new KT0(this.f7963g, this.f7964h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KT0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7962f;
        Ti2 ti2 = Ti2.f14964a;
        final int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f7962f = 1;
        final B72 b72 = this.f7964h;
        final int i3 = 0;
        HT0 ht0 = new HT0(b72, 0);
        InterfaceC13254te0 interfaceC13254te0 = new InterfaceC13254te0() { // from class: IT0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        b72.onStop();
                        break;
                    default:
                        b72.onCancel();
                        break;
                }
                return Ti2.f14964a;
            }
        };
        InterfaceC13254te0 interfaceC13254te02 = new InterfaceC13254te0() { // from class: IT0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        b72.onStop();
                        break;
                    default:
                        b72.onCancel();
                        break;
                }
                return Ti2.f14964a;
            }
        };
        C2025ca c2025ca = new C2025ca(b72, 8);
        float f = AbstractC6633gW.f45626a;
        Object m7255n = U51.m7255n(this.f7963g, new C6502eW(new C8475y2(21), new XE1(), null, new C7704mu(ht0, 1), c2025ca, interfaceC13254te02, new C1689ZV(interfaceC13254te0, 0), null), this);
        if (m7255n != enumC1281TG) {
            m7255n = ti2;
        }
        if (m7255n != enumC1281TG) {
            m7255n = ti2;
        }
        if (m7255n != enumC1281TG) {
            m7255n = ti2;
        }
        return m7255n == enumC1281TG ? enumC1281TG : ti2;
    }
}
