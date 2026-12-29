package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Cb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8764Cb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f2079f;

    /* renamed from: g */
    public final /* synthetic */ YE1 f2080g;

    /* renamed from: h */
    public final /* synthetic */ String[] f2081h;

    /* renamed from: i */
    public final /* synthetic */ YE1 f2082i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8764Cb1(C12920rb1 c12920rb1, YE1 ye1, String[] strArr, YE1 ye12, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2079f = c12920rb1;
        this.f2080g = ye1;
        this.f2081h = strArr;
        this.f2082i = ye12;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8764Cb1(this.f2079f, this.f2080g, this.f2081h, this.f2082i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8764Cb1 c8764Cb1 = (C8764Cb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8764Cb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        R81.m6217O(((C0760LK) this.f2079f.f56228c).m4331a(), "notification", new String[]{"android_notification_id"}, (String) this.f2080g.f18428a, this.f2081h, "created_time DESC", "1", new C8710Bb1(this.f2082i), 48);
        return Ti2.f14964a;
    }
}
