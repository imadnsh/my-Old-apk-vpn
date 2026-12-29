package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: wb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13735wb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f59811f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13735wb1(C12920rb1 c12920rb1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59811f = c12920rb1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13735wb1(this.f59811f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13735wb1 c13735wb1 = (C13735wb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13735wb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C12920rb1 c12920rb1 = this.f59811f;
        InterfaceC11817kp0 interfaceC11817kp0 = c12920rb1.f56229d;
        String valueOf = String.valueOf((System.currentTimeMillis() / 1000) - 604800);
        AbstractC10379bz0.m10864p(valueOf, "valueOf(...)");
        ((C0760LK) c12920rb1.f56228c).m4331a().m1925c("notification", new String[]{valueOf}, "created_time < ?");
        return Ti2.f14964a;
    }
}
