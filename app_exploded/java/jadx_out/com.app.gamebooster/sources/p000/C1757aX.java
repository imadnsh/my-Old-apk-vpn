package p000;

import java.util.concurrent.ArrayBlockingQueue;

/* renamed from: aX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1757aX {

    /* renamed from: b */
    public static final C1757aX f20112b = new C1757aX();

    /* renamed from: c */
    public static final boolean f20113c = true;

    /* renamed from: a */
    public final ArrayBlockingQueue f20114a = new ArrayBlockingQueue(20);

    /* renamed from: a */
    public final void m9276a(EnumC1690ZW enumC1690ZW) {
        if (!f20113c) {
            return;
        }
        int i = 5;
        while (true) {
            ArrayBlockingQueue arrayBlockingQueue = this.f20114a;
            if (arrayBlockingQueue.offer(enumC1690ZW) || i <= 0) {
                return;
            }
            arrayBlockingQueue.poll();
            i--;
        }
    }

    public final String toString() {
        return this.f20114a.toString();
    }
}
