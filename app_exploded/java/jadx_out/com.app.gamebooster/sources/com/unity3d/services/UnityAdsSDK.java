package com.unity3d.services;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.HeaderBiddingTokenResult;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.ValidateExtrasSize;
import com.unity3d.ads.core.domain.p018om.OmFinishSession;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.log.LogLevelKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.p020di.IServiceComponent;
import com.unity3d.services.core.p020di.IServiceProvider;
import com.unity3d.services.core.p020di.IServicesRegistry;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.AbstractC8323vk;
import p000.C12505p00;
import p000.C14217zZ1;
import p000.EnumC7960qT;
import p000.GV0;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC8489yF;
import p000.JF1;
import p000.OM0;
import p000.P11;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0017\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u001e\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001e\u0010!J!\u0010\u001e\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0014\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001e\u0010$J\u0015\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020\bH\u0082@¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u0006M²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0002038\nX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u0002058\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002²\u0006\f\u0010:\u001a\u0002098\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020?8\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020E8\nX\u008a\u0084\u0002²\u0006\f\u0010H\u001a\u00020G8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0002078\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020I8\nX\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u00020K8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020;8\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/unity3d/services/UnityAdsSDK;", "Lcom/unity3d/services/core/di/IServiceComponent;", "Lcom/unity3d/services/core/di/IServiceProvider;", "serviceProvider", "<init>", "(Lcom/unity3d/services/core/di/IServiceProvider;)V", "getServiceProvider", "()Lcom/unity3d/services/core/di/IServiceProvider;", "", AndroidGetAdPlayerContext.KEY_GAME_ID, "source", "Lcom/unity3d/ads/InitializationConfiguration;", "initializationConfiguration", "LZA0;", "initialize", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/InitializationConfiguration;)LZA0;", "placementId", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/core/domain/InternalLoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/services/banners/UnityBannerSize;", "bannerSize", "load", "(Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;)LZA0;", "Lcom/unity3d/ads/UnityAdsShowOptions;", "showOptions", "Lcom/unity3d/ads/core/data/model/Listeners;", "show", "(Ljava/lang/String;Lcom/unity3d/ads/UnityAdsShowOptions;Lcom/unity3d/ads/core/data/model/Listeners;)LZA0;", "getToken", "()Ljava/lang/String;", "Lcom/unity3d/ads/IUnityAdsTokenListener;", "(Lcom/unity3d/ads/IUnityAdsTokenListener;)LZA0;", "Lcom/unity3d/ads/TokenConfiguration;", "tokenConfiguration", "(Lcom/unity3d/ads/TokenConfiguration;Lcom/unity3d/ads/IUnityAdsTokenListener;)LZA0;", "opportunityId", "finishOMIDSession", "(Ljava/lang/String;)LZA0;", "LTi2;", "sendBannerDestroyed", "()V", "sync", "fetchToken", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/core/di/IServiceProvider;", "initializationJob", "LZA0;", "Lcom/unity3d/ads/core/domain/ShouldAllowInitialization;", "shouldAllowInitialization", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "validateExtrasSize", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "initializeBoldSDK", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetGameId;", "getGameId", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/domain/TokenNumberProvider;", "tokenNumberProvider", "Lcom/unity3d/ads/core/domain/GetAsyncHeaderBiddingToken;", "getAsyncHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "getHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/domain/GetAdObject;", "getAdObject", "Lcom/unity3d/ads/core/domain/om/OmFinishSession;", "omFinishSession", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UnityAdsSDK implements IServiceComponent {
    private ZA0 initializationJob;
    private final IServiceProvider serviceProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public UnityAdsSDK() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchToken(String str, InterfaceC8489yF interfaceC8489yF) {
        String str2;
        String str3;
        HeaderBiddingTokenResult headerBiddingTokenResult;
        OM0 om0 = OM0.f10863c;
        final String str4 = "";
        Lazy m34079V = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(TokenNumberProvider.class));
            }
        });
        Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetHeaderBiddingToken, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(GetHeaderBiddingToken.class));
            }
        });
        Lazy m34079V3 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetInitializationState, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetInitializationState invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(GetInitializationState.class));
            }
        });
        Lazy m34079V4 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$4
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(SendDiagnosticEvent.class));
            }
        });
        Lazy m34079V5 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$5
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final Logger invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(Logger.class));
            }
        });
        long m5486a = P11.m5486a();
        SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$16(m34079V4), EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED, (Double) null, AbstractC10949fW0.m29437j0(new Pair("sync", str), new Pair("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(m34079V3), false, 1, null).toString())), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
        if (GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(m34079V3), false, 1, null) != InitializationState.INITIALIZED) {
            str2 = "not_initialized";
            str3 = null;
            headerBiddingTokenResult = null;
        } else {
            try {
                headerBiddingTokenResult = (HeaderBiddingTokenResult) AbstractC13263th0.m34699T(C12505p00.f54523a, new UnityAdsSDK$fetchToken$token$1(m34079V2, m34079V, null));
                str2 = null;
                str3 = null;
            } catch (Exception e) {
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null);
                str2 = "uncaught_exception";
                str3 = shortenedStackTrace$default;
                headerBiddingTokenResult = null;
            }
        }
        SendDiagnosticEvent fetchToken$lambda$16 = fetchToken$lambda$16(m34079V4);
        EnumC7960qT enumC7960qT = headerBiddingTokenResult == null ? EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME : EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME;
        Double d = new Double(AbstractC0804Lz.m4585b(m5486a));
        GV0 gv0 = new GV0();
        gv0.put("sync", str);
        gv0.put("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(m34079V3), false, 1, null).toString());
        if (headerBiddingTokenResult != null) {
        }
        if (str2 != null) {
        }
        if (str3 != null) {
            gv0.put("reason_debug", str3);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$16, enumC7960qT, d, gv0.m2639b(), (Map) null, (AdObject) null, new Integer(fetchToken$lambda$13(m34079V).invoke()), (AbstractC8264us) null, (MediationInfo) null, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, (Object) null);
        if (headerBiddingTokenResult == null) {
            Logger.DefaultImpls.error$default(fetchToken$lambda$17(m34079V5), AbstractC8323vk.m35202m("Returned nil token due to: ", str2), null, 2, null);
        } else {
            fetchToken$lambda$17(m34079V5).info("Generated a valid token.");
        }
        if (headerBiddingTokenResult != null) {
            return headerBiddingTokenResult.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider fetchToken$lambda$13(Lazy lazy) {
        return (TokenNumberProvider) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetHeaderBiddingToken fetchToken$lambda$14(Lazy lazy) {
        return (GetHeaderBiddingToken) lazy.getValue();
    }

    private static final GetInitializationState fetchToken$lambda$15(Lazy lazy) {
        return (GetInitializationState) lazy.getValue();
    }

    private static final SendDiagnosticEvent fetchToken$lambda$16(Lazy lazy) {
        return (SendDiagnosticEvent) lazy.getValue();
    }

    private static final Logger fetchToken$lambda$17(Lazy lazy) {
        return (Logger) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject finishOMIDSession$lambda$22(Lazy lazy) {
        return (GetAdObject) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession finishOMIDSession$lambda$23(Lazy lazy) {
        return (OmFinishSession) lazy.getValue();
    }

    private static final GetGameId getToken$lambda$10(Lazy lazy) {
        return (GetGameId) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider getToken$lambda$11(Lazy lazy) {
        return (TokenNumberProvider) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken getToken$lambda$12(Lazy lazy) {
        return (GetAsyncHeaderBiddingToken) lazy.getValue();
    }

    public static /* synthetic */ ZA0 initialize$default(UnityAdsSDK unityAdsSDK, String str, String str2, InitializationConfiguration initializationConfiguration, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "api";
        }
        if ((i & 4) != 0) {
            initializationConfiguration = null;
        }
        return unityAdsSDK.initialize(str, str2, initializationConfiguration);
    }

    private static final ShouldAllowInitialization initialize$lambda$7$lambda$0(Lazy lazy) {
        return (ShouldAllowInitialization) lazy.getValue();
    }

    private static final SessionRepository initialize$lambda$7$lambda$4$lambda$1(Lazy lazy) {
        return (SessionRepository) lazy.getValue();
    }

    private static final ValidateExtrasSize initialize$lambda$7$lambda$4$lambda$2(Lazy lazy) {
        return (ValidateExtrasSize) lazy.getValue();
    }

    private static final Logger initialize$lambda$7$lambda$4$lambda$3(Lazy lazy) {
        return (Logger) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$7$lambda$5(Lazy lazy) {
        return (InitializeBoldSDK) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendDiagnosticEvent initialize$lambda$7$lambda$6(Lazy lazy) {
        return (SendDiagnosticEvent) lazy.getValue();
    }

    public static /* synthetic */ ZA0 load$default(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, int i, Object obj) {
        if ((i & 8) != 0) {
            unityBannerSize = null;
        }
        return unityAdsSDK.load(str, unityAdsLoadOptions, internalLoadListener, unityBannerSize);
    }

    private static final GetGameId load$lambda$8(Lazy lazy) {
        return (GetGameId) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApplicationContextProvider load$lambda$9(Lazy lazy) {
        return (ApplicationContextProvider) lazy.getValue();
    }

    private static final SendDiagnosticEvent sendBannerDestroyed$lambda$24(Lazy lazy) {
        return (SendDiagnosticEvent) lazy.getValue();
    }

    public final ZA0 finishOMIDSession(String opportunityId) {
        AbstractC10379bz0.m10865q(opportunityId, "opportunityId");
        OM0 om0 = OM0.f10863c;
        final String str = "";
        Lazy m34079V = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAdObject, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetAdObject invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(GetAdObject.class));
            }
        });
        Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.om.OmFinishSession, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final OmFinishSession invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(OmFinishSession.class));
            }
        });
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_OMID_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class));
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UnityAdsSDK$finishOMIDSession$1(opportunityId, interfaceC1218SG, m34079V, m34079V2, null), 3);
    }

    @Override // com.unity3d.services.core.p020di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return this.serviceProvider;
    }

    public final String getToken() {
        return (String) AbstractC13263th0.m34699T(C12505p00.f54523a, new UnityAdsSDK$getToken$1(this, null));
    }

    public final ZA0 initialize(String gameId, String source, InitializationConfiguration initializationConfiguration) {
        AbstractC10379bz0.m10865q(source, "source");
        synchronized (this) {
            long m5486a = P11.m5486a();
            ZA0 za0 = this.initializationJob;
            if (za0 != null && za0.isActive()) {
                return za0;
            }
            final String str = "";
            OM0 om0 = OM0.f10863c;
            if (!initialize$lambda$7$lambda$0(AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.ShouldAllowInitialization, java.lang.Object] */
                @Override // p000.InterfaceC13254te0
                public final ShouldAllowInitialization invoke() {
                    IServiceComponent iServiceComponent = IServiceComponent.this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(ShouldAllowInitialization.class));
                }
            })).invoke(gameId)) {
                return AbstractC13426uh0.m34962c();
            }
            if (initializationConfiguration != null) {
                final String str2 = "";
                Lazy m34079V = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$1
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.SessionRepository, java.lang.Object] */
                    @Override // p000.InterfaceC13254te0
                    public final SessionRepository invoke() {
                        IServiceComponent iServiceComponent = IServiceComponent.this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str2, IF1.f6249a.mo3768b(SessionRepository.class));
                    }
                });
                final String str3 = "";
                ValidateExtrasSize.invoke$default(initialize$lambda$7$lambda$4$lambda$2(AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$2
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.ValidateExtrasSize, java.lang.Object] */
                    @Override // p000.InterfaceC13254te0
                    public final ValidateExtrasSize invoke() {
                        IServiceComponent iServiceComponent = IServiceComponent.this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str3, IF1.f6249a.mo3768b(ValidateExtrasSize.class));
                    }
                })), initializationConfiguration.getExtras(), "init", null, 4, null);
                initialize$lambda$7$lambda$4$lambda$1(m34079V).setInitializationConfiguration(new InitializationConfigurationInternal(initializationConfiguration.getGameId(), initializationConfiguration.getIsTestModeEnabled(), initializationConfiguration.getLogLevel(), initializationConfiguration.getExtras(), initializationConfiguration.getMediationInfo()));
                final String str4 = "";
                initialize$lambda$7$lambda$4$lambda$3(AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$3
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
                    @Override // p000.InterfaceC13254te0
                    public final Logger invoke() {
                        IServiceComponent iServiceComponent = IServiceComponent.this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str4, IF1.f6249a.mo3768b(Logger.class));
                    }
                })).setLogLevel(LogLevelKt.toLogLevelInternal(initializationConfiguration.getLogLevel()));
            }
            final String str5 = "";
            Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$2
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.InitializeBoldSDK, java.lang.Object] */
                @Override // p000.InterfaceC13254te0
                public final InitializeBoldSDK invoke() {
                    IServiceComponent iServiceComponent = IServiceComponent.this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str5, IF1.f6249a.mo3768b(InitializeBoldSDK.class));
                }
            });
            final String str6 = "";
            Lazy m34079V3 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$3
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
                @Override // p000.InterfaceC13254te0
                public final SendDiagnosticEvent invoke() {
                    IServiceComponent iServiceComponent = IServiceComponent.this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str6, IF1.f6249a.mo3768b(SendDiagnosticEvent.class));
                }
            });
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_INIT_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class));
            C14217zZ1 m34687G = AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UnityAdsSDK$initialize$1$newInitializationJob$1(source, m5486a, interfaceC1218SG, m34079V3, m34079V2, null), 3);
            this.initializationJob = m34687G;
            return m34687G;
        }
    }

    public final ZA0 load(String placementId, UnityAdsLoadOptions loadOptions, InternalLoadListener listener, UnityBannerSize bannerSize) {
        AbstractC10379bz0.m10865q(loadOptions, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        OM0 om0 = OM0.f10863c;
        final String str = "";
        initialize$default(this, load$lambda$8(AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(GetGameId.class));
            }
        })).invoke(), "load", null, 4, null);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_LOAD_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class));
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UnityAdsSDK$load$1(this, placementId, loadOptions, listener, bannerSize, interfaceC1218SG, AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.properties.ApplicationContextProvider, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final ApplicationContextProvider invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(ApplicationContextProvider.class));
            }
        }), null), 3);
    }

    public final void sendBannerDestroyed() {
        final String str = "";
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendBannerDestroyed$lambda$24(AbstractC13019s81.m34079V(OM0.f10863c, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$sendBannerDestroyed$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(SendDiagnosticEvent.class));
            }
        })), "native_banner_destroyed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.DONT, (Object) null);
    }

    public final ZA0 show(String placementId, UnityAdsShowOptions showOptions, Listeners listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IServicesRegistry registry = getServiceProvider().getRegistry();
        JF1 jf1 = IF1.f6249a;
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) registry.getService(ServiceProvider.NAMED_SHOW_SCOPE, jf1.mo3768b(InterfaceC1218SG.class));
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UnityAdsSDK$show$1((LegacyShowUseCase) getServiceProvider().getRegistry().getService("", jf1.mo3768b(LegacyShowUseCase.class)), placementId, showOptions, listener, interfaceC1218SG, null), 3);
    }

    public UnityAdsSDK(IServiceProvider iServiceProvider) {
        AbstractC10379bz0.m10865q(iServiceProvider, "serviceProvider");
        this.serviceProvider = iServiceProvider;
    }

    public /* synthetic */ UnityAdsSDK(IServiceProvider iServiceProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ServiceProvider.INSTANCE : iServiceProvider);
    }

    public final ZA0 getToken(IUnityAdsTokenListener listener) {
        return getToken(null, listener);
    }

    public final ZA0 getToken(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener listener) {
        OM0 om0 = OM0.f10863c;
        final String str = "";
        initialize$default(this, getToken$lambda$10(AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(GetGameId.class));
            }
        })).invoke(), "get_token", null, 4, null);
        Lazy m34079V = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(TokenNumberProvider.class));
            }
        });
        Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetAsyncHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(GetAsyncHeaderBiddingToken.class));
            }
        });
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_GET_TOKEN_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class));
        return AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UnityAdsSDK$getToken$2(tokenConfiguration, listener, interfaceC1218SG, m34079V2, m34079V, null), 3);
    }
}
