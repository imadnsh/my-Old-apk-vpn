package p000;

import java.util.Timer;

/* renamed from: IY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0564IY {

    /* renamed from: a */
    public static final C0564IY f6444a = new C0564IY();

    private C0564IY() {
    }

    /* renamed from: a */
    public static void m3601a(C0501HY c0501hy, String str, long j) {
        AbstractC10379bz0.m10865q(str, "triggerId");
        PS0.m5634a("scheduleTrigger: " + str + " delay: " + j, null);
        new Timer("trigger_timer:".concat(str)).schedule(c0501hy, j);
    }
}
