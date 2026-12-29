package p000;

import android.os.SystemClock;

/* renamed from: wS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13715wS0 {

    /* renamed from: a */
    public static final double f59736a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: b */
    public static final /* synthetic */ int f59737b = 0;

    /* renamed from: a */
    public static double m35396a(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * f59736a;
    }
}
