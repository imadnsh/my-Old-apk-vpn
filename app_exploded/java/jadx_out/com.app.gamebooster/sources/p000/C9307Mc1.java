package p000;

import android.content.Context;

/* renamed from: Mc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9307Mc1 {

    /* renamed from: a */
    public static final C9307Mc1 f9437a = new C9307Mc1();

    private C9307Mc1() {
    }

    /* renamed from: a */
    public final synchronized Zu2 m4756a(Context context) {
        Zu2 m9092e;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            m9092e = Zu2.m9092e(context);
        } catch (IllegalStateException e) {
            PS0.m5640g("OSWorkManagerHelper.getInstance failed, attempting to initialize: ", e);
            try {
                context.getApplicationContext();
                Zu2.m9093f(context, new C8087sD(new C10381bz2(15)));
            } catch (IllegalStateException e2) {
                PS0.m5640g("OSWorkManagerHelper initializing WorkManager failed: ", e2);
            }
            m9092e = Zu2.m9092e(context);
        }
        return m9092e;
    }
}
