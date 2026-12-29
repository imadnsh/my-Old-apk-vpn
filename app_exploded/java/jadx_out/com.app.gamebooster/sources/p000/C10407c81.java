package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: c81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10407c81 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Q51 f22283f;

    /* renamed from: g */
    public final /* synthetic */ Exception f22284g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10407c81(Q51 q51, Exception exc, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f22283f = q51;
        this.f22284g = exc;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10407c81(this.f22283f, this.f22284g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10407c81 c10407c81 = (C10407c81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10407c81.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String message = this.f22284g.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        this.f22283f.invoke(message);
        return Ti2.f14964a;
    }
}
