package com.ironsource.environment.thread;

import android.os.Handler;
import com.ironsource.C3327C4;
import com.ironsource.C3391Fe;
import com.ironsource.C3679Vf;
import com.ironsource.HandlerThreadC5110la;
import com.ironsource.InterfaceC3697Wf;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C12125mj0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.RunnableC1614YN;
import p000.Y51;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class IronSourceThreadManager {

    /* renamed from: a */
    private static boolean f35014a;
    public static final IronSourceThreadManager INSTANCE = new IronSourceThreadManager();

    /* renamed from: b */
    private static final Lazy f35015b = AbstractC13019s81.m34078U(new C12125mj0(8));

    /* renamed from: c */
    private static final Lazy f35016c = AbstractC13019s81.m34078U(new C12125mj0(9));

    /* renamed from: d */
    private static final Lazy f35017d = AbstractC13019s81.m34078U(new C12125mj0(10));

    /* renamed from: e */
    private static final Lazy f35018e = AbstractC13019s81.m34078U(new C12125mj0(11));

    /* renamed from: f */
    private static final Lazy f35019f = AbstractC13019s81.m34078U(new C12125mj0(12));

    /* renamed from: g */
    private static final Lazy f35020g = AbstractC13019s81.m34078U(new C12125mj0(13));

    /* renamed from: h */
    private static final Lazy f35021h = AbstractC13019s81.m34078U(new C12125mj0(14));

    /* renamed from: i */
    private static final Lazy f35022i = AbstractC13019s81.m34078U(new C12125mj0(15));

    private IronSourceThreadManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final HandlerThreadC5110la m21670a() {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("adapterBackground");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        return handlerThreadC5110la;
    }

    /* renamed from: c */
    private final HandlerThreadC5110la m21676c() {
        return (HandlerThreadC5110la) f35020g.getValue();
    }

    /* renamed from: d */
    private final C3391Fe m21677d() {
        return (C3391Fe) f35022i.getValue();
    }

    /* renamed from: e */
    private final HandlerThreadC5110la m21678e() {
        return (HandlerThreadC5110la) f35019f.getValue();
    }

    /* renamed from: f */
    private final HandlerThreadC5110la m21679f() {
        return (HandlerThreadC5110la) f35021h.getValue();
    }

    /* renamed from: g */
    private final C3679Vf m21680g() {
        return (C3679Vf) f35016c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Handler m21681h() {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("IronSourceInitiatorHandler");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        return new Handler(handlerThreadC5110la.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static final ScheduledExecutorServiceC4984b m21682i() {
        return ScheduledExecutorServiceC4984b.f35025c.m21702a("LevelPlayThread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static final HandlerThreadC5110la m21683j() {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("mediationBackground");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        return handlerThreadC5110la;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static final HandlerThreadC5110la m21684k() {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("publisher-callbacks");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        return handlerThreadC5110la;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static final C3679Vf m21685l() {
        return new C3679Vf(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static final HandlerThreadC5110la m21686m() {
        HandlerThreadC5110la handlerThreadC5110la = new HandlerThreadC5110la("managersThread");
        handlerThreadC5110la.start();
        handlerThreadC5110la.m22258a();
        return handlerThreadC5110la;
    }

    public static /* synthetic */ void postAdapterBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postAdapterBackgroundTask(runnable, j);
    }

    public static /* synthetic */ void postMediationBackgroundTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postMediationBackgroundTask(runnable, j);
    }

    public static /* synthetic */ InterfaceC3697Wf.a postOnUiThreadTask$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return ironSourceThreadManager.postOnUiThreadTask(runnable, j);
    }

    public static /* synthetic */ void postPublisherCallback$default(IronSourceThreadManager ironSourceThreadManager, Runnable runnable, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        ironSourceThreadManager.postPublisherCallback(runnable, j);
    }

    public final void executeTasks(boolean z, boolean z2, List<? extends Runnable> list) {
        AbstractC10379bz0.m10865q(list, "tasks");
        if (!z) {
            Iterator<? extends Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            return;
        }
        if (!z2) {
            Iterator<? extends Runnable> it2 = list.iterator();
            while (it2.hasNext()) {
                postMediationBackgroundTask$default(INSTANCE, it2.next(), 0L, 2, null);
            }
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        Iterator<? extends Runnable> it3 = list.iterator();
        while (it3.hasNext()) {
            postMediationBackgroundTask$default(INSTANCE, new RunnableC1614YN(18, it3.next(), countDownLatch), 0L, 2, null);
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    public final Handler getInitHandler() {
        return (Handler) f35017d.getValue();
    }

    public final ScheduledExecutorServiceC4984b getLevelPlayThread() {
        return (ScheduledExecutorServiceC4984b) f35015b.getValue();
    }

    public final HandlerThreadC5110la getSharedManagersThread() {
        return (HandlerThreadC5110la) f35018e.getValue();
    }

    public final ThreadPoolExecutor getThreadPoolExecutor() {
        return new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors(), Long.MAX_VALUE, TimeUnit.NANOSECONDS, new LinkedBlockingQueue());
    }

    public final boolean getUseSharedExecutorService() {
        return f35014a;
    }

    public final void postAdapterBackgroundTask(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        postAdapterBackgroundTask$default(this, runnable, 0L, 2, null);
    }

    public final void postMediationBackgroundTask(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        postMediationBackgroundTask$default(this, runnable, 0L, 2, null);
    }

    public final InterfaceC3697Wf.a postOnUiThreadTask(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        return postOnUiThreadTask$default(this, runnable, 0L, 2, null);
    }

    public final void postPublisherCallback(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        postPublisherCallback$default(this, runnable, 0L, 2, null);
    }

    public final void removeAdapterBackgroundTask(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (m21673a(runnable)) {
            m21677d().remove(runnable);
        } else {
            m21676c().m22261b(runnable);
        }
    }

    public final void removeMediationBackgroundTask(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (m21673a(runnable)) {
            m21677d().remove(runnable);
        } else {
            m21678e().m22261b(runnable);
        }
    }

    public final void setUseSharedExecutorService(boolean z) {
        f35014a = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final C3391Fe m21674b() {
        return new C3391Fe(0, null, 3, 0 == true ? 1 : 0);
    }

    public final void postAdapterBackgroundTask(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21676c().m22260a(runnable, j);
    }

    public final void postMediationBackgroundTask(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (f35014a) {
            m21677d().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } else {
            m21678e().m22260a(runnable, j);
        }
    }

    public final InterfaceC3697Wf.a postOnUiThreadTask(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        C3679Vf m21680g = m21680g();
        C1624YX c1624yx = C1691ZX.f19391b;
        return m21680g.mo19992a(runnable, Y51.m8414U(j, EnumC6439dY.f43421d));
    }

    public final void postPublisherCallback(Runnable runnable, long j) {
        AbstractC10379bz0.m10865q(runnable, "action");
        m21679f().m22260a(runnable, j);
    }

    /* renamed from: a */
    private final boolean m21673a(Runnable runnable) {
        return f35014a && m21677d().getQueue().contains(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21671a(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        m21672a(countDownLatch);
    }

    /* renamed from: a */
    private static final void m21672a(CountDownLatch countDownLatch) {
        countDownLatch.countDown();
    }
}
