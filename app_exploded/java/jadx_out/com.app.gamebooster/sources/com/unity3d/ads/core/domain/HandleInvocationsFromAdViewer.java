package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import com.unity3d.ads.core.data.model.AdData;
import com.unity3d.ads.core.data.model.AdDataRefreshToken;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ImpressionConfig;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.p018om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.p018om.GetOmData;
import com.unity3d.ads.core.domain.p018om.IsOMActivated;
import com.unity3d.ads.core.domain.p018om.OmFinishSession;
import com.unity3d.ads.core.domain.p018om.OmImpressionOccurred;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.p020di.IServiceComponent;
import com.unity3d.services.core.p020di.IServiceProvider;
import com.unity3d.services.core.p020di.IServicesRegistry;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C0374Fi;
import p000.C11799kj0;
import p000.C12125mj0;
import p000.C8475y2;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0086\u0002¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "Lcom/unity3d/services/core/di/IServiceComponent;", "<init>", "()V", "invoke", "", "", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/ExposedFunction;", "adData", HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class HandleInvocationsFromAdViewer implements IServiceComponent {
    public static final String KEY_ACTION = "action";
    public static final String KEY_AD_DATA = "adData";
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";
    public static final String KEY_AD_REFRESH_INVALIDATION_REASON = "invalidationReason";
    public static final String KEY_AD_STRING = "adString";
    public static final String KEY_AD_TYPE = "type";
    public static final String KEY_AD_UNIT_ID = "adUnitId";
    public static final String KEY_DOWNLOAD_PRIORITY = "priority";
    public static final String KEY_DOWNLOAD_URL = "url";
    public static final String KEY_EXTRAS = "extras";
    public static final String KEY_FLAGS = "flags";
    public static final String KEY_FLAG_MIN_SDK = "minSdk";
    public static final String KEY_FLAG_VALUE = "value";
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";
    public static final String KEY_IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";
    public static final String KEY_IS_HEADER_BIDDING = "isHeaderBidding";
    public static final String KEY_LOAD_OPTIONS = "loadOptions";
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";
    public static final String KEY_OMID = "openMeasurement";
    public static final String KEY_OMJS_SERVICE = "serviceFilePath";
    public static final String KEY_OMJS_SESSION = "sessionFilePath";
    public static final String KEY_OM_PARTNER = "partnerName";
    public static final String KEY_OM_PARTNER_VERSION = "partnerVersion";
    public static final String KEY_OM_VERSION = "version";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_PAYLOAD = "payload";
    public static final String KEY_PAYLOAD_VERSION = "payloadVersion";
    public static final String KEY_PLACEMENT_ID = "placementId";
    public static final String KEY_PLACEMENT_NAME = "placementName";
    public static final String KEY_PRIVACY_UPDATE_CONTENT = "content";
    public static final String KEY_PRIVACY_UPDATE_VERSION = "version";
    public static final String KEY_QUERY_ID = "queryId";
    public static final String KEY_TRACKING_TOKEN = "trackingToken";
    public static final String KEY_USE_ACTIVITY_FOR_RESULT = "useActivityForResult";
    public static final String KEY_VIDEO_LENGTH = "videoLength";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$0(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        IServicesRegistry registry = handleInvocationsFromAdViewer.getServiceProvider().getRegistry();
        JF1 jf1 = IF1.f6249a;
        return CommonAdViewerExposedFunctionsKt.m36836getAdContextyLuu4LI((AndroidGetAdPlayerContext) registry.getService("", jf1.mo3768b(AndroidGetAdPlayerContext.class)), str, str2, str3, (IsOMActivated) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", jf1.mo3768b(IsOMActivated.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$1(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getConnectionType((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$10(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.canOpenIntent((CanOpenIntent) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(CanOpenIntent.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$12(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendOperativeEvent((GetOperativeEventApi) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(GetOperativeEventApi.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$2(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$20(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$21(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$22(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$23(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$24(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$25(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$26(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getSessionToken((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$27(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.markCampaignStateShown((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$28(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.refreshAdData((Refresh) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(Refresh.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$29(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendAdViewerRequest((SendAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SendAdViewerRequest.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$3(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$30(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.updateCampaignState((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$32(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.sendPrivacyUpdateRequest((SendPrivacyUpdateRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SendPrivacyUpdateRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$33(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent((SendDiagnosticEvent) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SendDiagnosticEvent.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$34(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$35(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        IServicesRegistry registry = handleInvocationsFromAdViewer.getServiceProvider().getRegistry();
        JF1 jf1 = IF1.f6249a;
        return CommonAdViewerExposedFunctionsKt.download((CacheFile) registry.getService("", jf1.mo3768b(CacheFile.class)), adObject, (SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", jf1.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$36(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.downloadWithProgress((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(CacheFile.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$37(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isFileCached((GetIsFileCache) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(GetIsFileCache.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$38(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omStartSession((AndroidOmInteraction) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(AndroidOmInteraction.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$39(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omFinishSession((OmFinishSession) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(OmFinishSession.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$4(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenHeight((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$40(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omImpression((OmImpressionOccurred) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(OmImpressionOccurred.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$41(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.omGetData((GetOmData) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(GetOmData.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$42(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isAttributionAvailable((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(AndroidAttribution.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$43(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterView((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$44(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterClick((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$45(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$46(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$47(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenReset((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$48(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.loadOfferwallAd((LoadOfferwallAd) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(LoadOfferwallAd.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$5(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenWidth((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$50(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isOfferwallAdReady((GetIsOfferwallAdReady) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(GetIsOfferwallAdReady.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$51(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.GET, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$52(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.POST, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$53(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.HEAD, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$55(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getExtra((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$6(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getBlackPixelPercentage((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$7(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.captureScreenshot((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$8(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.openUrl(adObject, (HandleOpenUrl) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(HandleOpenUrl.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$9(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.openUrlWithFlags(adObject, (OpenUrlWithFlags) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", IF1.f6249a.mo3768b(OpenUrlWithFlags.class)));
    }

    @Override // com.unity3d.services.core.p020di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public final Map<String, InterfaceC13254te0> invoke(String adData, String adDataRefreshToken, String impressionConfig, final AdObject adObject) {
        AbstractC10379bz0.m10865q(adData, "adData");
        AbstractC10379bz0.m10865q(adDataRefreshToken, KEY_AD_DATA_REFRESH_TOKEN);
        AbstractC10379bz0.m10865q(impressionConfig, KEY_IMPRESSION_CONFIG);
        AbstractC10379bz0.m10865q(adObject, "adObject");
        final int i = 0;
        final int i2 = 9;
        final int i3 = 13;
        final int i4 = 18;
        final int i5 = 23;
        final int i6 = 8;
        final int i7 = 1;
        final int i8 = 1;
        final int i9 = 2;
        final int i10 = 3;
        final int i11 = 4;
        final int i12 = 5;
        final int i13 = 6;
        final int i14 = 7;
        final int i15 = 0;
        final int i16 = 10;
        final int i17 = 11;
        final int i18 = 12;
        final int i19 = 14;
        final int i20 = 15;
        final int i21 = 16;
        final int i22 = 17;
        final int i23 = 19;
        final int i24 = 20;
        final int i25 = 21;
        final int i26 = 22;
        final int i27 = 2;
        return AbstractC10949fW0.m29437j0(new Pair(ExposedFunctionLocation.GET_AD_CONTEXT, new C0374Fi(this, AdData.m36807constructorimpl(adData), ImpressionConfig.m36828constructorimpl(impressionConfig), AdDataRefreshToken.m36814constructorimpl(adDataRefreshToken), adObject)), new Pair(ExposedFunctionLocation.GET_CONNECTION_TYPE, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_DEVICE_VOLUME, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i2) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_DEVICE_MAX_VOLUME, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i3) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SCREEN_HEIGHT, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i4) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SCREEN_WIDTH, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i5) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_BLACK_PIXEL_PERCENTAGE, new C11799kj0(this, adObject, 16)), new Pair(ExposedFunctionLocation.CAPTURE_SCREENSHOT, new C11799kj0(this, adObject, 17)), new Pair(ExposedFunctionLocation.OPEN_URL, new C11799kj0(adObject, this, 18)), new Pair(ExposedFunctionLocation.OPEN_URL_WITH_FLAGS, new C11799kj0(adObject, this, 19)), new Pair(ExposedFunctionLocation.CAN_OPEN_INTENT, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i6) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_ORIENTATION, new InterfaceC13254te0() { // from class: lj0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction updateTrackingToken;
                ExposedFunction orientation;
                ExposedFunction opportunityTTL;
                switch (i7) {
                    case 0:
                        updateTrackingToken = CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                        return updateTrackingToken;
                    case 1:
                        orientation = CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                        return orientation;
                    default:
                        opportunityTTL = CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                        return opportunityTTL;
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_OPERATIVE_EVENT, new C11799kj0(this, adObject, 13)), new Pair(ExposedFunctionLocation.STORAGE_WRITE, new C8475y2(29)), new Pair(ExposedFunctionLocation.STORAGE_READ, new C12125mj0(0)), new Pair(ExposedFunctionLocation.STORAGE_DELETE, new C12125mj0(1)), new Pair(ExposedFunctionLocation.STORAGE_CLEAR, new C12125mj0(2)), new Pair(ExposedFunctionLocation.STORAGE_GET_KEYS, new C12125mj0(3)), new Pair(ExposedFunctionLocation.STORAGE_GET, new C12125mj0(4)), new Pair(ExposedFunctionLocation.STORAGE_SET, new C8475y2(27)), new Pair(ExposedFunctionLocation.GET_PRIVACY_FSM, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i8) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_PRIVACY_FSM, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i9) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_PRIVACY, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i10) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_PRIVACY, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i11) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_ALLOWED_PII, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i12) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_ALLOWED_PII, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i13) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SESSION_TOKEN, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i14) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.MARK_CAMPAIGN_STATE_SHOWN, new C11799kj0(this, adObject, 0)), new Pair(ExposedFunctionLocation.REFRESH_AD_DATA, new C11799kj0(this, adObject, 1)), new Pair(ExposedFunctionLocation.SEND_AD_VIEWER_REQUEST, new C11799kj0(this, adObject, 2)), new Pair(ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE, new C11799kj0(this, adObject, 3)), new Pair(ExposedFunctionLocation.UPDATE_TRACKING_TOKEN, new InterfaceC13254te0() { // from class: lj0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction updateTrackingToken;
                ExposedFunction orientation;
                ExposedFunction opportunityTTL;
                switch (i15) {
                    case 0:
                        updateTrackingToken = CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                        return updateTrackingToken;
                    case 1:
                        orientation = CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                        return orientation;
                    default:
                        opportunityTTL = CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                        return opportunityTTL;
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_PRIVACY_UPDATE_REQUEST, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i16) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_DIAGNOSTIC_EVENT, new C11799kj0(this, adObject, 4)), new Pair(ExposedFunctionLocation.INCREMENT_BANNER_IMPRESSION_COUNT, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i17) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.DOWNLOAD, new C11799kj0(this, adObject, 5)), new Pair(ExposedFunctionLocation.DOWNLOAD_WITH_PROGRESS, new C11799kj0(this, adObject, 6)), new Pair(ExposedFunctionLocation.IS_FILE_CACHED, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i18) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.OM_START_SESSION, new C11799kj0(this, adObject, 7)), new Pair(ExposedFunctionLocation.OM_FINISH_SESSION, new C11799kj0(this, adObject, 8)), new Pair(ExposedFunctionLocation.OM_IMPRESSION, new C11799kj0(this, adObject, 9)), new Pair(ExposedFunctionLocation.OM_GET_DATA, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i19) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.IS_ATTRIBUTION_AVAILABLE, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i20) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.ATTRIBUTION_REGISTER_VIEW, new C11799kj0(this, adObject, 10)), new Pair(ExposedFunctionLocation.ATTRIBUTION_REGISTER_CLICK, new C11799kj0(this, adObject, 11)), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_WINS, new C11799kj0(this, adObject, 12)), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_STARTS, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i21) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_RESET, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i22) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.LOAD_OFFERWALL_AD, new C11799kj0(this, adObject, 14)), new Pair(ExposedFunctionLocation.SHOW_OFFERWALL_AD, new C8475y2(28)), new Pair(ExposedFunctionLocation.IS_OFFERWALL_AD_READY, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i23) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_GET, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i24) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_POST, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i25) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_HEAD, new InterfaceC13254te0(this) { // from class: jj0

            /* renamed from: b */
            public final /* synthetic */ HandleInvocationsFromAdViewer f50280b;

            {
                this.f50280b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction invoke$lambda$1;
                ExposedFunction invoke$lambda$20;
                ExposedFunction invoke$lambda$21;
                ExposedFunction invoke$lambda$22;
                ExposedFunction invoke$lambda$23;
                ExposedFunction invoke$lambda$24;
                ExposedFunction invoke$lambda$25;
                ExposedFunction invoke$lambda$26;
                ExposedFunction invoke$lambda$10;
                ExposedFunction invoke$lambda$2;
                ExposedFunction invoke$lambda$32;
                ExposedFunction invoke$lambda$34;
                ExposedFunction invoke$lambda$37;
                ExposedFunction invoke$lambda$3;
                ExposedFunction invoke$lambda$41;
                ExposedFunction invoke$lambda$42;
                ExposedFunction invoke$lambda$46;
                ExposedFunction invoke$lambda$47;
                ExposedFunction invoke$lambda$4;
                ExposedFunction invoke$lambda$50;
                ExposedFunction invoke$lambda$51;
                ExposedFunction invoke$lambda$52;
                ExposedFunction invoke$lambda$53;
                ExposedFunction invoke$lambda$5;
                switch (i26) {
                    case 0:
                        invoke$lambda$1 = HandleInvocationsFromAdViewer.invoke$lambda$1(this.f50280b);
                        return invoke$lambda$1;
                    case 1:
                        invoke$lambda$20 = HandleInvocationsFromAdViewer.invoke$lambda$20(this.f50280b);
                        return invoke$lambda$20;
                    case 2:
                        invoke$lambda$21 = HandleInvocationsFromAdViewer.invoke$lambda$21(this.f50280b);
                        return invoke$lambda$21;
                    case 3:
                        invoke$lambda$22 = HandleInvocationsFromAdViewer.invoke$lambda$22(this.f50280b);
                        return invoke$lambda$22;
                    case 4:
                        invoke$lambda$23 = HandleInvocationsFromAdViewer.invoke$lambda$23(this.f50280b);
                        return invoke$lambda$23;
                    case 5:
                        invoke$lambda$24 = HandleInvocationsFromAdViewer.invoke$lambda$24(this.f50280b);
                        return invoke$lambda$24;
                    case 6:
                        invoke$lambda$25 = HandleInvocationsFromAdViewer.invoke$lambda$25(this.f50280b);
                        return invoke$lambda$25;
                    case 7:
                        invoke$lambda$26 = HandleInvocationsFromAdViewer.invoke$lambda$26(this.f50280b);
                        return invoke$lambda$26;
                    case 8:
                        invoke$lambda$10 = HandleInvocationsFromAdViewer.invoke$lambda$10(this.f50280b);
                        return invoke$lambda$10;
                    case 9:
                        invoke$lambda$2 = HandleInvocationsFromAdViewer.invoke$lambda$2(this.f50280b);
                        return invoke$lambda$2;
                    case 10:
                        invoke$lambda$32 = HandleInvocationsFromAdViewer.invoke$lambda$32(this.f50280b);
                        return invoke$lambda$32;
                    case 11:
                        invoke$lambda$34 = HandleInvocationsFromAdViewer.invoke$lambda$34(this.f50280b);
                        return invoke$lambda$34;
                    case 12:
                        invoke$lambda$37 = HandleInvocationsFromAdViewer.invoke$lambda$37(this.f50280b);
                        return invoke$lambda$37;
                    case 13:
                        invoke$lambda$3 = HandleInvocationsFromAdViewer.invoke$lambda$3(this.f50280b);
                        return invoke$lambda$3;
                    case 14:
                        invoke$lambda$41 = HandleInvocationsFromAdViewer.invoke$lambda$41(this.f50280b);
                        return invoke$lambda$41;
                    case 15:
                        invoke$lambda$42 = HandleInvocationsFromAdViewer.invoke$lambda$42(this.f50280b);
                        return invoke$lambda$42;
                    case 16:
                        invoke$lambda$46 = HandleInvocationsFromAdViewer.invoke$lambda$46(this.f50280b);
                        return invoke$lambda$46;
                    case 17:
                        invoke$lambda$47 = HandleInvocationsFromAdViewer.invoke$lambda$47(this.f50280b);
                        return invoke$lambda$47;
                    case 18:
                        invoke$lambda$4 = HandleInvocationsFromAdViewer.invoke$lambda$4(this.f50280b);
                        return invoke$lambda$4;
                    case 19:
                        invoke$lambda$50 = HandleInvocationsFromAdViewer.invoke$lambda$50(this.f50280b);
                        return invoke$lambda$50;
                    case 20:
                        invoke$lambda$51 = HandleInvocationsFromAdViewer.invoke$lambda$51(this.f50280b);
                        return invoke$lambda$51;
                    case 21:
                        invoke$lambda$52 = HandleInvocationsFromAdViewer.invoke$lambda$52(this.f50280b);
                        return invoke$lambda$52;
                    case 22:
                        invoke$lambda$53 = HandleInvocationsFromAdViewer.invoke$lambda$53(this.f50280b);
                        return invoke$lambda$53;
                    default:
                        invoke$lambda$5 = HandleInvocationsFromAdViewer.invoke$lambda$5(this.f50280b);
                        return invoke$lambda$5;
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_OPPORTUNITY_TTL, new InterfaceC13254te0() { // from class: lj0
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                ExposedFunction updateTrackingToken;
                ExposedFunction orientation;
                ExposedFunction opportunityTTL;
                switch (i27) {
                    case 0:
                        updateTrackingToken = CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                        return updateTrackingToken;
                    case 1:
                        orientation = CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                        return orientation;
                    default:
                        opportunityTTL = CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                        return opportunityTTL;
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_EXTRA, new C11799kj0(this, adObject, 15)));
    }
}
