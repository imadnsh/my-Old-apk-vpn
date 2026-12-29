package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.ErrorCallback;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11574jI1;
import p000.C13157t00;
import p000.C9696Ti0;
import p000.InterfaceC10122aQ1;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ^\u0010!\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010'\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/AnalyticsEventRecorder;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "LTi0;", "gson", "LaQ1;", "dataLocalSemaphore", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "metaInfoRetriever", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;LTi0;LaQ1;Lcom/adapty/internal/utils/MetaInfoRetriever;)V", "", C5126m4.i.f35978m0, "", "", "subMap", "Lcom/adapty/internal/data/models/AnalyticsEvent;", "createEvent", "(Ljava/lang/String;Ljava/util/Map;)Lcom/adapty/internal/data/models/AnalyticsEvent;", "event", "LTi2;", "retainEvent", "(Lcom/adapty/internal/data/models/AnalyticsEvent;LyF;)Ljava/lang/Object;", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "customData", "Lkotlin/Function2;", "LyF;", "onEventRegistered", "trackSystemEvent", "(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V", "Lcom/adapty/utils/ErrorCallback;", "completion", "trackEvent", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/internal/data/cache/CacheRepository;", "LTi0;", "LaQ1;", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "sessionId", "Ljava/lang/String;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AnalyticsEventRecorder implements AnalyticsTracker {
    private final CacheRepository cacheRepository;
    private final InterfaceC10122aQ1 dataLocalSemaphore;
    private final C9696Ti0 gson;
    private final MetaInfoRetriever metaInfoRetriever;
    private final String sessionId;

    public AnalyticsEventRecorder(CacheRepository cacheRepository, C9696Ti0 c9696Ti0, InterfaceC10122aQ1 interfaceC10122aQ1, MetaInfoRetriever metaInfoRetriever) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        AbstractC10379bz0.m10865q(interfaceC10122aQ1, "dataLocalSemaphore");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        this.cacheRepository = cacheRepository;
        this.gson = c9696Ti0;
        this.dataLocalSemaphore = interfaceC10122aQ1;
        this.metaInfoRetriever = metaInfoRetriever;
        this.sessionId = UtilsKt.generateUuid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnalyticsEvent createEvent(String eventName, Map<String, ? extends Object> subMap) {
        Object m34972o;
        String formatDateTimeGMT$default = MetaInfoRetriever.formatDateTimeGMT$default(this.metaInfoRetriever, 0L, 1, null);
        String generateUuid = UtilsKt.generateUuid();
        String profileId = this.cacheRepository.getProfileId();
        String str = this.sessionId;
        String installationMetaId = this.cacheRepository.getInstallationMetaId();
        Map<String, ? extends Object> map = subMap == null ? C13157t00.f57499a : subMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof AnalyticsEvent.CustomData) {
                try {
                    m34972o = this.gson.m7080j(value);
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                Throwable m31478a = C11574jI1.m31478a(m34972o);
                if (m31478a == null) {
                    value = (String) m34972o;
                } else {
                    Logger logger = Logger.INSTANCE;
                    AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                    if (logger.canLog(adaptyLogLevel.value)) {
                        AbstractC0804Lz.m4603t(adaptyLogLevel, "Couldn't handle system event. " + m31478a, logger.getLogExecutor());
                    }
                    value = AbstractC8323vk.m35203n("{\"event_name\":\"error\",\"message\":\"", m31478a.getLocalizedMessage(), "\"}");
                }
                if (value == null) {
                    value = "";
                }
            }
            linkedHashMap.put(key, value);
        }
        return new AnalyticsEvent(generateUuid, eventName, profileId, str, installationMetaId, formatDateTimeGMT$default, C5126m4.f35738d, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object retainEvent(com.adapty.internal.data.models.AnalyticsEvent r9, p000.InterfaceC8489yF r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$1
            if (r0 == 0) goto L13
            r0 = r10
            com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$1 r0 = (com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$1 r0 = new com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r9 = r0.Z$0
            java.lang.Object r1 = r0.L$2
            aQ1 r1 = (p000.InterfaceC10122aQ1) r1
            java.lang.Object r2 = r0.L$1
            com.adapty.internal.data.models.AnalyticsEvent r2 = (com.adapty.internal.data.models.AnalyticsEvent) r2
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.data.cloud.AnalyticsEventRecorder r0 = (com.adapty.internal.data.cloud.AnalyticsEventRecorder) r0
            p000.AbstractC13426uh0.m34954S(r10)
            goto L5e
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            p000.AbstractC13426uh0.m34954S(r10)
            boolean r10 = r9.isSystemLog()
            aQ1 r2 = r8.dataLocalSemaphore
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r2
            r0.Z$0 = r10
            r0.label = r3
            r3 = r2
            dQ1 r3 = (p000.C10612dQ1) r3
            java.lang.Object r0 = r3.m28819a(r0)
            if (r0 != r1) goto L5a
            return r1
        L5a:
            r0 = r8
            r1 = r2
            r2 = r9
            r9 = r10
        L5e:
            com.adapty.internal.data.cache.CacheRepository r10 = r0.cacheRepository     // Catch: java.lang.Throwable -> L9e
            com.adapty.internal.data.models.AnalyticsData r10 = r10.getAnalyticsData(r9)     // Catch: java.lang.Throwable -> L9e
            java.util.List r3 = r10.component1()     // Catch: java.lang.Throwable -> L9e
            long r4 = r10.getPrevOrdinal()     // Catch: java.lang.Throwable -> L9e
            r6 = 1
            long r4 = r4 + r6
            r2.setOrdinal(r4)     // Catch: java.lang.Throwable -> L9e
            com.adapty.internal.data.cache.CacheRepository r10 = r0.cacheRepository     // Catch: java.lang.Throwable -> L9e
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch: java.lang.Throwable -> L9e
            com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$lambda$7$$inlined$sortedBy$1 r0 = new com.adapty.internal.data.cloud.AnalyticsEventRecorder$retainEvent$lambda$7$$inlined$sortedBy$1     // Catch: java.lang.Throwable -> L9e
            r0.<init>()     // Catch: java.lang.Throwable -> L9e
            java.util.List r0 = p000.AbstractC8207tz.m34819o1(r0, r3)     // Catch: java.lang.Throwable -> L9e
            r3 = 499(0x1f3, float:6.99E-43)
            java.util.List r0 = p000.AbstractC8207tz.m34821q1(r3, r0)     // Catch: java.lang.Throwable -> L9e
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L9e
            java.util.ArrayList r0 = p000.AbstractC8207tz.m34826v1(r0)     // Catch: java.lang.Throwable -> L9e
            r0.add(r2)     // Catch: java.lang.Throwable -> L9e
            com.adapty.internal.data.models.AnalyticsData r2 = new com.adapty.internal.data.models.AnalyticsData     // Catch: java.lang.Throwable -> L9e
            r2.<init>(r0, r4)     // Catch: java.lang.Throwable -> L9e
            r10.saveAnalyticsData(r2, r9)     // Catch: java.lang.Throwable -> L9e
            dQ1 r1 = (p000.C10612dQ1) r1
            r1.m28821c()
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        L9e:
            r9 = move-exception
            dQ1 r1 = (p000.C10612dQ1) r1
            r1.m28821c()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.AnalyticsEventRecorder.retainEvent(com.adapty.internal.data.models.AnalyticsEvent, yF):java.lang.Object");
    }

    @Override // com.adapty.internal.data.cloud.AnalyticsTracker
    public void trackEvent(String eventName, Map<String, ? extends Object> subMap, Function2 onEventRegistered, ErrorCallback completion) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(onEventRegistered, "onEventRegistered");
        UtilsKt.execute(new AnalyticsEventRecorder$trackEvent$1(this, eventName, subMap, onEventRegistered, completion, null));
    }

    @Override // com.adapty.internal.data.cloud.AnalyticsTracker
    public void trackSystemEvent(AnalyticsEvent.CustomData customData, Function2 onEventRegistered) {
        AbstractC10379bz0.m10865q(customData, "customData");
        AbstractC10379bz0.m10865q(onEventRegistered, "onEventRegistered");
        AnalyticsTracker.DefaultImpls.trackEvent$default(this, AnalyticsEvent.SYSTEM_LOG, AbstractC11112gW0.m29787f0(new Pair(AnalyticsEvent.CUSTOM_DATA, customData)), onEventRegistered, null, 8, null);
    }
}
