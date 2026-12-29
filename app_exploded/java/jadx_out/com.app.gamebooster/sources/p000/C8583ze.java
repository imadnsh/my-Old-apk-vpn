package p000;

import android.window.BackEvent;

/* renamed from: ze */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8583ze {

    /* renamed from: a */
    public static final C8583ze f61919a = new C8583ze();

    /* renamed from: a */
    public final BackEvent m36335a(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    /* renamed from: b */
    public final float m36336b(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* renamed from: c */
    public final int m36337c(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* renamed from: d */
    public final float m36338d(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* renamed from: e */
    public final float m36339e(BackEvent backEvent) {
        AbstractC10379bz0.m10865q(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
