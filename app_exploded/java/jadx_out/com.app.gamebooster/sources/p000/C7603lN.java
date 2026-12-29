package p000;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* renamed from: lN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7603lN {

    /* renamed from: a */
    public final Handler f51521a = new Handler(Looper.myLooper());

    /* renamed from: b */
    public final C7530kN f51522b = new C7530kN(this);

    /* renamed from: c */
    public final /* synthetic */ C7671mN f51523c;

    public C7603lN(C7671mN c7671mN) {
        this.f51523c = c7671mN;
    }

    /* renamed from: a */
    public void m32200a(AudioTrack audioTrack) {
        Handler handler = this.f51521a;
        Objects.requireNonNull(handler);
        audioTrack.registerStreamEventCallback(new ExecutorC8221uC(handler, 1), this.f51522b);
    }

    /* renamed from: b */
    public void m32201b(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.f51522b);
        this.f51521a.removeCallbacksAndMessages(null);
    }
}
