package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.DisplayRecovererFactory;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.EnumC7472jT;

@Metadata(m32049d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ0\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0096\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00101R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00102¨\u00063"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonGetAdPlayer;", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "openMeasurementRepository", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "offerwallManager", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "orientationRepository", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "displayRecovererFactory", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "currentActivityDataSource", "<init>", "(Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LKG;Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;)V", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "webviewBridge", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webviewContainer", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LjT;", "adType", "Lcom/unity3d/ads/adplayer/AdPlayer;", "invoke", "(Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/adplayer/WebViewContainer;Lcom/unity3d/ads/core/data/model/AdObject;LjT;)Lcom/unity3d/ads/adplayer/AdPlayer;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LKG;", "Lcom/unity3d/ads/core/data/repository/OpenMeasurementRepository;", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "Lcom/unity3d/ads/core/data/datasource/CurrentActivityDataSource;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CommonGetAdPlayer implements GetAdPlayer {
    private final AdRepository adRepository;
    private final ApplicationContextProvider contextProvider;
    private final CurrentActivityDataSource currentActivityDataSource;
    private final AbstractC0685KG defaultDispatcher;
    private final DeviceInfoRepository deviceInfoRepository;
    private final DisplayRecovererFactory displayRecovererFactory;
    private final LifecycleDataSource lifecycleDataSource;
    private final OfferwallManager offerwallManager;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final OrientationRepository orientationRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public CommonGetAdPlayer(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, AbstractC0685KG abstractC0685KG, OpenMeasurementRepository openMeasurementRepository, OfferwallManager offerwallManager, AdRepository adRepository, LifecycleDataSource lifecycleDataSource, OrientationRepository orientationRepository, ApplicationContextProvider applicationContextProvider, DisplayRecovererFactory displayRecovererFactory, CurrentActivityDataSource currentActivityDataSource) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(openMeasurementRepository, "openMeasurementRepository");
        AbstractC10379bz0.m10865q(offerwallManager, "offerwallManager");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(lifecycleDataSource, "lifecycleDataSource");
        AbstractC10379bz0.m10865q(orientationRepository, "orientationRepository");
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(displayRecovererFactory, "displayRecovererFactory");
        AbstractC10379bz0.m10865q(currentActivityDataSource, "currentActivityDataSource");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.defaultDispatcher = abstractC0685KG;
        this.openMeasurementRepository = openMeasurementRepository;
        this.offerwallManager = offerwallManager;
        this.adRepository = adRepository;
        this.lifecycleDataSource = lifecycleDataSource;
        this.orientationRepository = orientationRepository;
        this.contextProvider = applicationContextProvider;
        this.displayRecovererFactory = displayRecovererFactory;
        this.currentActivityDataSource = currentActivityDataSource;
    }

    @Override // com.unity3d.ads.core.domain.GetAdPlayer
    public AdPlayer invoke(WebViewBridge webviewBridge, WebViewContainer webviewContainer, AdObject adObject, EnumC7472jT adType) {
        AbstractC10379bz0.m10865q(webviewBridge, "webviewBridge");
        AbstractC10379bz0.m10865q(webviewContainer, "webviewContainer");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AbstractC10379bz0.m10865q(adType, "adType");
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            throw new IllegalStateException("CommonGetAdPlayer: ApplicationContext not initialized");
        }
        WebViewAdPlayer webViewAdPlayer = new WebViewAdPlayer(webviewBridge, this.deviceInfoRepository, this.sessionRepository, this.defaultDispatcher, this.sendDiagnosticEvent, webviewContainer, adObject.getAdScope());
        if (adType == EnumC7472jT.DIAGNOSTIC_AD_TYPE_FULLSCREEN) {
            String uuid = ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            return new AndroidFullscreenWebViewAdPlayer(webViewAdPlayer, uuid, webviewContainer, this.deviceInfoRepository, this.sessionRepository, this.openMeasurementRepository, this.offerwallManager, this.sendDiagnosticEvent, this.adRepository, this.orientationRepository, applicationContext, this.currentActivityDataSource, this.displayRecovererFactory);
        }
        String uuid2 = ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString();
        AbstractC10379bz0.m10864p(uuid2, "toString(...)");
        return new AndroidEmbeddableWebViewAdPlayer(webViewAdPlayer, uuid2, webviewContainer, this.openMeasurementRepository, this.lifecycleDataSource, applicationContext);
    }
}
