package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.safedk.android.utils.Logger;
import io.sentry.C6871W1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.ViewTreeObserverOnDrawListenerC7114x;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ru2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f13456a = 0;

    /* renamed from: b */
    public final Object f13457b;

    /* renamed from: c */
    public final Object f13458c;

    /* renamed from: d */
    public Object f13459d;

    /* renamed from: e */
    public Object f13460e;

    /* renamed from: f */
    public final Object f13461f;

    public /* synthetic */ Ru2(C13681wB2 c13681wB2, Activity activity, String str, String str2, Map map) {
        this.f13457b = c13681wB2;
        this.f13458c = activity;
        this.f13459d = str;
        this.f13460e = str2;
        this.f13461f = map;
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m6499xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13456a) {
            case 0:
                try {
                    if (!(((C12246nS1) this.f13457b).f19765a instanceof C0199D0)) {
                        String uuid = ((UUID) this.f13458c).toString();
                        C12655pv2 m34478l = ((C13144sv2) ((Su2) this.f13461f).f14228c).m34478l(uuid);
                        if (m34478l == null || m34478l.f55188b.m7782a()) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        ((C12971rs1) ((Su2) this.f13461f).f14227b).m33987h(uuid, (C13574vc0) this.f13459d);
                        ((Context) this.f13460e).startService(F42.m2079b((Context) this.f13460e, Xo2.m8272a(m34478l), (C13574vc0) this.f13459d));
                    }
                    ((C12246nS1) this.f13457b).m32702h(null);
                    return;
                } catch (Throwable th) {
                    ((C12246nS1) this.f13457b).m32703i(th);
                    return;
                }
            case 1:
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f13457b;
                if (!((AtomicBoolean) this.f13461f).get()) {
                    if (sentryAndroidOptions.getSessionReplay().f47609o) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                        return;
                    }
                    return;
                }
                try {
                    if (sentryAndroidOptions.getSessionReplay().f47609o) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing a frame.", new Object[0]);
                    }
                    ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) this.f13459d;
                    if (viewTreeObserverOnDrawListenerC7114x != null) {
                        viewTreeObserverOnDrawListenerC7114x.m30954b();
                    }
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to capture a frame", th2);
                }
                if (sentryAndroidOptions.getSessionReplay().f47609o) {
                    ILogger logger = sentryAndroidOptions.getLogger();
                    EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                    StringBuilder sb = new StringBuilder("Posting the capture runnable again, frame rate is ");
                    C7115y c7115y = (C7115y) this.f13460e;
                    logger.mo30505i(enumC7361t2, AbstractC0804Lz.m4590g(c7115y != null ? c7115y.f48571e : 1, " fps.", sb), new Object[0]);
                }
                if (((Handler) ((C6871W1) this.f13458c).f47566b).postDelayed(this, 1000 / (((C7115y) this.f13460e) != null ? r4.f48571e : 1))) {
                    return;
                }
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
                return;
            default:
                ((C13681wB2) this.f13457b).f59584g.m2560d();
                m6499xcc933c3a((Activity) this.f13458c, Xo2.m8274c((String) this.f13459d, (String) this.f13460e, (Map) this.f13461f), 0);
                return;
        }
    }

    public Ru2(SentryAndroidOptions sentryAndroidOptions, C6871W1 c6871w1) {
        AbstractC10379bz0.m10865q(c6871w1, "mainLooperHandler");
        this.f13457b = sentryAndroidOptions;
        this.f13458c = c6871w1;
        this.f13461f = new AtomicBoolean(true);
    }

    public Ru2(Su2 su2, C12246nS1 c12246nS1, UUID uuid, C13574vc0 c13574vc0, Context context) {
        this.f13461f = su2;
        this.f13457b = c12246nS1;
        this.f13458c = uuid;
        this.f13459d = c13574vc0;
        this.f13460e = context;
    }
}
