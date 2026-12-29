package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14222zb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f61891f;

    /* renamed from: g */
    public final /* synthetic */ C12920rb1 f61892g;

    /* renamed from: h */
    public final /* synthetic */ TE1 f61893h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14222zb1(String str, C12920rb1 c12920rb1, TE1 te1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61891f = str;
        this.f61892g = c12920rb1;
        this.f61893h = te1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14222zb1(this.f61891f, this.f61892g, this.f61893h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C14222zb1 c14222zb1 = (C14222zb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c14222zb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String str = this.f61891f;
        AbstractC10379bz0.m10862n(str);
        R81.m6217O(((C0760LK) this.f61892g.f56228c).m4331a(), "notification", new String[]{"notification_id"}, "notification_id = ?", new String[]{str}, null, null, new C14060yb1(str, this.f61893h), 240);
        return Ti2.f14964a;
    }
}
