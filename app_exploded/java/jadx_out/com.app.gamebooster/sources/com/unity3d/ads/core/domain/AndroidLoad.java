package com.unity3d.ads.core.domain;

import android.content.Context;
import com.ironsource.C5126m4;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC8264us;
import p000.C8002r5;
import p000.C8834Dj0;
import p000.EnumC7472jT;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010$J7\u00100\u001a\u00020/2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101JL\u0010;\u001a\u00020:2\u0006\u00103\u001a\u0002022\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010.\u001a\u00020-2\b\u00109\u001a\u0004\u0018\u000108H\u0096B¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010DR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010ER\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010F¨\u0006G"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidLoad;", "Lcom/unity3d/ads/core/domain/Load;", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getAdRequest", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "getAdPlayerConfigRequest", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "handleGatewayAdResponse", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "validateExtrasSize", "<init>", "(LKG;Lcom/unity3d/ads/core/domain/GetAdRequest;Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/ValidateExtrasSize;)V", "Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;", "e", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "handleGatewayException", "(Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;)Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "failure", "", "isCachePhaseFailure", "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Z", C5126m4.f35757w, "LTi2;", "incrementLoadRequestCount", "(Z)V", "incrementLoadRequestAdmCount", "Lus;", "opportunityId", "", "placement", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "LjT;", "adType", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/core/data/model/AdObject;", "getTmpAdObject", "(Lus;Ljava/lang/String;ZLjT;Lcom/unity3d/ads/UnityAdsLoadOptions;)Lcom/unity3d/ads/core/data/model/AdObject;", "Landroid/content/Context;", "context", "LDj0;", "headerBiddingAdMarkup", "Lr5;", "bannerSize", "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "Lcom/unity3d/ads/core/data/model/LoadResult;", "invoke", "(Landroid/content/Context;Ljava/lang/String;Lus;LDj0;Lr5;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;", "LKG;", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidLoad implements Load {
    private final AdRepository adRepository;
    private final AbstractC0685KG defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;
    private final GetAdRequest getAdRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final HandleGatewayAdResponse handleGatewayAdResponse;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final ValidateExtrasSize validateExtrasSize;

    public AndroidLoad(AbstractC0685KG abstractC0685KG, GetAdRequest getAdRequest, GetAdPlayerConfigRequest getAdPlayerConfigRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, ValidateExtrasSize validateExtrasSize) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(getAdRequest, "getAdRequest");
        AbstractC10379bz0.m10865q(getAdPlayerConfigRequest, "getAdPlayerConfigRequest");
        AbstractC10379bz0.m10865q(getRequestPolicy, "getRequestPolicy");
        AbstractC10379bz0.m10865q(handleGatewayAdResponse, "handleGatewayAdResponse");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(gatewayClient, "gatewayClient");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(validateExtrasSize, "validateExtrasSize");
        this.defaultDispatcher = abstractC0685KG;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(AbstractC8264us opportunityId, String placement, boolean isHeaderBidding, EnumC7472jT adType, UnityAdsLoadOptions loadOptions) {
        return SendDiagnosticEvent.INSTANCE.getTmpAdObjectForEventSending(opportunityId, placement, isHeaderBidding, loadOptions, adType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.unity3d.ads.core.data.model.LoadResult.Failure handleGatewayException(com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.unity3d.ads.core.data.model.exception.NetworkTimeoutException
            M10 r1 = p000.M10.PUBLIC_ERROR_CODE_LOAD_NETWORK
            if (r0 == 0) goto La
            M10 r2 = p000.M10.PUBLIC_ERROR_CODE_TIMEOUT
        L8:
            r4 = r2
            goto L18
        La:
            boolean r2 = r11 instanceof com.unity3d.ads.core.data.model.exception.GatewayException
            if (r2 == 0) goto L17
            r2 = r11
            com.unity3d.ads.core.data.model.exception.GatewayException r2 = (com.unity3d.ads.core.data.model.exception.GatewayException) r2
            M10 r2 = r2.getErrorCode()
            if (r2 != 0) goto L8
        L17:
            r4 = r1
        L18:
            if (r0 == 0) goto L1e
            java.lang.String r1 = "Unity Ads SDK ad load failed: Request timed out. Check your network connection and try again later.\n"
        L1c:
            r5 = r1
            goto L3e
        L1e:
            boolean r2 = r11 instanceof com.unity3d.ads.core.data.model.exception.GatewayException
            if (r2 == 0) goto L39
            r2 = r11
            com.unity3d.ads.core.data.model.exception.GatewayException r2 = (com.unity3d.ads.core.data.model.exception.GatewayException) r2
            M10 r2 = r2.getErrorCode()
            if (r2 == 0) goto L34
            java.lang.String r2 = com.unity3d.ads.UnityAdsErrorKt.getLoadErrorMsg(r2)
            if (r2 != 0) goto L32
            goto L34
        L32:
            r5 = r2
            goto L3e
        L34:
            java.lang.String r1 = com.unity3d.ads.UnityAdsErrorKt.getLoadErrorMsg(r1)
            goto L1c
        L39:
            java.lang.String r1 = com.unity3d.ads.UnityAdsErrorKt.getLoadErrorMsg(r1)
            goto L1c
        L3e:
            if (r0 == 0) goto L44
            java.lang.String r0 = "timeout"
        L42:
            r7 = r0
            goto L47
        L44:
            java.lang.String r0 = "gateway"
            goto L42
        L47:
            java.lang.String r8 = r11.getMessage()
            boolean r0 = r11 instanceof com.unity3d.ads.core.data.model.exception.GatewayException
            if (r0 == 0) goto L58
            r0 = r11
            com.unity3d.ads.core.data.model.exception.GatewayException r0 = (com.unity3d.ads.core.data.model.exception.GatewayException) r0
            us r0 = r0.getErrorToken()
        L56:
            r9 = r0
            goto L5a
        L58:
            r0 = 0
            goto L56
        L5a:
            com.unity3d.ads.core.data.model.LoadResult$Failure r3 = new com.unity3d.ads.core.data.model.LoadResult$Failure
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidLoad.handleGatewayException(com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException):com.unity3d.ads.core.data.model.LoadResult$Failure");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            this.sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestCount();
        } else {
            this.sessionRepository.incrementLoadRequestCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCachePhaseFailure(LoadResult.Failure failure) {
        String reason = failure.getReason();
        switch (reason.hashCode()) {
            case -1131560769:
                return reason.equals("no_webview_entry_point");
            case -952823001:
                return reason.equals("invalid_url");
            case -711698443:
                return reason.equals("adviewer");
            case 1581910387:
                return reason.equals("asset_cache");
            default:
                return false;
        }
    }

    @Override // com.unity3d.ads.core.domain.Load
    public Object invoke(Context context, String str, AbstractC8264us abstractC8264us, C8834Dj0 c8834Dj0, C8002r5 c8002r5, UnityAdsLoadOptions unityAdsLoadOptions, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF) {
        return AbstractC13263th0.m34711c0(this.defaultDispatcher, new AndroidLoad$invoke$2(c8002r5, unityAdsLoadOptions, this, c8834Dj0, abstractC8264us, str, context, loadContext, null), interfaceC8489yF);
    }
}
