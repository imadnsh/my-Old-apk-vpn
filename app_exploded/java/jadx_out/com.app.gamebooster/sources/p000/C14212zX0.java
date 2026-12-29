package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14212zX0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f61865f;

    /* renamed from: g */
    public final /* synthetic */ AX0 f61866g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14212zX0(AX0 ax0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61866g = ax0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C14212zX0 c14212zX0 = new C14212zX0(this.f61866g, interfaceC8489yF);
        c14212zX0.f61865f = obj;
        return c14212zX0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C14212zX0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        throw null;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        throw null;
    }
}
