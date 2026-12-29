package com.unity3d.ads.core.data.datasource;

import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C0756LG;
import p000.C11037g02;
import p000.C8475y2;
import p000.C90;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.W31;
import p000.W90;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AppForegroundDurationObserver;", "Lcom/unity3d/ads/core/data/datasource/ForegroundDurationReader;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "LKG;", "defaultDispatcher", "Lkotlin/Function0;", "", "elapsedRealtimeProvider", "initTimeProvider", "<init>", "(Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;LKG;Lte0;Lte0;)V", "initTime", "now", "currentAccumulatedBackgroundMs", "(JJ)J", "LTi2;", "onBackground", "()V", "onForeground", "invoke", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "LKG;", "Lte0;", "LW31;", "", "isRunning", "LW31;", "Ljava/util/concurrent/atomic/AtomicLong;", "accumulatedBackgroundMs", "Ljava/util/concurrent/atomic/AtomicLong;", "backgroundStartMs", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInBackground", "Ljava/util/concurrent/atomic/AtomicBoolean;", "LSG;", "scope", "LSG;", "getSessionDurationInForegroundMs", "()J", "sessionDurationInForegroundMs", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AppForegroundDurationObserver implements ForegroundDurationReader {
    private final AtomicLong accumulatedBackgroundMs;
    private final AtomicLong backgroundStartMs;
    private final AbstractC0685KG defaultDispatcher;
    private final InterfaceC13254te0 elapsedRealtimeProvider;
    private final InterfaceC13254te0 initTimeProvider;
    private final AtomicBoolean isInBackground;
    private final W31 isRunning;
    private final LifecycleDataSource lifecycleDataSource;
    private final InterfaceC1218SG scope;

    public AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, AbstractC0685KG abstractC0685KG, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "elapsedRealtimeProvider");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "initTimeProvider");
        this.lifecycleDataSource = lifecycleDataSource;
        this.defaultDispatcher = abstractC0685KG;
        this.elapsedRealtimeProvider = interfaceC13254te0;
        this.initTimeProvider = interfaceC13254te02;
        this.isRunning = AbstractC8978Ga2.m2690d(Boolean.FALSE);
        this.accumulatedBackgroundMs = new AtomicLong(0L);
        this.backgroundStartMs = new AtomicLong(0L);
        this.isInBackground = new AtomicBoolean(false);
        this.scope = AbstractC1676ZI.m8923b(abstractC0685KG.plus(new C5742x3ffe4ae4(C0756LG.f8560a)));
    }

    private final long currentAccumulatedBackgroundMs(long initTime, long now) {
        long j = this.accumulatedBackgroundMs.get();
        return !this.isInBackground.get() ? j : Math.max(0L, now - Math.max(this.backgroundStartMs.get(), initTime)) + j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackground() {
        if (this.isInBackground.compareAndSet(false, true)) {
            this.backgroundStartMs.set(((Number) this.elapsedRealtimeProvider.invoke()).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onForeground() {
        if (this.isInBackground.compareAndSet(true, false)) {
            long longValue = ((Number) this.initTimeProvider.invoke()).longValue();
            if (longValue == 0) {
                return;
            }
            long max = Math.max(this.backgroundStartMs.get(), longValue);
            this.accumulatedBackgroundMs.addAndGet(Math.max(0L, ((Number) this.elapsedRealtimeProvider.invoke()).longValue() - max));
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.ForegroundDurationReader
    public long getSessionDurationInForegroundMs() {
        long longValue = ((Number) this.initTimeProvider.invoke()).longValue();
        if (longValue == 0) {
            return 0L;
        }
        long longValue2 = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
        return Math.max(0L, (longValue2 - longValue) - currentAccumulatedBackgroundMs(longValue, longValue2));
    }

    public final void invoke() {
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        W31 w31 = this.isRunning;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        if (!this.lifecycleDataSource.appIsForeground()) {
            this.isInBackground.set(true);
            long longValue = ((Number) this.initTimeProvider.invoke()).longValue();
            AtomicLong atomicLong = this.backgroundStartMs;
            if (longValue == 0) {
                longValue = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
            }
            atomicLong.set(longValue);
        }
        C90.m1066R(new W90(this.lifecycleDataSource.getAppActive(), new AppForegroundDurationObserver$invoke$2(this, null), 2), this.scope);
    }

    public /* synthetic */ AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, AbstractC0685KG abstractC0685KG, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleDataSource, abstractC0685KG, (i & 4) != 0 ? new C8475y2(5) : interfaceC13254te0, (i & 8) != 0 ? new C8475y2(6) : interfaceC13254te02);
    }
}
