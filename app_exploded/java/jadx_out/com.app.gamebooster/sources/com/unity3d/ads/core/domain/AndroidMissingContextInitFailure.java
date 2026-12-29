package com.unity3d.ads.core.domain;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C7740nT;
import p000.EnumC7960qT;
import p000.M10;
import p000.RunnableC1470W9;
import p000.RunnableC1535X9;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;", "", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "getDiagnosticEventRequest", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "<init>", "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;)V", "", "isNewApi", "LTi2;", "reportFailure", "(Z)V", "Lcom/unity3d/ads/IUnityAdsInitializationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "invoke", "(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V", "Lcom/unity3d/ads/InitializationListener;", "(Lcom/unity3d/ads/InitializationListener;)V", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidMissingContextInitFailure {
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private final LifecycleDataSource lifecycleDataSource;

    public AndroidMissingContextInitFailure(DiagnosticEventRepository diagnosticEventRepository, GetDiagnosticEventRequest getDiagnosticEventRequest, LifecycleDataSource lifecycleDataSource) {
        AbstractC10379bz0.m10865q(diagnosticEventRepository, "diagnosticEventRepository");
        AbstractC10379bz0.m10865q(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.lifecycleDataSource = lifecycleDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(IUnityAdsInitializationListener iUnityAdsInitializationListener) {
        iUnityAdsInitializationListener.onInitializationFailed(UnityAds.UnityAdsInitializationError.INVALID_ARGUMENT, UnityAdsErrorKt.MSG_INIT_FAIL_MISSING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2(InitializationListener initializationListener) {
        initializationListener.onInitializationComplete(new UnityAdsError(M10.PUBLIC_ERROR_CODE_INIT_MISSING_CONTEXT.getNumber(), UnityAdsErrorKt.MSG_INIT_FAIL_MISSING_CONTEXT));
    }

    private final void reportFailure(boolean isNewApi) {
        C7740nT invoke;
        DeviceLog.error(UnityAdsErrorKt.MSG_INIT_FAIL_MISSING_CONTEXT);
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        invoke = this.getDiagnosticEventRequest.invoke(EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_FAILURE_TIME, null, AbstractC10949fW0.m29437j0(new Pair("operation", OperationType.INITIALIZATION.toString()), new Pair("reason", "context_null"), new Pair("source", "api"), new Pair("is_retry", "false"), new Pair("new_api", String.valueOf(isNewApi)), new Pair("app_active", String.valueOf(this.lifecycleDataSource.appIsForeground()))), null, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), null, null, null, null, null, (r25 & 1024) != 0 ? null : null);
        diagnosticEventRepository.addDiagnosticEvent(invoke);
    }

    public final void invoke(IUnityAdsInitializationListener listener) {
        if (listener != null) {
            Utilities.wrapCustomerListener(new RunnableC1470W9(listener, 0));
        }
        reportFailure(false);
    }

    public final void invoke(InitializationListener listener) {
        if (listener != null) {
            Utilities.wrapCustomerListener(new RunnableC1535X9(listener, 0));
        }
        reportFailure(true);
    }
}
