package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.models.BackendError;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000eB\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0005H\u0086\u0002R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Response;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "data", "request", "Lcom/adapty/internal/data/cloud/Request;", "(Ljava/lang/Object;Lcom/adapty/internal/data/cloud/Request;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getRequest", "()Lcom/adapty/internal/data/cloud/Request;", "component1", "component2", "Error", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Response<T> {
    private final T data;
    private final Request request;

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Response$Error;", "Lcom/adapty/errors/AdaptyError;", "originalError", "", "message", "", "adaptyErrorCode", "Lcom/adapty/errors/AdaptyErrorCode;", "backendError", "Lcom/adapty/internal/data/models/BackendError;", "request", "Lcom/adapty/internal/data/cloud/Request;", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;Lcom/adapty/internal/data/models/BackendError;Lcom/adapty/internal/data/cloud/Request;)V", "getBackendError", "()Lcom/adapty/internal/data/models/BackendError;", "getMessage", "()Ljava/lang/String;", "getRequest", "()Lcom/adapty/internal/data/cloud/Request;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Error extends AdaptyError {
        private final BackendError backendError;
        private final String message;
        private final Request request;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ Error(java.lang.Throwable r2, java.lang.String r3, com.adapty.errors.AdaptyErrorCode r4, com.adapty.internal.data.models.BackendError r5, com.adapty.internal.data.cloud.Request r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            /*
                r1 = this;
                r8 = r7 & 1
                r0 = 0
                if (r8 == 0) goto L6
                r2 = r0
            L6:
                r7 = r7 & 8
                if (r7 == 0) goto L11
                r7 = r6
                r6 = r0
            Lc:
                r5 = r4
                r4 = r3
                r3 = r2
                r2 = r1
                goto L14
            L11:
                r7 = r6
                r6 = r5
                goto Lc
            L14:
                r2.<init>(r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.Response.Error.<init>(java.lang.Throwable, java.lang.String, com.adapty.errors.AdaptyErrorCode, com.adapty.internal.data.models.BackendError, com.adapty.internal.data.cloud.Request, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public final BackendError getBackendError() {
            return this.backendError;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public final Request getRequest() {
            return this.request;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th, String str, AdaptyErrorCode adaptyErrorCode, BackendError backendError, Request request) {
            super(th, str, adaptyErrorCode);
            AbstractC10379bz0.m10865q(str, "message");
            AbstractC10379bz0.m10865q(adaptyErrorCode, "adaptyErrorCode");
            AbstractC10379bz0.m10865q(request, "request");
            this.message = str;
            this.backendError = backendError;
            this.request = request;
        }
    }

    public Response(T t, Request request) {
        AbstractC10379bz0.m10865q(request, "request");
        this.data = t;
        this.request = request;
    }

    public final T component1() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final Request getRequest() {
        return this.request;
    }

    public final T getData() {
        return this.data;
    }

    public final Request getRequest() {
        return this.request;
    }
}
