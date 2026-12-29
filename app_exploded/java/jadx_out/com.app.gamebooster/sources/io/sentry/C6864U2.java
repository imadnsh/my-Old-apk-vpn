package io.sentry;

import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.sentry.android.core.internal.gestures.C6960a;
import io.sentry.backpressure.InterfaceC7123b;
import io.sentry.cache.C7136g;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.hints.C7195j;
import io.sentry.internal.debugmeta.C7212b;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.internal.debugmeta.InterfaceC7211a;
import io.sentry.internal.modules.C7220e;
import io.sentry.internal.modules.InterfaceC7216a;
import io.sentry.protocol.C7305u;
import io.sentry.transport.C7370i;
import io.sentry.transport.C7372k;
import io.sentry.transport.InterfaceC7369h;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7401q;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import io.sentry.util.thread.InterfaceC7403a;
import java.io.File;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: io.sentry.U2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C6864U2 {
    static final EnumC7361t2 DEFAULT_DIAGNOSTIC_LEVEL = EnumC7361t2.DEBUG;
    private static final String DEFAULT_ENVIRONMENT = "production";
    public static final String DEFAULT_PROPAGATION_TARGETS = ".*";
    public static final long MAX_EVENT_SIZE_BYTES = 1048576;
    private InterfaceC6846Q appStartExtender;
    private boolean attachServerName;
    private boolean attachStacktrace;
    private boolean attachThreads;
    private InterfaceC7123b backpressureMonitor;
    private InterfaceC6805F2 beforeBreadcrumb;
    private InterfaceC6809G2 beforeEnvelopeCallback;
    private InterfaceC6813H2 beforeSend;
    private InterfaceC6813H2 beforeSendFeedback;
    private InterfaceC6817I2 beforeSendReplay;
    private InterfaceC6821J2 beforeSendTransaction;
    private String cacheDirPath;
    private boolean captureOpenTelemetryEvents;
    InterfaceC7151f clientReportRecorder;
    private InterfaceC7256o compositePerformanceCollector;
    private InterfaceC6861U connectionStatusProvider;
    private int connectionTimeoutMillis;
    private final List<String> contextTags;
    private InterfaceC6865V continuousProfiler;
    private C6825K2 cron;
    private final C7390f dateProvider;
    private long deadlineTimeout;
    private boolean debug;
    private InterfaceC7211a debugMetaLoader;
    private EnumC6824K1 defaultScopeType;
    private final List<String> defaultTracePropagationTargets;
    private EnumC7361t2 diagnosticLevel;
    private String dist;
    private String distinctId;
    private C6829L2 distribution;
    private InterfaceC6869W distributionController;
    private String dsn;
    private String dsnHash;
    private boolean enableAppStartProfiling;
    private boolean enableAutoSessionTracking;
    private boolean enableBackpressureHandling;
    private boolean enableCacheTracing;
    private boolean enableDatabaseTransactionTracing;
    private boolean enableDeduplication;
    private boolean enableEventSizeLimiting;
    private boolean enableExternalConfiguration;
    private boolean enableLegacyProfiling;
    private boolean enablePrettySerializationOutput;
    private boolean enableQueueTracing;
    private boolean enableScopePersistence;
    private boolean enableScreenTracking;
    private boolean enableShutdownHook;
    private boolean enableSpotlight;
    private boolean enableTimeToFullDisplayTracing;
    private boolean enableUncaughtExceptionHandler;
    private boolean enableUserInteractionBreadcrumbs;
    private boolean enableUserInteractionTracing;
    private boolean enabled;
    private InterfaceC7133d envelopeDiskCache;
    private final C7390f envelopeReader;
    private String environment;
    private InterfaceC7233l0 executorService;
    private final C6806G experimental;
    private ILogger fatalLogger;
    private C7259o2 feedbackOptions;
    private boolean forceInit;
    private C6822K fullyDisplayedReporter;
    private final List<C6960a> gestureTargetLocators;
    private Boolean globalHubMode;
    private Long idleTimeout;
    private List<C6818J> ignoredCheckIns;
    private List<C6818J> ignoredSpanOrigins;
    private List<C6818J> ignoredTransactions;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private EnumC7407v0 initPriority;
    private EnumC7415w0 instrumenter;
    private volatile C7260o3 internalTracesSampler;
    protected final C7385a lock;
    private ILogger logger;
    private C6833M2 logs;
    private long maxAttachmentSize;
    private int maxBreadcrumbs;
    private int maxCacheItems;
    private int maxDepth;
    private int maxFeatureFlags;
    private int maxQueueSize;
    private EnumC6856S2 maxRequestBodySize;
    private int maxSpans;
    private long maxTraceFileSize;
    private C6837N2 metrics;
    private InterfaceC7216a modulesLoader;
    private final List<InterfaceC7177g0> observers;
    private InterfaceC6841O2 onDiscard;
    private InterfaceC6845P2 onOversizedEvent;
    private EnumC6797D2 openTelemetryMode;
    private final List<InterfaceC6886a0> optionsObservers;
    private String orgId;
    private final C7390f parsedDsn;
    private final List<InterfaceC7118b0> performanceCollectors;
    private boolean printUncaughtStackTrace;
    private EnumC7416w1 profileLifecycle;
    private Double profileSessionSampleRate;
    private InterfaceC7163e0 profilerConverter;
    private Double profilesSampleRate;
    private InterfaceC6849Q2 profilesSampler;
    private String profilingTracesDirPath;
    private int profilingTracesHz;
    private String proguardUuid;
    private boolean propagateTraceparent;
    private C6852R2 proxy;
    private int readTimeoutMillis;
    private String release;
    private InterfaceC6784A1 replayController;
    private Double sampleRate;
    private InterfaceC7223j0 scopesStorageFactory;
    private C7305u sdkVersion;
    private boolean sendClientReports;
    private boolean sendDefaultPii;
    private boolean sendModules;
    private String sentryClientName;
    private final C7390f serializer;
    private String serverName;
    private C6880Y2 sessionReplay;
    private long sessionTrackingIntervalMillis;
    private InterfaceC7257o0 socketTagger;
    private InterfaceC7312q0 spanFactory;
    private String spotlightConnectionUrl;
    private final AtomicBoolean spotlightIntegrationLoaded;
    private SSLSocketFactory sslSocketFactory;
    private boolean startProfilerOnAppStart;
    private boolean strictTraceContinuation;
    private final Map<String, String> tags;
    private InterfaceC7403a threadChecker;
    private InterfaceC7233l0 timerExecutorService;
    private boolean traceOptionsRequests;
    private List<String> tracePropagationTargets;
    private boolean traceSampling;
    private Double tracesSampleRate;
    private InterfaceC6860T2 tracesSampler;
    private InterfaceC7354s0 transactionProfiler;
    private InterfaceC7359t0 transportFactory;
    private InterfaceC7369h transportGate;
    private InterfaceC7382u0 versionDetector;
    private final List<Object> viewHierarchyExporters;
    private final List<InterfaceC6802F> eventProcessors = new CopyOnWriteArrayList();
    private final Set<Class<? extends Throwable>> ignoredExceptionsForType = new CopyOnWriteArraySet();
    private List<C6818J> ignoredErrors = null;
    private final List<InterfaceC7419x0> integrations = new CopyOnWriteArrayList();
    private final Set<String> bundleIds = new CopyOnWriteArraySet();
    private long shutdownTimeoutMillis = 2000;
    private long flushTimeoutMillis = C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
    private long sessionFlushTimeoutMillis = C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6864U2(boolean r10) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C6864U2.<init>(boolean):void");
    }

    /* renamed from: a */
    public static /* synthetic */ C6790C m30619a(C6864U2 c6864u2) {
        return new C6790C(c6864u2.dsn);
    }

    /* renamed from: b */
    public static /* synthetic */ C6794D m30620b(C6864U2 c6864u2) {
        return new C6794D((InterfaceC7251n0) c6864u2.serializer.m31291a());
    }

    public static C6864U2 empty() {
        return new C6864U2(true);
    }

    public void activate() {
        if (this.executorService instanceof C7178g1) {
            this.executorService = new C7245m2(this);
        }
        if (this.timerExecutorService instanceof C7178g1) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.timerExecutorService = new C7245m2(this, 0);
        }
        if (this.spotlightIntegrationLoaded.compareAndSet(false, true)) {
            try {
                this.integrations.add((InterfaceC7419x0) Class.forName("io.sentry.spotlight.SpotlightIntegration").getConstructor(null).newInstance(null));
            } catch (Throwable unused) {
            }
        }
    }

    public void addBundleId(String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            this.bundleIds.add(trim);
        }
    }

    public void addContextTag(String str) {
        this.contextTags.add(str);
    }

    public void addEventProcessor(InterfaceC6802F interfaceC6802F) {
        this.eventProcessors.add(interfaceC6802F);
    }

    public void addIgnoredCheckIn(String str) {
        if (this.ignoredCheckIns == null) {
            this.ignoredCheckIns = new ArrayList();
        }
        this.ignoredCheckIns.add(new C6818J(str));
    }

    public void addIgnoredError(String str) {
        if (this.ignoredErrors == null) {
            this.ignoredErrors = new ArrayList();
        }
        this.ignoredErrors.add(new C6818J(str));
    }

    public void addIgnoredExceptionForType(Class<? extends Throwable> cls) {
        this.ignoredExceptionsForType.add(cls);
    }

    public void addIgnoredSpanOrigin(String str) {
        if (this.ignoredSpanOrigins == null) {
            this.ignoredSpanOrigins = new ArrayList();
        }
        this.ignoredSpanOrigins.add(new C6818J(str));
    }

    public void addIgnoredTransaction(String str) {
        if (this.ignoredTransactions == null) {
            this.ignoredTransactions = new ArrayList();
        }
        this.ignoredTransactions.add(new C6818J(str));
    }

    public void addInAppExclude(String str) {
        this.inAppExcludes.add(str);
    }

    public void addInAppInclude(String str) {
        this.inAppIncludes.add(str);
    }

    public void addIntegration(InterfaceC7419x0 interfaceC7419x0) {
        this.integrations.add(interfaceC7419x0);
    }

    public void addOptionsObserver(InterfaceC6886a0 interfaceC6886a0) {
        this.optionsObservers.add(interfaceC6886a0);
    }

    public void addPerformanceCollector(InterfaceC7118b0 interfaceC7118b0) {
        this.performanceCollectors.add(interfaceC7118b0);
    }

    public void addScopeObserver(InterfaceC7177g0 interfaceC7177g0) {
        this.observers.add(interfaceC7177g0);
    }

    public boolean containsIgnoredExceptionForType(Throwable th) {
        return this.ignoredExceptionsForType.contains(th.getClass());
    }

    public C7136g findPersistingScopeObserver() {
        for (InterfaceC7177g0 interfaceC7177g0 : this.observers) {
            if (interfaceC7177g0 instanceof C7136g) {
                return (C7136g) interfaceC7177g0;
            }
        }
        return null;
    }

    public InterfaceC6846Q getAppStartExtender() {
        return this.appStartExtender;
    }

    public InterfaceC7123b getBackpressureMonitor() {
        return this.backpressureMonitor;
    }

    public InterfaceC6805F2 getBeforeBreadcrumb() {
        return this.beforeBreadcrumb;
    }

    public InterfaceC6809G2 getBeforeEnvelopeCallback() {
        return null;
    }

    public InterfaceC6813H2 getBeforeSend() {
        return this.beforeSend;
    }

    public InterfaceC6813H2 getBeforeSendFeedback() {
        return this.beforeSendFeedback;
    }

    public InterfaceC6817I2 getBeforeSendReplay() {
        return null;
    }

    public InterfaceC6821J2 getBeforeSendTransaction() {
        return null;
    }

    public Set<String> getBundleIds() {
        return this.bundleIds;
    }

    public String getCacheDirPath() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.dsnHash != null ? new File(this.cacheDirPath, this.dsnHash).getAbsolutePath() : this.cacheDirPath;
    }

    public String getCacheDirPathWithoutDsn() {
        String str = this.cacheDirPath;
        if (str == null || str.isEmpty()) {
            return null;
        }
        return this.cacheDirPath;
    }

    public InterfaceC7151f getClientReportRecorder() {
        return this.clientReportRecorder;
    }

    public InterfaceC7256o getCompositePerformanceCollector() {
        return this.compositePerformanceCollector;
    }

    public InterfaceC6861U getConnectionStatusProvider() {
        return this.connectionStatusProvider;
    }

    public int getConnectionTimeoutMillis() {
        return this.connectionTimeoutMillis;
    }

    public List<String> getContextTags() {
        return this.contextTags;
    }

    public InterfaceC6865V getContinuousProfiler() {
        return this.continuousProfiler;
    }

    public C6825K2 getCron() {
        return this.cron;
    }

    public InterfaceC7128c2 getDateProvider() {
        return (InterfaceC7128c2) this.dateProvider.m31291a();
    }

    public long getDeadlineTimeout() {
        return this.deadlineTimeout;
    }

    public InterfaceC7211a getDebugMetaLoader() {
        return this.debugMetaLoader;
    }

    public EnumC6824K1 getDefaultScopeType() {
        return this.defaultScopeType;
    }

    public EnumC7361t2 getDiagnosticLevel() {
        return this.diagnosticLevel;
    }

    public String getDist() {
        return this.dist;
    }

    public String getDistinctId() {
        return this.distinctId;
    }

    public C6829L2 getDistribution() {
        return this.distribution;
    }

    public InterfaceC6869W getDistributionController() {
        return this.distributionController;
    }

    public String getDsn() {
        return this.dsn;
    }

    public String getEffectiveOrgId() {
        String str = this.orgId;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                return trim;
            }
        }
        try {
            return retrieveParsedDsn().f47356d;
        } catch (Throwable unused) {
            return null;
        }
    }

    public InterfaceC7133d getEnvelopeDiskCache() {
        return this.envelopeDiskCache;
    }

    public InterfaceC6873X getEnvelopeReader() {
        return (InterfaceC6873X) this.envelopeReader.m31291a();
    }

    public String getEnvironment() {
        String str = this.environment;
        return str != null ? str : "production";
    }

    public List<InterfaceC6802F> getEventProcessors() {
        return this.eventProcessors;
    }

    public InterfaceC7233l0 getExecutorService() {
        return this.executorService;
    }

    public C6806G getExperimental() {
        return this.experimental;
    }

    public ILogger getFatalLogger() {
        return this.fatalLogger;
    }

    public C7259o2 getFeedbackOptions() {
        return this.feedbackOptions;
    }

    public long getFlushTimeoutMillis() {
        return this.flushTimeoutMillis;
    }

    public C6822K getFullyDisplayedReporter() {
        return this.fullyDisplayedReporter;
    }

    public List<C6960a> getGestureTargetLocators() {
        return this.gestureTargetLocators;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    public List<C6818J> getIgnoredCheckIns() {
        return this.ignoredCheckIns;
    }

    public List<C6818J> getIgnoredErrors() {
        return this.ignoredErrors;
    }

    public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
        return this.ignoredExceptionsForType;
    }

    public List<C6818J> getIgnoredSpanOrigins() {
        return this.ignoredSpanOrigins;
    }

    public List<C6818J> getIgnoredTransactions() {
        return this.ignoredTransactions;
    }

    public List<String> getInAppExcludes() {
        return this.inAppExcludes;
    }

    public List<String> getInAppIncludes() {
        return this.inAppIncludes;
    }

    public EnumC7407v0 getInitPriority() {
        return this.initPriority;
    }

    public EnumC7415w0 getInstrumenter() {
        return this.instrumenter;
    }

    public List<InterfaceC7419x0> getIntegrations() {
        return this.integrations;
    }

    public C7260o3 getInternalTracesSampler() {
        if (this.internalTracesSampler == null) {
            C7385a c7385a = this.lock;
            c7385a.m31259c();
            try {
                if (this.internalTracesSampler == null) {
                    this.internalTracesSampler = new C7260o3(this);
                }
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
        return this.internalTracesSampler;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public C6833M2 getLogs() {
        return this.logs;
    }

    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    public int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public int getMaxCacheItems() {
        return this.maxCacheItems;
    }

    public int getMaxDepth() {
        return this.maxDepth;
    }

    public int getMaxFeatureFlags() {
        return this.maxFeatureFlags;
    }

    public int getMaxQueueSize() {
        return this.maxQueueSize;
    }

    public EnumC6856S2 getMaxRequestBodySize() {
        return this.maxRequestBodySize;
    }

    public int getMaxSpans() {
        return this.maxSpans;
    }

    public long getMaxTraceFileSize() {
        return this.maxTraceFileSize;
    }

    public C6837N2 getMetrics() {
        return this.metrics;
    }

    public InterfaceC7216a getModulesLoader() {
        return this.modulesLoader;
    }

    public InterfaceC6841O2 getOnDiscard() {
        return null;
    }

    public InterfaceC6845P2 getOnOversizedEvent() {
        return null;
    }

    public EnumC6797D2 getOpenTelemetryMode() {
        return this.openTelemetryMode;
    }

    public List<InterfaceC6886a0> getOptionsObservers() {
        return this.optionsObservers;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getOutboxPath() {
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "outbox").getAbsolutePath();
    }

    public List<InterfaceC7118b0> getPerformanceCollectors() {
        return this.performanceCollectors;
    }

    public EnumC7416w1 getProfileLifecycle() {
        return this.profileLifecycle;
    }

    public Double getProfileSessionSampleRate() {
        return this.profileSessionSampleRate;
    }

    public InterfaceC7163e0 getProfilerConverter() {
        return this.profilerConverter;
    }

    public Double getProfilesSampleRate() {
        return this.profilesSampleRate;
    }

    public InterfaceC6849Q2 getProfilesSampler() {
        return null;
    }

    public String getProfilingTracesDirPath() {
        String str = this.profilingTracesDirPath;
        if (str != null && !str.isEmpty()) {
            return this.dsnHash != null ? new File(this.profilingTracesDirPath, this.dsnHash).getAbsolutePath() : this.profilingTracesDirPath;
        }
        String cacheDirPath = getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        return new File(cacheDirPath, "profiling_traces").getAbsolutePath();
    }

    public int getProfilingTracesHz() {
        return this.profilingTracesHz;
    }

    public String getProguardUuid() {
        return this.proguardUuid;
    }

    public C6852R2 getProxy() {
        return this.proxy;
    }

    public int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    public String getRelease() {
        return this.release;
    }

    public InterfaceC6784A1 getReplayController() {
        return this.replayController;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public List<InterfaceC7177g0> getScopeObservers() {
        return this.observers;
    }

    public InterfaceC7223j0 getScopesStorageFactory() {
        return null;
    }

    public C7305u getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSentryClientName() {
        return this.sentryClientName;
    }

    public InterfaceC7251n0 getSerializer() {
        return (InterfaceC7251n0) this.serializer.m31291a();
    }

    public String getServerName() {
        return this.serverName;
    }

    public long getSessionFlushTimeoutMillis() {
        return this.sessionFlushTimeoutMillis;
    }

    public C6880Y2 getSessionReplay() {
        return this.sessionReplay;
    }

    public long getSessionTrackingIntervalMillis() {
        return this.sessionTrackingIntervalMillis;
    }

    public long getShutdownTimeoutMillis() {
        return this.shutdownTimeoutMillis;
    }

    public InterfaceC7257o0 getSocketTagger() {
        return this.socketTagger;
    }

    public InterfaceC7312q0 getSpanFactory() {
        return this.spanFactory;
    }

    public String getSpotlightConnectionUrl() {
        return this.spotlightConnectionUrl;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public InterfaceC7403a getThreadChecker() {
        return this.threadChecker;
    }

    public InterfaceC7233l0 getTimerExecutorService() {
        return this.timerExecutorService;
    }

    public List<String> getTracePropagationTargets() {
        List<String> list = this.tracePropagationTargets;
        return list == null ? this.defaultTracePropagationTargets : list;
    }

    public Double getTracesSampleRate() {
        return this.tracesSampleRate;
    }

    public InterfaceC6860T2 getTracesSampler() {
        return null;
    }

    public InterfaceC7354s0 getTransactionProfiler() {
        return this.transactionProfiler;
    }

    public InterfaceC7359t0 getTransportFactory() {
        return this.transportFactory;
    }

    public InterfaceC7369h getTransportGate() {
        return this.transportGate;
    }

    public InterfaceC7382u0 getVersionDetector() {
        return this.versionDetector;
    }

    public final List<Object> getViewHierarchyExporters() {
        return this.viewHierarchyExporters;
    }

    public boolean isAttachServerName() {
        return this.attachServerName;
    }

    public boolean isAttachStacktrace() {
        return this.attachStacktrace;
    }

    public boolean isAttachThreads() {
        return this.attachThreads;
    }

    public boolean isCaptureOpenTelemetryEvents() {
        return this.captureOpenTelemetryEvents;
    }

    public boolean isContinuousProfilingEnabled() {
        Double d;
        return this.profilesSampleRate == null && (d = this.profileSessionSampleRate) != null && d.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public boolean isEnableAppStartProfiling() {
        return (isProfilingEnabled() || isContinuousProfilingEnabled()) && this.enableAppStartProfiling;
    }

    public boolean isEnableAutoSessionTracking() {
        return this.enableAutoSessionTracking;
    }

    public boolean isEnableBackpressureHandling() {
        return this.enableBackpressureHandling;
    }

    public boolean isEnableCacheTracing() {
        return this.enableCacheTracing;
    }

    public boolean isEnableDatabaseTransactionTracing() {
        return this.enableDatabaseTransactionTracing;
    }

    public boolean isEnableDeduplication() {
        return this.enableDeduplication;
    }

    public boolean isEnableEventSizeLimiting() {
        return this.enableEventSizeLimiting;
    }

    public boolean isEnableExternalConfiguration() {
        return this.enableExternalConfiguration;
    }

    public boolean isEnableLegacyProfiling() {
        return this.enableLegacyProfiling;
    }

    public boolean isEnablePrettySerializationOutput() {
        return this.enablePrettySerializationOutput;
    }

    public boolean isEnableQueueTracing() {
        return this.enableQueueTracing;
    }

    public boolean isEnableScopePersistence() {
        return this.enableScopePersistence;
    }

    public boolean isEnableScreenTracking() {
        return this.enableScreenTracking;
    }

    public boolean isEnableShutdownHook() {
        return this.enableShutdownHook;
    }

    public boolean isEnableSpotlight() {
        return this.enableSpotlight;
    }

    public boolean isEnableTimeToFullDisplayTracing() {
        return this.enableTimeToFullDisplayTracing;
    }

    public boolean isEnableUncaughtExceptionHandler() {
        return this.enableUncaughtExceptionHandler;
    }

    public boolean isEnableUserInteractionBreadcrumbs() {
        return this.enableUserInteractionBreadcrumbs;
    }

    public boolean isEnableUserInteractionTracing() {
        return this.enableUserInteractionTracing;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isForceInit() {
        return this.forceInit;
    }

    public Boolean isGlobalHubMode() {
        return this.globalHubMode;
    }

    public boolean isPrintUncaughtStackTrace() {
        return this.printUncaughtStackTrace;
    }

    public boolean isProfilingEnabled() {
        Double d = this.profilesSampleRate;
        return d != null && d.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public boolean isPropagateTraceparent() {
        return this.propagateTraceparent;
    }

    public boolean isSendClientReports() {
        return this.sendClientReports;
    }

    public boolean isSendDefaultPii() {
        return this.sendDefaultPii;
    }

    public boolean isSendModules() {
        return this.sendModules;
    }

    public boolean isStartProfilerOnAppStart() {
        return this.startProfilerOnAppStart;
    }

    public boolean isStrictTraceContinuation() {
        return this.strictTraceContinuation;
    }

    public boolean isTraceOptionsRequests() {
        return this.traceOptionsRequests;
    }

    public boolean isTraceSampling() {
        return this.traceSampling;
    }

    public boolean isTracingEnabled() {
        if (getTracesSampleRate() != null) {
            return true;
        }
        getTracesSampler();
        return false;
    }

    public void loadLazyFields() {
        getSerializer();
        retrieveParsedDsn();
        getEnvelopeReader();
        getDateProvider();
    }

    public void merge(C6810H c6810h) {
        String str = c6810h.f47419a;
        if (str != null) {
            setDsn(str);
        }
        String str2 = c6810h.f47420b;
        if (str2 != null) {
            setEnvironment(str2);
        }
        String str3 = c6810h.f47421c;
        if (str3 != null) {
            setRelease(str3);
        }
        String str4 = c6810h.f47422d;
        if (str4 != null) {
            setDist(str4);
        }
        String str5 = c6810h.f47423e;
        if (str5 != null) {
            setServerName(str5);
        }
        C6852R2 c6852r2 = c6810h.f47432n;
        if (c6852r2 != null) {
            setProxy(c6852r2);
        }
        Boolean bool = c6810h.f47424f;
        if (bool != null) {
            setEnableUncaughtExceptionHandler(bool.booleanValue());
        }
        Boolean bool2 = c6810h.f47443y;
        if (bool2 != null) {
            setPrintUncaughtStackTrace(bool2.booleanValue());
        }
        Double d = c6810h.f47427i;
        if (d != null) {
            setSampleRate(d);
        }
        Double d2 = c6810h.f47428j;
        if (d2 != null) {
            setTracesSampleRate(d2);
        }
        Double d3 = c6810h.f47429k;
        if (d3 != null) {
            setProfilesSampleRate(d3);
        }
        Boolean bool3 = c6810h.f47425g;
        if (bool3 != null) {
            setDebug(bool3.booleanValue());
        }
        Boolean bool4 = c6810h.f47426h;
        if (bool4 != null) {
            setEnableDeduplication(bool4.booleanValue());
        }
        Boolean bool5 = c6810h.f47444z;
        if (bool5 != null) {
            setSendClientReports(bool5.booleanValue());
        }
        Boolean bool6 = c6810h.f47411Q;
        if (bool6 != null) {
            setForceInit(bool6.booleanValue());
        }
        for (Map.Entry entry : new HashMap(c6810h.f47431m).entrySet()) {
            this.tags.put((String) entry.getKey(), (String) entry.getValue());
        }
        Iterator it = new ArrayList(c6810h.f47434p).iterator();
        while (it.hasNext()) {
            addInAppInclude((String) it.next());
        }
        Iterator it2 = new ArrayList(c6810h.f47433o).iterator();
        while (it2.hasNext()) {
            addInAppExclude((String) it2.next());
        }
        Iterator it3 = new HashSet(c6810h.f47441w).iterator();
        while (it3.hasNext()) {
            addIgnoredExceptionForType((Class) it3.next());
        }
        if (c6810h.f47435q != null) {
            setTracePropagationTargets(new ArrayList(c6810h.f47435q));
        }
        Iterator it4 = new ArrayList(c6810h.f47436r).iterator();
        while (it4.hasNext()) {
            addContextTag((String) it4.next());
        }
        String str6 = c6810h.f47437s;
        if (str6 != null) {
            setProguardUuid(str6);
        }
        Long l = c6810h.f47438t;
        if (l != null) {
            setIdleTimeout(l);
        }
        Long l2 = c6810h.f47439u;
        if (l2 != null) {
            setShutdownTimeoutMillis(l2.longValue());
        }
        Long l3 = c6810h.f47440v;
        if (l3 != null) {
            setSessionFlushTimeoutMillis(l3.longValue());
        }
        Iterator it5 = c6810h.f47395A.iterator();
        while (it5.hasNext()) {
            addBundleId((String) it5.next());
        }
        Boolean bool7 = c6810h.f47396B;
        if (bool7 != null) {
            setEnabled(bool7.booleanValue());
        }
        Boolean bool8 = c6810h.f47397C;
        if (bool8 != null) {
            setEnablePrettySerializationOutput(bool8.booleanValue());
        }
        Boolean bool9 = c6810h.f47404J;
        if (bool9 != null) {
            setSendModules(bool9.booleanValue());
        }
        if (c6810h.f47402H != null) {
            setIgnoredCheckIns(new ArrayList(c6810h.f47402H));
        }
        if (c6810h.f47403I != null) {
            setIgnoredTransactions(new ArrayList(c6810h.f47403I));
        }
        if (c6810h.f47442x != null) {
            setIgnoredErrors(new ArrayList(c6810h.f47442x));
        }
        Boolean bool10 = c6810h.f47406L;
        if (bool10 != null) {
            setEnableBackpressureHandling(bool10.booleanValue());
        }
        Boolean bool11 = c6810h.f47407M;
        if (bool11 != null) {
            setEnableDatabaseTransactionTracing(bool11.booleanValue());
        }
        Boolean bool12 = c6810h.f47408N;
        if (bool12 != null) {
            setEnableCacheTracing(bool12.booleanValue());
        }
        Boolean bool13 = c6810h.f47409O;
        if (bool13 != null) {
            setEnableQueueTracing(bool13.booleanValue());
        }
        EnumC6856S2 enumC6856S2 = c6810h.f47430l;
        if (enumC6856S2 != null) {
            setMaxRequestBodySize(enumC6856S2);
        }
        Boolean bool14 = c6810h.f47405K;
        if (bool14 != null) {
            setSendDefaultPii(bool14.booleanValue());
        }
        Boolean bool15 = c6810h.f47412R;
        if (bool15 != null) {
            setCaptureOpenTelemetryEvents(bool15.booleanValue());
        }
        Boolean bool16 = c6810h.f47398D;
        if (bool16 != null) {
            setEnableSpotlight(bool16.booleanValue());
        }
        String str7 = c6810h.f47401G;
        if (str7 != null) {
            setSpotlightConnectionUrl(str7);
        }
        Boolean bool17 = c6810h.f47410P;
        if (bool17 != null) {
            setGlobalHubMode(bool17);
        }
        if (c6810h.f47418X != null) {
            if (getCron() == null) {
                setCron(c6810h.f47418X);
            } else {
                if (c6810h.f47418X.f47457a != null) {
                    getCron().f47457a = c6810h.f47418X.f47457a;
                }
                if (c6810h.f47418X.f47458b != null) {
                    getCron().f47458b = c6810h.f47418X.f47458b;
                }
                if (c6810h.f47418X.f47459c != null) {
                    getCron().f47459c = c6810h.f47418X.f47459c;
                }
                if (c6810h.f47418X.f47460d != null) {
                    getCron().f47460d = c6810h.f47418X.f47460d;
                }
                if (c6810h.f47418X.f47461e != null) {
                    getCron().f47461e = c6810h.f47418X.f47461e;
                }
            }
        }
        if (c6810h.f47399E != null) {
            getLogs().f47489a = c6810h.f47399E.booleanValue();
        }
        if (c6810h.f47400F != null) {
            getMetrics().f47496a = c6810h.f47400F.booleanValue();
        }
        Double d4 = c6810h.f47413S;
        if (d4 != null) {
            setProfileSessionSampleRate(d4);
        }
        String str8 = c6810h.f47414T;
        if (str8 != null) {
            setProfilingTracesDirPath(str8);
        }
        EnumC7416w1 enumC7416w1 = c6810h.f47415U;
        if (enumC7416w1 != null) {
            setProfileLifecycle(enumC7416w1);
        }
        Boolean bool18 = c6810h.f47416V;
        if (bool18 != null) {
            setStrictTraceContinuation(bool18.booleanValue());
        }
        String str9 = c6810h.f47417W;
        if (str9 != null) {
            setOrgId(str9);
        }
    }

    public C6790C retrieveParsedDsn() throws IllegalArgumentException {
        return (C6790C) this.parsedDsn.m31291a();
    }

    public void setAppStartExtender(InterfaceC6846Q interfaceC6846Q) {
        if (interfaceC6846Q == null) {
            interfaceC6846Q = C6854S0.f47527a;
        }
        this.appStartExtender = interfaceC6846Q;
    }

    public void setAttachServerName(boolean z) {
        this.attachServerName = z;
    }

    public void setAttachStacktrace(boolean z) {
        this.attachStacktrace = z;
    }

    public void setAttachThreads(boolean z) {
        this.attachThreads = z;
    }

    public void setBackpressureMonitor(InterfaceC7123b interfaceC7123b) {
        this.backpressureMonitor = interfaceC7123b;
    }

    public void setBeforeBreadcrumb(InterfaceC6805F2 interfaceC6805F2) {
        this.beforeBreadcrumb = interfaceC6805F2;
    }

    public void setBeforeEnvelopeCallback(InterfaceC6809G2 interfaceC6809G2) {
    }

    public void setBeforeSend(InterfaceC6813H2 interfaceC6813H2) {
        this.beforeSend = interfaceC6813H2;
    }

    public void setBeforeSendFeedback(InterfaceC6813H2 interfaceC6813H2) {
        this.beforeSendFeedback = interfaceC6813H2;
    }

    public void setBeforeSendReplay(InterfaceC6817I2 interfaceC6817I2) {
    }

    public void setBeforeSendTransaction(InterfaceC6821J2 interfaceC6821J2) {
    }

    public void setCacheDirPath(String str) {
        this.cacheDirPath = str;
    }

    public void setCaptureOpenTelemetryEvents(boolean z) {
        this.captureOpenTelemetryEvents = z;
    }

    public void setCompositePerformanceCollector(InterfaceC7256o interfaceC7256o) {
        this.compositePerformanceCollector = interfaceC7256o;
    }

    public void setConnectionStatusProvider(InterfaceC6861U interfaceC6861U) {
        this.connectionStatusProvider = interfaceC6861U;
    }

    public void setConnectionTimeoutMillis(int i) {
        this.connectionTimeoutMillis = i;
    }

    public void setContinuousProfiler(InterfaceC6865V interfaceC6865V) {
        if (this.continuousProfiler != C6866V0.f47563a || interfaceC6865V == null) {
            return;
        }
        this.continuousProfiler = interfaceC6865V;
    }

    public void setCron(C6825K2 c6825k2) {
        this.cron = c6825k2;
    }

    public void setDateProvider(InterfaceC7128c2 interfaceC7128c2) {
        this.dateProvider.m31292b(interfaceC7128c2);
    }

    public void setDeadlineTimeout(long j) {
        this.deadlineTimeout = j;
    }

    public void setDebug(boolean z) {
        this.debug = z;
    }

    public void setDebugMetaLoader(InterfaceC7211a interfaceC7211a) {
        if (interfaceC7211a == null) {
            interfaceC7211a = C7212b.f48803a;
        }
        this.debugMetaLoader = interfaceC7211a;
    }

    public void setDefaultScopeType(EnumC6824K1 enumC6824K1) {
        this.defaultScopeType = enumC6824K1;
    }

    public void setDiagnosticLevel(EnumC7361t2 enumC7361t2) {
        if (enumC7361t2 == null) {
            enumC7361t2 = DEFAULT_DIAGNOSTIC_LEVEL;
        }
        this.diagnosticLevel = enumC7361t2;
    }

    public void setDist(String str) {
        this.dist = str;
    }

    public void setDistinctId(String str) {
        this.distinctId = str;
    }

    public void setDistribution(C6829L2 c6829l2) {
        if (c6829l2 == null) {
            c6829l2 = new C6829L2();
        }
        this.distribution = c6829l2;
    }

    public void setDistributionController(InterfaceC6869W interfaceC6869W) {
        if (interfaceC6869W == null) {
            interfaceC6869W = C6854S0.f47528b;
        }
        this.distributionController = interfaceC6869W;
    }

    public void setDsn(String str) {
        String str2 = null;
        this.dsn = str != null ? str.trim() : null;
        C7390f c7390f = this.parsedDsn;
        C7385a c7385a = c7390f.f49419c;
        c7385a.m31259c();
        try {
            c7390f.f49417a = null;
            c7385a.close();
            String str3 = this.dsn;
            ILogger iLogger = this.logger;
            Charset charset = AbstractC7401q.f49434a;
            if (str3 != null && !str3.isEmpty()) {
                try {
                    str2 = new BigInteger(1, MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(str3.getBytes(AbstractC7401q.f49434a))).toString(16);
                } catch (NoSuchAlgorithmException e) {
                    iLogger.mo30504f(EnumC7361t2.INFO, "SHA-1 isn't available to calculate the hash.", e);
                } catch (Throwable th) {
                    iLogger.mo30505i(EnumC7361t2.INFO, "string: %s could not calculate its hash", th, str3);
                }
            }
            this.dsnHash = str2;
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void setEnableAppStartProfiling(boolean z) {
        this.enableAppStartProfiling = z;
    }

    public void setEnableAutoSessionTracking(boolean z) {
        this.enableAutoSessionTracking = z;
    }

    public void setEnableBackpressureHandling(boolean z) {
        this.enableBackpressureHandling = z;
    }

    public void setEnableCacheTracing(boolean z) {
        this.enableCacheTracing = z;
    }

    public void setEnableDatabaseTransactionTracing(boolean z) {
        this.enableDatabaseTransactionTracing = z;
    }

    public void setEnableDeduplication(boolean z) {
        this.enableDeduplication = z;
    }

    public void setEnableEventSizeLimiting(boolean z) {
        this.enableEventSizeLimiting = z;
    }

    public void setEnableExternalConfiguration(boolean z) {
        this.enableExternalConfiguration = z;
    }

    public void setEnableLegacyProfiling(boolean z) {
        this.enableLegacyProfiling = z;
    }

    public void setEnablePrettySerializationOutput(boolean z) {
        this.enablePrettySerializationOutput = z;
    }

    public void setEnableQueueTracing(boolean z) {
        this.enableQueueTracing = z;
    }

    public void setEnableScopePersistence(boolean z) {
        this.enableScopePersistence = z;
    }

    public void setEnableScreenTracking(boolean z) {
        this.enableScreenTracking = z;
    }

    public void setEnableShutdownHook(boolean z) {
        this.enableShutdownHook = z;
    }

    public void setEnableSpotlight(boolean z) {
        this.enableSpotlight = z;
    }

    public void setEnableTimeToFullDisplayTracing(boolean z) {
        this.enableTimeToFullDisplayTracing = z;
    }

    public void setEnableUncaughtExceptionHandler(boolean z) {
        this.enableUncaughtExceptionHandler = z;
    }

    public void setEnableUserInteractionBreadcrumbs(boolean z) {
        this.enableUserInteractionBreadcrumbs = z;
    }

    public void setEnableUserInteractionTracing(boolean z) {
        this.enableUserInteractionTracing = z;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setEnvelopeDiskCache(InterfaceC7133d interfaceC7133d) {
        if (interfaceC7133d == null) {
            interfaceC7133d = C7370i.f49370a;
        }
        this.envelopeDiskCache = interfaceC7133d;
    }

    public void setEnvelopeReader(InterfaceC6873X interfaceC6873X) {
        C7390f c7390f = this.envelopeReader;
        if (interfaceC6873X == null) {
            interfaceC6873X = C6870W0.f47564a;
        }
        c7390f.m31292b(interfaceC6873X);
    }

    public void setEnvironment(String str) {
        this.environment = str;
    }

    public void setExecutorService(InterfaceC7233l0 interfaceC7233l0) {
        if (interfaceC7233l0 != null) {
            this.executorService = interfaceC7233l0;
        }
    }

    public void setFatalLogger(ILogger iLogger) {
        if (iLogger == null) {
            iLogger = C6878Y0.f47582a;
        }
        this.fatalLogger = iLogger;
    }

    public void setFeedbackOptions(C7259o2 c7259o2) {
        this.feedbackOptions = c7259o2;
    }

    public void setFlushTimeoutMillis(long j) {
        this.flushTimeoutMillis = j;
    }

    public void setForceInit(boolean z) {
        this.forceInit = z;
    }

    public void setFullyDisplayedReporter(C6822K c6822k) {
        this.fullyDisplayedReporter = c6822k;
    }

    public void setGestureTargetLocators(List<C6960a> list) {
        this.gestureTargetLocators.clear();
        this.gestureTargetLocators.addAll(list);
    }

    public void setGlobalHubMode(Boolean bool) {
        this.globalHubMode = bool;
    }

    public void setIdleTimeout(Long l) {
        this.idleTimeout = l;
    }

    public void setIgnoredCheckIns(List<String> list) {
        if (list == null) {
            this.ignoredCheckIns = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(new C6818J(str));
            }
        }
        this.ignoredCheckIns = arrayList;
    }

    public void setIgnoredErrors(List<String> list) {
        if (list == null) {
            this.ignoredErrors = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6818J(str));
            }
        }
        this.ignoredErrors = arrayList;
    }

    public void setIgnoredSpanOrigins(List<String> list) {
        if (list == null) {
            this.ignoredSpanOrigins = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6818J(str));
            }
        }
        this.ignoredSpanOrigins = arrayList;
    }

    public void setIgnoredTransactions(List<String> list) {
        if (list == null) {
            this.ignoredTransactions = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new C6818J(str));
            }
        }
        this.ignoredTransactions = arrayList;
    }

    public void setInitPriority(EnumC7407v0 enumC7407v0) {
        this.initPriority = enumC7407v0;
    }

    @Deprecated
    public void setInstrumenter(EnumC7415w0 enumC7415w0) {
        this.instrumenter = enumC7415w0;
    }

    public void setLogger(ILogger iLogger) {
        this.logger = iLogger == null ? C6878Y0.f47582a : new C7213c(1, this, iLogger);
    }

    public void setLogs(C6833M2 c6833m2) {
        this.logs = c6833m2;
    }

    public void setMaxAttachmentSize(long j) {
        this.maxAttachmentSize = j;
    }

    public void setMaxBreadcrumbs(int i) {
        this.maxBreadcrumbs = i;
    }

    public void setMaxCacheItems(int i) {
        this.maxCacheItems = i;
    }

    public void setMaxDepth(int i) {
        this.maxDepth = i;
    }

    public void setMaxFeatureFlags(int i) {
        this.maxFeatureFlags = i;
    }

    public void setMaxQueueSize(int i) {
        if (i > 0) {
            this.maxQueueSize = i;
        }
    }

    public void setMaxRequestBodySize(EnumC6856S2 enumC6856S2) {
        this.maxRequestBodySize = enumC6856S2;
    }

    public void setMaxSpans(int i) {
        this.maxSpans = i;
    }

    public void setMaxTraceFileSize(long j) {
        this.maxTraceFileSize = j;
    }

    public void setMetrics(C6837N2 c6837n2) {
        this.metrics = c6837n2;
    }

    public void setModulesLoader(InterfaceC7216a interfaceC7216a) {
        if (interfaceC7216a == null) {
            interfaceC7216a = C7220e.f48820a;
        }
        this.modulesLoader = interfaceC7216a;
    }

    public void setOnDiscard(InterfaceC6841O2 interfaceC6841O2) {
    }

    public void setOnOversizedEvent(InterfaceC6845P2 interfaceC6845P2) {
    }

    public void setOpenTelemetryMode(EnumC6797D2 enumC6797D2) {
        this.openTelemetryMode = enumC6797D2;
    }

    public void setOrgId(String str) {
        this.orgId = str;
    }

    public void setPrintUncaughtStackTrace(boolean z) {
        this.printUncaughtStackTrace = z;
    }

    public void setProfileLifecycle(EnumC7416w1 enumC7416w1) {
        this.profileLifecycle = enumC7416w1;
        if (enumC7416w1 != EnumC7416w1.TRACE || isTracingEnabled()) {
            return;
        }
        this.logger.mo30505i(EnumC7361t2.WARNING, "Profiling lifecycle is set to TRACE but tracing is disabled. Profiling will not be started automatically.", new Object[0]);
    }

    public void setProfileSessionSampleRate(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.profileSessionSampleRate = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use values between 0.0 and 1.0.");
    }

    public void setProfilerConverter(InterfaceC7163e0 interfaceC7163e0) {
        this.profilerConverter = interfaceC7163e0;
    }

    public void setProfilesSampleRate(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.profilesSampleRate = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setProfilesSampler(InterfaceC6849Q2 interfaceC6849Q2) {
    }

    public void setProfilingTracesDirPath(String str) {
        this.profilingTracesDirPath = str;
    }

    public void setProfilingTracesHz(int i) {
        this.profilingTracesHz = i;
    }

    public void setProguardUuid(String str) {
        this.proguardUuid = str;
    }

    public void setPropagateTraceparent(boolean z) {
        this.propagateTraceparent = z;
    }

    public void setProxy(C6852R2 c6852r2) {
        this.proxy = c6852r2;
    }

    public void setReadTimeoutMillis(int i) {
        this.readTimeoutMillis = i;
    }

    public void setRelease(String str) {
        this.release = str;
    }

    public void setReplayController(InterfaceC6784A1 interfaceC6784A1) {
        if (interfaceC6784A1 == null) {
            interfaceC6784A1 = C6854S0.f47530d;
        }
        this.replayController = interfaceC6784A1;
    }

    public void setSampleRate(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.sampleRate = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    public void setScopesStorageFactory(InterfaceC7223j0 interfaceC7223j0) {
    }

    public void setSdkVersion(C7305u c7305u) {
        C7305u c7305u2 = getSessionReplay().f47608n;
        C7305u c7305u3 = this.sdkVersion;
        if (c7305u3 != null && c7305u2 != null && c7305u3.equals(c7305u2)) {
            getSessionReplay().f47608n = c7305u;
        }
        this.sdkVersion = c7305u;
    }

    public void setSendClientReports(boolean z) {
        this.sendClientReports = z;
        if (z) {
            this.clientReportRecorder = new C7213c(this);
        } else {
            this.clientReportRecorder = new C7195j();
        }
    }

    public void setSendDefaultPii(boolean z) {
        this.sendDefaultPii = z;
    }

    public void setSendModules(boolean z) {
        this.sendModules = z;
    }

    public void setSentryClientName(String str) {
        this.sentryClientName = str;
    }

    public void setSerializer(InterfaceC7251n0 interfaceC7251n0) {
        C7390f c7390f = this.serializer;
        if (interfaceC7251n0 == null) {
            interfaceC7251n0 = C7183h1.f48753a;
        }
        c7390f.m31292b(interfaceC7251n0);
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setSessionFlushTimeoutMillis(long j) {
        this.sessionFlushTimeoutMillis = j;
    }

    public void setSessionReplay(C6880Y2 c6880y2) {
        this.sessionReplay = c6880y2;
    }

    public void setSessionTrackingIntervalMillis(long j) {
        this.sessionTrackingIntervalMillis = j;
    }

    public void setShutdownTimeoutMillis(long j) {
        this.shutdownTimeoutMillis = j;
    }

    public void setSocketTagger(InterfaceC7257o0 interfaceC7257o0) {
        if (interfaceC7257o0 == null) {
            interfaceC7257o0 = C7200i1.f48781a;
        }
        this.socketTagger = interfaceC7257o0;
    }

    public void setSpanFactory(InterfaceC7312q0 interfaceC7312q0) {
        this.spanFactory = interfaceC7312q0;
    }

    public void setSpotlightConnectionUrl(String str) {
        this.spotlightConnectionUrl = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setStartProfilerOnAppStart(boolean z) {
        this.startProfilerOnAppStart = z;
    }

    public void setStrictTraceContinuation(boolean z) {
        this.strictTraceContinuation = z;
    }

    public void setTag(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            this.tags.remove(str);
        } else {
            this.tags.put(str, str2);
        }
    }

    public void setThreadChecker(InterfaceC7403a interfaceC7403a) {
        this.threadChecker = interfaceC7403a;
    }

    public void setTimerExecutorService(InterfaceC7233l0 interfaceC7233l0) {
        if (interfaceC7233l0 != null) {
            this.timerExecutorService = interfaceC7233l0;
        }
    }

    public void setTraceOptionsRequests(boolean z) {
        this.traceOptionsRequests = z;
    }

    public void setTracePropagationTargets(List<String> list) {
        if (list == null) {
            this.tracePropagationTargets = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        this.tracePropagationTargets = arrayList;
    }

    @Deprecated
    public void setTraceSampling(boolean z) {
        this.traceSampling = z;
    }

    public void setTracesSampleRate(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.tracesSampleRate = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values between 0.0 and 1.0.");
    }

    public void setTracesSampler(InterfaceC6860T2 interfaceC6860T2) {
    }

    public void setTransactionProfiler(InterfaceC7354s0 interfaceC7354s0) {
        if (this.transactionProfiler != C6854S0.f47531e || interfaceC7354s0 == null) {
            return;
        }
        this.transactionProfiler = interfaceC7354s0;
    }

    public void setTransportFactory(InterfaceC7359t0 interfaceC7359t0) {
        if (interfaceC7359t0 == null) {
            interfaceC7359t0 = C7244m1.f48875a;
        }
        this.transportFactory = interfaceC7359t0;
    }

    public void setTransportGate(InterfaceC7369h interfaceC7369h) {
        if (interfaceC7369h == null) {
            interfaceC7369h = C7372k.f49372a;
        }
        this.transportGate = interfaceC7369h;
    }

    public void setVersionDetector(InterfaceC7382u0 interfaceC7382u0) {
        this.versionDetector = interfaceC7382u0;
    }

    public void setViewHierarchyExporters(List<Object> list) {
        this.viewHierarchyExporters.clear();
        this.viewHierarchyExporters.addAll(list);
    }
}
