package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S52 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C8851Dr1 f13640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S52(C8851Dr1 c8851Dr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13640f = c8851Dr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new S52(this.f13640f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        S52 s52 = (S52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        s52.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f13640f.m1654c();
        return Ti2.f14964a;
    }
}
