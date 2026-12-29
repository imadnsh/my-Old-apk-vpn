package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.probe.WebViewProbe;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.manager.OptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.p018om.InitializeOMSDK;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AI0;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.AbstractC8264us;
import p000.C10235b51;
import p000.EnumC1281TG;
import p000.EnumC7960qT;
import p000.GV0;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;
import p000.InterfaceC9248La2;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 r2\u00020\u0001:\u0001rBÇ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\"\u00109\u001a\u0002082\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u000106H\u0096B¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010<J \u0010@\u001a\u0002082\u0006\u00105\u001a\u0002042\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u000204H\u0002¢\u0006\u0004\bB\u0010CJ0\u0010E\u001a\u0002082\u0006\u00107\u001a\u0002062\u0006\u0010D\u001a\u0002062\u0006\u00105\u001a\u0002042\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\bE\u0010FJ6\u0010L\u001a\u0002082\u0006\u0010G\u001a\u0002042\u001c\u0010K\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002080I\u0012\u0006\u0012\u0004\u0018\u00010J0HH\u0082@¢\u0006\u0004\bL\u0010MJ/\u0010P\u001a\u0002082\u0006\u00107\u001a\u0002062\u0006\u0010O\u001a\u00020N2\u0006\u00105\u001a\u0002042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bP\u0010QJ7\u0010S\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002040R2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010N2\u0006\u00105\u001a\u0002042\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u000208H\u0002¢\u0006\u0004\bU\u0010<J\u000f\u0010V\u001a\u000208H\u0002¢\u0006\u0004\bV\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010YR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010[R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\\R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010]R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010^R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010_R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010`R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010aR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010bR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010cR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010fR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010gR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010hR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010iR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010jR\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010kR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010lR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010mR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010nR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006s"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidInitializeBoldSDK;", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/domain/om/InitializeOMSDK;", "initializeOM", "Lcom/unity3d/ads/core/domain/GetInitializationRequest;", "getInitializeRequest", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/CleanAssets;", "cleanAssets", "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;", "handleGatewayInitializationResponse", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "deliverModuleConfigs", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/events/EventObservers;", "eventObservers", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "triggerInitializeListener", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/data/manager/StorageManager;", "storageManager", "Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;", "sdkPropertiesManager", "Lcom/unity3d/ads/core/domain/GetGameId;", "getGameId", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;", "handleFocusCounters", "Lcom/unity3d/ads/core/data/manager/OptimisticInitializationManager;", "optimisticInitializationManager", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "getIsModulesInitEnabled", "Lcom/unity3d/ads/adplayer/probe/WebViewProbe;", "webViewProbe", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "staticDeviceInfoDataSource", "LSG;", "deviceInfoScope", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "warmNonInitSignals", "<init>", "(LKG;Lcom/unity3d/ads/core/domain/om/InitializeOMSDK;Lcom/unity3d/ads/core/domain/GetInitializationRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/CleanAssets;Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/events/EventObservers;Lcom/unity3d/ads/core/domain/TriggerInitializeListener;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/data/manager/StorageManager;Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;Lcom/unity3d/ads/core/domain/GetGameId;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;Lcom/unity3d/ads/core/data/manager/OptimisticInitializationManager;Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;Lcom/unity3d/ads/adplayer/probe/WebViewProbe;Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;LSG;Lcom/unity3d/ads/core/domain/WarmNonInitSignals;)V", "", "source", "LLa2;", "publicApiEntry", "LTi2;", "invoke", "(Ljava/lang/String;LLa2;LyF;)Ljava/lang/Object;", "warmStaticDeviceInfo", "()V", "checkCanInitialize", "", "isRetry", "initializationStart", "(Ljava/lang/String;ZLyF;)Ljava/lang/Object;", "getInitLog", "()Ljava/lang/String;", "useCaseEntry", "initializationSuccess", "(LLa2;LLa2;Ljava/lang/String;ZLyF;)Ljava/lang/Object;", "name", "Lkotlin/Function1;", "LyF;", "", "block", "tailStep", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "e", "initializationFailure", "(LLa2;Lcom/unity3d/ads/core/data/model/exception/InitializationException;Ljava/lang/String;Z)V", "", "getTags", "(Lcom/unity3d/ads/core/data/model/exception/InitializationException;Ljava/lang/String;Z)Ljava/util/Map;", "setupDiagnosticEvents", "logNewPrivacyWasNotUsedIfNeeded", "LKG;", "Lcom/unity3d/ads/core/domain/om/InitializeOMSDK;", "Lcom/unity3d/ads/core/domain/GetInitializationRequest;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/core/domain/CleanAssets;", "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/events/EventObservers;", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "Lcom/unity3d/ads/core/data/manager/StorageManager;", "Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;", "Lcom/unity3d/ads/core/domain/GetGameId;", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/AndroidHandleFocusCounters;", "Lcom/unity3d/ads/core/data/manager/OptimisticInitializationManager;", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "Lcom/unity3d/ads/adplayer/probe/WebViewProbe;", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "LSG;", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "warmStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidInitializeBoldSDK implements InitializeBoldSDK {
    public static final String MSG_GATEWAY_DENIED = "Gateway communication failure";
    public static final String MSG_NETWORK = "Network";
    public static final String MSG_TIMEOUT = "Timeout";
    public static final String MSG_UNKNOWN = "Initialization failure";
    private final CleanAssets cleanAssets;
    private final AbstractC0685KG defaultDispatcher;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final InterfaceC1218SG deviceInfoScope;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final EventObservers eventObservers;
    private final GatewayClient gatewayClient;
    private final GetGameId getGameId;
    private final GetInitializationRequest getInitializeRequest;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final GetRequestPolicy getRequestPolicy;
    private final AndroidHandleFocusCounters handleFocusCounters;
    private final HandleGatewayInitializationResponse handleGatewayInitializationResponse;
    private final InitializeOMSDK initializeOM;
    private final Logger logger;
    private final OptimisticInitializationManager optimisticInitializationManager;
    private final SDKPropertiesManager sdkPropertiesManager;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final StorageManager storageManager;
    private final TriggerInitializeListener triggerInitializeListener;
    private final WarmNonInitSignals warmNonInitSignals;
    private final AtomicBoolean warmStarted;
    private final WebViewProbe webViewProbe;

    public AndroidInitializeBoldSDK(AbstractC0685KG abstractC0685KG, InitializeOMSDK initializeOMSDK, GetInitializationRequest getInitializationRequest, GetRequestPolicy getRequestPolicy, CleanAssets cleanAssets, HandleGatewayInitializationResponse handleGatewayInitializationResponse, DeliverModuleConfigs deliverModuleConfigs, GatewayClient gatewayClient, SessionRepository sessionRepository, EventObservers eventObservers, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRepository diagnosticEventRepository, StorageManager storageManager, SDKPropertiesManager sDKPropertiesManager, GetGameId getGameId, Logger logger, AndroidHandleFocusCounters androidHandleFocusCounters, OptimisticInitializationManager optimisticInitializationManager, GetIsModulesInitEnabled getIsModulesInitEnabled, WebViewProbe webViewProbe, StaticDeviceInfoDataSource staticDeviceInfoDataSource, InterfaceC1218SG interfaceC1218SG, WarmNonInitSignals warmNonInitSignals) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(initializeOMSDK, "initializeOM");
        AbstractC10379bz0.m10865q(getInitializationRequest, "getInitializeRequest");
        AbstractC10379bz0.m10865q(getRequestPolicy, "getRequestPolicy");
        AbstractC10379bz0.m10865q(cleanAssets, "cleanAssets");
        AbstractC10379bz0.m10865q(handleGatewayInitializationResponse, "handleGatewayInitializationResponse");
        AbstractC10379bz0.m10865q(deliverModuleConfigs, "deliverModuleConfigs");
        AbstractC10379bz0.m10865q(gatewayClient, "gatewayClient");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(eventObservers, "eventObservers");
        AbstractC10379bz0.m10865q(triggerInitializeListener, "triggerInitializeListener");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(diagnosticEventRepository, "diagnosticEventRepository");
        AbstractC10379bz0.m10865q(storageManager, "storageManager");
        AbstractC10379bz0.m10865q(sDKPropertiesManager, "sdkPropertiesManager");
        AbstractC10379bz0.m10865q(getGameId, "getGameId");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(androidHandleFocusCounters, "handleFocusCounters");
        AbstractC10379bz0.m10865q(optimisticInitializationManager, "optimisticInitializationManager");
        AbstractC10379bz0.m10865q(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        AbstractC10379bz0.m10865q(webViewProbe, "webViewProbe");
        AbstractC10379bz0.m10865q(staticDeviceInfoDataSource, "staticDeviceInfoDataSource");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "deviceInfoScope");
        AbstractC10379bz0.m10865q(warmNonInitSignals, "warmNonInitSignals");
        this.defaultDispatcher = abstractC0685KG;
        this.initializeOM = initializeOMSDK;
        this.getInitializeRequest = getInitializationRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.cleanAssets = cleanAssets;
        this.handleGatewayInitializationResponse = handleGatewayInitializationResponse;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.gatewayClient = gatewayClient;
        this.sessionRepository = sessionRepository;
        this.eventObservers = eventObservers;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.storageManager = storageManager;
        this.sdkPropertiesManager = sDKPropertiesManager;
        this.getGameId = getGameId;
        this.logger = logger;
        this.handleFocusCounters = androidHandleFocusCounters;
        this.optimisticInitializationManager = optimisticInitializationManager;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.webViewProbe = webViewProbe;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.deviceInfoScope = interfaceC1218SG;
        this.warmNonInitSignals = warmNonInitSignals;
        this.warmStarted = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanInitialize() {
        if (this.sessionRepository.getShouldInitialize()) {
            if (this.getGameId.invoke() != null) {
                return;
            }
            throw new InitializationException("gameId is null.", null, "invalid_game_id", "null", null, null, 50, null);
        }
        InitializationException initializationError = this.sessionRepository.getInitializationError();
        if (initializationError != null) {
            throw initializationError;
        }
        throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "!sessionRepository.shouldInitialize", null, null, 50, null);
    }

    private final String getInitLog() {
        StringBuilder sb = new StringBuilder("Initializing SDK 4.22.0 42200 with game id ");
        sb.append(this.getGameId.invoke());
        sb.append(" in ");
        sb.append(this.sessionRepository.isTestModeEnabled() ? "test" : "production");
        sb.append(" mode, session ");
        sb.append(ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()));
        return sb.toString();
    }

    private final Map<String, String> getTags(InitializationException e, String source, boolean isRetry) {
        GV0 gv0 = new GV0();
        gv0.put("operation", OperationType.INITIALIZATION.toString());
        if (e != null) {
        }
        gv0.put("source", source);
        gv0.put("is_retry", String.valueOf(isRetry));
        gv0.put("new_api", String.valueOf(this.sessionRepository.getInitializationConfiguration() != null));
        gv0.put("modules_init_enabled", String.valueOf(this.getIsModulesInitEnabled.invoke()));
        if (e != null && e.getReasonDebug() != null) {
            gv0.put("reason_debug", e.getReasonDebug());
        }
        return gv0.m2639b();
    }

    public static /* synthetic */ Map getTags$default(AndroidInitializeBoldSDK androidInitializeBoldSDK, InitializationException initializationException, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            initializationException = null;
        }
        return androidInitializeBoldSDK.getTags(initializationException, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(InterfaceC9248La2 publicApiEntry, InitializationException e, String source, boolean isRetry) {
        this.logger.error("Initialization failed: " + e.getMessage(), e);
        this.sessionRepository.setInitializationState(InitializationState.FAILED);
        this.sessionRepository.setInitializationError(e);
        this.optimisticInitializationManager.onInitializationFinished(false);
        double elapsedMillis = TimeExtensionsKt.elapsedMillis(publicApiEntry);
        this.triggerInitializeListener.error(e);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_FAILURE_TIME, Double.valueOf(elapsedMillis), getTags(e, source, isRetry), (Map) null, (AdObject) null, (Integer) null, e.getErrorToken(), (MediationInfo) null, 184, (Object) null);
        this.deliverModuleConfigs.notifyFailure(e.getMessage());
        setupDiagnosticEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializationStart(String str, boolean z, InterfaceC8489yF interfaceC8489yF) {
        this.logger.info(getInitLog());
        logNewPrivacyWasNotUsedIfNeeded();
        this.sdkPropertiesManager.setInitializationTime();
        this.sdkPropertiesManager.setInitializationTimeSinceEpoch();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_STARTED, (Double) null, AbstractC10949fW0.m29441n0(getTags$default(this, null, str, z, 1, null), AbstractC11112gW0.m29787f0(new Pair("kotlin_version", AI0.f141e.toString()))), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
        this.sessionRepository.setInitializationState(InitializationState.INITIALIZING);
        Object invoke = this.eventObservers.invoke(interfaceC8489yF);
        return invoke == EnumC1281TG.f14601a ? invoke : Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x013c, code lost:
    
        if (tailStep("clean_assets", r6, r0) != r7) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0093  */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.unity3d.ads.core.domain.AndroidInitializeBoldSDK] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initializationSuccess(p000.InterfaceC9248La2 r26, p000.InterfaceC9248La2 r27, java.lang.String r28, boolean r29, p000.InterfaceC8489yF r30) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.initializationSuccess(La2, La2, java.lang.String, boolean, yF):java.lang.Object");
    }

    private final void logNewPrivacyWasNotUsedIfNeeded() {
        if (this.sessionRepository.getInitializationConfiguration() != null && UnityAds.getUserConsent() == null && UnityAds.getUserOptOut() == null && UnityAds.getNonBehavioral() == null) {
            this.logger.info("The new UnityAds SDK initialization was used without the new privacy APIs. Use the new privacy APIs to update privacy consent handling.");
        }
    }

    private final void setupDiagnosticEvents() {
        C10235b51 m29729w = this.sessionRepository.getNativeConfiguration().m29729w();
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        AbstractC10379bz0.m10862n(m29729w);
        diagnosticEventRepository.configure(m29729w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:19|20))(3:21|22|(1:24))|12|13|(1:15)|16))|29|6|7|(0)(0)|12|13|(0)|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002f, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        r7 = p000.AbstractC13426uh0.m34972o(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tailStep(java.lang.String r6, kotlin.jvm.functions.Function1 r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1 r0 = (com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1 r0 = new com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L2d java.util.concurrent.CancellationException -> L2f
            goto L47
        L2d:
            r7 = move-exception
            goto L49
        L2f:
            r6 = move-exception
            goto L6c
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2d java.util.concurrent.CancellationException -> L2f
            r0.label = r4     // Catch: java.lang.Throwable -> L2d java.util.concurrent.CancellationException -> L2f
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2d java.util.concurrent.CancellationException -> L2f
            if (r7 != r1) goto L47
            return r1
        L47:
            r7 = r3
            goto L4d
        L49:
            iI1 r7 = p000.AbstractC13426uh0.m34972o(r7)
        L4d:
            java.lang.Throwable r7 = p000.C11574jI1.m31478a(r7)
            if (r7 == 0) goto L6b
            com.unity3d.ads.core.log.Logger r8 = r5.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Initialization tail step "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = " failed"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r8.error(r6, r7)
        L6b:
            return r3
        L6c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.tailStep(java.lang.String, kotlin.jvm.functions.Function1, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void warmStaticDeviceInfo() {
        if (this.warmStarted.compareAndSet(false, true)) {
            AbstractC13263th0.m34687G(this.deviceInfoScope, null, null, new AndroidInitializeBoldSDK$warmStaticDeviceInfo$1(this, null), 3);
            AbstractC13263th0.m34687G(this.deviceInfoScope, null, null, new AndroidInitializeBoldSDK$warmStaticDeviceInfo$2(this, null), 3);
        }
    }

    @Override // com.unity3d.ads.core.domain.InitializeBoldSDK
    public Object invoke(String str, InterfaceC9248La2 interfaceC9248La2, InterfaceC8489yF interfaceC8489yF) {
        Object m34711c0 = AbstractC13263th0.m34711c0(this.defaultDispatcher, new AndroidInitializeBoldSDK$invoke$2(interfaceC9248La2, this, str, null), interfaceC8489yF);
        return m34711c0 == EnumC1281TG.f14601a ? m34711c0 : Ti2.f14964a;
    }
}
