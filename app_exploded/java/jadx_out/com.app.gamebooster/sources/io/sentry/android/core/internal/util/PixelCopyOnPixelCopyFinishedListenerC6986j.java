package io.sentry.android.core.internal.util;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.View;
import com.vungle.ads.internal.util.C6351j;
import io.sentry.C6880Y2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import io.sentry.config.AbstractC7152a;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C0834MR;
import p000.G20;
import p000.Hu2;

/* renamed from: io.sentry.android.core.internal.util.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class PixelCopyOnPixelCopyFinishedListenerC6986j implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a */
    public final /* synthetic */ int f48091a;

    /* renamed from: b */
    public final /* synthetic */ Object f48092b;

    /* renamed from: c */
    public final /* synthetic */ Object f48093c;

    public /* synthetic */ PixelCopyOnPixelCopyFinishedListenerC6986j(int i, Object obj, Object obj2) {
        this.f48091a = i;
        this.f48092b = obj;
        this.f48093c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        switch (this.f48091a) {
            case 0:
                AtomicInteger atomicInteger = (AtomicInteger) this.f48092b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f48093c;
                atomicInteger.set(i);
                countDownLatch.countDown();
                break;
            case 1:
                C0834MR c0834mr = (C0834MR) this.f48092b;
                View view = (View) this.f48093c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) c0834mr.f9346m;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) c0834mr.f9342i;
                AtomicInteger atomicInteger2 = (AtomicInteger) c0834mr.f9345l;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) c0834mr.f9335b;
                if (!atomicBoolean.get()) {
                    if (i == 0) {
                        boolean z = ((AtomicBoolean) c0834mr.f9344k).get();
                        if (z && atomicInteger2.incrementAndGet() <= 1) {
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                            atomicBoolean2.set(false);
                            c0834mr.m4729j();
                            break;
                        } else {
                            try {
                                C6880Y2 sessionReplay = sentryAndroidOptions.getSessionReplay();
                                AbstractC10379bz0.m10864p(sessionReplay, "getSessionReplay(...)");
                                AbstractC7112g m31051u = AbstractC7152a.m31051u(view, null, sessionReplay);
                                ArrayList arrayList = sentryAndroidOptions.getSessionReplay().f47611q ? new ArrayList() : null;
                                C6880Y2 sessionReplay2 = sentryAndroidOptions.getSessionReplay();
                                AbstractC10379bz0.m10864p(sessionReplay2, "getSessionReplay(...)");
                                ILogger logger = sentryAndroidOptions.getLogger();
                                AbstractC10379bz0.m10864p(logger, "getLogger(...)");
                                AbstractC7152a.m31029Q(view, m31051u, sessionReplay2, logger, arrayList);
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    ((Hu2) c0834mr.f9337d).invoke();
                                    c0834mr.m4725e(view, arrayList, m31051u, !z);
                                    break;
                                }
                                if (((ScheduledExecutorService) c0834mr.f9338e).submit(new RunnableC7098f(new G20(c0834mr, view, m31051u, z, 1), "screenshot_recorder.mask")) == null) {
                                    c0834mr.m4729j();
                                    break;
                                }
                            } catch (RuntimeException e) {
                                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to process replay frame", e);
                                c0834mr.m4729j();
                                return;
                            }
                        }
                    } else {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i));
                        atomicInteger2.set(0);
                        atomicBoolean2.set(false);
                        c0834mr.m4729j();
                        break;
                    }
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
                    c0834mr.m4729j();
                    break;
                }
                break;
            default:
                C6351j.m28529a((Function1) this.f48092b, (Bitmap) this.f48093c, i);
                break;
        }
    }
}
