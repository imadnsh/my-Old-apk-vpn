package p000;

/* renamed from: pb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12594pb1 implements InterfaceC9328Mn0 {

    /* renamed from: a */
    public final C7875pD f54928a;

    /* renamed from: b */
    public final InterfaceC11817kp0 f54929b;

    public C12594pb1(C7875pD c7875pD, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f54928a = c7875pD;
        this.f54929b = interfaceC11817kp0;
    }

    /* renamed from: a */
    public final StringBuilder m33316a() {
        ((C9032Ha2) this.f54929b).getClass();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder(AbstractC9327Mm1.m4806m(currentTimeMillis - 604800, "created_time > ", " AND dismissed = 0 AND opened = 0 AND is_summary = 0"));
        if (((C7791oD) this.f54928a.m32482a()).getRestoreTTLFilter()) {
            sb.append(" AND expire_time > " + currentTimeMillis);
        }
        return sb;
    }
}
