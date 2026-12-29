package io.sentry.transport;

import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* renamed from: io.sentry.transport.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7378q extends AbstractQueuedSynchronizer {

    /* renamed from: a */
    public static final /* synthetic */ int f49387a = 0;

    public C7378q() {
        setState(0);
    }

    /* renamed from: a */
    public static int m31257a(C7378q c7378q) {
        return c7378q.getState();
    }

    /* renamed from: b */
    public static void m31258b(C7378q c7378q) {
        int state;
        do {
            state = c7378q.getState();
        } while (!c7378q.compareAndSetState(state, state + 1));
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final int tryAcquireShared(int i) {
        return getState() == 0 ? 1 : -1;
    }

    @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
    public final boolean tryReleaseShared(int i) {
        int state;
        int i2;
        do {
            state = getState();
            if (state == 0) {
                return false;
            }
            i2 = state - 1;
        } while (!compareAndSetState(state, i2));
        return i2 == 0;
    }
}
