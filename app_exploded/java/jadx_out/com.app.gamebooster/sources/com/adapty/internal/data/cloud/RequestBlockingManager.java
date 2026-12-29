package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.data.models.BackendError;
import com.adapty.models.AdaptyConfig;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.E12;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00160\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/RequestBlockingManager;", "", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "serverCluster", "<init>", "(Lcom/adapty/models/AdaptyConfig$ServerCluster;)V", "Lcom/adapty/internal/data/cloud/Response$Error;", "error", "LTi2;", "setAuthenticationFailed", "(Lcom/adapty/internal/data/cloud/Response$Error;)V", "setTemporaryBlock", "Lcom/adapty/internal/data/cloud/Request;", "request", "getBlockedError", "(Lcom/adapty/internal/data/cloud/Request;)Lcom/adapty/internal/data/cloud/Response$Error;", "handleError", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "authBlockErrors", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/adapty/internal/data/cloud/RequestBlockingManager$TempBlockInfo;", "tempBlockErrors", "TempBlockInfo", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RequestBlockingManager {
    private ConcurrentHashMap<String, Response.Error> authBlockErrors;
    private final AdaptyConfig.ServerCluster serverCluster;
    private final ConcurrentHashMap<String, TempBlockInfo> tempBlockErrors;

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/RequestBlockingManager$TempBlockInfo;", "", "error", "Lcom/adapty/internal/data/cloud/Response$Error;", "blockUntil", "", "(Lcom/adapty/internal/data/cloud/Response$Error;J)V", "getBlockUntil", "()J", "getError", "()Lcom/adapty/internal/data/cloud/Response$Error;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class TempBlockInfo {
        private final long blockUntil;
        private final Response.Error error;

        public TempBlockInfo(Response.Error error, long j) {
            AbstractC10379bz0.m10865q(error, "error");
            this.error = error;
            this.blockUntil = j;
        }

        public static /* synthetic */ TempBlockInfo copy$default(TempBlockInfo tempBlockInfo, Response.Error error, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                error = tempBlockInfo.error;
            }
            if ((i & 2) != 0) {
                j = tempBlockInfo.blockUntil;
            }
            return tempBlockInfo.copy(error, j);
        }

        /* renamed from: component1, reason: from getter */
        public final Response.Error getError() {
            return this.error;
        }

        /* renamed from: component2, reason: from getter */
        public final long getBlockUntil() {
            return this.blockUntil;
        }

        public final TempBlockInfo copy(Response.Error error, long blockUntil) {
            AbstractC10379bz0.m10865q(error, "error");
            return new TempBlockInfo(error, blockUntil);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TempBlockInfo)) {
                return false;
            }
            TempBlockInfo tempBlockInfo = (TempBlockInfo) other;
            return AbstractC10379bz0.m10859k(this.error, tempBlockInfo.error) && this.blockUntil == tempBlockInfo.blockUntil;
        }

        public final long getBlockUntil() {
            return this.blockUntil;
        }

        public final Response.Error getError() {
            return this.error;
        }

        public int hashCode() {
            return Long.hashCode(this.blockUntil) + (this.error.hashCode() * 31);
        }

        public String toString() {
            return "TempBlockInfo(error=" + this.error + ", blockUntil=" + this.blockUntil + ")";
        }
    }

    public RequestBlockingManager(AdaptyConfig.ServerCluster serverCluster) {
        AbstractC10379bz0.m10865q(serverCluster, "serverCluster");
        this.serverCluster = serverCluster;
        this.authBlockErrors = new ConcurrentHashMap<>();
        this.tempBlockErrors = new ConcurrentHashMap<>();
    }

    private final void setAuthenticationFailed(Response.Error error) {
        String baseUrl = AbstractC10379bz0.m10859k(error.getRequest().getBaseUrl(), this.serverCluster.getUaBaseUrl()) ? error.getRequest().getBaseUrl() : error.getRequest().getEndpointTemplate() != null ? this.serverCluster.getBaseUrl() : null;
        if (baseUrl == null) {
            return;
        }
        this.authBlockErrors.put(baseUrl, error);
    }

    private final void setTemporaryBlock(Response.Error error) {
        String responseBody;
        Integer m1736w0;
        String endpointTemplate = error.getRequest().getEndpointTemplate();
        if (endpointTemplate == null) {
            return;
        }
        BackendError backendError = error.getBackendError();
        long currentTimeMillis = System.currentTimeMillis() + (((backendError == null || (responseBody = backendError.getResponseBody()) == null || (m1736w0 = E12.m1736w0(responseBody)) == null) ? 1440 : m1736w0.intValue()) * 60 * 1000);
        TempBlockInfo tempBlockInfo = this.tempBlockErrors.get(endpointTemplate);
        if (tempBlockInfo == null || tempBlockInfo.getBlockUntil() <= currentTimeMillis) {
            this.tempBlockErrors.put(endpointTemplate, new TempBlockInfo(error, currentTimeMillis));
        }
    }

    public final Response.Error getBlockedError(Request request) {
        TempBlockInfo tempBlockInfo;
        Response.Error error;
        AbstractC10379bz0.m10865q(request, "request");
        Response.Error error2 = this.authBlockErrors.get(this.serverCluster.getBaseUrl());
        if (error2 != null) {
            return error2;
        }
        if (AbstractC10379bz0.m10859k(request.getBaseUrl(), this.serverCluster.getUaBaseUrl()) && (error = this.authBlockErrors.get(request.getBaseUrl())) != null) {
            return error;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String endpointTemplate = request.getEndpointTemplate();
        if (endpointTemplate != null && (tempBlockInfo = this.tempBlockErrors.get(endpointTemplate)) != null) {
            if (tempBlockInfo.getBlockUntil() <= currentTimeMillis) {
                tempBlockInfo = null;
            }
            if (tempBlockInfo != null) {
                return tempBlockInfo.getError();
            }
        }
        return null;
    }

    public final void handleError(Response.Error error) {
        AbstractC10379bz0.m10865q(error, "error");
        BackendError backendError = error.getBackendError();
        Integer valueOf = backendError != null ? Integer.valueOf(backendError.getResponseCode()) : null;
        if (valueOf != null && valueOf.intValue() == 401) {
            setAuthenticationFailed(error);
        } else if (valueOf != null && valueOf.intValue() == 444) {
            setTemporaryBlock(error);
        }
    }
}
