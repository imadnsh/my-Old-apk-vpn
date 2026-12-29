package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: Ib1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9088Ib1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f6480f;

    /* renamed from: g */
    public final /* synthetic */ int f6481g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f6482h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9088Ib1(C12920rb1 c12920rb1, int i, YE1 ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6480f = c12920rb1;
        this.f6481g = i;
        this.f6482h = ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9088Ib1(this.f6480f, this.f6481g, this.f6482h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9088Ib1 c9088Ib1 = (C9088Ib1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9088Ib1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        R81.m6217O(((C0760LK) this.f6480f.f56228c).m4331a(), "notification", new String[]{FirebaseAnalytics.Param.GROUP_ID}, "android_notification_id = " + this.f6481g, null, null, null, new C9034Hb1(this.f6482h), TelnetCommand.f54356EL);
        return Ti2.f14964a;
    }
}
