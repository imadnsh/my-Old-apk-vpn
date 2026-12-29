package com.unity3d.ads.core.domain.exposure;

import android.util.Base64;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.model.AdRefreshStateKt;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.core.domain.CanOpenIntent;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetIsFileCache;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.LaunchFlag;
import com.unity3d.ads.core.domain.OpenUrlWithFlags;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.SendAdViewerRequest;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.p018om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.p018om.GetOmData;
import com.unity3d.ads.core.domain.p018om.IsOMActivated;
import com.unity3d.ads.core.domain.p018om.OmFinishSession;
import com.unity3d.ads.core.domain.p018om.OmImpressionOccurred;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.utils.ContinuationFromCallback;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.api.Storage;
import com.unity3d.services.core.network.model.RequestType;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13386uQ1;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.AbstractC8264us;
import p000.AbstractC8272uz;
import p000.AbstractC8432xM;
import p000.AbstractC9042Hf0;
import p000.AbstractC9327Mm1;
import p000.C0009A7;
import p000.C10112aL1;
import p000.C1082QD;
import p000.C10987fk0;
import p000.C11037g02;
import p000.C12505p00;
import p000.C12994s00;
import p000.C1624YX;
import p000.C1649Yt;
import p000.C1691ZX;
import p000.C1715Zt;
import p000.C8467xv;
import p000.C8481y7;
import p000.C8549z7;
import p000.C8700Ax0;
import p000.C8754Bx0;
import p000.EnumC1281TG;
import p000.EnumC6392cr;
import p000.EnumC6439dY;
import p000.GV0;
import p000.InterfaceC12571pQ1;
import p000.InterfaceC8489yF;
import p000.K31;
import p000.Ti2;
import p000.Uv2;
import p000.W31;
import p000.Y51;

