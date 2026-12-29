package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Process;
import io.sentry.C6787B0;
import io.sentry.EnumC6797D2;
import io.sentry.EnumC6824K1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6851R1;
import io.sentry.android.core.anr.AbstractC6940e;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import io.sentry.util.C7391g;
import io.sentry.util.C7392h;
import java.io.File;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import p000.C0983Ok;

/* renamed from: io.sentry.android.core.y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7033y0 implements InterfaceC6851R1 {

    /* renamed from: a */
    public final /* synthetic */ C6926T f48286a;

    /* renamed from: b */
    public final /* synthetic */ Context f48287b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC6851R1 f48288c;

    public /* synthetic */ C7033y0(Context context, InterfaceC6851R1 interfaceC6851R1, C6926T c6926t) {
        this.f48286a = c6926t;
        this.f48287b = context;
        this.f48288c = interfaceC6851R1;
    }

    @Override // io.sentry.InterfaceC6851R1
    /* renamed from: a */
    public final void mo30593a(SentryAndroidOptions sentryAndroidOptions) {
        C6926T c6926t = this.f48286a;
        Context context = this.f48287b;
        InterfaceC6851R1 interfaceC6851R1 = this.f48288c;
        boolean m31293a = C7392h.m31293a(sentryAndroidOptions, "timber.log.Timber");
        boolean z = C7392h.m31293a(sentryAndroidOptions, "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks") && C7392h.m31293a(sentryAndroidOptions, "io.sentry.android.fragment.FragmentLifecycleIntegration");
        boolean z2 = m31293a && C7392h.m31293a(sentryAndroidOptions, "io.sentry.android.timber.SentryTimberIntegration");
        boolean m31293a2 = C7392h.m31293a(sentryAndroidOptions, "io.sentry.android.replay.ReplayIntegration");
        boolean m31293a3 = C7392h.m31293a(sentryAndroidOptions, "io.sentry.android.distribution.DistributionIntegration");
        C6926T c6926t2 = new C6926T((ILogger) c6926t);
        boolean z3 = z;
        C7392h c7392h = new C7392h();
        C6926T c6926t3 = new C6926T(3);
        C0983Ok c0983Ok = new C0983Ok();
        c0983Ok.f11082c = new ConcurrentHashMap();
        c0983Ok.f11083d = new WeakHashMap();
        c0983Ok.f11085f = new C7385a();
        c0983Ok.f11086g = new C7390f(new C7391g(c7392h, sentryAndroidOptions.getLogger()));
        c0983Ok.f11080a = new C7390f(new C6787B0(6));
        c0983Ok.f11081b = sentryAndroidOptions;
        c0983Ok.f11084e = c6926t3;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        sentryAndroidOptions.setLogger(c6926t);
        sentryAndroidOptions.setFatalLogger(new C7030x());
        sentryAndroidOptions.setDefaultScopeType(EnumC6824K1.CURRENT);
        sentryAndroidOptions.setOpenTelemetryMode(EnumC6797D2.OFF);
        sentryAndroidOptions.setDateProvider(new C6891A0());
        sentryAndroidOptions.getLogs().f47490b = new C7030x();
        sentryAndroidOptions.getMetrics().f47497b = new C7030x();
        sentryAndroidOptions.setFlushTimeoutMillis(4000L);
        sentryAndroidOptions.setFrameMetricsCollector(new C6992p(applicationContext, c6926t, c6926t2));
        AbstractC6925S.m30747d(applicationContext, c6926t2, sentryAndroidOptions);
        sentryAndroidOptions.setCacheDirPath(new File(applicationContext.getCacheDir(), "sentry").getAbsolutePath());
        AbstractC6940e.f47900a.set(true);
        PackageInfo m30758o = AbstractC6925S.m30758o(applicationContext, c6926t2);
        if (m30758o != null) {
            if (sentryAndroidOptions.getRelease() == null) {
                sentryAndroidOptions.setRelease(m30758o.packageName + "@" + m30758o.versionName + "+" + AbstractC6925S.m30759p(m30758o, c6926t2));
            }
            String str = m30758o.packageName;
            if (str != null && !str.startsWith("android.")) {
                sentryAndroidOptions.addInAppInclude(str);
            }
        }
        if (sentryAndroidOptions.getDistinctId() == null) {
            try {
                sentryAndroidOptions.setDistinctId(AbstractC6951e0.m30807a(applicationContext));
            } catch (RuntimeException e) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Could not generate distinct Id.", e);
            }
        }
        C6906I c6906i = C6906I.f47714e;
        if (c6906i.f47716b == null) {
            C7385a c7385a = c6906i.f47715a;
            c7385a.m31259c();
            try {
                c6906i.m30718g(sentryAndroidOptions.getLogger());
                c7385a.close();
            } finally {
            }
        }
        sentryAndroidOptions.activate();
        AbstractC7020s.m30877b(context, sentryAndroidOptions, c6926t2, c7392h, c0983Ok, z3, z2, m31293a2, m31293a3);
        try {
            interfaceC6851R1.mo30593a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        C7013g m30851c = C7013g.m30851c();
        if (sentryAndroidOptions.isEnablePerformanceV2()) {
            C7014h c7014h = m30851c.f48173d;
            if (c7014h.f48196c == 0) {
                c7014h.m30865f(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            m30851c.m30858h((Application) context.getApplicationContext());
        }
        C7014h c7014h2 = m30851c.f48174e;
        if (c7014h2.f48196c == 0) {
            c7014h2.m30865f(AbstractC7035z0.f48290a);
        }
        AbstractC7020s.m30876a(sentryAndroidOptions, context, c6926t2, c7392h, c0983Ok, m31293a2);
        AbstractC7035z0.m30893a(sentryAndroidOptions, z3, z2);
    }
}
