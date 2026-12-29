package com.unity3d.ads.core.domain;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.ShowStatusExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.telnet.TelnetCommand;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.C10605dN0;
import p000.C11037g02;
import p000.C11346hv0;
import p000.C12117mg1;
import p000.C12280ng1;
import p000.EnumC12445og1;
import p000.EnumC1281TG;
import p000.EnumC13261tg1;
import p000.EnumC7960qT;
import p000.GV0;
import p000.InterfaceC8489yF;
import p000.InterfaceC9202Ke0;
import p000.InterfaceC9248La2;
import p000.Ti2;
import p000.W31;

@Metadata(m32049d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \\2\u00020\u0001:\u0001\\BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0086B¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\"J(\u0010)\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0082@¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b-\u0010\"J'\u0010.\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010\"J\u0019\u0010/\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b3\u00104JQ\u00109\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00106\u001a\u0002052\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00162\b\u00102\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b9\u0010:Jq\u0010?\u001a:\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010=\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0>\u0012\u0006\u0012\u0004\u0018\u00010\u00010;2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\u00102\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b?\u0010@JA\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160D2\u0006\u0010A\u001a\u00020\u00162\b\u0010B\u001a\u0004\u0018\u00010=2\b\u0010C\u001a\u0004\u0018\u00010\u00162\b\u00102\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020'2\u0006\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0016H\u0002¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010NR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010PR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010RR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020=0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010VR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010YR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ZR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010[¨\u0006]"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "", "Lcom/unity3d/ads/core/domain/Show;", "show", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "safeCallbackInvoke", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/RecoverAdPlayer;", "recoverAdPlayer", "<init>", "(Lcom/unity3d/ads/core/domain/Show;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/RecoverAdPlayer;)V", "", "placement", "Lcom/unity3d/ads/UnityAdsShowOptions;", "unityAdsShowOptions", "Lcom/unity3d/ads/core/data/model/Listeners;", "listeners", "LTi2;", "invoke", "(Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;Lcom/unity3d/ads/core/data/model/Listeners;LyF;)Ljava/lang/Object;", "LLa2;", "startTime", "showReceivedReward", "(LLa2;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/Listeners;)V", "bannerLeftApplication", "Log1;", "operativeEvent", "operativeMessage", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "sendOperativeError", "(Log1;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "cancelTimeout", "(LLa2;)V", "showStarted", "showClicked", "getOpportunityId", "(Lcom/unity3d/ads/UnityAdsShowOptions;)Ljava/lang/String;", "opportunityId", "showOptions", "showStart", "(Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;)V", "Lcom/unity3d/ads/adplayer/model/ShowStatus;", "status", "reason", "reasonDebug", "showCompleted", "(LLa2;Ljava/lang/String;Lcom/unity3d/ads/adplayer/model/ShowStatus;Lcom/unity3d/ads/core/data/model/Listeners;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;)V", "Lkotlin/Function6;", "Lcom/unity3d/ads/UnityAds$UnityAdsShowError;", "", "LyF;", "showError", "(LLa2;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/Listeners;Lcom/unity3d/ads/UnityAdsShowOptions;)LKe0;", "diagnosticReason", BackendInternalErrorDeserializer.CODE, "debugMessage", "", "getTags", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;)Ljava/util/Map;", "getTmpAdObject", "(Ljava/lang/String;)Lcom/unity3d/ads/core/data/model/AdObject;", "getAdInfoString", "()Ljava/lang/String;", "Lcom/unity3d/ads/core/domain/Show;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/RecoverAdPlayer;", "LW31;", "startedCount", "LW31;", "", "timeoutCancellationRequested", "Lcom/unity3d/ads/core/data/model/AdObject;", "Ljava/lang/String;", "Lcom/unity3d/ads/UnityAdsShowOptions;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyShowUseCase {
    public static final String KEY_OBJECT_ID = "objectId";
    public static final String MESSAGE_AD_OBJECT_EXPIRED = "The ad has expired";
    public static final String MESSAGE_AD_PLAYER_UNAVAILABLE = "Ad player is unavailable.";
    public static final String MESSAGE_ALREADY_SHOWING = "Can't show a new ad unit when ad unit is already open";
    public static final String MESSAGE_NO_AD_OBJECT = "No ad object found for opportunity id: ";
    public static final String MESSAGE_OPPORTUNITY_ID = "No valid opportunity id provided";
    public static final String MESSAGE_OPT_TIMEOUT = "timeout";
    public static final String MESSAGE_PLACEMENT_NOT_LOADED = "Placement %s must be Loaded before calling Show";
    public static final String MESSAGE_TIMEOUT = "[UnityAds] Timeout while trying to show ";
    public static final String MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING = "[UnityAds] Object ID and Placement ID provided does not match previously loaded ad";
    public static final int NATIVE_START_SIGNAL_COUNT = 2;
    private static volatile boolean isFullscreenAdShowing;
    private AdObject adObject;
    private final AdRepository adRepository;
    private final GetInitializationState getInitializationState;
    private final GetOperativeEventApi getOperativeEventApi;
    private final Logger logger;
    private String placement;
    private final RecoverAdPlayer recoverAdPlayer;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final Show show;
    private final W31 startedCount;
    private final W31 timeoutCancellationRequested;
    private UnityAdsShowOptions unityAdsShowOptions;

    public LegacyShowUseCase(Show show, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetInitializationState getInitializationState, SessionRepository sessionRepository, SafeCallbackInvoke safeCallbackInvoke, Logger logger, RecoverAdPlayer recoverAdPlayer) {
        AbstractC10379bz0.m10865q(show, "show");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(getOperativeEventApi, "getOperativeEventApi");
        AbstractC10379bz0.m10865q(getInitializationState, "getInitializationState");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(safeCallbackInvoke, "safeCallbackInvoke");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(recoverAdPlayer, "recoverAdPlayer");
        this.show = show;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.recoverAdPlayer = recoverAdPlayer;
        this.startedCount = AbstractC8978Ga2.m2690d(0);
        this.timeoutCancellationRequested = AbstractC8978Ga2.m2690d(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bannerLeftApplication(InterfaceC9248La2 startTime, String placement, Listeners listeners) {
        this.logger.info("Left app while showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.EOF, (Object) null);
        this.safeCallbackInvoke.invoke(new C10605dN0(listeners, placement, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 bannerLeftApplication$lambda$4(Listeners listeners, String str) {
        listeners.onLeftApplication(str);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelTimeout(InterfaceC9248La2 startTime) {
        W31 w31 = this.timeoutCancellationRequested;
        Boolean bool = Boolean.TRUE;
        C11037g02 c11037g02 = (C11037g02) w31;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_cancel_timeout", Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.EOF, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdInfoString() {
        AbstractC8264us opportunityId;
        StringBuilder sb = new StringBuilder("for placement ");
        AdObject adObject = this.adObject;
        UUID uuid = null;
        sb.append(adObject != null ? adObject.getPlacementId() : null);
        sb.append(" with instance id ");
        AdObject adObject2 = this.adObject;
        if (adObject2 != null && (opportunityId = adObject2.getOpportunityId()) != null) {
            uuid = ProtobufExtensionsKt.toUUID(opportunityId);
        }
        sb.append(uuid);
        return sb.toString();
    }

    private final String getOpportunityId(UnityAdsShowOptions unityAdsShowOptions) throws IllegalArgumentException {
        Object opt;
        String obj;
        JSONObject data = unityAdsShowOptions.getData();
        if (data == null || (opt = data.opt("objectId")) == null || (obj = opt.toString()) == null) {
            return null;
        }
        return UUID.fromString(obj).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(String diagnosticReason, Integer code, String debugMessage, UnityAdsShowOptions showOptions) {
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair("operation", OperationType.SHOW.toString()), new Pair("reason", diagnosticReason), new Pair("new_api", String.valueOf((showOptions != null ? showOptions.showConfiguration : null) != null)));
        if (code != null) {
        }
        if (debugMessage != null) {
            m29439l0.put("reason_debug", debugMessage);
        }
        return m29439l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(String opportunityId) {
        UUID fromString = UUID.fromString(opportunityId);
        AbstractC10379bz0.m10864p(fromString, "fromString(...)");
        AdObject ad = this.adRepository.getAd(ProtobufExtensionsKt.toByteString(fromString));
        if (ad != null) {
            return ad;
        }
        SendDiagnosticEvent.Companion companion = SendDiagnosticEvent.INSTANCE;
        UUID fromString2 = UUID.fromString(opportunityId);
        AbstractC10379bz0.m10864p(fromString2, "fromString(...)");
        AbstractC8264us byteString = ProtobufExtensionsKt.toByteString(fromString2);
        String str = this.placement;
        if (str == null) {
            str = "";
        }
        return SendDiagnosticEvent.Companion.getTmpAdObjectForEventSending$default(companion, byteString, str, false, null, null, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        if (r10.sendOperativeError(p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_EXPIRED, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_OBJECT_EXPIRED, r12, r7) != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r9.invoke("ad_object_expired", r3, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_AD_OBJECT_EXPIRED, null, null, r7) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$failExpired(p000.InterfaceC9202Ke0 r9, com.unity3d.ads.core.domain.LegacyShowUseCase r10, p000.AbstractC8264us r11, com.unity3d.ads.core.data.model.AdObject r12, p000.InterfaceC8489yF r13) {
        /*
            boolean r0 = r13 instanceof com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$failExpired$1
            if (r0 == 0) goto L14
            r0 = r13
            com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$failExpired$1 r0 = (com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$failExpired$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$failExpired$1 r0 = new com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$failExpired$1
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r7.result
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.label
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L47
            if (r1 == r2) goto L34
            if (r1 != r8) goto L2c
            p000.AbstractC13426uh0.m34954S(r13)
            goto L7b
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            java.lang.Object r9 = r7.L$2
            r12 = r9
            com.unity3d.ads.core.data.model.AdObject r12 = (com.unity3d.ads.core.data.model.AdObject) r12
            java.lang.Object r9 = r7.L$1
            r11 = r9
            us r11 = (p000.AbstractC8264us) r11
            java.lang.Object r9 = r7.L$0
            r10 = r9
            com.unity3d.ads.core.domain.LegacyShowUseCase r10 = (com.unity3d.ads.core.domain.LegacyShowUseCase) r10
            p000.AbstractC13426uh0.m34954S(r13)
            goto L62
        L47:
            p000.AbstractC13426uh0.m34954S(r13)
            com.unity3d.ads.UnityAds$UnityAdsShowError r3 = com.unity3d.ads.UnityAds.UnityAdsShowError.EXPIRED
            r7.L$0 = r10
            r7.L$1 = r11
            r7.L$2 = r12
            r7.label = r2
            java.lang.String r2 = "ad_object_expired"
            java.lang.String r4 = "The ad has expired"
            r5 = 0
            r6 = 0
            r1 = r9
            java.lang.Object r9 = r1.invoke(r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L62
            goto L7a
        L62:
            com.unity3d.ads.core.data.repository.AdRepository r9 = r10.adRepository
            r9.removeAd(r11)
            r9 = 0
            r7.L$0 = r9
            r7.L$1 = r9
            r7.L$2 = r9
            r7.label = r8
            og1 r9 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_EXPIRED
            java.lang.String r11 = "The ad has expired"
            java.lang.Object r9 = r10.sendOperativeError(r9, r11, r12, r7)
            if (r9 != r0) goto L7b
        L7a:
            return r0
        L7b:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase.invoke$failExpired(Ke0, com.unity3d.ads.core.domain.LegacyShowUseCase, us, com.unity3d.ads.core.data.model.AdObject, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendOperativeError(EnumC12445og1 enumC12445og1, String str, AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        C12117mg1 m32799n = C12280ng1.m32799n();
        AbstractC10379bz0.m10864p(m32799n, "newBuilder(...)");
        AbstractC10379bz0.m10865q(enumC12445og1, "value");
        m32799n.m32507f(enumC12445og1);
        AbstractC10379bz0.m10865q(str, "value");
        m32799n.m32511j(str);
        AbstractC3086e build = m32799n.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        AbstractC8264us byteString = ((C12280ng1) build).toByteString();
        AbstractC10379bz0.m10864p(byteString, "toByteString(...)");
        Object invoke = getOperativeEventApi.invoke(EnumC13261tg1.OPERATIVE_EVENT_TYPE_SHOW_ERROR, adObject, byteString, interfaceC8489yF);
        return invoke == EnumC1281TG.f14601a ? invoke : Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showClicked(InterfaceC9248La2 startTime, String placement, Listeners listeners) {
        this.logger.info("Clicked on ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_CLICKED, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.EOF, (Object) null);
        this.safeCallbackInvoke.invoke(new C10605dN0(listeners, placement, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 showClicked$lambda$7(Listeners listeners, String str) {
        listeners.onClick(str);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCompleted(InterfaceC9248La2 startTime, String placement, ShowStatus status, Listeners listeners, String reason, String reasonDebug, UnityAdsShowOptions showOptions) {
        this.logger.info("Finished showing ad " + getAdInfoString());
        GV0 gv0 = new GV0();
        if (reason != null) {
        }
        if (reasonDebug != null) {
        }
        String.valueOf((showOptions != null ? showOptions.showConfiguration : null) != null);
        GV0 m2639b = gv0.m2639b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), m2639b, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 232, (Object) null);
        this.safeCallbackInvoke.invoke(new C11346hv0(listeners, placement, status, this));
    }

    public static /* synthetic */ void showCompleted$default(LegacyShowUseCase legacyShowUseCase, InterfaceC9248La2 interfaceC9248La2, String str, ShowStatus showStatus, Listeners listeners, String str2, String str3, UnityAdsShowOptions unityAdsShowOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        legacyShowUseCase.showCompleted(interfaceC9248La2, str, showStatus, listeners, str2, str3, unityAdsShowOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 showCompleted$lambda$12(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        listeners.onComplete(str, ShowStatusExtensionsKt.toUnityAdsShowCompletionState(showStatus, legacyShowUseCase.sessionRepository.getNativeConfiguration().m29728v()));
        return Ti2.f14964a;
    }

    private final InterfaceC9202Ke0 showError(InterfaceC9248La2 startTime, String placement, String opportunityId, Listeners listeners, UnityAdsShowOptions showOptions) {
        return new LegacyShowUseCase$showError$1(this, opportunityId, startTime, showOptions, listeners, placement, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 showReceivedReward$lambda$3(Listeners listeners, String str) {
        listeners.onRewarded(str);
        return Ti2.f14964a;
    }

    private final void showStart(String opportunityId, UnityAdsShowOptions showOptions) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_STARTED, (Double) null, AbstractC0804Lz.m4599p("new_api", String.valueOf((showOptions != null ? showOptions.showConfiguration : null) != null)), (Map) null, getTmpAdObject(opportunityId), (Integer) null, (AbstractC8264us) null, (MediationInfo) null, FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStarted(InterfaceC9248La2 startTime, String placement, Listeners listeners) {
        C11037g02 c11037g02 = (C11037g02) this.startedCount;
        c11037g02.m29682k(null, Integer.valueOf(((Number) c11037g02.getValue()).intValue() + 1));
        if (((Number) ((C11037g02) this.startedCount).getValue()).intValue() >= 2) {
            return;
        }
        this.logger.info("Started showing ad " + getAdInfoString());
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_WV_STARTED, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.EOF, (Object) null);
        this.safeCallbackInvoke.invoke(new C10605dN0(listeners, placement, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 showStarted$lambda$6(Listeners listeners, String str) {
        listeners.onStart(str);
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d0, code lost:
    
        if (sendOperativeError(r3, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_ALREADY_SHOWING, r0, r2) != r10) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01d6, code lost:
    
        if (r2.invoke("not_initialized", r16, com.unity3d.ads.core.data.model.LoadResult.MSG_NOT_INITIALIZED, null, null, r9) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x01f8, code lost:
    
        if (r2.invoke("placement_null", r16, com.unity3d.ads.core.data.model.LoadResult.MSG_PLACEMENT_NULL, null, null, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0227, code lost:
    
        if (r2.invoke("no_opportunity_id", r16, com.unity3d.ads.core.domain.LegacyShowUseCase.MESSAGE_OPPORTUNITY_ID, null, r19, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x024c, code lost:
    
        if (r2.invoke("placement_not_loaded", r16, r17, null, null, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x027d, code lost:
    
        if (r2.invoke("ad_object_not_found", r16, r17, null, null, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0296, code lost:
    
        if (invoke$failExpired(r2, r37, r0, r3, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0303, code lost:
    
        if (r2.invoke("placement_validation", r16, com.unity3d.ads.core.domain.LegacyShowUseCase.MSG_OPPORTUNITY_AND_PLACEMENT_NOT_MATCHING, null, null, r2) == r10) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x043c, code lost:
    
        if (r3 == 0) goto L184;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0378 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03e6  */
    /* JADX WARN: Type inference failed for: r23v10, types: [g02] */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r7v17, types: [W31] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.String r38, com.unity3d.ads.UnityAdsShowOptions r39, com.unity3d.ads.core.data.model.Listeners r40, p000.InterfaceC8489yF r41) {
        /*
            Method dump skipped, instructions count: 1660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase.invoke(java.lang.String, com.unity3d.ads.UnityAdsShowOptions, com.unity3d.ads.core.data.model.Listeners, yF):java.lang.Object");
    }

    public final void showReceivedReward(InterfaceC9248La2 startTime, String placement, Listeners listeners) {
        AbstractC10379bz0.m10865q(startTime, "startTime");
        AbstractC10379bz0.m10865q(placement, "placement");
        AbstractC10379bz0.m10865q(listeners, "listeners");
        this.logger.info("Rewarding ad " + getAdInfoString());
        C11037g02 c11037g02 = (C11037g02) this.startedCount;
        Integer valueOf = Integer.valueOf(Math.max(((Number) c11037g02.getValue()).intValue(), 2));
        c11037g02.getClass();
        c11037g02.m29682k(null, valueOf);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_REWARDED, Double.valueOf(TimeExtensionsKt.elapsedMillis(startTime)), (Map) null, (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.EOF, (Object) null);
        this.safeCallbackInvoke.invoke(new C10605dN0(listeners, placement, 3));
    }
}
