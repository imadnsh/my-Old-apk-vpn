package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LT0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f8697f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f8698g;

    /* renamed from: h */
    public final /* synthetic */ B72 f8699h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LT0(InterfaceC9981Yp1 interfaceC9981Yp1, B72 b72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8698g = interfaceC9981Yp1;
        this.f8699h = b72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        LT0 lt0 = new LT0(this.f8698g, this.f8699h, interfaceC8489yF);
        lt0.f8697f = obj;
        return lt0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LT0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f8697f;
        EnumC1408VG enumC1408VG = EnumC1408VG.f16170d;
        InterfaceC9981Yp1 interfaceC9981Yp1 = this.f8698g;
        B72 b72 = this.f8699h;
        AbstractC13263th0.m34687G(interfaceC1218SG, null, enumC1408VG, new JT0(interfaceC9981Yp1, b72, null), 1);
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, enumC1408VG, new KT0(interfaceC9981Yp1, b72, null), 1);
    }
}
