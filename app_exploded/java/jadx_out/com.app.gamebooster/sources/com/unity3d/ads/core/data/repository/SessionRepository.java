package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.TokenCounters;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC8264us;
import p000.C10562d51;
import p000.C11051g51;
import p000.C11755kR1;
import p000.C12001lw0;
import p000.InterfaceC12085mT1;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J#\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000e\u0010\tJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0010\u0010\tJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH&¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000bH&¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u000bH&¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u000bH&¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u000bH&¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u000bH&¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\u000bH&¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u000bH&¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH&¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001eH&¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001eH&¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\u000bH&¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010'\u001a\u00020\u000bH&¢\u0006\u0004\b'\u0010\u0013J\u000f\u0010(\u001a\u00020\u000bH&¢\u0006\u0004\b(\u0010\u0013R\u001c\u0010-\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u00100\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u001c\u00106\u001a\u0002018&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010<\u001a\u0002078&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010A\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010G\u001a\u0004\u0018\u00010B8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010N\u001a\b\u0012\u0004\u0012\u00020I0H8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030O8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010UR\u0014\u0010W\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010UR\u001c\u0010]\u001a\u00020X8&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001c\u0010c\u001a\u00020^8&@&X¦\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001e\u0010f\u001a\u0004\u0018\u0001078&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u00109\"\u0004\be\u0010;R\u001c\u0010j\u001a\u00020S8&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010U\"\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010*R\u0014\u0010m\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010UR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020o0n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010UR\u0014\u0010{\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010UR\u0016\u0010}\u001a\u0004\u0018\u0001078&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u00109R\u0016\u0010\u007f\u001a\u0004\u0018\u0001078&X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u00109R$\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0080\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/SessionRepository;", "", "Lkotlin/Function1;", "Lcom/unity3d/ads/core/data/model/InitializationState;", "transform", "getAndUpdateInitializationState", "(Lkotlin/jvm/functions/Function1;)Lcom/unity3d/ads/core/data/model/InitializationState;", "Lus;", "getGatewayCache", "(LyF;)Ljava/lang/Object;", "value", "LTi2;", "setGatewayCache", "(Lus;LyF;)Ljava/lang/Object;", "getPrivacy", "setPrivacy", "getPrivacyFsm", "setPrivacyFsm", "incrementLoadRequestCount", "()V", "incrementLoadRequestAdmCount", "incrementBannerLoadRequestCount", "incrementBannerLoadRequestAdmCount", "incrementBannerImpressionCount", "persistNativeConfiguration", "incrementTokenSequenceNumber", "incrementTokenWinsCount", "incrementTokenStartsCount", "resetTokenCounters", "incrementGlobalAdsFocusChangeCount", "", "timeMs", "addTimeToGlobalAdsFocusTime", "(I)V", "incrementFocusChangeCount", "ms", "setInitializationLatency", "setLastLoadLatency", "incrementAllErrorsCount", "incrementCacheTimeoutErrorsCount", "incrementSuccessCount", "getSessionToken", "()Lus;", "setSessionToken", "(Lus;)V", "sessionToken", "getGatewayState", "setGatewayState", "gatewayState", "Lg51;", "getNativeConfiguration", "()Lg51;", "setNativeConfiguration", "(Lg51;)V", "nativeConfiguration", "", "getGatewayUrl", "()Ljava/lang/String;", "setGatewayUrl", "(Ljava/lang/String;)V", "gatewayUrl", "getInitializationState", "()Lcom/unity3d/ads/core/data/model/InitializationState;", "setInitializationState", "(Lcom/unity3d/ads/core/data/model/InitializationState;)V", "initializationState", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "getInitializationError", "()Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "setInitializationError", "(Lcom/unity3d/ads/core/data/model/exception/InitializationException;)V", "initializationError", "", "Llw0;", "getRequestUrlOverrides", "()Ljava/util/List;", "setRequestUrlOverrides", "(Ljava/util/List;)V", "requestUrlOverrides", "Ly90;", "getObserveInitializationState", "()Ly90;", "observeInitializationState", "", "isSdkInitialized", "()Z", "isNativeConfigReady", "isDiagnosticsEnabled", "LkR1;", "getSessionCounters", "()LkR1;", "setSessionCounters", "(LkR1;)V", "sessionCounters", "Lcom/unity3d/ads/core/data/model/TokenCounters;", "getTokenCounters", "()Lcom/unity3d/ads/core/data/model/TokenCounters;", "setTokenCounters", "(Lcom/unity3d/ads/core/data/model/TokenCounters;)V", "tokenCounters", "getGameId", "setGameId", AndroidGetAdPlayerContext.KEY_GAME_ID, "getShouldInitialize", "setShouldInitialize", "(Z)V", "shouldInitialize", "getSessionId", "sessionId", "isTestModeEnabled", "LmT1;", "Lcom/unity3d/ads/core/data/model/SessionChange;", "getOnChange", "()LmT1;", "onChange", "Ld51;", "getFeatureFlags", "()Ld51;", "featureFlags", "getHeaderBiddingTokenCounter", "()I", "headerBiddingTokenCounter", "isOmEnabled", "isFirstInitAttempt", "getUnityInstallationId", "unityInstallationId", "getUnityMegaSessionId", "unityMegaSessionId", "Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "getInitializationConfiguration", "()Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "setInitializationConfiguration", "(Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;)V", "initializationConfiguration", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface SessionRepository {
    void addTimeToGlobalAdsFocusTime(int timeMs);

    InitializationState getAndUpdateInitializationState(Function1 transform);

    C10562d51 getFeatureFlags();

    String getGameId();

    Object getGatewayCache(InterfaceC8489yF interfaceC8489yF);

    AbstractC8264us getGatewayState();

    String getGatewayUrl();

    int getHeaderBiddingTokenCounter();

    InitializationConfigurationInternal getInitializationConfiguration();

    InitializationException getInitializationError();

    InitializationState getInitializationState();

    C11051g51 getNativeConfiguration();

    InterfaceC13999y90 getObserveInitializationState();

    InterfaceC12085mT1 getOnChange();

    Object getPrivacy(InterfaceC8489yF interfaceC8489yF);

    Object getPrivacyFsm(InterfaceC8489yF interfaceC8489yF);

    List<C12001lw0> getRequestUrlOverrides();

    C11755kR1 getSessionCounters();

    AbstractC8264us getSessionId();

    AbstractC8264us getSessionToken();

    boolean getShouldInitialize();

    TokenCounters getTokenCounters();

    String getUnityInstallationId();

    String getUnityMegaSessionId();

    void incrementAllErrorsCount();

    void incrementBannerImpressionCount();

    void incrementBannerLoadRequestAdmCount();

    void incrementBannerLoadRequestCount();

    void incrementCacheTimeoutErrorsCount();

    void incrementFocusChangeCount();

    void incrementGlobalAdsFocusChangeCount();

    void incrementLoadRequestAdmCount();

    void incrementLoadRequestCount();

    void incrementSuccessCount();

    void incrementTokenSequenceNumber();

    void incrementTokenStartsCount();

    void incrementTokenWinsCount();

    boolean isDiagnosticsEnabled();

    boolean isFirstInitAttempt();

    boolean isNativeConfigReady();

    boolean isOmEnabled();

    boolean isSdkInitialized();

    boolean isTestModeEnabled();

    Object persistNativeConfiguration(InterfaceC8489yF interfaceC8489yF);

    void resetTokenCounters();

    void setGameId(String str);

    Object setGatewayCache(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF);

    void setGatewayState(AbstractC8264us abstractC8264us);

    void setGatewayUrl(String str);

    void setInitializationConfiguration(InitializationConfigurationInternal initializationConfigurationInternal);

    void setInitializationError(InitializationException initializationException);

    void setInitializationLatency(int ms);

    void setInitializationState(InitializationState initializationState);

    void setLastLoadLatency(int ms);

    void setNativeConfiguration(C11051g51 c11051g51);

    Object setPrivacy(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF);

    Object setPrivacyFsm(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF);

    void setRequestUrlOverrides(List<C12001lw0> list);

    void setSessionCounters(C11755kR1 c11755kR1);

    void setSessionToken(AbstractC8264us abstractC8264us);

    void setShouldInitialize(boolean z);

    void setTokenCounters(TokenCounters tokenCounters);
}