@Metadata(m32049d1 = {"\u0000\u0088\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\rH\u0000\u001a)\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0002\u0010#\u001a)\u0010$\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0002\u0010%\u001a\u0018\u0010&\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010'\u001a\u00020(H\u0000\u001a\u0010\u0010)\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\b\u0010-\u001a\u00020\u0001H\u0000\u001a\b\u0010.\u001a\u00020\u0001H\u0000\u001a\b\u0010/\u001a\u00020\u0001H\u0000\u001a\b\u00100\u001a\u00020\u0001H\u0000\u001a\b\u00101\u001a\u00020\u0001H\u0000\u001a\b\u00102\u001a\u00020\u0001H\u0000\u001a\b\u00103\u001a\u00020\u0001H\u0000\u001a\u0010\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0010\u00107\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0010\u00108\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0010\u00109\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0010\u0010:\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010;\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0010\u0010<\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0018\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020?2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020B2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010C\u001a\u00020\u00012\u0006\u0010C\u001a\u00020D2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010E\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010F\u001a\u00020\u00012\u0006\u0010F\u001a\u00020GH\u0000\u001a\u0018\u0010H\u001a\u00020\u00012\u0006\u0010H\u001a\u00020I2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010J\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a \u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020M2\u0006\u0010\f\u001a\u00020\r2\u0006\u00105\u001a\u000206H\u0000\u001a\u0018\u0010N\u001a\u00020\u00012\u0006\u0010L\u001a\u00020M2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010O\u001a\u00020\u00012\u0006\u0010P\u001a\u00020QH\u0000\u001a\u0018\u0010R\u001a\u00020\u00012\u0006\u0010R\u001a\u00020S2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010T\u001a\u00020\u00012\u0006\u0010T\u001a\u00020U2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010V\u001a\u00020\u00012\u0006\u0010W\u001a\u00020X2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010Y\u001a\u00020\u00012\u0006\u0010Z\u001a\u00020[H\u0000\u001a\u0010\u0010\\\u001a\u00020\u00012\u0006\u0010]\u001a\u00020^H\u0000\u001a\u0018\u0010_\u001a\u00020\u00012\u0006\u0010]\u001a\u00020^2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010`\u001a\u00020\u00012\u0006\u0010]\u001a\u00020^2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010a\u001a\u00020\u00012\u0006\u00105\u001a\u0002062\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0010\u0010b\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0010\u0010c\u001a\u00020\u00012\u0006\u00105\u001a\u000206H\u0000\u001a\u0018\u0010d\u001a\u00020\u00012\u0006\u0010d\u001a\u00020e2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\b\u0010f\u001a\u00020\u0001H\u0000\u001a\u0010\u0010g\u001a\u00020\u00012\u0006\u0010h\u001a\u00020iH\u0000\u001a\u0018\u0010j\u001a\u00020\u00012\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020nH\u0000\u001a\u0010\u0010o\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010p\u001a\u00020\u00012\u0006\u0010>\u001a\u00020?2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010q\u001a\u00020\u00012\u0006\u00105\u001a\u0002062\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010r\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010r\u001a\u00020sH\u0000\u001a\u0010\u0010t\u001a\u00020\u00012\u0006\u0010t\u001a\u00020uH\u0000\u001a\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020x0w*\u0004\u0018\u00010\u001eH\u0002\u001a\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020x0w*\u0004\u0018\u00010\u001eH\u0002\u001a\u000e\u0010z\u001a\u00020x*\u0004\u0018\u00010{H\u0002\u001a\u001b\u0010|\u001a\u0004\u0018\u00010 *\u00020{2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0002\u0010}\"\u000e\u0010~\u001a\u00020xX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u007f"}, m32050d2 = {"getAdContext", "Lcom/unity3d/ads/adplayer/ExposedFunction;", "getAndroidAdPlayerContext", "Lcom/unity3d/ads/core/domain/AndroidGetAdPlayerContext;", "adData", "Lcom/unity3d/ads/core/data/model/AdData;", HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, "Lcom/unity3d/ads/core/data/model/ImpressionConfig;", HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, "Lcom/unity3d/ads/core/data/model/AdDataRefreshToken;", "isOMActivated", "Lcom/unity3d/ads/core/domain/om/IsOMActivated;", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "getAdContext-yLuu4LI", "(Lcom/unity3d/ads/core/domain/AndroidGetAdPlayerContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/domain/om/IsOMActivated;Lcom/unity3d/ads/core/data/model/AdObject;)Lcom/unity3d/ads/adplayer/ExposedFunction;", "getConnectionType", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "getDeviceVolume", "getDeviceMaxVolume", "getScreenHeight", "getScreenWidth", "getBlackPixelPercentage", "screenCapture", "Lcom/unity3d/ads/core/domain/WebViewScreenCapture;", "captureScreenshot", "numberArg", "", "", "", FirebaseAnalytics.Param.INDEX, "", "name", "", "([Ljava/lang/Object;ILjava/lang/String;)Ljava/lang/Number;", "intArg", "([Ljava/lang/Object;ILjava/lang/String;)Ljava/lang/Integer;", "openUrl", "handleOpenUrl", "Lcom/unity3d/ads/core/domain/HandleOpenUrl;", "setOrientation", "sendOperativeEvent", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "writeStorage", "readStorage", "deleteStorage", "clearStorage", "getKeysStorage", "getStorage", "setStorage", "getPrivacyFsm", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "setPrivacyFsm", "getPrivacy", "setPrivacy", "getAllowedPii", "setAllowedPii", "getSessionToken", "markCampaignStateShown", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "refreshAdData", "refresh", "Lcom/unity3d/ads/core/domain/Refresh;", "sendAdViewerRequest", "Lcom/unity3d/ads/core/domain/SendAdViewerRequest;", "updateTrackingToken", "sendPrivacyUpdateRequest", "Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "incrementBannerImpressionCount", "download", "cacheFile", "Lcom/unity3d/ads/core/domain/CacheFile;", "downloadWithProgress", "isFileCached", "getIfFileCache", "Lcom/unity3d/ads/core/domain/GetIsFileCache;", "omStartSession", "Lcom/unity3d/ads/core/domain/om/AndroidOmInteraction;", "omFinishSession", "Lcom/unity3d/ads/core/domain/om/OmFinishSession;", "omImpression", "omImpressionOccurred", "Lcom/unity3d/ads/core/domain/om/OmImpressionOccurred;", "omGetData", "getOmData", "Lcom/unity3d/ads/core/domain/om/GetOmData;", "isAttributionAvailable", "androidAttribution", "Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;", "attributionRegisterView", "attributionRegisterClick", "hbTokenIncrementWins", "hbTokenIncrementStarts", "hbTokenReset", "loadOfferwallAd", "Lcom/unity3d/ads/core/domain/offerwall/LoadOfferwallAd;", "showOfferwallAd", "isOfferwallAdReady", "getIsOfferwallAdReady", "Lcom/unity3d/ads/core/domain/offerwall/GetIsOfferwallAdReady;", "request", "type", "Lcom/unity3d/services/core/network/model/RequestType;", "executeAdViewerRequest", "Lcom/unity3d/ads/core/domain/ExecuteAdViewerRequest;", "setOpportunityTTL", "updateCampaignState", "getExtra", "openUrlWithFlags", "Lcom/unity3d/ads/core/domain/OpenUrlWithFlags;", "canOpenIntent", "Lcom/unity3d/ads/core/domain/CanOpenIntent;", "toLaunchFlags", "", "Lcom/unity3d/ads/core/domain/LaunchFlag;", "toLaunchFlagList", "toLaunchFlag", "Lorg/json/JSONObject;", "optExactInt", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "UNSATISFIABLE", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonAdViewerExposedFunctionsKt {
    private static final LaunchFlag UNSATISFIABLE = new LaunchFlag(0, Integer.MAX_VALUE);

    public static final ExposedFunction attributionRegisterClick(final AndroidAttribution androidAttribution, final AdObject adObject) {
        AbstractC10379bz0.m10865q(androidAttribution, "androidAttribution");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$attributionRegisterClick$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                AndroidAttribution androidAttribution2 = AndroidAttribution.this;
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                return androidAttribution2.registerClick((String) obj, adObject, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction attributionRegisterView(final AndroidAttribution androidAttribution, final AdObject adObject) {
        AbstractC10379bz0.m10865q(androidAttribution, "androidAttribution");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$attributionRegisterView$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                AndroidAttribution androidAttribution2 = AndroidAttribution.this;
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                return androidAttribution2.registerView((String) obj, adObject, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction canOpenIntent(final CanOpenIntent canOpenIntent) {
        AbstractC10379bz0.m10865q(canOpenIntent, "canOpenIntent");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$canOpenIntent$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object m32263A0 = AbstractC7626li.m32263A0(1, objArr);
                JSONObject jSONObject = m32263A0 instanceof JSONObject ? (JSONObject) m32263A0 : null;
                String optString = jSONObject != null ? jSONObject.optString("packageName") : null;
                String optString2 = jSONObject != null ? jSONObject.optString("action", "android.intent.action.VIEW") : null;
                JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS) : null;
                return Boolean.valueOf(CanOpenIntent.this.invoke(str, optString, optString2, optJSONObject != null ? JSONObjectExtensionsKt.toBuiltInMap(optJSONObject) : null));
            }
        };
    }

    public static final ExposedFunction captureScreenshot(final WebViewScreenCapture webViewScreenCapture, final AdObject adObject) {
        AbstractC10379bz0.m10865q(webViewScreenCapture, "screenCapture");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$captureScreenshot$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Integer intArg;
                Number numberArg;
                intArg = CommonAdViewerExposedFunctionsKt.intArg(objArr, 0, "quality");
                int intValue = intArg != null ? intArg.intValue() : 50;
                numberArg = CommonAdViewerExposedFunctionsKt.numberArg(objArr, 1, "samplingRate");
                double doubleValue = numberArg != null ? numberArg.doubleValue() : 1.0d;
                if (intValue < 0 || intValue >= 101) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(intValue, "quality must be in 0..100, was ").toString());
                }
                if (doubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && doubleValue <= 1.0d) {
                    return WebViewScreenCapture.this.captureScreenshot(adObject, intValue, doubleValue, interfaceC8489yF);
                }
                throw new IllegalArgumentException(("samplingRate must be in (0, 1], was " + doubleValue).toString());
            }
        };
    }

    public static final ExposedFunction clearStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$clearStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.clear((String) obj, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction deleteStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$deleteStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.delete((String) obj, (String) obj2, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction download(CacheFile cacheFile, AdObject adObject, SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(cacheFile, "cacheFile");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new CommonAdViewerExposedFunctionsKt$download$1(sessionRepository, cacheFile, adObject);
    }

    public static final ExposedFunction downloadWithProgress(final CacheFile cacheFile, final AdObject adObject) {
        AbstractC10379bz0.m10865q(cacheFile, "cacheFile");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("url");
                JSONArray jSONArray = (JSONArray) AbstractC7626li.m32263A0(2, objArr);
                int optInt = jSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
                Object m32263A0 = AbstractC7626li.m32263A0(1, objArr);
                Number number = m32263A0 instanceof Number ? (Number) m32263A0 : null;
                if (number == null) {
                    throw new IllegalStateException("intervalMs is required");
                }
                int intValue = number.intValue();
                String m35719e = AbstractC8432xM.m35719e("toString(...)");
                return new Pair(AbstractC10949fW0.m29437j0(new Pair("url", string), new Pair("downloadId", m35719e)), new C8467xv(new C5788xd2088f44(CacheFile.this, string, adObject, jSONArray, optInt, intValue, m35719e, null), C12505p00.f54523a, -2, EnumC6392cr.f42842a));
            }
        };
    }

    /* renamed from: getAdContext-yLuu4LI, reason: not valid java name */
    public static final ExposedFunction m36836getAdContextyLuu4LI(final AndroidGetAdPlayerContext androidGetAdPlayerContext, final String str, final String str2, final String str3, final IsOMActivated isOMActivated, final AdObject adObject) {
        AbstractC10379bz0.m10865q(androidGetAdPlayerContext, "getAndroidAdPlayerContext");
        AbstractC10379bz0.m10865q(str, "adData");
        AbstractC10379bz0.m10865q(str2, HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG);
        AbstractC10379bz0.m10865q(str3, HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN);
        AbstractC10379bz0.m10865q(isOMActivated, "isOMActivated");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getAdContext$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                String str4 = str;
                String str5 = str2;
                String str6 = str3;
                AndroidGetAdPlayerContext androidGetAdPlayerContext2 = androidGetAdPlayerContext;
                AdObject adObject2 = adObject;
                IsOMActivated isOMActivated2 = isOMActivated;
                GV0 gv0 = new GV0();
                gv0.put("adData", str4);
                gv0.put(HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, str5);
                gv0.put(HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, str6);
                gv0.put(HandleInvocationsFromAdViewer.KEY_NATIVE_CONTEXT, androidGetAdPlayerContext2.invoke());
                gv0.put(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject2.getTrackingToken(), false, 1, null));
                JSONObject data = adObject2.getLoadOptions().getData();
                if (data != null && data.length() != 0) {
                    Iterator<String> keys = data.keys();
                    AbstractC10379bz0.m10864p(keys, "keys(...)");
                    InterfaceC12571pQ1 m34889f0 = AbstractC13386uQ1.m34889f0(keys);
                    JSONObject jSONObject = new JSONObject();
                    Iterator it = ((C1082QD) m34889f0).iterator();
                    while (it.hasNext()) {
                        String str7 = (String) it.next();
                        if (!AbstractC10379bz0.m10859k(str7, "adMarkup") && !AbstractC10379bz0.m10859k(str7, "objectId")) {
                            jSONObject = jSONObject.put(str7, data.get(str7));
                            AbstractC10379bz0.m10864p(jSONObject, "put(...)");
                        }
                    }
                    gv0.put(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, jSONObject);
                }
                if (isOMActivated2.invoke()) {
                    gv0.put(HandleInvocationsFromAdViewer.KEY_OMID, AbstractC10949fW0.m29437j0(new Pair(HandleInvocationsFromAdViewer.KEY_OMJS_SESSION, UnityAdsConstants.OpenMeasurement.OM_JS_URL_SESSION), new Pair(HandleInvocationsFromAdViewer.KEY_OMJS_SERVICE, UnityAdsConstants.OpenMeasurement.OM_JS_URL_SERVICE)));
                }
                gv0.put(HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, Boolean.valueOf(adObject2.isHeaderBidding()));
                String uuid = ProtobufExtensionsKt.toUUID(adObject2.getOpportunityId()).toString();
                AbstractC10379bz0.m10864p(uuid, "toString(...)");
                gv0.put("impressionOpportunityId", uuid);
                AdRefreshState adRefreshState = adObject2.getAdRefreshState();
                if (adRefreshState != null) {
                    gv0.put(HandleInvocationsFromAdViewer.KEY_AD_REFRESH_INVALIDATION_REASON, AdRefreshStateKt.getInvalidationReason(adRefreshState));
                }
                return gv0.m2639b();
            }
        };
    }

    public static final ExposedFunction getAllowedPii(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getAllowedPii$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return Base64.encodeToString(((C0009A7) ((C11037g02) DeviceInfoRepository.this.getAllowedPii()).getValue()).toByteArray(), 2);
            }
        };
    }

    public static final ExposedFunction getBlackPixelPercentage(final WebViewScreenCapture webViewScreenCapture, final AdObject adObject) {
        AbstractC10379bz0.m10865q(webViewScreenCapture, "screenCapture");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getBlackPixelPercentage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Integer intArg;
                intArg = CommonAdViewerExposedFunctionsKt.intArg(objArr, 0, "threshold");
                int intValue = intArg != null ? intArg.intValue() : 10;
                if (intValue < 0 || intValue >= 256) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(intValue, "threshold must be in 0..255, was ").toString());
                }
                return WebViewScreenCapture.this.getBlackPixelPercentage(adObject, intValue, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction getConnectionType(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getConnectionType$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return DeviceInfoRepository.this.getConnectionType();
            }
        };
    }

    public static final ExposedFunction getDeviceMaxVolume(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getDeviceMaxVolume$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return new Double(DeviceInfoRepository.this.getMaxVolume());
            }
        };
    }

    public static final ExposedFunction getDeviceVolume(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getDeviceVolume$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return new Double(DeviceInfoRepository.this.getVolume());
            }
        };
    }

    public static final ExposedFunction getExtra(final SessionRepository sessionRepository, final AdObject adObject) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getExtra$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                InitializationConfigurationInternal initializationConfiguration;
                Map<String, String> extras;
                LoadConfiguration loadConfiguration;
                Map<String, String> extras2;
                ShowConfiguration showConfiguration;
                Map<String, String> extras3;
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = objArr[1];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                int hashCode = str.hashCode();
                if (hashCode == 3237136) {
                    if (!str.equals("init") || (initializationConfiguration = SessionRepository.this.getInitializationConfiguration()) == null || (extras = initializationConfiguration.getExtras()) == null) {
                        return null;
                    }
                    return extras.get(str2);
                }
                if (hashCode == 3327206) {
                    if (!str.equals("load") || (loadConfiguration = adObject.getLoadConfiguration()) == null || (extras2 = loadConfiguration.getExtras()) == null) {
                        return null;
                    }
                    return extras2.get(str2);
                }
                if (hashCode == 3529469 && str.equals("show") && (showConfiguration = adObject.getShowConfiguration()) != null && (extras3 = showConfiguration.getExtras()) != null) {
                    return extras3.get(str2);
                }
                return null;
                return null;
            }
        };
    }

    public static final ExposedFunction getKeysStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getKeysStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                Object obj3 = objArr[2];
                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                Storage.getKeys((String) obj, (String) obj2, (Boolean) obj3, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction getPrivacy(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new CommonAdViewerExposedFunctionsKt$getPrivacy$1(sessionRepository);
    }

    public static final ExposedFunction getPrivacyFsm(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new CommonAdViewerExposedFunctionsKt$getPrivacyFsm$1(sessionRepository);
    }

    public static final ExposedFunction getScreenHeight(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getScreenHeight$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return new Integer(DeviceInfoRepository.this.getScreenHeight());
            }
        };
    }

    public static final ExposedFunction getScreenWidth(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getScreenWidth$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return new Integer(DeviceInfoRepository.this.getScreenWidth());
            }
        };
    }

    public static final ExposedFunction getSessionToken(final SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getSessionToken$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return ProtobufExtensionsKt.toBase64$default(SessionRepository.this.getSessionToken(), false, 1, null);
            }
        };
    }

    public static final ExposedFunction getStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$getStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.get((String) obj, (String) obj2, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction hbTokenIncrementStarts(final SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$hbTokenIncrementStarts$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                SessionRepository.this.incrementTokenStartsCount();
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction hbTokenIncrementWins(final SessionRepository sessionRepository, final AdObject adObject) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$hbTokenIncrementWins$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                if (!(AdObject.this.getAdPlayer() instanceof DeferredAdPlayer)) {
                    sessionRepository.incrementTokenWinsCount();
                }
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction hbTokenReset(final SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$hbTokenReset$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                SessionRepository.this.resetTokenCounters();
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction incrementBannerImpressionCount(final SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$incrementBannerImpressionCount$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                SessionRepository.this.incrementBannerImpressionCount();
                return Ti2.f14964a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer intArg(Object[] objArr, int i, String str) {
        Number numberArg = numberArg(objArr, i, str);
        if (numberArg == null) {
            return null;
        }
        double doubleValue = numberArg.doubleValue();
        if (doubleValue % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && -2.147483648E9d <= doubleValue && doubleValue <= 2.147483647E9d) {
            return Integer.valueOf((int) doubleValue);
        }
        throw new IllegalArgumentException((str + " must be an integer, was " + numberArg).toString());
    }

    public static final ExposedFunction isAttributionAvailable(final AndroidAttribution androidAttribution) {
        AbstractC10379bz0.m10865q(androidAttribution, "androidAttribution");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$isAttributionAvailable$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return AndroidAttribution.this.isAvailable(interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction isFileCached(final GetIsFileCache getIsFileCache) {
        AbstractC10379bz0.m10865q(getIsFileCache, "getIfFileCache");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$isFileCached$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                return GetIsFileCache.this.invoke((String) obj, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction isOfferwallAdReady(final GetIsOfferwallAdReady getIsOfferwallAdReady) {
        AbstractC10379bz0.m10865q(getIsOfferwallAdReady, "getIsOfferwallAdReady");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$isOfferwallAdReady$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.json.JSONObject");
                String optString = ((JSONObject) obj).optString("placementName");
                GetIsOfferwallAdReady getIsOfferwallAdReady2 = GetIsOfferwallAdReady.this;
                AbstractC10379bz0.m10862n(optString);
                return getIsOfferwallAdReady2.invoke(optString, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction loadOfferwallAd(LoadOfferwallAd loadOfferwallAd, AdObject adObject) {
        AbstractC10379bz0.m10865q(loadOfferwallAd, "loadOfferwallAd");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$loadOfferwallAd$1(adObject, loadOfferwallAd);
    }

    public static final ExposedFunction markCampaignStateShown(final CampaignRepository campaignRepository, final AdObject adObject) {
        AbstractC10379bz0.m10865q(campaignRepository, "campaignRepository");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$markCampaignStateShown$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                CampaignRepository.this.setShowTimestamp(adObject.getOpportunityId());
                return Ti2.f14964a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Number numberArg(Object[] objArr, int i, String str) {
        Object m32263A0 = AbstractC7626li.m32263A0(i, objArr);
        if (m32263A0 == null) {
            return null;
        }
        Number number = m32263A0 instanceof Number ? (Number) m32263A0 : null;
        if (number != null) {
            return number;
        }
        throw new IllegalArgumentException(str + " must be a number, was " + m32263A0);
    }

    public static final ExposedFunction omFinishSession(OmFinishSession omFinishSession, AdObject adObject) {
        AbstractC10379bz0.m10865q(omFinishSession, "omFinishSession");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$omFinishSession$1(omFinishSession, adObject);
    }

    public static final ExposedFunction omGetData(GetOmData getOmData) {
        AbstractC10379bz0.m10865q(getOmData, "getOmData");
        return new CommonAdViewerExposedFunctionsKt$omGetData$1(getOmData);
    }

    public static final ExposedFunction omImpression(OmImpressionOccurred omImpressionOccurred, AdObject adObject) {
        AbstractC10379bz0.m10865q(omImpressionOccurred, "omImpressionOccurred");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$omImpression$1(omImpressionOccurred, adObject);
    }

    public static final ExposedFunction omStartSession(AndroidOmInteraction androidOmInteraction, AdObject adObject) {
        AbstractC10379bz0.m10865q(androidOmInteraction, "omStartSession");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$omStartSession$1(androidOmInteraction, adObject);
    }

    public static final ExposedFunction openUrl(final AdObject adObject, final HandleOpenUrl handleOpenUrl) {
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AbstractC10379bz0.m10865q(handleOpenUrl, "handleOpenUrl");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$openUrl$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object m32263A0 = AbstractC7626li.m32263A0(1, objArr);
                JSONObject jSONObject = m32263A0 instanceof JSONObject ? (JSONObject) m32263A0 : null;
                String optString = jSONObject != null ? jSONObject.optString("packageName") : null;
                String optString2 = jSONObject != null ? jSONObject.optString("action", "android.intent.action.VIEW") : null;
                JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS) : null;
                return HandleOpenUrl.this.invoke(adObject, str, optString, optString2, optJSONObject != null ? JSONObjectExtensionsKt.toBuiltInMap(optJSONObject) : null, jSONObject != null ? jSONObject.optBoolean(HandleInvocationsFromAdViewer.KEY_USE_ACTIVITY_FOR_RESULT) : false, interfaceC8489yF);
            }
        };
    }

    public static final ExposedFunction openUrlWithFlags(final AdObject adObject, final OpenUrlWithFlags openUrlWithFlags) {
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AbstractC10379bz0.m10865q(openUrlWithFlags, "openUrlWithFlags");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$openUrlWithFlags$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                List<LaunchFlag> launchFlags;
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                OpenUrlWithFlags openUrlWithFlags2 = OpenUrlWithFlags.this;
                AdObject adObject2 = adObject;
                launchFlags = CommonAdViewerExposedFunctionsKt.toLaunchFlags(AbstractC7626li.m32263A0(1, objArr));
                return openUrlWithFlags2.invoke(adObject2, (String) obj, launchFlags, interfaceC8489yF);
            }
        };
    }

    private static final Integer optExactInt(JSONObject jSONObject, String str) {
        Object opt = jSONObject.opt(str);
        Number number = opt instanceof Number ? (Number) opt : null;
        if (number == null) {
            return null;
        }
        double doubleValue = number.doubleValue();
        if (doubleValue % 1.0d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || -2.147483648E9d > doubleValue || doubleValue > 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) doubleValue);
    }

    public static final ExposedFunction readStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$readStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.read((String) obj, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction refreshAdData(Refresh refresh, AdObject adObject) {
        AbstractC10379bz0.m10865q(refresh, "refresh");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$refreshAdData$1(refresh, adObject);
    }

    public static final ExposedFunction request(RequestType requestType, ExecuteAdViewerRequest executeAdViewerRequest) {
        AbstractC10379bz0.m10865q(requestType, "type");
        AbstractC10379bz0.m10865q(executeAdViewerRequest, "executeAdViewerRequest");
        return new CommonAdViewerExposedFunctionsKt$request$1(executeAdViewerRequest, requestType);
    }

    public static final ExposedFunction sendAdViewerRequest(SendAdViewerRequest sendAdViewerRequest, AdObject adObject) {
        AbstractC10379bz0.m10865q(sendAdViewerRequest, "sendAdViewerRequest");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$sendAdViewerRequest$1(sendAdViewerRequest, adObject);
    }

    public static final ExposedFunction sendDiagnosticEvent(final SendDiagnosticEvent sendDiagnosticEvent, final AdObject adObject) {
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendDiagnosticEvent$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                String obj;
                Object obj2 = objArr[0];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj2;
                Object obj3 = objArr[1];
                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj3;
                GV0 gv0 = new GV0();
                Iterator<String> keys = jSONObject.keys();
                AbstractC10379bz0.m10864p(keys, "keys(...)");
                while (keys.hasNext()) {
                    String next = keys.next();
                    gv0.put(next, jSONObject.getString(next));
                }
                GV0 m2639b = gv0.m2639b();
                Object m32263A0 = AbstractC7626li.m32263A0(2, objArr);
                SendDiagnosticEvent.DefaultImpls.invoke$default(SendDiagnosticEvent.this, str, (m32263A0 == null || (obj = m32263A0.toString()) == null) ? null : new Double(Double.parseDouble(obj)), m2639b, (Map) null, adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 232, (Object) null);
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction sendOperativeEvent(GetOperativeEventApi getOperativeEventApi, AdObject adObject) {
        AbstractC10379bz0.m10865q(getOperativeEventApi, "getOperativeEventApi");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$sendOperativeEvent$1(getOperativeEventApi, adObject);
    }

    public static final ExposedFunction sendPrivacyUpdateRequest(SendPrivacyUpdateRequest sendPrivacyUpdateRequest) {
        AbstractC10379bz0.m10865q(sendPrivacyUpdateRequest, "sendPrivacyUpdateRequest");
        return new CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1(sendPrivacyUpdateRequest);
    }

    public static final ExposedFunction setAllowedPii(final DeviceInfoRepository deviceInfoRepository) {
        AbstractC10379bz0.m10865q(deviceInfoRepository, "deviceInfoRepository");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C11037g02 c11037g02;
                Object value;
                AbstractC3086e build;
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                W31 allowedPii = DeviceInfoRepository.this.getAllowedPii();
                do {
                    c11037g02 = (C11037g02) allowedPii;
                    value = c11037g02.getValue();
                    AbstractC9042Hf0 m36801toBuilder = ((C0009A7) value).m36801toBuilder();
                    AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
                    C8549z7 c8549z7 = (C8549z7) m36801toBuilder;
                    final C8481y7 c8481y7 = new C8481y7(c8549z7);
                    Object opt = jSONObject.opt("idfa");
                    Boolean bool = opt instanceof Boolean ? (Boolean) opt : null;
                    if (bool != null) {
                        new K31(c8481y7) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$2
                            @Override // p000.InterfaceC10425cF0
                            public Object get() {
                                return Boolean.valueOf(((C8481y7) this.receiver).f60912a.m36277c());
                            }

                            @Override // p000.EE0
                            public void set(Object obj2) {
                                C8481y7 c8481y72 = (C8481y7) this.receiver;
                                c8481y72.f60912a.m36280f(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool);
                    }
                    Object opt2 = jSONObject.opt("idfv");
                    Boolean bool2 = opt2 instanceof Boolean ? (Boolean) opt2 : null;
                    if (bool2 != null) {
                        new K31(c8481y7) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$4
                            @Override // p000.InterfaceC10425cF0
                            public Object get() {
                                return Boolean.valueOf(((C8481y7) this.receiver).f60912a.m36278d());
                            }

                            @Override // p000.EE0
                            public void set(Object obj2) {
                                C8481y7 c8481y72 = (C8481y7) this.receiver;
                                c8481y72.f60912a.m36281g(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool2);
                    }
                    Object opt3 = jSONObject.opt("appset_id");
                    Boolean bool3 = opt3 instanceof Boolean ? (Boolean) opt3 : null;
                    if (bool3 != null) {
                        new K31(c8481y7) { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setAllowedPii$1$1$1$6
                            @Override // p000.InterfaceC10425cF0
                            public Object get() {
                                return Boolean.valueOf(((C8481y7) this.receiver).f60912a.m36276b());
                            }

                            @Override // p000.EE0
                            public void set(Object obj2) {
                                C8481y7 c8481y72 = (C8481y7) this.receiver;
                                c8481y72.f60912a.m36279e(((Boolean) obj2).booleanValue());
                            }
                        }.set(bool3);
                    }
                    build = c8549z7.build();
                    AbstractC10379bz0.m10864p(build, "build(...)");
                } while (!c11037g02.m29680i(value, (C0009A7) build));
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction setOpportunityTTL(final AdObject adObject) {
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setOpportunityTTL$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj).intValue();
                W31 ttl = AdObject.this.getTtl();
                C1624YX c1624yx = C1691ZX.f19391b;
                C1691ZX c1691zx = new C1691ZX(Y51.m8413T(intValue, EnumC6439dY.f43422e));
                C11037g02 c11037g02 = (C11037g02) ttl;
                c11037g02.getClass();
                c11037g02.m29682k(null, c1691zx);
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction setOrientation(AdObject adObject) {
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new CommonAdViewerExposedFunctionsKt$setOrientation$1(adObject);
    }

    public static final ExposedFunction setPrivacy(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new CommonAdViewerExposedFunctionsKt$setPrivacy$1(sessionRepository);
    }

    public static final ExposedFunction setPrivacyFsm(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        return new CommonAdViewerExposedFunctionsKt$setPrivacyFsm$1(sessionRepository);
    }

    public static final ExposedFunction setStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$setStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = objArr[1];
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                Storage.set((String) obj, (String) obj2, objArr[2], new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }

    public static final ExposedFunction showOfferwallAd() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$showOfferwallAd$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                return Ti2.f14964a;
            }
        };
    }

    private static final LaunchFlag toLaunchFlag(JSONObject jSONObject) {
        Integer optExactInt = jSONObject != null ? optExactInt(jSONObject, "value") : null;
        Integer optExactInt2 = jSONObject != null ? optExactInt(jSONObject, HandleInvocationsFromAdViewer.KEY_FLAG_MIN_SDK) : null;
        return (optExactInt == null || optExactInt.intValue() == 0 || optExactInt2 == null) ? UNSATISFIABLE : new LaunchFlag(optExactInt.intValue(), optExactInt2.intValue());
    }

    private static final List<LaunchFlag> toLaunchFlagList(Object obj) {
        if (obj == null || obj.equals(JSONObject.NULL)) {
            return C12994s00.f56619a;
        }
        if (!(obj instanceof JSONArray)) {
            return Uv2.m7483R(UNSATISFIABLE);
        }
        JSONArray jSONArray = (JSONArray) obj;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        Iterator it = m29598w0.iterator();
        while (it.hasNext()) {
            arrayList.add(toLaunchFlag(jSONArray.optJSONObject(((C8700Ax0) it).nextInt())));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<LaunchFlag> toLaunchFlags(Object obj) {
        return (obj == null || obj.equals(JSONObject.NULL)) ? C12994s00.f56619a : obj instanceof JSONObject ? toLaunchFlagList(((JSONObject) obj).opt(HandleInvocationsFromAdViewer.KEY_FLAGS)) : Uv2.m7483R(UNSATISFIABLE);
    }

    public static final ExposedFunction updateCampaignState(final CampaignRepository campaignRepository, final AdObject adObject) {
        AbstractC10379bz0.m10865q(campaignRepository, "campaignRepository");
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$updateCampaignState$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C1715Zt c1715Zt;
                Object m32304w0 = AbstractC7626li.m32304w0(objArr);
                JSONObject jSONObject = m32304w0 instanceof JSONObject ? (JSONObject) m32304w0 : null;
                if (jSONObject == null) {
                    throw new IllegalArgumentException("Update campaign state requires a JSONObject");
                }
                String optString = jSONObject.optString("data");
                if (optString == null || AbstractC13814x12.m35599K0(optString)) {
                    throw new IllegalArgumentException("Update campaign state requires a data string");
                }
                int optInt = jSONObject.optInt("dataVersion");
                if (optInt == 0) {
                    throw new IllegalArgumentException("Update campaign state requires a dataVersion integer");
                }
                AbstractC8264us opportunityId = AdObject.this.getOpportunityId();
                String placementId = AdObject.this.getPlacementId();
                AbstractC8264us fromBase64$default = ProtobufExtensionsKt.fromBase64$default(optString, false, 1, null);
                if (fromBase64$default.isEmpty()) {
                    throw new IllegalArgumentException("Update campaign state requires a non-empty data byte string");
                }
                C1715Zt campaign = campaignRepository.getCampaign(opportunityId);
                if (campaign != null) {
                    AbstractC9042Hf0 m36801toBuilder = campaign.m36801toBuilder();
                    AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
                    C1649Yt c1649Yt = (C1649Yt) m36801toBuilder;
                    c1649Yt.m8704b(fromBase64$default);
                    c1649Yt.m8705c(optInt);
                    AbstractC3086e build = c1649Yt.build();
                    AbstractC10379bz0.m10864p(build, "build(...)");
                    c1715Zt = (C1715Zt) build;
                } else {
                    C1649Yt m9088l = C1715Zt.m9088l();
                    AbstractC10379bz0.m10864p(m9088l, "newBuilder(...)");
                    m9088l.m8704b(fromBase64$default);
                    m9088l.m8705c(optInt);
                    AbstractC10379bz0.m10865q(placementId, "value");
                    m9088l.m8708f(placementId);
                    AbstractC10379bz0.m10865q(opportunityId, "value");
                    m9088l.m8706d(opportunityId);
                    AbstractC3086e build2 = m9088l.build();
                    AbstractC10379bz0.m10864p(build2, "build(...)");
                    c1715Zt = (C1715Zt) build2;
                }
                campaignRepository.setCampaign(opportunityId, c1715Zt);
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction updateTrackingToken(final AdObject adObject) {
        AbstractC10379bz0.m10865q(adObject, "adObject");
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$updateTrackingToken$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.json.JSONObject");
                String optString = ((JSONObject) obj).optString(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
                if (optString != null && optString.length() != 0) {
                    AdObject.this.setTrackingToken(ProtobufExtensionsKt.fromBase64$default(optString, false, 1, null));
                }
                return Ti2.f14964a;
            }
        };
    }

    public static final ExposedFunction writeStorage() {
        return new ExposedFunction() { // from class: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$writeStorage$1
            @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
            public final Object invoke(Object[] objArr, InterfaceC8489yF interfaceC8489yF) {
                C10112aL1 c10112aL1 = new C10112aL1(AbstractC10369bv2.m10803y(interfaceC8489yF));
                Object obj = objArr[0];
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Storage.write((String) obj, new ContinuationFromCallback(c10112aL1));
                Object m9239b = c10112aL1.m9239b();
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                return m9239b;
            }
        };
    }
}
