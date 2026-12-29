package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.WorkManager;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C1399V7;
import p000.Zu2;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/work/BackgroundWorker;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "Lcom/unity3d/ads/core/domain/work/UniversalRequestJob;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/unity3d/ads/core/domain/work/UniversalRequestWorkerData;", "universalRequestWorkerData", "LTi2;", "invoke", "(Lcom/unity3d/ads/core/domain/work/UniversalRequestWorkerData;)V", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Landroidx/work/WorkManager;", "workManager$delegate", "Lkotlin/Lazy;", "getWorkManager", "()Landroidx/work/WorkManager;", "workManager", "", "isAvailable", "()Z", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BackgroundWorker {
    public static final String TAG = "UnityAdsBackgroundWorker";
    private final ApplicationContextProvider contextProvider;

    /* renamed from: workManager$delegate, reason: from kotlin metadata */
    private final Lazy workManager;

    public BackgroundWorker(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.workManager = AbstractC13019s81.m34078U(new C1399V7(this, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkManager workManager_delegate$lambda$0(BackgroundWorker backgroundWorker) {
        Context applicationContext = backgroundWorker.contextProvider.getApplicationContext();
        if (applicationContext != null) {
            return Zu2.m9092e(applicationContext);
        }
        throw new IllegalStateException("BackgroundWorker: ApplicationContext not initialized");
    }

    public final WorkManager getWorkManager() {
        return (WorkManager) this.workManager.getValue();
    }

    public final <T extends UniversalRequestJob> void invoke(UniversalRequestWorkerData universalRequestWorkerData) {
        AbstractC10379bz0.m10865q(universalRequestWorkerData, "universalRequestWorkerData");
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final boolean isAvailable() {
        return this.contextProvider.getApplicationContext() != null;
    }
}
