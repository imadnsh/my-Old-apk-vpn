package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Message;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2593h0;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.mediation.C2674b;
import com.applovin.impl.mediation.C2675c;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.C2795b;
import com.applovin.sdk.AppLovinAd;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C3427He;
import com.ironsource.C3463Je;
import com.ironsource.C3606Re;
import com.ironsource.C3696We;
import com.ironsource.C3714Xe;
import com.ironsource.C3715Xf;
import com.ironsource.C5024h0;
import com.ironsource.C5115lf;
import com.ironsource.C5216o9;
import com.ironsource.InterfaceC3553Oe;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.speedchecker.android.sdk.Public.Server;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.internal.C5850a3;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.session.C6259b;
import io.sentry.C6828L1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7233l0;
import io.sentry.InterfaceC7262p0;
import io.sentry.ShutdownHookIntegration;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.AlertDialogC6913L0;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.C6903G0;
import io.sentry.android.core.C6906I;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* renamed from: hr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC11336hr2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46630a;

    /* renamed from: b */
    public final /* synthetic */ Object f46631b;

    /* renamed from: c */
    public final /* synthetic */ Object f46632c;

    public /* synthetic */ RunnableC11336hr2(int i, Object obj, Object obj2) {
        this.f46630a = i;
        this.f46632c = obj;
        this.f46631b = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46630a) {
            case 0:
                C3696We.m20103a((C3606Re) this.f46632c, (C3696We) this.f46631b);
                return;
            case 1:
                C3696We.m20107a((C3696We) this.f46631b, (C3463Je) this.f46632c);
                return;
            case 2:
                C3696We.b.m20143a((Function1) this.f46632c, (C3463Je) this.f46631b);
                return;
            case 3:
                C3696We.b.m20142a((Function1) this.f46632c, (C3427He) this.f46631b);
                return;
            case 4:
                ((Function1) this.f46632c).invoke((WebViewActivity) this.f46631b);
                return;
            case 5:
                Qu2 qu2 = (Qu2) this.f46632c;
                C12246nS1 c12246nS1 = (C12246nS1) this.f46631b;
                if (qu2.f12772a.f19765a instanceof C0199D0) {
                    c12246nS1.cancel(true);
                    return;
                } else {
                    c12246nS1.m32704j(qu2.f12775d.getForegroundInfoAsync());
                    return;
                }
            case 6:
                Av2 av2 = (Av2) this.f46632c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f46631b;
                if (av2.f688q.f19765a instanceof C0199D0) {
                    listenableFuture.cancel(true);
                    return;
                }
                return;
            case 7:
                C3714Xe.m20198a((C5115lf) this.f46632c, (InterfaceC3553Oe) this.f46631b);
                return;
            case 8:
                C3714Xe.m20196a((InterfaceC3553Oe) this.f46632c, (IronSourceError) this.f46631b);
                return;
            case 9:
                C3715Xf.m20219a((WeakReference) this.f46632c, (Function1) this.f46631b);
                return;
            case 10:
                ((C2508a) this.f46632c).m11628b((MotionEvent) this.f46631b);
                return;
            case 11:
                ((C2508a) this.f46632c).m11630b((WebView) this.f46631b);
                return;
            case 12:
                ((C2508a) this.f46632c).m11621a((AppLovinAd) this.f46631b);
                return;
            case 13:
                C5850a3.m27628a((BidTokenCallback) this.f46632c, (Lazy) this.f46631b);
                return;
            case 14:
                ((C2795b) this.f46632c).m14881b((AppLovinNativeAdImpl) this.f46631b);
                return;
            case 15:
                C6259b.m28324a((File) this.f46632c, (String) this.f46631b);
                return;
            case 16:
                ((C2674b) this.f46632c).m13261c((C2586g3) this.f46631b);
                return;
            case 17:
                ((C2675c) this.f46632c).m13266a((C2586g3) this.f46631b);
                return;
            case 18:
                C6199c.m28196a((C6199c) this.f46632c, (InterfaceC0082BE) this.f46631b);
                return;
            case 19:
                Context context = (Context) this.f46632c;
                HandlerC11520iy2 handlerC11520iy2 = (HandlerC11520iy2) this.f46631b;
                Server m5069a = Nx2.m5069a(context, Boolean.FALSE);
                Message message = new Message();
                message.obj = m5069a;
                handlerC11520iy2.sendMessage(message);
                return;
            case 20:
                ((C2683h) this.f46632c).m13391a((Runnable) this.f46631b);
                return;
            case 21:
                C5024h0.m21851a((C5024h0) this.f46632c, (C5216o9) this.f46631b);
                return;
            case 22:
                ((C2593h0) this.f46632c).m12464a((SensorEventListener) this.f46631b);
                return;
            case 23:
                ((InterfaceC7233l0) this.f46631b).mo31124b(((C6828L1) this.f46632c).mo30560j().getShutdownTimeoutMillis());
                return;
            case 24:
                ShutdownHookIntegration shutdownHookIntegration = (ShutdownHookIntegration) this.f46632c;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f46631b;
                shutdownHookIntegration.f47539a.addShutdownHook(shutdownHookIntegration.f47540b);
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
                AbstractC7386b.m31260a("ShutdownHook");
                return;
            case 25:
                ActivityLifecycleIntegration.m30690e((InterfaceC7262p0) this.f46632c, (InterfaceC7262p0) this.f46631b);
                return;
            case 26:
                AnrIntegration anrIntegration = (AnrIntegration) this.f46632c;
                SentryAndroidOptions sentryAndroidOptions2 = (SentryAndroidOptions) this.f46631b;
                C7385a c7385a = anrIntegration.f47666c;
                c7385a.m31259c();
                try {
                    if (!anrIntegration.f47665b) {
                        anrIntegration.m30696c(sentryAndroidOptions2);
                    }
                    c7385a.close();
                    return;
                } catch (Throwable th) {
                    try {
                        c7385a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            case 27:
                ((C6906I) this.f46632c).m30717e((ILogger) this.f46631b);
                return;
            case 28:
                FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f46632c;
                SentryAndroidOptions sentryAndroidOptions3 = (SentryAndroidOptions) this.f46631b;
                C6903G0 c6903g0 = feedbackShakeIntegration.f47693b;
                Application application = feedbackShakeIntegration.f47692a;
                ILogger logger = sentryAndroidOptions3.getLogger();
                synchronized (c6903g0) {
                    c6903g0.f47706f = logger;
                    c6903g0.m30713b(application);
                }
                return;
            default:
                FeedbackShakeIntegration feedbackShakeIntegration2 = (FeedbackShakeIntegration) this.f46632c;
                Activity activity = (Activity) this.f46631b;
                if (!feedbackShakeIntegration2.f47695d || feedbackShakeIntegration2.m30709c(activity) || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                AlertDialogC6913L0 alertDialogC6913L0 = null;
                try {
                    feedbackShakeIntegration2.f47698g.getClass();
                    AlertDialogC6913L0 alertDialogC6913L02 = new AlertDialogC6913L0(activity);
                    try {
                        alertDialogC6913L02.show();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        alertDialogC6913L0 = alertDialogC6913L02;
                        if (alertDialogC6913L0 != null) {
                            feedbackShakeIntegration2.m30710g(alertDialogC6913L0);
                        }
                        feedbackShakeIntegration2.f47694c.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to show feedback dialog on shake.", th);
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC11336hr2(C3696We c3696We, C3463Je c3463Je) {
        this.f46630a = 1;
        this.f46631b = c3696We;
        this.f46632c = c3463Je;
    }

    public /* synthetic */ RunnableC11336hr2(ActivityLifecycleIntegration activityLifecycleIntegration, InterfaceC7262p0 interfaceC7262p0, InterfaceC7262p0 interfaceC7262p02) {
        this.f46630a = 25;
        this.f46632c = interfaceC7262p0;
        this.f46631b = interfaceC7262p02;
    }
}
