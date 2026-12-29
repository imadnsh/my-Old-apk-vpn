package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.protobuf.AbstractC3086e;
import com.ironsource.C5126m4;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.AssetCacheTracker;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.events.SendLoadErrorEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.banners.UnityBannerSize;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.net.ftp.FTPReply;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8264us;
import p000.AbstractC9327Mm1;
import p000.C11037g02;
import p000.C11411iI1;
import p000.C12609pg1;
import p000.C12772qg1;
import p000.C1401V9;
import p000.C7936q5;
import p000.C8002r5;
import p000.C8765Cb2;
import p000.C8834Dj0;
import p000.EnumC1281TG;
import p000.EnumC7472jT;
import p000.EnumC7960qT;
import p000.GD0;
import p000.InterfaceC8489yF;
import p000.InterfaceC9248La2;
import p000.P11;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u0000 s2\u00020\u0001:\u0002tsB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J@\u0010%\u001a\u00020$2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0086B¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010\u001c2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u0010.\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u001cH\u0002¢\u0006\u0004\b4\u00105J\u001a\u00109\u001a\u0004\u0018\u0001082\u0006\u00107\u001a\u000206H\u0082@¢\u0006\u0004\b9\u0010:J\u0018\u0010<\u001a\u00020$2\u0006\u0010;\u001a\u000208H\u0082@¢\u0006\u0004\b<\u0010=J!\u0010C\u001a\u00020B2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ0\u0010K\u001a\u00020$2\u0006\u00102\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0082@¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020$2\u0006\u00102\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020EH\u0002¢\u0006\u0004\bN\u0010OJ3\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0R2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u0002062\u0006\u00102\u001a\u00020\u001cH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u00020\u001c2\b\u00102\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bZ\u0010[R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010]R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010^R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010_R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010`R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010aR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010bR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010cR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010dR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010eR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010m\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010oR\u0018\u0010p\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010'\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010oR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010r¨\u0006u"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;", "", "Lcom/unity3d/ads/core/domain/Load;", "load", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "awaitInitialization", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "safeCallbackInvoke", "Lcom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires;", "cleanUpWhenOpportunityExpires", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;", "sendLoadErrorEvent", "<init>", "(Lcom/unity3d/ads/core/domain/Load;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/domain/AwaitInitialization;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;Lcom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;)V", "Landroid/content/Context;", "context", "", "placement", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/core/domain/InternalLoadListener;", "unityLoadListener", "Lcom/unity3d/services/banners/UnityBannerSize;", "bannerSize", "LTi2;", "invoke", "(Landroid/content/Context;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;LyF;)Ljava/lang/Object;", "adMarkup", "LDj0;", "getHeaderBiddingAdMarkup", "(Ljava/lang/String;)LDj0;", "Lr5;", "getBannerSize", "(Lcom/unity3d/services/banners/UnityBannerSize;)Lr5;", "unityAdsLoadOptions", "getOpportunityId", "(Lcom/unity3d/ads/UnityAdsLoadOptions;)Ljava/lang/String;", "getAdMarkup", "opportunityId", "LLa2;", "loadStart", "(Ljava/lang/String;)LLa2;", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/core/domain/LegacyLoadUseCase$LoadSuccessEvent;", "loadSuccess", "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "event", "sendLoadSuccessOperativeEvent", "(Lcom/unity3d/ads/core/domain/LegacyLoadUseCase$LoadSuccessEvent;LyF;)Ljava/lang/Object;", "", "loadTimeMs", "Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;", "assetCache", "Lus;", "loadSuccessAdditionalData", "(Ljava/lang/Double;Lcom/unity3d/ads/core/data/model/AssetCacheTracker$Snapshot;)Lus;", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "failure", "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "", "timeoutMillis", "sendLoadErrorOperativeEvent", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/LoadResult$Failure;Lcom/unity3d/ads/core/domain/LoadContext;JLyF;)Ljava/lang/Object;", "loadResult", "loadFailure", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)V", "reason", "reasonDebug", "", "getTags", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "LjT;", "getAdType", "()LjT;", "getTmpAdObject", "(Ljava/lang/String;)Lcom/unity3d/ads/core/data/model/AdObject;", "getAdInfoString", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/unity3d/ads/core/domain/Load;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "Lcom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "Lcom/unity3d/ads/core/domain/events/SendLoadErrorEvent;", "", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "Z", C5126m4.f35757w, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ads/core/domain/InternalLoadListener;", "startTime", "LLa2;", "Ljava/lang/String;", "opportunity", "Lus;", "Lcom/unity3d/ads/UnityAdsLoadOptions;", "Companion", "LoadSuccessEvent", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyLoadUseCase {
    public static final String KEY_AD_MARKUP = "adMarkup";
    public static final String KEY_OBJECT_ID = "objectId";
    private String adMarkup;
    private final AdRepository adRepository;
    private final AwaitInitialization awaitInitialization;
    private final CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires;
    private final GetInitializationState getInitializationState;
    private final GetOperativeEventApi getOperativeEventApi;
    private boolean isBanner;
    private boolean isHeaderBidding;
    private InternalLoadListener listener;
    private final Load load;
    private UnityAdsLoadOptions loadOptions;
    private final Logger logger;
    private AbstractC8264us opportunity;
    private String placement;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SendLoadErrorEvent sendLoadErrorEvent;
    private final SessionRepository sessionRepository;
    private InterfaceC9248La2 startTime;

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/LegacyLoadUseCase$LoadSuccessEvent;", "", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lus;", "additionalEventData", "<init>", "(Lcom/unity3d/ads/core/data/model/AdObject;Lus;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "getAdObject", "()Lcom/unity3d/ads/core/data/model/AdObject;", "Lus;", "getAdditionalEventData", "()Lus;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class LoadSuccessEvent {
        private final AdObject adObject;
        private final AbstractC8264us additionalEventData;

        public LoadSuccessEvent(AdObject adObject, AbstractC8264us abstractC8264us) {
            AbstractC10379bz0.m10865q(adObject, "adObject");
            AbstractC10379bz0.m10865q(abstractC8264us, "additionalEventData");
            this.adObject = adObject;
            this.additionalEventData = abstractC8264us;
        }

        public final AdObject getAdObject() {
            return this.adObject;
        }

        public final AbstractC8264us getAdditionalEventData() {
            return this.additionalEventData;
        }
    }

    public LegacyLoadUseCase(Load load, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, SessionRepository sessionRepository, AdRepository adRepository, SafeCallbackInvoke safeCallbackInvoke, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, Logger logger, GetOperativeEventApi getOperativeEventApi, SendLoadErrorEvent sendLoadErrorEvent) {
        AbstractC10379bz0.m10865q(load, "load");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(getInitializationState, "getInitializationState");
        AbstractC10379bz0.m10865q(awaitInitialization, "awaitInitialization");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(adRepository, "adRepository");
        AbstractC10379bz0.m10865q(safeCallbackInvoke, "safeCallbackInvoke");
        AbstractC10379bz0.m10865q(cleanUpWhenOpportunityExpires, "cleanUpWhenOpportunityExpires");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(getOperativeEventApi, "getOperativeEventApi");
        AbstractC10379bz0.m10865q(sendLoadErrorEvent, "sendLoadErrorEvent");
        this.load = load;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.sessionRepository = sessionRepository;
        this.adRepository = adRepository;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.cleanUpWhenOpportunityExpires = cleanUpWhenOpportunityExpires;
        this.logger = logger;
        this.getOperativeEventApi = getOperativeEventApi;
        this.sendLoadErrorEvent = sendLoadErrorEvent;
    }

    private final String getAdInfoString(String opportunityId) {
        return GD0.m2530l(this.placement, " with instance id ", new StringBuilder("for placement "), opportunityId);
    }

    private final String getAdMarkup(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object opt;
        JSONObject data = unityAdsLoadOptions.getData();
        if (data == null || (opt = data.opt("adMarkup")) == null) {
            return null;
        }
        return opt.toString();
    }

    private final EnumC7472jT getAdType() {
        return this.isBanner ? EnumC7472jT.DIAGNOSTIC_AD_TYPE_BANNER : EnumC7472jT.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
    }

    private final C8002r5 getBannerSize(UnityBannerSize bannerSize) {
        if (bannerSize == null) {
            return null;
        }
        C7936q5 m33760g = C8002r5.m33760g();
        AbstractC10379bz0.m10864p(m33760g, "newBuilder(...)");
        m33760g.m33475c(bannerSize.getWidth());
        m33760g.m33474b(bannerSize.getHeight());
        AbstractC3086e build = m33760g.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C8002r5) build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C8834Dj0 getHeaderBiddingAdMarkup(String adMarkup) {
        if (adMarkup == null || AbstractC13814x12.m35599K0(adMarkup)) {
            return C8834Dj0.m1581h();
        }
        try {
            return C8834Dj0.m1582i(ProtobufExtensionsKt.fromBase64$default(adMarkup, false, 1, null).m35001r());
        } catch (Exception unused) {
            return null;
        }
    }

    private final String getOpportunityId(UnityAdsLoadOptions unityAdsLoadOptions) {
        Object opt;
        JSONObject data = unityAdsLoadOptions.getData();
        if (data == null || (opt = data.opt("objectId")) == null) {
            return null;
        }
        return opt.toString();
    }

    private final Map<String, String> getTags(String reason, String reasonDebug) {
        Pair pair = new Pair("state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        Pair pair2 = new Pair("operation", OperationType.LOAD.toString());
        UnityAdsLoadOptions unityAdsLoadOptions = this.loadOptions;
        if (unityAdsLoadOptions == null) {
            AbstractC10379bz0.m10851d0(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
            throw null;
        }
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(pair, pair2, new Pair("new_api", String.valueOf(unityAdsLoadOptions.loadConfiguration != null)));
        if (reason != null && reason.length() != 0) {
            m29439l0.put("reason", reason);
        }
        if (reasonDebug != null && reasonDebug.length() != 0) {
            m29439l0.put("reason_debug", reasonDebug);
        }
        return m29439l0;
    }

    public static /* synthetic */ Map getTags$default(LegacyLoadUseCase legacyLoadUseCase, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return legacyLoadUseCase.getTags(str, str2);
    }

    private final AdObject getTmpAdObject(String opportunityId) {
        SendDiagnosticEvent.Companion companion = SendDiagnosticEvent.INSTANCE;
        UUID fromString = UUID.fromString(opportunityId);
        AbstractC10379bz0.m10864p(fromString, "fromString(...)");
        AbstractC8264us byteString = ProtobufExtensionsKt.toByteString(fromString);
        String str = this.placement;
        UnityAdsLoadOptions unityAdsLoadOptions = this.loadOptions;
        if (unityAdsLoadOptions != null) {
            return companion.getTmpAdObjectForEventSending(byteString, str, this.isHeaderBidding, unityAdsLoadOptions, getAdType());
        }
        AbstractC10379bz0.m10851d0(HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        throw null;
    }

    public static /* synthetic */ Object invoke$default(LegacyLoadUseCase legacyLoadUseCase, Context context, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
        if ((i & 16) != 0) {
            unityBannerSize = null;
        }
        return legacyLoadUseCase.invoke(context, str, unityAdsLoadOptions, internalLoadListener, unityBannerSize, interfaceC8489yF);
    }

    private final void loadFailure(String opportunityId, LoadResult.Failure loadResult) {
        Logger.DefaultImpls.error$default(this.logger, "Failed to load ad " + getAdInfoString(opportunityId) + ", error: " + loadResult.getError() + " :: " + loadResult.getMessage(), null, 2, null);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        InterfaceC9248La2 interfaceC9248La2 = this.startTime;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FAILURE_TIME, interfaceC9248La2 != null ? Double.valueOf(TimeExtensionsKt.elapsedMillis(interfaceC9248La2)) : null, getTags(loadResult.getReason(), loadResult.getReasonDebug()), (Map) null, getTmpAdObject(opportunityId), (Integer) null, loadResult.getErrorToken(), (MediationInfo) null, 168, (Object) null);
        this.safeCallbackInvoke.invoke(new C1401V9(20, this, loadResult));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 loadFailure$lambda$12(LegacyLoadUseCase legacyLoadUseCase, LoadResult.Failure failure) {
        InternalLoadListener internalLoadListener = legacyLoadUseCase.listener;
        if (internalLoadListener != null) {
            int number = failure.getError().getNumber();
            String message = failure.getMessage();
            if (message == null) {
                message = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
            }
            internalLoadListener.onAdLoadFail(new UnityAdsError(number, message));
        }
        return Ti2.f14964a;
    }

    private final InterfaceC9248La2 loadStart(String opportunityId) {
        long m5486a = P11.m5486a();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED, (Double) null, getTags$default(this, null, null, 3, null), (Map) null, getTmpAdObject(opportunityId), (Integer) null, (AbstractC8264us) null, (MediationInfo) null, FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, (Object) null);
        return new C8765Cb2(m5486a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadSuccess(AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        this.logger.info("Successfully loaded ad " + getAdInfoString(ProtobufExtensionsKt.toUUID(adObject.getOpportunityId()).toString()));
        ((C11037g02) adObject.getState()).m29681j(AdObjectState.LOADED);
        this.cleanUpWhenOpportunityExpires.invoke(adObject);
        InterfaceC9248La2 interfaceC9248La2 = this.startTime;
        Double d = interfaceC9248La2 != null ? new Double(TimeExtensionsKt.elapsedMillis(interfaceC9248La2)) : null;
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_SUCCESS_TIME, d, getTags$default(this, null, null, 3, null), (Map) null, adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 232, (Object) null);
        AbstractC8264us loadSuccessAdditionalData = loadSuccessAdditionalData(d, adObject.getAssetCacheTracker().snapshot());
        this.safeCallbackInvoke.invoke(new C1401V9(19, this, adObject));
        if (this.sessionRepository.getFeatureFlags().m28712p()) {
            return new LoadSuccessEvent(adObject, loadSuccessAdditionalData);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 loadSuccess$lambda$4(LegacyLoadUseCase legacyLoadUseCase, AdObject adObject) {
        InternalLoadListener internalLoadListener = legacyLoadUseCase.listener;
        if (internalLoadListener != null) {
            internalLoadListener.onAdLoaded(adObject);
        }
        return Ti2.f14964a;
    }

    private final AbstractC8264us loadSuccessAdditionalData(Double loadTimeMs, AssetCacheTracker.Snapshot assetCache) {
        C12609pg1 m33607j = C12772qg1.m33607j();
        AbstractC10379bz0.m10864p(m33607j, "newBuilder(...)");
        if (loadTimeMs != null) {
            m33607j.m33394e((long) loadTimeMs.doubleValue());
        }
        Boolean cacheHit = assetCache.getCacheHit();
        if (cacheHit != null) {
            m33607j.m33391b(cacheHit.booleanValue());
        }
        Long cachedAssetSizeBytes = assetCache.getCachedAssetSizeBytes();
        if (cachedAssetSizeBytes != null) {
            m33607j.m33392c(cachedAssetSizeBytes.longValue());
        }
        Long cachingTimeMs = assetCache.getCachingTimeMs();
        if (cachingTimeMs != null) {
            m33607j.m33393d(cachingTimeMs.longValue());
        }
        Integer mandatoryFilesRequested = assetCache.getMandatoryFilesRequested();
        if (mandatoryFilesRequested != null) {
            m33607j.m33395f(mandatoryFilesRequested.intValue());
        }
        AbstractC3086e build = m33607j.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        AbstractC8264us byteString = ((C12772qg1) build).toByteString();
        AbstractC10379bz0.m10864p(byteString, "toByteString(...)");
        return byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendLoadErrorOperativeEvent(String str, LoadResult.Failure failure, LoadContext loadContext, long j, InterfaceC8489yF interfaceC8489yF) {
        Object m34972o;
        if (AbstractC10379bz0.m10859k(failure.getReason(), "timeout") || AbstractC10379bz0.m10859k(failure.getReason(), "timeout_initialization") || GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null) == InitializationState.INITIALIZED) {
            try {
                UUID fromString = UUID.fromString(str);
                AbstractC10379bz0.m10864p(fromString, "fromString(...)");
                m34972o = ProtobufExtensionsKt.toByteString(fromString);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            AbstractC8264us abstractC8264us = (AbstractC8264us) (m34972o instanceof C11411iI1 ? null : m34972o);
            if (abstractC8264us != null) {
                Object invoke = this.sendLoadErrorEvent.invoke((AbstractC10379bz0.m10859k(failure.getReason(), "timeout") && failure.getReasonDebug() == null) ? LoadResult.Failure.copy$default(failure, null, null, null, null, AbstractC9327Mm1.m4806m(j, "Timed out waiting for ", " ms"), null, 47, null) : failure, abstractC8264us, loadContext, this.isBanner, interfaceC8489yF);
                if (invoke == EnumC1281TG.f14601a) {
                    return invoke;
                }
            }
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|26|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r5.logger.error("Failed to send load_success operative event", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendLoadSuccessOperativeEvent(com.unity3d.ads.core.domain.LegacyLoadUseCase.LoadSuccessEvent r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.core.domain.LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.core.domain.LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1 r0 = (com.unity3d.ads.core.domain.LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1 r0 = new com.unity3d.ads.core.domain.LegacyLoadUseCase$sendLoadSuccessOperativeEvent$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            goto L52
        L27:
            r6 = move-exception
            goto L4b
        L29:
            r6 = move-exception
            goto L55
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r7)
            com.unity3d.ads.core.domain.events.GetOperativeEventApi r7 = r5.getOperativeEventApi     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            tg1 r2 = p000.EnumC13261tg1.OPERATIVE_EVENT_TYPE_LOAD_SUCCESS     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            com.unity3d.ads.core.data.model.AdObject r4 = r6.getAdObject()     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            us r6 = r6.getAdditionalEventData()     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            r0.label = r3     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r6 = r7.invoke(r2, r4, r6, r0)     // Catch: java.lang.Exception -> L27 java.util.concurrent.CancellationException -> L29
            if (r6 != r1) goto L52
            return r1
        L4b:
            com.unity3d.ads.core.log.Logger r7 = r5.logger
            java.lang.String r0 = "Failed to send load_success operative event"
            r7.error(r0, r6)
        L52:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L55:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyLoadUseCase.sendLoadSuccessOperativeEvent(com.unity3d.ads.core.domain.LegacyLoadUseCase$LoadSuccessEvent, yF):java.lang.Object");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final java.lang.Object invoke(android.content.Context r30, java.lang.String r31, com.unity3d.ads.UnityAdsLoadOptions r32, com.unity3d.ads.core.domain.InternalLoadListener r33, com.unity3d.services.banners.UnityBannerSize r34, p000.InterfaceC8489yF r35) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyLoadUseCase.invoke(android.content.Context, java.lang.String, com.unity3d.ads.UnityAdsLoadOptions, com.unity3d.ads.core.domain.InternalLoadListener, com.unity3d.services.banners.UnityBannerSize, yF):java.lang.Object");
    }
}
