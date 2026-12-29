package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.capture.C7050a;
import io.sentry.cache.C7132c;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.logger.C7240d;
import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.Xx2;

/* renamed from: io.sentry.R0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC6850R0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f47521a;

    /* renamed from: b */
    public final Object f47522b;

    public /* synthetic */ RunnableC6850R0(Object obj, int i) {
        this.f47521a = i;
        this.f47522b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f47521a;
        Object obj = this.f47522b;
        switch (i) {
            case 0:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) obj;
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath != null) {
                    InterfaceC7133d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
                    if (envelopeDiskCache instanceof C7132c) {
                        Charset charset = C7132c.f48600i;
                        C7132c c7132c = (C7132c) envelopeDiskCache;
                        c7132c.m30971d(new File(cacheDirPath, "session.json"), new File(cacheDirPath, "previous_session.json"));
                        c7132c.f48605e.countDown();
                        break;
                    }
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, not moving the previous session.", new Object[0]);
                    break;
                }
                break;
            case 1:
                ((C7050a) obj).invoke();
                break;
            case 2:
                ((C7050a) obj).invoke();
                break;
            case 3:
                ((C7050a) obj).invoke();
                break;
            case 4:
                ((C7050a) obj).invoke();
                break;
            case 5:
                ((C7050a) obj).invoke();
                break;
            case 6:
                ((C7050a) obj).invoke();
                break;
            case 7:
                ((C7050a) obj).invoke();
                break;
            case 8:
                C7240d c7240d = (C7240d) obj;
                ConcurrentLinkedQueue concurrentLinkedQueue = c7240d.f48867c;
                do {
                    c7240d.m31186c();
                } while (concurrentLinkedQueue.size() >= 100);
                c7240d.f48869e.set(false);
                if (!concurrentLinkedQueue.isEmpty()) {
                    c7240d.m31187f(false);
                    break;
                }
                break;
            default:
                Xx2 xx2 = (Xx2) obj;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) xx2.f18150c;
                do {
                    xx2.m8330I();
                } while (concurrentLinkedQueue2.size() >= 1000);
                ((AtomicBoolean) xx2.f18152e).set(false);
                if (!concurrentLinkedQueue2.isEmpty()) {
                    xx2.m8345Z(false);
                    break;
                }
                break;
        }
    }
}
