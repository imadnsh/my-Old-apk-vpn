package p000;

import android.os.Process;

/* renamed from: xh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13915xh0 extends Thread {

    /* renamed from: a */
    public final /* synthetic */ int f60518a = 0;

    public /* synthetic */ C13915xh0(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f60518a) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                super.run();
                break;
        }
    }

    public /* synthetic */ C13915xh0(Runnable runnable, String str) {
        super(runnable, str);
    }
}
