package com.adapty.internal.utils;

import android.os.SystemClock;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.common.C1848C;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.utils.LifecycleManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.FN0;
import p000.IN0;
import p000.RunnableC1311Tj;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\"\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2\u0010\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0012J\u000f\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010\u0012J\u000f\u0010&\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010,\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00100\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010-R\u0014\u00101\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00102\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010;\u001a\n :*\u0004\u0018\u000109098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006="}, m32050d2 = {"Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;", "Lcom/adapty/internal/utils/LifecycleManager$StateCallback;", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "Lcom/adapty/internal/domain/ProfileInteractor;", "profileInteractor", "Lcom/adapty/internal/domain/UserAcquisitionInteractor;", "userAcquisitionInteractor", "Lcom/adapty/internal/domain/PurchasesInteractor;", "purchasesInteractor", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "<init>", "(Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V", "LTi2;", "updateWebPaywallProfileRefreshStartTimeIfNeeded", "()V", "cancelScheduledRequests", "handleAppOpenedEvent", "handleRequestCrossPlacementInfo", "handleSyncUnsyncedValidateData", "handleRegisterInstall", "", "initialDelayMillis", "scheduleGetProfileRequest", "(J)V", "getProfileRefreshDelay", "()J", "Lkotlin/Function0;", "delayMillisProvider", "Ly90;", "call", "runPeriodically", "(JLte0;Lte0;LyF;)Ljava/lang/Object;", "restart", "onGoForeground", "onGoBackground", "Lcom/adapty/internal/domain/ProfileInteractor;", "Lcom/adapty/internal/domain/UserAcquisitionInteractor;", "Lcom/adapty/internal/domain/PurchasesInteractor;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Lcom/adapty/internal/data/cache/CacheRepository;", "PERIODIC_REQUEST_INTERVAL", "J", "APP_OPENED_EVENT_MIN_INTERVAL", "CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL", "WEB_PAYWALL_OPENED_MAX_DURATION", "WEB_PAYWALL_FREQUENT_REFRESH_DURATION", "WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL", "LZA0;", "scheduleGetProfileJob", "LZA0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "areRequestsAllowed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "appOpenedHandlingExecutor", "Ljava/util/concurrent/ExecutorService;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LifecycleAwareRequestRunner implements LifecycleManager.StateCallback {
    private final long APP_OPENED_EVENT_MIN_INTERVAL;
    private final long CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL;
    private final long PERIODIC_REQUEST_INTERVAL;
    private final long WEB_PAYWALL_FREQUENT_REFRESH_DURATION;
    private final long WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL;
    private final long WEB_PAYWALL_OPENED_MAX_DURATION;
    private final AnalyticsTracker analyticsTracker;
    private final ExecutorService appOpenedHandlingExecutor;
    private final AtomicBoolean areRequestsAllowed;
    private final CacheRepository cacheRepository;
    private final ProfileInteractor profileInteractor;
    private final PurchasesInteractor purchasesInteractor;
    private ZA0 scheduleGetProfileJob;
    private final UserAcquisitionInteractor userAcquisitionInteractor;

    public LifecycleAwareRequestRunner(LifecycleManager lifecycleManager, ProfileInteractor profileInteractor, UserAcquisitionInteractor userAcquisitionInteractor, PurchasesInteractor purchasesInteractor, AnalyticsTracker analyticsTracker, CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(profileInteractor, "profileInteractor");
        AbstractC10379bz0.m10865q(userAcquisitionInteractor, "userAcquisitionInteractor");
        AbstractC10379bz0.m10865q(purchasesInteractor, "purchasesInteractor");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.profileInteractor = profileInteractor;
        this.userAcquisitionInteractor = userAcquisitionInteractor;
        this.purchasesInteractor = purchasesInteractor;
        this.analyticsTracker = analyticsTracker;
        this.cacheRepository = cacheRepository;
        this.PERIODIC_REQUEST_INTERVAL = 60000L;
        this.APP_OPENED_EVENT_MIN_INTERVAL = 60000L;
        this.CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL = 60000L;
        this.WEB_PAYWALL_OPENED_MAX_DURATION = 1200000L;
        this.WEB_PAYWALL_FREQUENT_REFRESH_DURATION = 300000L;
        this.WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL = C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        lifecycleManager.stateCallback = this;
        this.areRequestsAllowed = new AtomicBoolean(false);
        this.appOpenedHandlingExecutor = Executors.newSingleThreadExecutor();
    }

    private final void cancelScheduledRequests() {
        ZA0 za0;
        ZA0 za02 = this.scheduleGetProfileJob;
        if (za02 != null && za02.isActive() && (za0 = this.scheduleGetProfileJob) != null) {
            za0.mo8854c(null);
        }
        this.scheduleGetProfileJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getProfileRefreshDelay() {
        long currentTimeMillis = System.currentTimeMillis();
        long lastWebPaywallOpenedTime = this.cacheRepository.getLastWebPaywallOpenedTime();
        if (lastWebPaywallOpenedTime > 0 && currentTimeMillis - lastWebPaywallOpenedTime < this.WEB_PAYWALL_OPENED_MAX_DURATION) {
            long lastWebPaywallProfileRefreshStartTime = this.cacheRepository.getLastWebPaywallProfileRefreshStartTime();
            if (lastWebPaywallProfileRefreshStartTime > lastWebPaywallOpenedTime && currentTimeMillis - lastWebPaywallProfileRefreshStartTime < this.WEB_PAYWALL_FREQUENT_REFRESH_DURATION) {
                return this.WEB_PAYWALL_FREQUENT_REFRESH_INTERVAL;
            }
        }
        return this.PERIODIC_REQUEST_INTERVAL;
    }

    private final void handleAppOpenedEvent() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.APP_OPENED_EVENT_MIN_INTERVAL;
        long lastAppOpenedTime = elapsedRealtime - this.cacheRepository.getLastAppOpenedTime();
        if (0 > lastAppOpenedTime || lastAppOpenedTime > j) {
            AnalyticsTracker.DefaultImpls.trackEvent$default(this.analyticsTracker, "app_opened", null, null, new IN0(this, elapsedRealtime), 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAppOpenedEvent$lambda$1(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, long j, AdaptyError adaptyError) {
        AbstractC10379bz0.m10865q(lifecycleAwareRequestRunner, "this$0");
        if (adaptyError == null) {
            lifecycleAwareRequestRunner.appOpenedHandlingExecutor.execute(new RunnableC1311Tj(lifecycleAwareRequestRunner, j, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAppOpenedEvent$lambda$1$lambda$0(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, long j) {
        AbstractC10379bz0.m10865q(lifecycleAwareRequestRunner, "this$0");
        lifecycleAwareRequestRunner.cacheRepository.saveLastAppOpenedTime(j);
    }

    private final void handleRegisterInstall() {
        UtilsKt.execute(new LifecycleAwareRequestRunner$handleRegisterInstall$1(this, null));
    }

    private final void handleRequestCrossPlacementInfo() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.CROSSPLACEMENT_INFO_REQUEST_MIN_INTERVAL;
        long lastRequestedCrossPlacementInfoTime = elapsedRealtime - this.cacheRepository.getLastRequestedCrossPlacementInfoTime();
        if (0 > lastRequestedCrossPlacementInfoTime || lastRequestedCrossPlacementInfoTime > j) {
            UtilsKt.execute(new LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1(this, elapsedRealtime, null));
        }
    }

    private final void handleSyncUnsyncedValidateData() {
        UtilsKt.execute(new LifecycleAwareRequestRunner$handleSyncUnsyncedValidateData$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        if (p000.FB1.m2152Y(r11, r0) != r1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (p000.FB1.m2152Y(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a3 -> B:12:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runPeriodically(long r9, p000.InterfaceC13254te0 r11, p000.InterfaceC13254te0 r12, p000.InterfaceC8489yF r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$1
            if (r0 == 0) goto L13
            r0 = r13
            com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$1 r0 = (com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$1 r0 = new com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$1
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L59
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r9 = r0.L$1
            te0 r9 = (p000.InterfaceC13254te0) r9
            java.lang.Object r10 = r0.L$0
            te0 r10 = (p000.InterfaceC13254te0) r10
            p000.AbstractC13426uh0.m34954S(r13)
        L34:
            r12 = r9
            r11 = r10
            goto L6f
        L37:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3f:
            java.lang.Object r9 = r0.L$1
            te0 r9 = (p000.InterfaceC13254te0) r9
            java.lang.Object r10 = r0.L$0
            te0 r10 = (p000.InterfaceC13254te0) r10
            p000.AbstractC13426uh0.m34954S(r13)
            goto L8f
        L4b:
            java.lang.Object r9 = r0.L$1
            r12 = r9
            te0 r12 = (p000.InterfaceC13254te0) r12
            java.lang.Object r9 = r0.L$0
            r11 = r9
            te0 r11 = (p000.InterfaceC13254te0) r11
            p000.AbstractC13426uh0.m34954S(r13)
            goto L6f
        L59:
            p000.AbstractC13426uh0.m34954S(r13)
            r6 = 0
            int r13 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r13 <= 0) goto L6f
            r0.L$0 = r11
            r0.L$1 = r12
            r0.label = r5
            java.lang.Object r9 = p000.FB1.m2152Y(r9, r0)
            if (r9 != r1) goto L6f
            goto La5
        L6f:
            java.lang.Object r9 = r12.invoke()
            y90 r9 = (p000.InterfaceC13999y90) r9
            com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$2 r10 = new com.adapty.internal.utils.LifecycleAwareRequestRunner$runPeriodically$2
            r13 = 0
            r10.<init>(r13)
            J90 r13 = new J90
            r13.<init>(r9, r10)
            r0.L$0 = r11
            r0.L$1 = r12
            r0.label = r4
            java.lang.Object r9 = p000.C90.m1105r(r13, r0)
            if (r9 != r1) goto L8d
            goto La5
        L8d:
            r10 = r11
            r9 = r12
        L8f:
            java.lang.Object r11 = r10.invoke()
            java.lang.Number r11 = (java.lang.Number) r11
            long r11 = r11.longValue()
            r0.L$0 = r10
            r0.L$1 = r9
            r0.label = r3
            java.lang.Object r11 = p000.FB1.m2152Y(r11, r0)
            if (r11 != r1) goto L34
        La5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.LifecycleAwareRequestRunner.runPeriodically(long, te0, te0, yF):java.lang.Object");
    }

    private final void scheduleGetProfileRequest(long initialDelayMillis) {
        this.scheduleGetProfileJob = UtilsKt.execute(new LifecycleAwareRequestRunner$scheduleGetProfileRequest$1(this, initialDelayMillis, null));
    }

    private final void updateWebPaywallProfileRefreshStartTimeIfNeeded() {
        long currentTimeMillis = System.currentTimeMillis();
        long lastWebPaywallOpenedTime = this.cacheRepository.getLastWebPaywallOpenedTime();
        if (lastWebPaywallOpenedTime <= 0 || currentTimeMillis - lastWebPaywallOpenedTime >= this.WEB_PAYWALL_OPENED_MAX_DURATION) {
            return;
        }
        long lastWebPaywallProfileRefreshStartTime = this.cacheRepository.getLastWebPaywallProfileRefreshStartTime();
        if (lastWebPaywallProfileRefreshStartTime == 0 || lastWebPaywallProfileRefreshStartTime < lastWebPaywallOpenedTime) {
            this.cacheRepository.saveLastWebPaywallProfileRefreshStartTime(currentTimeMillis);
        }
    }

    @Override // com.adapty.internal.utils.LifecycleManager.StateCallback
    public void onGoBackground() {
        cancelScheduledRequests();
    }

    @Override // com.adapty.internal.utils.LifecycleManager.StateCallback
    public void onGoForeground() {
        if (this.areRequestsAllowed.get()) {
            handleAppOpenedEvent();
            handleRequestCrossPlacementInfo();
            handleRegisterInstall();
            handleSyncUnsyncedValidateData();
            updateWebPaywallProfileRefreshStartTimeIfNeeded();
            scheduleGetProfileRequest(0L);
        }
    }

    public final void restart() {
        cancelScheduledRequests();
        this.areRequestsAllowed.set(true);
        if (ProcessLifecycleOwner.f21152i.f21158f.f19234d.m2258a(FN0.f4192e)) {
            handleAppOpenedEvent();
            handleRequestCrossPlacementInfo();
            handleRegisterInstall();
            handleSyncUnsyncedValidateData();
            scheduleGetProfileRequest(this.PERIODIC_REQUEST_INTERVAL);
        }
    }
}
