package io.sentry.android.core;

import android.app.Activity;
import android.view.Choreographer;
import android.webkit.WebView;
import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.C2629k6;
import com.applovin.impl.C2639l6;
import com.applovin.impl.C2641l8;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.C2802o;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.facebook.react.bridge.Promise;
import com.ironsource.C5074jc;
import com.ironsource.C5090k9;
import com.ironsource.C5218ob;
import com.ironsource.C5247q2;
import com.ironsource.C5413x0;
import com.ironsource.InterfaceC3523N2;
import com.ironsource.InterfaceC5081k0;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.vungle.ads.internal.load.C5993k;
import com.vungle.ads.internal.load.C5994l;
import io.sentry.C6864U2;
import io.sentry.C7176g;
import io.sentry.C7185h3;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7128c2;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.anr.C6939d;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.ndk.C7039d;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7097e;
import io.sentry.config.AbstractC7152a;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.C7279I;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import p000.C12400oN0;
import p000.Rw2;

/* renamed from: io.sentry.android.core.J0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6909J0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f47728a;

    /* renamed from: b */
    public final /* synthetic */ Object f47729b;

    /* renamed from: c */
    public final /* synthetic */ Object f47730c;

    public /* synthetic */ RunnableC6909J0(int i, Object obj, Object obj2) {
        this.f47728a = i;
        this.f47729b = obj;
        this.f47730c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47728a) {
            case 0:
                AlertDialogC6913L0 alertDialogC6913L0 = (AlertDialogC6913L0) this.f47729b;
                Activity activity = (Activity) this.f47730c;
                alertDialogC6913L0.getClass();
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                alertDialogC6913L0.show();
                return;
            case 1:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.f47729b;
                C6939d c6939d = (C6939d) this.f47730c;
                anrProfilingIntegration.getClass();
                if (c6939d == null) {
                    return;
                }
                try {
                    c6939d.close();
                    return;
                } catch (IOException unused) {
                    anrProfilingIntegration.f47879i.mo30505i(EnumC7361t2.WARNING, "Failed to close AnrProfileManager", new Object[0]);
                    return;
                }
            case 2:
                C6992p c6992p = (C6992p) this.f47729b;
                ILogger iLogger = (ILogger) this.f47730c;
                try {
                    c6992p.f48116k = Choreographer.getInstance();
                } catch (Throwable th) {
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
                }
                try {
                    c6992p.f48117l = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                    c6992p.f48117l.setAccessible(true);
                    return;
                } catch (NoSuchFieldException e) {
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Unable to get the frame timestamp from the choreographer: ", e);
                    return;
                }
            case 3:
                C7039d c7039d = (C7039d) this.f47729b;
                C7279I c7279i = (C7279I) this.f47730c;
                NativeScope nativeScope = c7039d.f48300b;
                if (c7279i == null) {
                    nativeScope.getClass();
                    NativeScope.nativeRemoveUser();
                    return;
                }
                String str = c7279i.f48969b;
                String str2 = c7279i.f48968a;
                String str3 = c7279i.f48971d;
                String str4 = c7279i.f48970c;
                nativeScope.getClass();
                NativeScope.nativeSetUser(str, str2, str3, str4);
                return;
            case 4:
                C7039d c7039d2 = (C7039d) this.f47729b;
                C7176g c7176g = (C7176g) this.f47730c;
                C6864U2 c6864u2 = c7039d2.f48299a;
                EnumC7361t2 enumC7361t2 = c7176g.f48732i;
                String str5 = null;
                String lowerCase = enumC7361t2 != null ? enumC7361t2.name().toLowerCase(Locale.ROOT) : null;
                String m31017D = AbstractC7152a.m31017D(c7176g.m31121c());
                try {
                    Map m31120b = c7176g.m31120b();
                    if (!m31120b.isEmpty()) {
                        str5 = c6864u2.getSerializer().mo30582e(m31120b);
                    }
                } catch (Throwable th2) {
                    c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th2, "Breadcrumb data is not serializable.", new Object[0]);
                }
                String str6 = str5;
                NativeScope nativeScope2 = c7039d2.f48300b;
                String str7 = c7176g.f48727d;
                String str8 = c7176g.f48730g;
                String str9 = c7176g.f48728e;
                nativeScope2.getClass();
                NativeScope.nativeAddBreadcrumb(lowerCase, str7, str8, str9, m31017D, str6);
                return;
            case 5:
                C7039d c7039d3 = (C7039d) this.f47729b;
                C7185h3 c7185h3 = (C7185h3) this.f47730c;
                NativeScope nativeScope3 = c7039d3.f48300b;
                String m31222a = c7185h3.f48759a.m31222a();
                String m31148a = c7185h3.f48760b.m31148a();
                nativeScope3.getClass();
                NativeScope.nativeSetTrace(m31222a, m31148a);
                return;
            case 6:
                ReplayIntegration replayIntegration = (ReplayIntegration) this.f47729b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f47730c;
                int i = ReplayIntegration.f48327p;
                try {
                    replayIntegration.m30907g0();
                    return;
                } finally {
                    replayIntegration.m30912l0(false);
                    countDownLatch.countDown();
                }
            case 7:
                ((AbstractC7052c) this.f47729b).m30922m((Date) this.f47730c);
                return;
            case 8:
                File file = (File) this.f47729b;
                C7054e c7054e = (C7054e) this.f47730c;
                AbstractC7386b.m31266g(file);
                c7054e.m30920k(-1);
                return;
            case 9:
                RunnableC7022t runnableC7022t = (RunnableC7022t) this.f47729b;
                C6864U2 c6864u22 = (C6864U2) this.f47730c;
                try {
                    runnableC7022t.run();
                    return;
                } catch (Throwable th3) {
                    c6864u22.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to execute task ReplayIntegration.finalize_previous_replay", th3);
                    return;
                }
            case 10:
                Runnable runnable = (Runnable) this.f47729b;
                ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e = (ScheduledExecutorServiceC7097e) this.f47730c;
                try {
                    runnable.run();
                    return;
                } catch (Throwable th4) {
                    ILogger logger = scheduledExecutorServiceC7097e.f48524b.getLogger();
                    EnumC7361t2 enumC7361t22 = EnumC7361t2.ERROR;
                    StringBuilder sb = new StringBuilder("Failed to execute task ");
                    sb.append(runnable instanceof RunnableC7098f ? ((RunnableC7098f) runnable).f48525a : "");
                    logger.mo30504f(enumC7361t22, sb.toString(), th4);
                    return;
                }
            case 11:
                final InterfaceC7128c2 interfaceC7128c2 = (InterfaceC7128c2) this.f47729b;
                final Promise promise = (Promise) this.f47730c;
                try {
                    Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: io.sentry.react.o
                        @Override // android.view.Choreographer.FrameCallback
                        public final void doFrame(long j) {
                            promise.resolve(Double.valueOf(InterfaceC7128c2.this.now().mo30442d() / 1.0E9d));
                        }
                    });
                    return;
                } catch (Exception e2) {
                    promise.reject("Failed to receive the instance of Choreographer", e2);
                    return;
                }
            case 12:
                C5074jc.a.m22120a((InterfaceC3523N2) this.f47729b, (C5247q2) this.f47730c);
                return;
            case 13:
                C5993k.m27863a((C5994l) this.f47729b, (Throwable) this.f47730c);
                return;
            case 14:
                ((Rw2) this.f47729b).m6508e((PState[]) this.f47730c);
                return;
            case 15:
                ((AbstractC2627k4) this.f47729b).m12799a((String) this.f47730c);
                return;
            case 16:
                ((AbstractC2627k4) this.f47729b).m12802b((WebView) this.f47730c);
                return;
            case 17:
                ((C2629k6) this.f47729b).m12833b((MaxErrorImpl) this.f47730c);
                return;
            case 18:
                C5090k9.m22191a((C5090k9) this.f47729b, (LevelPlayImpressionDataListener) this.f47730c);
                return;
            case 19:
                C5090k9.m22193a((C5090k9) this.f47729b, (Set) this.f47730c);
                return;
            case 20:
                ((C2782l) this.f47729b).m14589b((String) this.f47730c);
                return;
            case 21:
                ((C2782l) this.f47729b).m14583a((AppLovinSdkInitializationConfiguration) this.f47730c);
                return;
            case 22:
                ((C2639l6) this.f47729b).m12902b((MaxErrorImpl) this.f47730c);
                return;
            case 23:
                ((C2641l8) this.f47729b).m12945a((WeakReference) this.f47730c);
                return;
            case 24:
                ((C2783m) this.f47729b).m14762b((AppLovinBidTokenCollectionListener) this.f47730c);
                return;
            case 25:
                ((C2802o) this.f47729b).m15018a((Long) this.f47730c);
                return;
            case 26:
                C5218ob.m23255a((C5218ob) this.f47729b, (C12400oN0) this.f47730c);
                return;
            case 27:
                C5218ob.m23246a((InterfaceC5081k0) this.f47729b, (C5218ob) this.f47730c);
                return;
            case 28:
                C5218ob.m23250a((C5218ob) this.f47729b, (LevelPlayImpressionDataListener) this.f47730c);
                return;
            default:
                C5218ob.a.m23304a((C5413x0) this.f47729b, (String) this.f47730c);
                return;
        }
    }
}
