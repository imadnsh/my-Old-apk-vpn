package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.sentry.C6844P1;
import io.sentry.C6854S0;
import io.sentry.C6858T0;
import io.sentry.C6862U0;
import io.sentry.C6866V0;
import io.sentry.C6871W1;
import io.sentry.C6887a1;
import io.sentry.C7200i1;
import io.sentry.C7252n1;
import io.sentry.C7311q;
import io.sentry.C7358t;
import io.sentry.C7414w;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6784A1;
import io.sentry.InterfaceC7256o;
import io.sentry.InterfaceC7354s0;
import io.sentry.android.core.EnvelopeFileObserverIntegration;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.cache.C6947b;
import io.sentry.android.core.internal.gestures.C6960a;
import io.sentry.android.core.internal.util.C6978b;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.distribution.DistributionIntegration;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.C7049c;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.cache.C7134e;
import io.sentry.cache.C7136g;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.internal.debugmeta.C7212b;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.internal.modules.C7220e;
import io.sentry.internal.modules.C7221f;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7370i;
import io.sentry.transport.C7372k;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import io.sentry.util.C7392h;
import io.sentry.util.thread.C7404b;
import java.util.ArrayList;
import p000.C0983Ok;

/* renamed from: io.sentry.android.core.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC7020s {
    /* renamed from: a */
    public static void m30876a(SentryAndroidOptions sentryAndroidOptions, Context context, C6926T c6926t, C7392h c7392h, C0983Ok c0983Ok, boolean z) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof C7370i)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new C6947b(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof C6862U0) {
            sentryAndroidOptions.setConnectionStatusProvider(new C6978b(context, c6926t, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new C7136g(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new C7134e(sentryAndroidOptions));
            PackageInfo m30758o = AbstractC6925S.m30758o(context, c6926t);
            if (m30758o != null) {
                long j = m30758o.lastUpdateTime;
                if (j > 0) {
                    sentryAndroidOptions.addOptionsObserver(new C7027v0(sentryAndroidOptions, j));
                }
            }
        }
        sentryAndroidOptions.addEventProcessor(new C7311q(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C6928V(context, c6926t, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C7025u0(sentryAndroidOptions, c0983Ok));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, c6926t, z));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C6912L(context, c6926t, sentryAndroidOptions));
        if (sentryAndroidOptions.getTransportGate() instanceof C7372k) {
            sentryAndroidOptions.setTransportGate(new C6890A(sentryAndroidOptions));
        }
        C7013g m30851c = C7013g.m30851c();
        sentryAndroidOptions.setAppStartExtender(m30851c.f48193x);
        if (sentryAndroidOptions.getModulesLoader() instanceof C7220e) {
            sentryAndroidOptions.setModulesLoader(new C7221f(context, sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof C7212b) {
            sentryAndroidOptions.setDebugMetaLoader(new C7213c(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getVersionDetector() instanceof C7252n1) {
            sentryAndroidOptions.setVersionDetector(new C7414w(sentryAndroidOptions, 0));
        }
        C7390f c7390f = new C7390f(new C7016q(c7392h, sentryAndroidOptions));
        boolean m31293a = C7392h.m31293a(sentryAndroidOptions, "androidx.compose.ui.node.Owner");
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new C6960a(c7390f));
            if (m31293a && C7392h.m31293a(sentryAndroidOptions, "io.sentry.compose.gestures.ComposeGestureTargetLocator")) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && m31293a && C7392h.m31293a(sentryAndroidOptions, "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter")) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof C7404b) {
            sentryAndroidOptions.setThreadChecker(C6981e.f48074a);
        }
        if (sentryAndroidOptions.getSocketTagger() instanceof C7200i1) {
            sentryAndroidOptions.setSocketTagger(C7030x.f48267a);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new C7003o());
            ILogger logger = sentryAndroidOptions.getLogger();
            C6993j c6993j = new C6993j();
            c6993j.f48121a = 0L;
            c6993j.f48122b = 0L;
            c6993j.f48123c = 1L;
            c6993j.f48124d = false;
            AbstractC7386b.m31279t(logger, "Logger is required.");
            sentryAndroidOptions.addPerformanceCollector(c6993j);
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                C6992p frameMetricsCollector = sentryAndroidOptions.getFrameMetricsCollector();
                AbstractC7386b.m31279t(frameMetricsCollector, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.addPerformanceCollector(new C6919O0(sentryAndroidOptions, frameMetricsCollector));
            }
        }
        if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof C6858T0) {
            sentryAndroidOptions.setCompositePerformanceCollector(new C7358t(sentryAndroidOptions));
        }
        if (z && (sentryAndroidOptions.getReplayController().getF48340m() instanceof C6887a1)) {
            InterfaceC6784A1 replayController = sentryAndroidOptions.getReplayController();
            C7049c c7049c = new C7049c();
            sentryAndroidOptions.setBeforeBreadcrumb(new C6871W1(c7049c, sentryAndroidOptions.getBeforeBreadcrumb()));
            replayController.mo30435h(c7049c);
        }
        C7385a c7385a = C7013g.f48167A;
        c7385a.m31259c();
        try {
            InterfaceC7354s0 interfaceC7354s0 = m30851c.f48178i;
            C6958i c6958i = m30851c.f48179j;
            m30851c.f48178i = null;
            m30851c.f48179j = null;
            c7385a.close();
            InterfaceC7256o compositePerformanceCollector = sentryAndroidOptions.getCompositePerformanceCollector();
            InterfaceC7354s0 interfaceC7354s02 = C6854S0.f47531e;
            if (sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.getProfilesSampleRate() != null) {
                sentryAndroidOptions.setContinuousProfiler(C6866V0.f47563a);
                if (!sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Transaction-based profiling (profilesSampleRate/profilesSampler) is disabled because enableLegacyProfiling is false. Transaction-based profiling always uses the legacy profiler and is not supported by Perfetto. No profiling data will be collected. Use profileSessionSampleRate for continuous profiling instead.", new Object[0]);
                    sentryAndroidOptions.setTransactionProfiler(interfaceC7354s02);
                    if (interfaceC7354s0 != null) {
                        interfaceC7354s0.close();
                    }
                    if (c6958i != null) {
                        c6958i.mo30622b(true);
                        return;
                    }
                    return;
                }
                if (c6958i != null) {
                    c6958i.mo30622b(true);
                }
                if (interfaceC7354s0 != null) {
                    sentryAndroidOptions.setTransactionProfiler(interfaceC7354s0);
                    return;
                }
                C6992p frameMetricsCollector2 = sentryAndroidOptions.getFrameMetricsCollector();
                AbstractC7386b.m31279t(frameMetricsCollector2, "options.getFrameMetricsCollector is required");
                sentryAndroidOptions.setTransactionProfiler(new C7032y(context, c6926t, frameMetricsCollector2, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), new C7016q(sentryAndroidOptions, 4)));
                return;
            }
            sentryAndroidOptions.setTransactionProfiler(interfaceC7354s02);
            if (interfaceC7354s0 != null) {
                interfaceC7354s0.close();
            }
            if (c6958i != null) {
                sentryAndroidOptions.setContinuousProfiler(c6958i);
                C7307w c7307w = c6958i.f47965o;
                if (!c6958i.f47959i || c7307w.equals(C7307w.f49159b)) {
                    return;
                }
                compositePerformanceCollector.mo30615f(c7307w.m31222a());
                return;
            }
            C6992p frameMetricsCollector3 = sentryAndroidOptions.getFrameMetricsCollector();
            AbstractC7386b.m31279t(frameMetricsCollector3, "options.getFrameMetricsCollector is required");
            if (Build.VERSION.SDK_INT < 35) {
                if (sentryAndroidOptions.isEnableLegacyProfiling()) {
                    sentryAndroidOptions.setContinuousProfiler(new C6958i(c6926t, frameMetricsCollector3, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), new C7016q(sentryAndroidOptions, 1)));
                    return;
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "enableLegacyProfiling is disabled and device is below API 35. No profiling data will be collected.", new Object[0]);
                    return;
                }
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            sentryAndroidOptions.setContinuousProfiler(new C7017q0(sentryAndroidOptions.getLogger(), frameMetricsCollector3, new C7016q(sentryAndroidOptions, 0), new C7018r(context, sentryAndroidOptions)));
            AbstractC7386b.m31260a("PerfettoContinuousProfiling");
        } finally {
        }
    }

    /* renamed from: b */
    public static void m30877b(Context context, SentryAndroidOptions sentryAndroidOptions, C6926T c6926t, C7392h c7392h, C0983Ok c0983Ok, boolean z, boolean z2, boolean z3, boolean z4) {
        C7390f c7390f = new C7390f(new C7016q(sentryAndroidOptions, 2));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C6844P1(new C7016q(sentryAndroidOptions, 3), 0), c7390f));
        sentryAndroidOptions.addIntegration(new NdkIntegration(C7392h.m31295c(sentryAndroidOptions.getLogger(), "io.sentry.android.ndk.SentryNdk", true)));
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            sentryAndroidOptions.addIntegration(new TombstoneIntegration(context));
        }
        sentryAndroidOptions.addIntegration(new EnvelopeFileObserverIntegration.OutboxEnvelopeFileObserverIntegration(0));
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C6844P1(new C7016q(sentryAndroidOptions, 3), 1), c7390f));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(i >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context));
        sentryAndroidOptions.addIntegration(new AnrProfilingIntegration());
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, c6926t, c0983Ok));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application));
            sentryAndroidOptions.addIntegration(new FeedbackShakeIntegration(application));
            if (z) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z2) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, c6926t));
        if (z3) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context);
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
        if (z4) {
            DistributionIntegration distributionIntegration = new DistributionIntegration(context);
            sentryAndroidOptions.setDistributionController(distributionIntegration);
            sentryAndroidOptions.addIntegration(distributionIntegration);
        }
        sentryAndroidOptions.getFeedbackOptions().getClass();
    }
}
