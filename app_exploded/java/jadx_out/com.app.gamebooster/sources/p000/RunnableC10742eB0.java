package p000;

import android.os.SystemClock;

/* renamed from: eB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC10742eB0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43881a;

    /* renamed from: b */
    public final /* synthetic */ C11068gB0 f43882b;

    public /* synthetic */ RunnableC10742eB0(C11068gB0 c11068gB0, int i) {
        this.f43881a = i;
        this.f43882b = c11068gB0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        F00 f00;
        int i;
        switch (this.f43881a) {
            case 0:
                C11068gB0 c11068gB0 = this.f43882b;
                long uptimeMillis = SystemClock.uptimeMillis();
                synchronized (c11068gB0) {
                    f00 = c11068gB0.f45420e;
                    i = c11068gB0.f45421f;
                    c11068gB0.f45420e = null;
                    c11068gB0.f45421f = 0;
                    c11068gB0.f45422g = 3;
                    c11068gB0.f45424i = uptimeMillis;
                }
                try {
                    if (C11068gB0.m29742d(f00, i)) {
                        c11068gB0.f45417b.mo1163c(f00, i);
                    }
                    return;
                } finally {
                    F00.m2050e(f00);
                    c11068gB0.m29744b();
                }
            default:
                C11068gB0 c11068gB02 = this.f43882b;
                c11068gB02.f45416a.execute(c11068gB02.f45418c);
                return;
        }
    }
}
