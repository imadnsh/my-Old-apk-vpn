package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10979fh1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12448oh1 f45124f;

    /* renamed from: g */
    public final /* synthetic */ C9531Qg1 f45125g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10979fh1(C12448oh1 c12448oh1, C9531Qg1 c9531Qg1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45124f = c12448oh1;
        this.f45125g = c9531Qg1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10979fh1(this.f45124f, this.f45125g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10979fh1 c10979fh1 = (C10979fh1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10979fh1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        ((C0760LK) this.f45124f.f54210a).m4331a().m1925c("outcome", new String[]{String.valueOf(this.f45125g.f12592e)}, "timestamp = ?");
        return Ti2.f14964a;
    }
}
