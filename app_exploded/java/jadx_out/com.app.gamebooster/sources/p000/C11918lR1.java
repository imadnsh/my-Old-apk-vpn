package p000;

import java.time.ZoneId;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: lR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11918lR1 implements InterfaceC10839ep0, InterfaceC10032Zo0 {

    /* renamed from: a */
    public final InterfaceC9976Yn0 f51560a;

    /* renamed from: b */
    public final InterfaceC10349bp0 f51561b;

    /* renamed from: c */
    public final C7875pD f51562c;

    /* renamed from: d */
    public final C9280Lq0 f51563d;

    /* renamed from: e */
    public final C12811qt1 f51564e;

    /* renamed from: f */
    public final InterfaceC10183ao0 f51565f;

    /* renamed from: lR1$a */
    public static final class C7608a {
        public /* synthetic */ C7608a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7608a() {
        }
    }

    static {
        new C7608a(null);
    }

    public C11918lR1(InterfaceC9976Yn0 interfaceC9976Yn0, InterfaceC10349bp0 interfaceC10349bp0, C7875pD c7875pD, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, InterfaceC10183ao0 interfaceC10183ao0) {
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "_operationRepo");
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_sessionService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(interfaceC10183ao0, "_outcomeEventsController");
        this.f51560a = interfaceC9976Yn0;
        this.f51561b = interfaceC10349bp0;
        this.f51562c = c7875pD;
        this.f51563d = c9280Lq0;
        this.f51564e = c12811qt1;
        this.f51565f = interfaceC10183ao0;
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
        long j2 = j / 1000;
        if (j2 < 1 || j2 > 86400) {
            PS0.m5636c("SessionListener.onSessionEnded sending duration of " + j2 + " seconds", null);
        }
        String appId = ((C7791oD) this.f51562c.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = this.f51563d;
        H02.m2946u(this.f51560a, new C11294hd2(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), j2));
        LV1.m4384h0(new C12081mR1(this, j2, null), true);
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
        C12648pt1 c12648pt1 = (C12648pt1) this.f51564e.m32482a();
        C8927Fb2.f4391a.getClass();
        String id = ZoneId.systemDefault().getId();
        AbstractC10379bz0.m10862n(id);
        Q01.m5819I(c12648pt1, "timezone", id, null, 12);
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        C12648pt1 c12648pt1 = (C12648pt1) this.f51564e.m32482a();
        C8927Fb2.f4391a.getClass();
        String id = ZoneId.systemDefault().getId();
        AbstractC10379bz0.m10862n(id);
        Q01.m5819I(c12648pt1, "timezone", id, null, 12);
        String appId = ((C7791oD) this.f51562c.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = this.f51563d;
        ((C9799Vf1) this.f51560a).m7713e(new C11457id2(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId()), true);
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((HR1) this.f51561b).mo2069i(this);
    }
}
