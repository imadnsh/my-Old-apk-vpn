package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: Pc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC9468Pc0 implements Runnable {

    /* renamed from: a */
    public boolean f11695a;

    /* renamed from: b */
    public int f11696b;

    /* renamed from: c */
    public int f11697c;

    /* renamed from: d */
    public final /* synthetic */ C9522Qc0 f11698d;

    public RunnableC9468Pc0(C9522Qc0 c9522Qc0) {
        this.f11698d = c9522Qc0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d;
        double d2;
        C9522Qc0 c9522Qc0 = this.f11698d;
        ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0 = c9522Qc0.f12555b;
        if (this.f11695a) {
            return;
        }
        int i = this.f11696b;
        int m5013a = choreographerFrameCallbackC9360Nc0.m5013a();
        ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc02 = c9522Qc0.f12555b;
        int i2 = choreographerFrameCallbackC9360Nc02.f10295f - 1;
        int i3 = (m5013a - i2) + i;
        this.f11696b = i3;
        int i4 = this.f11697c + choreographerFrameCallbackC9360Nc02.f10297h;
        this.f11697c = i4;
        long j = choreographerFrameCallbackC9360Nc02.f10294e;
        long j2 = choreographerFrameCallbackC9360Nc02.f10293d;
        if (j == j2) {
            d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            d = 1.0E9d;
        } else {
            d = 1.0E9d;
            d2 = (i2 * 1.0E9d) / (j - j2);
        }
        c9522Qc0.m6067a(d2, j == j2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : ((choreographerFrameCallbackC9360Nc02.f10298i - 1) * d) / (j - j2), i3, i4, choreographerFrameCallbackC9360Nc02.f10300k);
        choreographerFrameCallbackC9360Nc0.f10293d = -1L;
        choreographerFrameCallbackC9360Nc0.f10294e = -1L;
        choreographerFrameCallbackC9360Nc0.f10295f = 0;
        choreographerFrameCallbackC9360Nc0.f10297h = 0;
        choreographerFrameCallbackC9360Nc0.f10298i = 0;
        c9522Qc0.postDelayed(this, 500L);
    }
}
