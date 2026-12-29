package p000;

import android.os.Process;

/* renamed from: pH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12553pH1 extends Thread {

    /* renamed from: a */
    public final int f54696a;

    public C12553pH1(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f54696a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f54696a);
        super.run();
    }
}
