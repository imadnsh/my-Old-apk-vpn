package p000;

import kotlin.jvm.functions.Function2;
import p000.C9799Vf1;

/* renamed from: ag1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10160ag1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9799Vf1 f20233f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9637Sf1 f20234g;

    /* renamed from: h */
    public final /* synthetic */ Uq2 f20235h;

    /* renamed from: i */
    public final /* synthetic */ boolean f20236i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10160ag1(C9799Vf1 c9799Vf1, AbstractC9637Sf1 abstractC9637Sf1, Uq2 uq2, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f20233f = c9799Vf1;
        this.f20234g = abstractC9637Sf1;
        this.f20235h = uq2;
        this.f20236i = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10160ag1(this.f20233f, this.f20234g, this.f20235h, this.f20236i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10160ag1 c10160ag1 = (C10160ag1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10160ag1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9799Vf1 c9799Vf1 = this.f20233f;
        c9799Vf1.m7717i(new C9799Vf1.C1435b(this.f20234g, this.f20235h, c9799Vf1.f16406m, 0, 8, null), this.f20236i, true, null);
        return Ti2.f14964a;
    }
}
