package p000;

import android.os.ConditionVariable;

/* renamed from: rU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12905rU1 extends Thread {

    /* renamed from: a */
    public final /* synthetic */ ConditionVariable f56175a;

    /* renamed from: b */
    public final /* synthetic */ C13068sU1 f56176b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12905rU1(C13068sU1 c13068sU1, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f56176b = c13068sU1;
        this.f56175a = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f56176b) {
            this.f56175a.open();
            C13068sU1.m34243a(this.f56176b);
            this.f56176b.f57020b.getClass();
        }
    }
}
