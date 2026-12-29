package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.UtilsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C6556fK;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001d\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00140\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\u00020\u00112\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;", "", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/data/cloud/HttpClient;", "httpClient", "Lcom/adapty/internal/data/cloud/MainRequestFactory;", "mainRequestFactory", "Lcom/adapty/internal/data/cloud/NetConfigManager;", "netConfigManager", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "LaQ1;", "dataLocalSemaphore", "dataRemoteSemaphore", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cloud/MainRequestFactory;Lcom/adapty/internal/data/cloud/NetConfigManager;Lcom/adapty/internal/utils/LifecycleManager;LaQ1;LaQ1;)V", "LTi2;", "startProcessingEvents", "()V", "", "", "fetchEventsExcludedFromSending", "()Ljava/util/List;", "excludedEvents", "", "isSystemLog", "Lkotlin/Pair;", "Lcom/adapty/internal/data/models/AnalyticsEvent;", "prepareData", "(Ljava/util/List;ZLyF;)Ljava/lang/Object;", "filteredEvents", "Ly90;", "sendData", "(Ljava/util/List;LyF;)Ljava/lang/Object;", "processedEvents", "removeProcessedEventsOnSuccess", "event", "addToQueue", "(Lcom/adapty/internal/data/models/AnalyticsEvent;)V", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/data/cloud/HttpClient;", "Lcom/adapty/internal/data/cloud/MainRequestFactory;", "Lcom/adapty/internal/data/cloud/NetConfigManager;", "Lcom/adapty/internal/utils/LifecycleManager;", "LaQ1;", "LS31;", "eventFlow", "LS31;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnalyticsEventQueueDispatcher {
    private final CacheRepository cacheRepository;
    private final InterfaceC10122aQ1 dataLocalSemaphore;
    private final InterfaceC10122aQ1 dataRemoteSemaphore;
    private final S31 eventFlow;
    private final HttpClient httpClient;
    private final LifecycleManager lifecycleManager;
    private final MainRequestFactory mainRequestFactory;
    private final NetConfigManager netConfigManager;

    public AnalyticsEventQueueDispatcher(CacheRepository cacheRepository, HttpClient httpClient, MainRequestFactory mainRequestFactory, NetConfigManager netConfigManager, LifecycleManager lifecycleManager, InterfaceC10122aQ1 interfaceC10122aQ1, InterfaceC10122aQ1 interfaceC10122aQ12) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(httpClient, "httpClient");
        AbstractC10379bz0.m10865q(mainRequestFactory, "mainRequestFactory");
        AbstractC10379bz0.m10865q(netConfigManager, "netConfigManager");
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(interfaceC10122aQ1, "dataLocalSemaphore");
        AbstractC10379bz0.m10865q(interfaceC10122aQ12, "dataRemoteSemaphore");
        this.cacheRepository = cacheRepository;
        this.httpClient = httpClient;
        this.mainRequestFactory = mainRequestFactory;
        this.netConfigManager = netConfigManager;
        this.lifecycleManager = lifecycleManager;
        this.dataLocalSemaphore = interfaceC10122aQ1;
        this.dataRemoteSemaphore = interfaceC10122aQ12;
        this.eventFlow = U51.m7245d(0, 0, null, 7);
        startProcessingEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> fetchEventsExcludedFromSending() {
        return this.netConfigManager.getConfig().getEventsExcludedFromSending();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prepareData(java.util.List<java.lang.String> r6, boolean r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$1 r0 = (com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$1 r0 = new com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            aQ1 r6 = (p000.InterfaceC10122aQ1) r6
            java.lang.Object r1 = r0.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher r0 = (com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher) r0
            p000.AbstractC13426uh0.m34954S(r8)
            goto L59
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            p000.AbstractC13426uh0.m34954S(r8)
            aQ1 r8 = r5.dataLocalSemaphore
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r8
            r0.Z$0 = r7
            r0.label = r3
            r2 = r8
            dQ1 r2 = (p000.C10612dQ1) r2
            java.lang.Object r0 = r2.m28819a(r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r0 = r5
            r1 = r6
            r6 = r8
        L59:
            com.adapty.internal.data.cache.CacheRepository r8 = r0.cacheRepository     // Catch: java.lang.Throwable -> Lae
            com.adapty.internal.data.models.AnalyticsData r7 = r8.getAnalyticsData(r7)     // Catch: java.lang.Throwable -> Lae
            java.util.List r7 = r7.getEvents()     // Catch: java.lang.Throwable -> Lae
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> Lae
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$lambda$1$$inlined$sortedByDescending$1 r8 = new com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$prepareData$lambda$1$$inlined$sortedByDescending$1     // Catch: java.lang.Throwable -> Lae
            r8.<init>()     // Catch: java.lang.Throwable -> Lae
            java.util.List r7 = p000.AbstractC8207tz.m34819o1(r8, r7)     // Catch: java.lang.Throwable -> Lae
            dQ1 r6 = (p000.C10612dQ1) r6
            r6.m28821c()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r8 = r7.iterator()
            r0 = 0
        L7d:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto La2
            java.lang.Object r2 = r8.next()
            com.adapty.internal.data.models.AnalyticsEvent r2 = (com.adapty.internal.data.models.AnalyticsEvent) r2
            int r3 = r6.size()
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 < r4) goto L92
            goto La2
        L92:
            java.lang.String r3 = r2.getEventName()
            boolean r3 = r1.contains(r3)
            if (r3 != 0) goto L9f
            r6.add(r2)
        L9f:
            int r0 = r0 + 1
            goto L7d
        La2:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r7 = p000.AbstractC8207tz.m34820p1(r7, r0)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r6, r7)
            return r8
        Lae:
            r7 = move-exception
            dQ1 r6 = (p000.C10612dQ1) r6
            r6.m28821c()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher.prepareData(java.util.List, boolean, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080 A[Catch: all -> 0x00af, TryCatch #0 {all -> 0x00af, blocks: (B:11:0x0059, B:13:0x007d, B:14:0x0085, B:19:0x0080), top: B:10:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeProcessedEventsOnSuccess(java.util.List<com.adapty.internal.data.models.AnalyticsEvent> r6, boolean r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1 r0 = (com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1 r0 = new com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            aQ1 r6 = (p000.InterfaceC10122aQ1) r6
            java.lang.Object r1 = r0.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher r0 = (com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher) r0
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r6
            r6 = r1
            goto L59
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            p000.AbstractC13426uh0.m34954S(r8)
            aQ1 r8 = r5.dataLocalSemaphore
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r8
            r0.Z$0 = r7
            r0.label = r3
            r2 = r8
            dQ1 r2 = (p000.C10612dQ1) r2
            java.lang.Object r0 = r2.m28819a(r0)
            if (r0 != r1) goto L58
            return r1
        L58:
            r0 = r5
        L59:
            com.adapty.internal.data.cache.CacheRepository r1 = r0.cacheRepository     // Catch: java.lang.Throwable -> Laf
            com.adapty.internal.data.models.AnalyticsData r1 = r1.getAnalyticsData(r7)     // Catch: java.lang.Throwable -> Laf
            com.adapty.internal.data.cache.CacheRepository r0 = r0.cacheRepository     // Catch: java.lang.Throwable -> Laf
            com.adapty.internal.data.models.AnalyticsData r2 = new com.adapty.internal.data.models.AnalyticsData     // Catch: java.lang.Throwable -> Laf
            java.util.List r3 = r1.getEvents()     // Catch: java.lang.Throwable -> Laf
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Throwable -> Laf
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> Laf
            java.lang.String r4 = "<this>"
            p000.AbstractC10379bz0.m10865q(r3, r4)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r4 = "other"
            p000.AbstractC10379bz0.m10865q(r6, r4)     // Catch: java.lang.Throwable -> Laf
            java.util.Set r3 = p000.AbstractC8207tz.m34828x1(r3)     // Catch: java.lang.Throwable -> Laf
            boolean r4 = r6 instanceof java.util.Collection     // Catch: java.lang.Throwable -> Laf
            if (r4 == 0) goto L80
        L7d:
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Throwable -> Laf
            goto L85
        L80:
            java.util.List r6 = p000.AbstractC8207tz.m34825u1(r6)     // Catch: java.lang.Throwable -> Laf
            goto L7d
        L85:
            r3.removeAll(r6)     // Catch: java.lang.Throwable -> Laf
            com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$lambda$4$lambda$3$$inlined$sortedBy$1 r6 = new com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$removeProcessedEventsOnSuccess$lambda$4$lambda$3$$inlined$sortedBy$1     // Catch: java.lang.Throwable -> Laf
            r6.<init>()     // Catch: java.lang.Throwable -> Laf
            java.util.List r6 = p000.AbstractC8207tz.m34819o1(r6, r3)     // Catch: java.lang.Throwable -> Laf
            r3 = 500(0x1f4, float:7.0E-43)
            java.util.List r6 = p000.AbstractC8207tz.m34821q1(r3, r6)     // Catch: java.lang.Throwable -> Laf
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Throwable -> Laf
            java.util.ArrayList r6 = p000.AbstractC8207tz.m34826v1(r6)     // Catch: java.lang.Throwable -> Laf
            long r3 = r1.getPrevOrdinal()     // Catch: java.lang.Throwable -> Laf
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> Laf
            r0.saveAnalyticsData(r2, r7)     // Catch: java.lang.Throwable -> Laf
            dQ1 r8 = (p000.C10612dQ1) r8
            r8.m28821c()
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        Laf:
            r6 = move-exception
            dQ1 r8 = (p000.C10612dQ1) r8
            r8.m28821c()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher.removeProcessedEventsOnSuccess(java.util.List, boolean, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendData(List<AnalyticsEvent> list, InterfaceC8489yF interfaceC8489yF) {
        return new C6556fK(new AnalyticsEventQueueDispatcher$sendData$2(list, this, null));
    }

    private final void startProcessingEvents() {
        UtilsKt.execute(new AnalyticsEventQueueDispatcher$startProcessingEvents$1(this, null));
    }

    public final void addToQueue(AnalyticsEvent event) {
        AbstractC10379bz0.m10865q(event, "event");
        UtilsKt.execute(new AnalyticsEventQueueDispatcher$addToQueue$1(this, event, null));
    }
}
