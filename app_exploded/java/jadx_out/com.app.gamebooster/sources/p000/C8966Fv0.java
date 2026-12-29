package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8966Fv0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9128Iv0 f4642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8966Fv0(C9128Iv0 c9128Iv0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4642f = c9128Iv0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8966Fv0(this.f4642f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8966Fv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9128Iv0 c9128Iv0 = this.f4642f;
        if (c9128Iv0.f6699i.get() || c9128Iv0.f6694d != EnumC13305tv0.f58070b || c9128Iv0.f6695e == null) {
            return EnumC13957xv0.f60742a;
        }
        if (c9128Iv0.f6697g) {
            return EnumC13957xv0.f60743b;
        }
        c9128Iv0.f6694d = EnumC13305tv0.f58071c;
        C14217zZ1 c14217zZ1 = c9128Iv0.f6701k;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        c9128Iv0.f6701k = AbstractC13263th0.m34687G(c9128Iv0.f6693c, null, null, new C9074Hv0(c9128Iv0, null), 3);
        return EnumC13957xv0.f60744c;
    }
}
