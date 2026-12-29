package com.unity3d.ads.core.domain;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.HeaderBiddingTokenResult;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC7626li;
import p000.AbstractC8264us;
import p000.AbstractC8323vk;
import p000.C1399V7;
import p000.C1401V9;
import p000.C8765Cb2;
import p000.EnumC1281TG;
import p000.EnumC7960qT;
import p000.GV0;
import p000.InterfaceC8489yF;
import p000.P11;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010!\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b#\u0010$J,\u0010'\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010&\u001a\u0004\u0018\u00010%H\u0096B¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u00107R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010?\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonInitAwaitingGetHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/GetAsyncHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "getHeaderBiddingToken", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "getTokenTimeout", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "safeCallbackInvoke", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/GetTokenTimeout;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;Lcom/unity3d/ads/core/log/Logger;)V", "", "tokenNumber", "Lcom/unity3d/ads/TokenConfiguration;", "tokenConfiguration", "LTi2;", "fetchToken", "(ILcom/unity3d/ads/TokenConfiguration;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;", "token", "tokenSuccess", "(ILcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;Lcom/unity3d/ads/TokenConfiguration;)V", "", "reason", "reasonDebug", "built", "tokenFailure", "(ILjava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/TokenConfiguration;Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;)V", "tokenStart", "(ILcom/unity3d/ads/TokenConfiguration;)V", "Lcom/unity3d/ads/IUnityAdsTokenListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "invoke", "(ILcom/unity3d/ads/TokenConfiguration;Lcom/unity3d/ads/IUnityAdsTokenListener;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "getGetHeaderBiddingToken", "()Lcom/unity3d/ads/core/domain/GetHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getSendDiagnosticEvent", "()Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getGetInitializationState", "()Lcom/unity3d/ads/core/domain/GetInitializationState;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "getSessionRepository", "()Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "getGetTokenTimeout", "()Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "getSafeCallbackInvoke", "()Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "Lcom/unity3d/ads/core/log/Logger;", "getLogger", "()Lcom/unity3d/ads/core/log/Logger;", "LCb2;", "startTime", "J", "getStartTime-z9LOYto", "()J", "Lcom/unity3d/ads/IUnityAdsTokenListener;", "getListener", "()Lcom/unity3d/ads/IUnityAdsTokenListener;", "setListener", "(Lcom/unity3d/ads/IUnityAdsTokenListener;)V", "", "didAwaitInit", "Z", "Lcom/unity3d/ads/core/data/model/InitializationState;", "startState", "Lcom/unity3d/ads/core/data/model/InitializationState;", "timeoutSource", "Ljava/lang/String;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CommonInitAwaitingGetHeaderBiddingToken implements GetAsyncHeaderBiddingToken {
    private boolean didAwaitInit;
    private final GetHeaderBiddingToken getHeaderBiddingToken;
    private final GetInitializationState getInitializationState;
    private final GetTokenTimeout getTokenTimeout;
    private IUnityAdsTokenListener listener;
    private final Logger logger;
    private final SafeCallbackInvoke safeCallbackInvoke;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private InitializationState startState;
    private final long startTime;
    private String timeoutSource;

    public CommonInitAwaitingGetHeaderBiddingToken(GetHeaderBiddingToken getHeaderBiddingToken, SendDiagnosticEvent sendDiagnosticEvent, GetInitializationState getInitializationState, SessionRepository sessionRepository, GetTokenTimeout getTokenTimeout, SafeCallbackInvoke safeCallbackInvoke, Logger logger) {
        AbstractC10379bz0.m10865q(getHeaderBiddingToken, "getHeaderBiddingToken");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(getInitializationState, "getInitializationState");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(getTokenTimeout, "getTokenTimeout");
        AbstractC10379bz0.m10865q(safeCallbackInvoke, "safeCallbackInvoke");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.getHeaderBiddingToken = getHeaderBiddingToken;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getInitializationState = getInitializationState;
        this.sessionRepository = sessionRepository;
        this.getTokenTimeout = getTokenTimeout;
        this.safeCallbackInvoke = safeCallbackInvoke;
        this.logger = logger;
        this.startTime = P11.m5486a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchToken(int r11, com.unity3d.ads.TokenConfiguration r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            boolean r4 = r13 instanceof com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1
            if (r4 == 0) goto L13
            r4 = r13
            com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1 r4 = (com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L13
            int r5 = r5 - r6
            r4.label = r5
            goto L18
        L13:
            com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1 r4 = new com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken$fetchToken$1
            r4.<init>(r10, r13)
        L18:
            java.lang.Object r0 = r4.result
            TG r5 = p000.EnumC1281TG.f14601a
            int r6 = r4.label
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L38
            if (r6 != r7) goto L30
            int r2 = r4.I$0
            java.lang.Object r3 = r4.L$0
            com.unity3d.ads.TokenConfiguration r3 = (com.unity3d.ads.TokenConfiguration) r3
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Exception -> L2e
            goto L4c
        L2e:
            r0 = move-exception
            goto L56
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L38:
            p000.AbstractC13426uh0.m34954S(r0)
            com.unity3d.ads.core.domain.GetHeaderBiddingToken r0 = r10.getHeaderBiddingToken     // Catch: java.lang.Exception -> L53
            r4.L$0 = r12     // Catch: java.lang.Exception -> L53
            r4.I$0 = r11     // Catch: java.lang.Exception -> L53
            r4.label = r7     // Catch: java.lang.Exception -> L53
            java.lang.Object r0 = r0.invoke(r11, r12, r4)     // Catch: java.lang.Exception -> L53
            if (r0 != r5) goto L4a
            return r5
        L4a:
            r2 = r11
            r3 = r12
        L4c:
            com.unity3d.ads.core.data.model.HeaderBiddingTokenResult r0 = (com.unity3d.ads.core.data.model.HeaderBiddingTokenResult) r0     // Catch: java.lang.Exception -> L2e
            r6 = r0
            r5 = r3
            r3 = r8
            r4 = r3
            goto L61
        L53:
            r0 = move-exception
            r2 = r11
            r3 = r12
        L56:
            r4 = 0
            java.lang.String r0 = com.unity3d.ads.core.extensions.ExceptionExtensionsKt.getShortenedStackTrace$default(r0, r4, r7, r8)
            java.lang.String r4 = "uncaught_exception"
            r5 = r3
            r3 = r4
            r6 = r8
            r4 = r0
        L61:
            com.unity3d.ads.core.data.repository.SessionRepository r0 = r10.sessionRepository
            boolean r0 = r0.getShouldInitialize()
            Ti2 r9 = p000.Ti2.f14964a
            if (r0 != 0) goto L74
            java.lang.String r3 = "gateway"
            java.lang.String r4 = "!sessionRepository.shouldInitialize"
            r1 = r10
            r1.tokenFailure(r2, r3, r4, r5, r6)
            return r9
        L74:
            if (r6 != 0) goto L7f
            r7 = 16
            r8 = 0
            r6 = 0
            r1 = r10
            tokenFailure$default(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L82
        L7f:
            r10.tokenSuccess(r2, r6, r5)
        L82:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken.fetchToken(int, com.unity3d.ads.TokenConfiguration, yF):java.lang.Object");
    }

    private final void tokenFailure(int tokenNumber, String reason, String reasonDebug, TokenConfiguration tokenConfiguration, HeaderBiddingTokenResult built) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double valueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(this.startTime)));
        GV0 gv0 = new GV0();
        gv0.put("sync", "false");
        gv0.put("state", String.valueOf(this.startState));
        gv0.put("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        gv0.put("awaited_init", String.valueOf(this.didAwaitInit));
        gv0.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.get_isNewApi() : false));
        String str = this.timeoutSource;
        if (str == null) {
            AbstractC10379bz0.m10851d0("timeoutSource");
            throw null;
        }
        gv0.put("timeout_source", str);
        if (reason != null) {
        }
        if (reasonDebug != null) {
        }
        if (built != null) {
            gv0.put("token_type", built.getTokenType().toString());
            gv0.put("token_wait", built.getSessionTokenWait().toString());
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME, valueOf, gv0.m2639b(), (Map) null, (AdObject) null, Integer.valueOf(tokenNumber), (AbstractC8264us) null, tokenConfiguration != null ? tokenConfiguration.get_mediationInfo() : null, 88, (Object) null);
        Logger.DefaultImpls.error$default(this.logger, AbstractC8323vk.m35202m("Returned nil token due to: ", reason), null, 2, null);
        this.safeCallbackInvoke.invoke(new C1399V7(this, 26));
    }

    public static /* synthetic */ void tokenFailure$default(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, int i, String str, String str2, TokenConfiguration tokenConfiguration, HeaderBiddingTokenResult headerBiddingTokenResult, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            headerBiddingTokenResult = null;
        }
        commonInitAwaitingGetHeaderBiddingToken.tokenFailure(i, str, str2, tokenConfiguration, headerBiddingTokenResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 tokenFailure$lambda$5(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(null);
        }
        return Ti2.f14964a;
    }

    private final void tokenStart(int tokenNumber, TokenConfiguration tokenConfiguration) {
        this.logger.info("Token generation started");
        this.startState = GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null);
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        GV0 gv0 = new GV0();
        gv0.put("sync", "false");
        gv0.put("state", String.valueOf(this.startState));
        gv0.put("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.get_isNewApi() : false));
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED, (Double) null, gv0.m2639b(), (Map) null, (AdObject) null, Integer.valueOf(tokenNumber), (AbstractC8264us) null, tokenConfiguration != null ? tokenConfiguration.get_mediationInfo() : null, 90, (Object) null);
    }

    private final void tokenSuccess(int tokenNumber, HeaderBiddingTokenResult token, TokenConfiguration tokenConfiguration) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        Double valueOf = Double.valueOf(TimeExtensionsKt.elapsedMillis(new C8765Cb2(this.startTime)));
        Pair pair = new Pair("sync", "false");
        Pair pair2 = new Pair("state", String.valueOf(this.startState));
        Pair pair3 = new Pair("complete_state", GetInitializationState.DefaultImpls.invoke$default(this.getInitializationState, false, 1, null).toString());
        Pair pair4 = new Pair("awaited_init", String.valueOf(this.didAwaitInit));
        Pair pair5 = new Pair("new_api", String.valueOf(tokenConfiguration != null ? tokenConfiguration.get_isNewApi() : false));
        Pair pair6 = new Pair("token_type", token.getTokenType().toString());
        Pair pair7 = new Pair("token_wait", token.getSessionTokenWait().toString());
        String str = this.timeoutSource;
        if (str == null) {
            AbstractC10379bz0.m10851d0("timeoutSource");
            throw null;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, EnumC7960qT.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME, valueOf, AbstractC10949fW0.m29437j0(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("timeout_source", str)), (Map) null, (AdObject) null, Integer.valueOf(tokenNumber), (AbstractC8264us) null, tokenConfiguration != null ? tokenConfiguration.get_mediationInfo() : null, 88, (Object) null);
        this.logger.info("Generated a valid token.");
        this.safeCallbackInvoke.invoke(new C1401V9(7, this, token));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 tokenSuccess$lambda$0(CommonInitAwaitingGetHeaderBiddingToken commonInitAwaitingGetHeaderBiddingToken, HeaderBiddingTokenResult headerBiddingTokenResult) {
        IUnityAdsTokenListener iUnityAdsTokenListener = commonInitAwaitingGetHeaderBiddingToken.listener;
        if (iUnityAdsTokenListener != null) {
            iUnityAdsTokenListener.onUnityAdsTokenReady(headerBiddingTokenResult.getValue());
        }
        return Ti2.f14964a;
    }

    public final GetHeaderBiddingToken getGetHeaderBiddingToken() {
        return this.getHeaderBiddingToken;
    }

    public final GetInitializationState getGetInitializationState() {
        return this.getInitializationState;
    }

    public final GetTokenTimeout getGetTokenTimeout() {
        return this.getTokenTimeout;
    }

    public final IUnityAdsTokenListener getListener() {
        return this.listener;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final SafeCallbackInvoke getSafeCallbackInvoke() {
        return this.safeCallbackInvoke;
    }

    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return this.sendDiagnosticEvent;
    }

    public final SessionRepository getSessionRepository() {
        return this.sessionRepository;
    }

    /* renamed from: getStartTime-z9LOYto, reason: not valid java name and from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken
    public Object invoke(int i, TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, InterfaceC8489yF interfaceC8489yF) {
        this.listener = iUnityAdsTokenListener;
        String lowerCase = this.getTokenTimeout.invoke(tokenConfiguration != null ? tokenConfiguration.get_mediationInfo() : null).getSource().name().toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        this.timeoutSource = lowerCase;
        tokenStart(i, tokenConfiguration);
        Ti2 ti2 = Ti2.f14964a;
        if (iUnityAdsTokenListener == null) {
            tokenFailure$default(this, i, "listener_null", "IUnityAdsTokenListener is null", tokenConfiguration, null, 16, null);
            return ti2;
        }
        if (!this.sessionRepository.getShouldInitialize()) {
            tokenFailure$default(this, i, "gateway", "!sessionRepository.shouldInitialize", tokenConfiguration, null, 16, null);
            return ti2;
        }
        this.didAwaitInit = AbstractC7626li.m32285d0(new InitializationState[]{InitializationState.NOT_INITIALIZED, InitializationState.INITIALIZING}, this.startState);
        Object fetchToken = fetchToken(i, tokenConfiguration, interfaceC8489yF);
        return fetchToken == EnumC1281TG.f14601a ? fetchToken : ti2;
    }

    public final void setListener(IUnityAdsTokenListener iUnityAdsTokenListener) {
        this.listener = iUnityAdsTokenListener;
    }
}
