package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13246tb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ int f57834f;

    /* renamed from: g */
    public final /* synthetic */ C12920rb1 f57835g;

    /* renamed from: h */
    public final /* synthetic */ int f57836h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13246tb1(int i, C12920rb1 c12920rb1, int i2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f57834f = i;
        this.f57835g = c12920rb1;
        this.f57836h = i2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13246tb1(this.f57834f, this.f57835g, this.f57836h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13246tb1 c13246tb1 = (C13246tb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13246tb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f57836h;
        C12920rb1 c12920rb1 = this.f57835g;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        int i2 = this.f57834f;
        String valueOf = String.valueOf(i2);
        try {
            R81.m6217O(((C0760LK) c12920rb1.f56228c).m4331a(), "notification", new String[]{"android_notification_id"}, ((C12594pb1) c12920rb1.f56227b).m33316a().toString(), null, "_id", valueOf + i, new C13083sb1(i2, i, c12920rb1), 56);
        } catch (Throwable th) {
            PS0.m5640g("Error clearing oldest notifications over limit! ", th);
        }
        return Ti2.f14964a;
    }
}
