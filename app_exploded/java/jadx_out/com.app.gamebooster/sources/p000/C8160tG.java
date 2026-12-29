package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8160tG extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f57631f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9981Yp1 f57632g;

    /* renamed from: h */
    public final /* synthetic */ B72 f57633h;

    /* renamed from: i */
    public final /* synthetic */ C12694q82 f57634i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8160tG(InterfaceC9981Yp1 interfaceC9981Yp1, B72 b72, C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57632g = interfaceC9981Yp1;
        this.f57633h = b72;
        this.f57634i = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8160tG c8160tG = new C8160tG(this.f57632g, this.f57633h, this.f57634i, interfaceC8489yF);
        c8160tG.f57631f = obj;
        return c8160tG;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8160tG c8160tG = (C8160tG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8160tG.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f57631f;
        EnumC1408VG enumC1408VG = EnumC1408VG.f16170d;
        B72 b72 = this.f57633h;
        InterfaceC9981Yp1 interfaceC9981Yp1 = this.f57632g;
        AbstractC13263th0.m34687G(interfaceC1218SG, null, enumC1408VG, new C8013rG(interfaceC9981Yp1, b72, null), 1);
        AbstractC13263th0.m34687G(interfaceC1218SG, null, enumC1408VG, new C8090sG(interfaceC9981Yp1, this.f57634i, null), 1);
        return Ti2.f14964a;
    }
}
