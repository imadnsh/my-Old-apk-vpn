package com.unity3d.services.core.network.core;

import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/unity3d/services/core/network/core/OkHttp3Client;", "Lcom/unity3d/services/core/network/core/HttpClient;", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers", "Lokhttp3/OkHttpClient;", "client", "<init>", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lokhttp3/OkHttpClient;)V", "Lcom/unity3d/services/core/network/model/HttpRequest;", "request", "Lcom/unity3d/services/core/network/model/HttpResponse;", "executeBlocking", "(Lcom/unity3d/services/core/network/model/HttpRequest;)Lcom/unity3d/services/core/network/model/HttpResponse;", "", "withInputStream", "execute", "(Lcom/unity3d/services/core/network/model/HttpRequest;ZLyF;)Ljava/lang/Object;", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "Lokhttp3/OkHttpClient;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OkHttp3Client implements HttpClient {
    public static final String MSG_CONNECTION_FAILED = "Network request failed";
    public static final String MSG_CONNECTION_TIMEOUT = "Network request timeout";
    public static final String NETWORK_CLIENT_OKHTTP = "refactored-okhttp";
    private final OkHttpClient client;
    private final ISDKDispatchers dispatchers;

    public OkHttp3Client(ISDKDispatchers iSDKDispatchers, OkHttpClient okHttpClient) {
        AbstractC10379bz0.m10865q(iSDKDispatchers, "dispatchers");
        AbstractC10379bz0.m10865q(okHttpClient, "client");
        this.dispatchers = iSDKDispatchers;
        this.client = okHttpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // com.unity3d.services.core.network.core.HttpClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.unity3d.services.core.network.model.HttpRequest r11, final boolean r12, p000.InterfaceC8489yF r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.unity3d.services.core.network.core.OkHttp3Client$execute$1
            if (r0 == 0) goto L13
            r0 = r13
            com.unity3d.services.core.network.core.OkHttp3Client$execute$1 r0 = (com.unity3d.services.core.network.core.OkHttp3Client$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.services.core.network.core.OkHttp3Client$execute$1 r0 = new com.unity3d.services.core.network.core.OkHttp3Client$execute$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r11 = r0.L$2
            okhttp3.OkHttpClient r11 = (okhttp3.OkHttpClient) r11
            java.lang.Object r11 = r0.L$1
            okhttp3.Request r11 = (okhttp3.Request) r11
            java.lang.Object r11 = r0.L$0
            com.unity3d.services.core.network.model.HttpRequest r11 = (com.unity3d.services.core.network.model.HttpRequest) r11
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            return r13
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            p000.AbstractC13426uh0.m34954S(r13)
            okhttp3.Request r13 = com.unity3d.services.core.network.mapper.HttpRequestToOkHttpRequestKt.toOkHttpProtoRequest(r11)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient r2 = r10.client     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient$Builder r2 = r2.newBuilder()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            int r4 = r11.getConnectTimeout()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            long r4 = (long) r4     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient$Builder r2 = r2.connectTimeout(r4, r6)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            int r4 = r11.getReadTimeout()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            long r4 = (long) r4     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient$Builder r2 = r2.readTimeout(r4, r6)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            int r4 = r11.getWriteTimeout()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            long r4 = (long) r4     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient$Builder r2 = r2.writeTimeout(r4, r6)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.OkHttpClient r2 = r2.build()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.L$0 = r11     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.L$1 = r13     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.L$2 = r2     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.Z$0 = r12     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.label = r3     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            nu r4 = new nu     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r4.<init>(r3, r0)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r4.m32863t()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            okhttp3.Call r13 = r2.newCall(r13)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            com.unity3d.services.core.network.core.OkHttp3Client$execute$2$1 r0 = new com.unity3d.services.core.network.core.OkHttp3Client$execute$2$1     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.<init>()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r4.m32865v(r0)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            com.unity3d.services.core.network.core.OkHttp3Client$execute$2$2 r0 = new com.unity3d.services.core.network.core.OkHttp3Client$execute$2$2     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            r0.<init>()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            com.safedk.android.internal.partials.UnityCoreNetworkBridge.okhttp3CallEnqueue(r13, r0)     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            java.lang.Object r11 = r4.m32862s()     // Catch: java.io.IOException -> L9b java.net.SocketTimeoutException -> Lb0
            if (r11 != r1) goto L9a
            return r1
        L9a:
            return r11
        L9b:
            com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException r0 = new com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException
            java.lang.String r4 = r11.getBaseURL()
            r8 = 54
            r9 = 0
            java.lang.String r1 = "Network request failed"
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "refactored-okhttp"
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            throw r0
        Lb0:
            com.unity3d.ads.core.data.model.exception.NetworkTimeoutException r0 = new com.unity3d.ads.core.data.model.exception.NetworkTimeoutException
            java.lang.String r4 = r11.getBaseURL()
            r8 = 54
            r9 = 0
            java.lang.String r1 = "Network request timeout"
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "refactored-okhttp"
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.network.core.OkHttp3Client.execute(com.unity3d.services.core.network.model.HttpRequest, boolean, yF):java.lang.Object");
    }

    @Override // com.unity3d.services.core.network.core.HttpClient
    public HttpResponse executeBlocking(HttpRequest request) {
        AbstractC10379bz0.m10865q(request, "request");
        return (HttpResponse) AbstractC13263th0.m34699T(this.dispatchers.getIo(), new OkHttp3Client$executeBlocking$1(this, request, null));
    }
}
