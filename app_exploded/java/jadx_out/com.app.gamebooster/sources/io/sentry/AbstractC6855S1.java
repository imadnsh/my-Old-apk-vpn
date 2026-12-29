package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.android.core.C7030x;
import io.sentry.android.core.C7033y0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.backpressure.C7124c;
import io.sentry.backpressure.RunnableC7122a;
import io.sentry.cache.C7132c;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.internal.debugmeta.C7212b;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.internal.modules.C7218c;
import io.sentry.internal.modules.C7220e;
import io.sentry.internal.modules.C7221f;
import io.sentry.internal.modules.InterfaceC7216a;
import io.sentry.profiling.InterfaceC7268a;
import io.sentry.profiling.InterfaceC7269b;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7370i;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7395k;
import io.sentry.util.AbstractC7400p;
import io.sentry.util.C7385a;
import io.sentry.util.C7392h;
import io.sentry.util.thread.C7404b;
import io.sentry.util.thread.C7405c;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import p000.C11569jG0;
import p000.C11753kQ1;
import p000.RunnableC10212ax2;

/* renamed from: io.sentry.S1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC6855S1 {

    /* renamed from: a */
    public static volatile InterfaceC7199i0 f47532a = C7164e1.f48684a;

    /* renamed from: b */
    public static volatile InterfaceC7182h0 f47533b = C7127c1.f48594b;

    /* renamed from: c */
    public static final C6808G1 f47534c = new C6808G1(C6864U2.empty());

    /* renamed from: d */
    public static volatile boolean f47535d = false;

    /* renamed from: e */
    public static final Charset f47536e = Charset.forName(Constants.ENCODING);

    /* renamed from: f */
    public static final long f47537f = System.currentTimeMillis();

    /* renamed from: g */
    public static final C7385a f47538g = new C7385a();

    /* renamed from: a */
    public static C7307w m30598a(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1) {
        return m30601d().mo30570u(enumC7361t2, c11753kQ1);
    }

    /* renamed from: b */
    public static void m30599b() {
        C7385a c7385a = f47538g;
        c7385a.m31259c();
        try {
            InterfaceC7182h0 m30601d = m30601d();
            f47533b = C7127c1.f48594b;
            f47532a.close();
            m30601d.mo30552b(false);
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static void m30600c(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1) {
        m30601d().mo30566q(enumC6824K1, interfaceC6816I1);
    }

    /* renamed from: d */
    public static InterfaceC7182h0 m30601d() {
        InterfaceC7182h0 interfaceC7182h0 = f47533b;
        InterfaceC7182h0 interfaceC7182h02 = f47532a.get();
        if (f47535d) {
            return (interfaceC7182h02 == null || interfaceC7182h02.mo30652p() || !interfaceC7182h0.mo30571v(interfaceC7182h02)) ? interfaceC7182h0 : interfaceC7182h02;
        }
        if (interfaceC7182h02 != null && !interfaceC7182h02.mo30652p()) {
            return interfaceC7182h02;
        }
        InterfaceC7182h0 mo30548D = interfaceC7182h0.mo30548D("getCurrentScopes");
        f47532a.mo31098a(mo30548D);
        return mo30548D;
    }

    /* renamed from: e */
    public static InterfaceC7262p0 m30602e() {
        return (f47535d && AbstractC7395k.f49425a) ? m30601d().mo30562l() : m30601d().mo30553c();
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.Collection] */
    /* renamed from: f */
    public static void m30603f(C7030x c7030x, C7033y0 c7033y0) {
        SentryAndroidOptions sentryAndroidOptions = new SentryAndroidOptions();
        try {
            c7033y0.mo30593a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        C7385a c7385a = f47538g;
        c7385a.m31259c();
        try {
            if (!SentryAndroidOptions.class.getName().equals("io.sentry.android.core.SentryAndroidOptions") && AbstractC7395k.f49425a) {
                throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. ".concat(SentryAndroidOptions.class.getName()));
            }
            if (m30607j(sentryAndroidOptions)) {
                Boolean isGlobalHubMode = sentryAndroidOptions.isGlobalHubMode();
                int i = 1;
                boolean booleanValue = isGlobalHubMode != null ? isGlobalHubMode.booleanValue() : true;
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "GlobalHubMode: '%s'", String.valueOf(booleanValue));
                f47535d = booleanValue;
                if (sentryAndroidOptions.getFatalLogger() instanceof C6878Y0) {
                    sentryAndroidOptions.setFatalLogger(new C6854S0());
                }
                C6808G1 c6808g1 = f47534c;
                int i2 = 0;
                if (AbstractC7386b.m31282w(c6808g1.f47383l, sentryAndroidOptions, m30606i())) {
                    if (m30606i()) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                    }
                    sentryAndroidOptions.activate();
                    m30601d().mo30552b(true);
                    c6808g1.f47383l = sentryAndroidOptions;
                    ?? r2 = c6808g1.f47378g;
                    c6808g1.f47378g = C6808G1.m30453b(sentryAndroidOptions.getMaxBreadcrumbs());
                    Iterator it = r2.iterator();
                    while (it.hasNext()) {
                        c6808g1.mo30481h((C7176g) it.next(), null);
                    }
                    f47533b = new C6828L1(new C6808G1(sentryAndroidOptions), new C6808G1(sentryAndroidOptions), c6808g1, null);
                    if (sentryAndroidOptions.isDebug() && (sentryAndroidOptions.getLogger() instanceof C6878Y0)) {
                        sentryAndroidOptions.setLogger(new C6854S0());
                    }
                    m30605h(sentryAndroidOptions);
                    f47532a.mo31098a(f47533b);
                    m30604g(sentryAndroidOptions);
                    c6808g1.f47392u = new C11569jG0(sentryAndroidOptions);
                    if (sentryAndroidOptions.getExecutorService().isClosed()) {
                        sentryAndroidOptions.setExecutorService(new C7245m2(sentryAndroidOptions));
                    }
                    if (sentryAndroidOptions.getTimerExecutorService().isClosed()) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        sentryAndroidOptions.setTimerExecutorService(new C7245m2(sentryAndroidOptions, 0));
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new RunnableC6848Q1(sentryAndroidOptions, i2));
                    } catch (RejectedExecutionException e) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new RunnableC6850R0(sentryAndroidOptions, i2));
                    } catch (Throwable th2) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to move previous session.", th2);
                    }
                    for (InterfaceC7419x0 interfaceC7419x0 : sentryAndroidOptions.getIntegrations()) {
                        try {
                            interfaceC7419x0.mo30608G(sentryAndroidOptions);
                        } catch (Throwable th3) {
                            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to register the integration " + interfaceC7419x0.getClass().getName(), th3);
                        }
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new RunnableC6848Q1(sentryAndroidOptions, 2));
                    } catch (Throwable th4) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to notify options observers.", th4);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new RunnableC7355s1(sentryAndroidOptions));
                    } catch (Throwable th5) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to finalize previous session.", th5);
                    }
                    try {
                        sentryAndroidOptions.getExecutorService().submit(new RunnableC6848Q1(sentryAndroidOptions, i));
                    } catch (Throwable th6) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th6);
                    }
                    ILogger logger = sentryAndroidOptions.getLogger();
                    EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                    logger.mo30505i(enumC7361t2, "Using openTelemetryMode %s", sentryAndroidOptions.getOpenTelemetryMode());
                    sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "Using span factory %s", sentryAndroidOptions.getSpanFactory().getClass().getName());
                    sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "Using scopes storage %s", f47532a.getClass().getName());
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
                }
            }
            c7385a.close();
        } catch (Throwable th7) {
            try {
                c7385a.close();
            } catch (Throwable th8) {
                th7.addSuppressed(th8);
            }
            throw th7;
        }
    }

    /* renamed from: g */
    public static void m30604g(SentryAndroidOptions sentryAndroidOptions) {
        Iterator it;
        ILogger logger;
        Iterator it2;
        InterfaceC7133d c7132c;
        ILogger logger2 = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.INFO;
        logger2.mo30505i(enumC7361t2, "Initializing SDK with DSN: '%s'", sentryAndroidOptions.getDsn());
        if (sentryAndroidOptions.getOutboxPath() == null) {
            logger2.mo30505i(enumC7361t2, "No outbox dir path is defined in options.", new Object[0]);
        }
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof C7370i)) {
            Charset charset = C7132c.f48600i;
            String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
            int maxCacheItems = sentryAndroidOptions.getMaxCacheItems();
            if (cacheDirPath == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
                c7132c = C7370i.f49370a;
            } else {
                c7132c = new C7132c(sentryAndroidOptions, cacheDirPath, maxCacheItems);
            }
            sentryAndroidOptions.setEnvelopeDiskCache(c7132c);
        }
        String profilingTracesDirPath = sentryAndroidOptions.getProfilingTracesDirPath();
        int i = 1;
        if ((sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            File file = new File(profilingTracesDirPath);
            file.mkdirs();
            try {
                sentryAndroidOptions.getExecutorService().submit(new RunnableC10212ax2(file, i));
            } catch (RejectedExecutionException e) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e);
            }
        }
        InterfaceC7216a modulesLoader = sentryAndroidOptions.getModulesLoader();
        if (!sentryAndroidOptions.isSendModules()) {
            sentryAndroidOptions.setModulesLoader(C7220e.f48820a);
        } else if (modulesLoader instanceof C7220e) {
            sentryAndroidOptions.setModulesLoader(new C7221f(Arrays.asList(new C7218c(sentryAndroidOptions.getLogger()), new C7221f(sentryAndroidOptions.getLogger())), sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof C7212b) {
            sentryAndroidOptions.setDebugMetaLoader(new C7213c(sentryAndroidOptions.getLogger()));
        }
        List<Properties> mo31137h = sentryAndroidOptions.getDebugMetaLoader().mo31137h();
        if (mo31137h != null) {
            if (sentryAndroidOptions.getBundleIds().isEmpty()) {
                Iterator it3 = mo31137h.iterator();
                while (it3.hasNext()) {
                    String property = ((Properties) it3.next()).getProperty("io.sentry.bundle-ids");
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Bundle IDs found: %s", property);
                    if (property != null) {
                        for (String str : property.split(",", -1)) {
                            sentryAndroidOptions.addBundleId(str);
                        }
                    }
                }
            }
            if (sentryAndroidOptions.getProguardUuid() == null) {
                Iterator it4 = mo31137h.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    String property2 = ((Properties) it4.next()).getProperty("io.sentry.ProguardUuids");
                    if (property2 != null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Proguard UUID found: %s", property2);
                        sentryAndroidOptions.setProguardUuid(property2);
                        break;
                    }
                }
            }
            Iterator it5 = mo31137h.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Properties properties = (Properties) it5.next();
                String property3 = properties.getProperty("io.sentry.build-tool");
                if (property3 != null) {
                    String property4 = properties.getProperty("io.sentry.build-tool-version");
                    if (property4 == null) {
                        property4 = "unknown";
                    }
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Build tool found: %s, version %s", property3, property4);
                    C7319r2.m31227d().m31229b(property3, property4);
                }
            }
            for (Properties properties2 : mo31137h) {
                String property5 = properties2.getProperty("io.sentry.distribution.org-slug");
                String property6 = properties2.getProperty("io.sentry.distribution.project-slug");
                String property7 = properties2.getProperty("io.sentry.distribution.auth-token");
                String property8 = properties2.getProperty("io.sentry.distribution.build-configuration");
                String property9 = properties2.getProperty("io.sentry.distribution.install-groups-override");
                if (property5 != null || property6 != null || property7 != null || property8 != null || property9 != null) {
                    C6829L2 distribution = sentryAndroidOptions.getDistribution();
                    if (property5 != null && !property5.isEmpty() && distribution.f47483b.isEmpty()) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Distribution org slug found: %s", property5);
                        distribution.f47483b = property5;
                    }
                    if (property6 != null && !property6.isEmpty() && distribution.f47484c.isEmpty()) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Distribution project slug found: %s", property6);
                        distribution.f47484c = property6;
                    }
                    if (property7 != null && !property7.isEmpty() && distribution.f47482a.isEmpty()) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Distribution org auth token found", new Object[0]);
                        distribution.f47482a = property7;
                    }
                    if (property8 != null && !property8.isEmpty() && distribution.f47485d == null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Distribution build configuration found: %s", property8);
                        distribution.f47485d = property8;
                    }
                    if (property9 != null && !property9.isEmpty() && distribution.f47486e == null) {
                        String[] split = property9.split(",", -1);
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : split) {
                            String trim = str2.trim();
                            if (!trim.isEmpty()) {
                                arrayList.add(trim);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Distribution install groups override found: %s", arrayList);
                            distribution.f47486e = arrayList;
                        }
                    }
                }
            }
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof C7404b) {
            sentryAndroidOptions.setThreadChecker(C7405c.f49439b);
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new C7423y0());
        }
        if (sentryAndroidOptions.isEnableBackpressureHandling() && !AbstractC7395k.f49425a) {
            if (sentryAndroidOptions.getBackpressureMonitor() instanceof C7124c) {
                sentryAndroidOptions.setBackpressureMonitor(new RunnableC7122a(sentryAndroidOptions));
            }
            sentryAndroidOptions.getBackpressureMonitor().start();
        }
        if (!AbstractC7395k.f49425a && sentryAndroidOptions.isContinuousProfilingEnabled() && (sentryAndroidOptions.getContinuousProfiler() instanceof C6866V0)) {
            try {
                AbstractC7386b.m31269j(sentryAndroidOptions);
                logger = sentryAndroidOptions.getLogger();
                sentryAndroidOptions.getProfilingTracesHz();
                sentryAndroidOptions.getExecutorService();
                try {
                    it2 = ServiceLoader.load(InterfaceC7268a.class).iterator();
                } catch (Throwable th) {
                    logger.mo30504f(EnumC7361t2.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", th);
                }
            } catch (Exception e2) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to create default profiling traces directory", e2);
            }
            if ((it2.hasNext() ? it2.next() : null) != null) {
                throw new ClassCastException();
            }
            logger.mo30505i(EnumC7361t2.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", new Object[0]);
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", new Object[0]);
            sentryAndroidOptions.getContinuousProfiler();
        } else {
            sentryAndroidOptions.getContinuousProfiler();
        }
        if (!AbstractC7395k.f49425a && sentryAndroidOptions.isContinuousProfilingEnabled() && (sentryAndroidOptions.getProfilerConverter() instanceof C6882Z0)) {
            ILogger logger3 = f47534c.f47383l.getLogger();
            try {
                it = ServiceLoader.load(InterfaceC7269b.class).iterator();
            } catch (Throwable th2) {
                logger3.mo30504f(EnumC7361t2.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", th2);
            }
            if ((it.hasNext() ? it.next() : null) != null) {
                throw new ClassCastException();
            }
            logger3.mo30505i(EnumC7361t2.DEBUG, "No profile converter provider found, using NoOpProfileConverter", new Object[0]);
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", new Object[0]);
            sentryAndroidOptions.getProfilerConverter();
        } else {
            sentryAndroidOptions.getProfilerConverter();
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Continuous profiler is enabled %s mode: %s", Boolean.valueOf(sentryAndroidOptions.isContinuousProfilingEnabled()), sentryAndroidOptions.getProfileLifecycle());
    }

    /* renamed from: h */
    public static void m30605h(SentryAndroidOptions sentryAndroidOptions) {
        InterfaceC7199i0 c7406v;
        Class m31295c;
        Object newInstance;
        List list;
        C6878Y0 c6878y0 = C6878Y0.f47582a;
        boolean z = AbstractC7395k.f49425a;
        if (!z) {
            if (EnumC6797D2.AUTO.equals(sentryAndroidOptions.getOpenTelemetryMode())) {
                if (C7392h.m31294b("io.sentry.opentelemetry.agent.AgentMarker", c6878y0)) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENT", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(EnumC6797D2.AGENT);
                } else if (C7392h.m31294b("io.sentry.opentelemetry.agent.AgentlessMarker", c6878y0)) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(EnumC6797D2.AGENTLESS);
                } else if (C7392h.m31294b("io.sentry.opentelemetry.agent.AgentlessSpringMarker", c6878y0)) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING", new Object[0]);
                    sentryAndroidOptions.setOpenTelemetryMode(EnumC6797D2.AGENTLESS_SPRING);
                }
            }
        }
        EnumC6797D2 enumC6797D2 = EnumC6797D2.OFF;
        int i = 1;
        if (enumC6797D2 == sentryAndroidOptions.getOpenTelemetryMode()) {
            sentryAndroidOptions.setSpanFactory(new C7229k1(i));
        }
        f47532a.close();
        sentryAndroidOptions.getScopesStorageFactory();
        if (enumC6797D2 == sentryAndroidOptions.getOpenTelemetryMode()) {
            f47532a = new C7406v();
        } else {
            if (!z && C7392h.m31294b("io.sentry.opentelemetry.OtelContextScopesStorage", c6878y0) && (m31295c = C7392h.m31295c(c6878y0, "io.sentry.opentelemetry.OtelContextScopesStorage", true)) != null) {
                try {
                    newInstance = m31295c.getDeclaredConstructor(null).newInstance(null);
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                }
                if (newInstance instanceof InterfaceC7199i0) {
                    c7406v = (InterfaceC7199i0) newInstance;
                    c7406v.getClass();
                    f47532a = c7406v;
                }
            }
            c7406v = new C7406v();
            c7406v.getClass();
            f47532a = c7406v;
        }
        if (AbstractC7395k.f49425a) {
            return;
        }
        EnumC6797D2 openTelemetryMode = sentryAndroidOptions.getOpenTelemetryMode();
        if (EnumC6797D2.OFF.equals(openTelemetryMode)) {
            list = Collections.EMPTY_LIST;
        } else {
            ConcurrentHashMap concurrentHashMap = AbstractC7400p.f49433a;
            ArrayList arrayList = new ArrayList();
            EnumC6797D2 enumC6797D22 = EnumC6797D2.AGENT;
            if (enumC6797D22 == openTelemetryMode || EnumC6797D2.AGENTLESS_SPRING == openTelemetryMode) {
                arrayList.add("auto.http.spring_jakarta.webmvc");
                arrayList.add("auto.http.spring.webmvc");
                arrayList.add("auto.http.spring7.webmvc");
                arrayList.add("auto.spring_jakarta.webflux");
                arrayList.add("auto.spring.webflux");
                arrayList.add("auto.spring7.webflux");
                arrayList.add("auto.db.jdbc");
                arrayList.add("auto.http.spring_jakarta.webclient");
                arrayList.add("auto.http.spring.webclient");
                arrayList.add("auto.http.spring7.webclient");
                arrayList.add("auto.http.spring_jakarta.restclient");
                arrayList.add("auto.http.spring.restclient");
                arrayList.add("auto.http.spring7.restclient");
                arrayList.add("auto.http.spring_jakarta.resttemplate");
                arrayList.add("auto.http.spring.resttemplate");
                arrayList.add("auto.http.spring7.resttemplate");
                arrayList.add("auto.http.openfeign");
                arrayList.add("auto.http.ktor-client");
                arrayList.add("auto.queue.spring_jakarta.kafka.producer");
                arrayList.add("auto.queue.spring_jakarta.kafka.consumer");
                arrayList.add("auto.queue.kafka.producer");
                arrayList.add("auto.queue.kafka.consumer");
            }
            if (enumC6797D22 == openTelemetryMode) {
                arrayList.add("auto.graphql.graphql");
                arrayList.add("auto.graphql.graphql22");
            }
            list = arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sentryAndroidOptions.addIgnoredSpanOrigin((String) it.next());
        }
    }

    /* renamed from: i */
    public static boolean m30606i() {
        return m30601d().isEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018a A[LOOP:0: B:38:0x0184->B:40:0x018a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e0 A[LOOP:1: B:48:0x01da->B:50:0x01e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fc A[LOOP:2: B:53:0x01f6->B:55:0x01fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x025d A[LOOP:4: B:80:0x0257->B:82:0x025d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0281 A[LOOP:5: B:85:0x027b->B:87:0x0281, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f7  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m30607j(io.sentry.android.core.SentryAndroidOptions r11) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.AbstractC6855S1.m30607j(io.sentry.android.core.SentryAndroidOptions):boolean");
    }
}
