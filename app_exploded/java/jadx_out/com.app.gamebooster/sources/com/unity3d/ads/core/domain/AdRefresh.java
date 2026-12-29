package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.safedk.android.analytics.events.CrashEvent;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.ftp.FTPReply;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.AbstractC9042Hf0;
import p000.C1582Xt;
import p000.C1993c5;
import p000.C7507k0;
import p000.C8079s5;
import p000.C8145t5;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.W90;

@Metadata(m32049d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'R8\u0010+\u001a&\u0012\f\u0012\n )*\u0004\u0018\u00010\u00180\u0018 )*\u0012\u0012\f\u0012\n )*\u0004\u0018\u00010\u00180\u0018\u0018\u00010*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AdRefresh;", "", "LSG;", "scope", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/domain/CacheAssets;", "cacheAssets", "Lcom/unity3d/ads/core/domain/Refresh;", "refresh", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Ly90;", "", "broadcastEvents", "<init>", "(LSG;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ly90;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LTi2;", "refreshAd", "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/DeferredAdPlayer;", "player", "Lus;", "token", "applyRefresh", "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/DeferredAdPlayer;Lus;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/AdRefreshState;", "outcome", CrashEvent.f40716e, "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V", "startRequestObserver", "()V", "LSG;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/domain/CacheAssets;", "Lcom/unity3d/ads/core/domain/Refresh;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Ly90;", "", "kotlin.jvm.PlatformType", "", "refreshing", "Ljava/util/Set;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdRefresh {
    private final AdRepository adRepository;
    private final InterfaceC13999y90 broadcastEvents;
    private final CacheAssets cacheAssets;
    private final AtomicBoolean isRunning;
    private final Refresh refresh;
    private final Set<AbstractC8264us> refreshing;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AdRefresh(InterfaceC1218SG interfaceC1218SG, AdRepository adRepository, CacheAssets cacheAssets, Refresh refresh, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC13999y90 interfaceC13999y90) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(cacheAssets, "cacheAssets");
        AbstractC10379bz0.m10865q(refresh, "refresh");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC13999y90, "broadcastEvents");
        this.scope = interfaceC1218SG;
        this.adRepository = adRepository;
        this.cacheAssets = cacheAssets;
        this.refresh = refresh;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.broadcastEvents = interfaceC13999y90;
        this.refreshing = Collections.newSetFromMap(new ConcurrentHashMap());
        this.isRunning = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x005f, code lost:
    
        if (r10 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object applyRefresh(com.unity3d.ads.core.data.model.AdObject r7, com.unity3d.ads.adplayer.DeferredAdPlayer r8, p000.AbstractC8264us r9, p000.InterfaceC8489yF r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AdRefresh.applyRefresh(com.unity3d.ads.core.data.model.AdObject, com.unity3d.ads.adplayer.DeferredAdPlayer, us, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C8145t5 applyRefresh$lambda$7$lambda$6(C1993c5 c1993c5, C8145t5 c8145t5) {
        AbstractC10379bz0.m10865q(c8145t5, "stored");
        AbstractC9042Hf0 m36801toBuilder = c8145t5.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
        C8079s5 c8079s5 = (C8079s5) m36801toBuilder;
        AbstractC8264us m10946e = c1993c5.m10946e();
        AbstractC10379bz0.m10864p(m10946e, "getAdData(...)");
        c8079s5.m34048b(m10946e);
        AbstractC8264us m10947f = c1993c5.m10947f();
        AbstractC10379bz0.m10864p(m10947f, "getAdDataRefreshToken(...)");
        c8079s5.m34049c(m10947f);
        AbstractC8264us m10950j = c1993c5.m10950j();
        AbstractC10379bz0.m10864p(m10950j, "getTrackingToken(...)");
        c8079s5.m34055i(m10950j);
        C1582Xt m10948g = c1993c5.m10948g();
        AbstractC10379bz0.m10864p(m10948g, "getCampaignMetadata(...)");
        c8079s5.m34051e(m10948g);
        AbstractC3086e build = c8079s5.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C8145t5) build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(6:11|12|13|14|(1:16)|17)(2:20|21))(1:22))(4:33|(1:35)(1:51)|(3:37|(1:50)(1:41)|(2:46|(1:48)))|17)|23|(2:25|26)(3:27|(1:29)|30)))|56|6|7|(0)(0)|23|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d2, code lost:
    
        if (applyRefresh(r10, r2, r11, r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d4, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        if (r4 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0035, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e7, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0032, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d7, code lost:
    
        r11 = p000.AbstractC13426uh0.m34972o(r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshAd(com.unity3d.ads.core.data.model.AdObject r10, p000.InterfaceC8489yF r11) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AdRefresh.refreshAd(com.unity3d.ads.core.data.model.AdObject, yF):java.lang.Object");
    }

    private final void report(AdObject adObject, AdRefreshState outcome) {
        adObject.setAdRefreshState(outcome);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_ad_refresh_outcome", (Double) null, AbstractC0804Lz.m4599p("reason", outcome.name()), (Map) null, adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 startRequestObserver$lambda$2(AdRefresh adRefresh, Throwable th) {
        adRefresh.isRunning.set(false);
        return Ti2.f14964a;
    }

    public final void startRequestObserver() {
        if (this.isRunning.compareAndSet(false, true)) {
            final InterfaceC13999y90 interfaceC13999y90 = this.broadcastEvents;
            C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1

                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2 */
                public static final class C57602<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ AdRefresh this$0;

                    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2", m28806f = "AdRefresh.kt", m28807l = {50}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends AbstractC0017AF {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                            super(interfaceC8489yF);
                        }

                        @Override // p000.AbstractC7556km
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C57602.this.emit(null, this);
                        }
                    }

                    public C57602(A90 a90, AdRefresh adRefresh) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = adRefresh;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    @Override // p000.A90
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1.C57602.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r7
                            com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1.C57602.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1$2$1
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r7)
                            goto L5e
                        L27:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r7)
                            A90 r7 = r5.$this_unsafeFlow
                            r2 = r6
                            java.lang.String r2 = (java.lang.String) r2
                            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L43
                            r4.<init>(r2)     // Catch: java.lang.Throwable -> L43
                            java.lang.String r2 = "eventType"
                            java.lang.String r2 = r4.optString(r2)     // Catch: java.lang.Throwable -> L43
                            goto L48
                        L43:
                            r2 = move-exception
                            iI1 r2 = p000.AbstractC13426uh0.m34972o(r2)
                        L48:
                            boolean r4 = r2 instanceof p000.C11411iI1
                            if (r4 == 0) goto L4d
                            r2 = 0
                        L4d:
                            java.lang.String r4 = "AD_REFRESH"
                            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r4)
                            if (r2 == 0) goto L5e
                            r0.label = r3
                            java.lang.Object r6 = r7.emit(r6, r0)
                            if (r6 != r1) goto L5e
                            return r1
                        L5e:
                            Ti2 r6 = p000.Ti2.f14964a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$$inlined$filter$1.C57602.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C57602(a90, this), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            }, new AdRefresh$startRequestObserver$2(this, null), 2), this.scope).mo8849A(new C7507k0(this, 3));
        }
    }

    public /* synthetic */ AdRefresh(InterfaceC1218SG interfaceC1218SG, AdRepository adRepository, CacheAssets cacheAssets, Refresh refresh, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC13999y90 interfaceC13999y90, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1218SG, adRepository, cacheAssets, refresh, sendDiagnosticEvent, (i & 32) != 0 ? AdPlayer.INSTANCE.getBroadcastEventChannel() : interfaceC13999y90);
    }
}
