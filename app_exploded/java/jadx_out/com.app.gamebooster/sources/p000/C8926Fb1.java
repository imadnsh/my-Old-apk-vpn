package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8926Fb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f4388f;

    /* renamed from: g */
    public final /* synthetic */ String f4389g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f4390h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8926Fb1(C12920rb1 c12920rb1, String str, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4388f = c12920rb1;
        this.f4389g = str;
        this.f4390h = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8926Fb1(this.f4388f, this.f4389g, this.f4390h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8926Fb1 c8926Fb1 = (C8926Fb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8926Fb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        R81.m6217O(((C0760LK) this.f4388f.f56228c).m4331a(), "notification", new String[]{"android_notification_id"}, "collapse_id = ? AND dismissed = 0 AND opened = 0 ", new String[]{this.f4389g}, null, null, new C8872Eb1(this.f4390h), 240);
        return Ti2.f14964a;
    }
}
