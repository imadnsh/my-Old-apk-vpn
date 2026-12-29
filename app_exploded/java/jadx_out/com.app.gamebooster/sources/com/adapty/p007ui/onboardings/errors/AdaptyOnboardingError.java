package com.adapty.p007ui.onboardings.errors;

import android.net.http.SslError;
import android.webkit.WebResourceError;
import android.webkit.WebResourceResponse;
import com.adapty.p007ui.onboardings.internal.util.UtilKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "", "()V", "ActivateOnce", "NotActivated", "Unknown", "WebKit", "WrongApiKey", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$ActivateOnce;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$NotActivated;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WrongApiKey;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdaptyOnboardingError {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$ActivateOnce;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ActivateOnce extends AdaptyOnboardingError {
        public static final int $stable = 0;

        public ActivateOnce() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$NotActivated;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NotActivated extends AdaptyOnboardingError {
        public static final int $stable = 0;

        public NotActivated() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$Unknown;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "originalError", "", "(Ljava/lang/Throwable;)V", "getOriginalError", "()Ljava/lang/Throwable;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Unknown extends AdaptyOnboardingError {
        public static final int $stable = 8;
        private final Throwable originalError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(Throwable th) {
            super(null);
            AbstractC10379bz0.m10865q(th, "originalError");
            this.originalError = th;
        }

        public final Throwable getOriginalError() {
            return this.originalError;
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Unknown(originalError=", this.originalError.getMessage(), ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "()V", "Http", "Ssl", "WebResource", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Http;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Ssl;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$WebResource;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class WebKit extends AdaptyOnboardingError {
        public static final int $stable = 0;

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Http;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit;", "errorResponse", "Landroid/webkit/WebResourceResponse;", "(Landroid/webkit/WebResourceResponse;)V", "getErrorResponse", "()Landroid/webkit/WebResourceResponse;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Http extends WebKit {
            public static final int $stable = 8;
            private final WebResourceResponse errorResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Http(WebResourceResponse webResourceResponse) {
                super(null);
                AbstractC10379bz0.m10865q(webResourceResponse, "errorResponse");
                this.errorResponse = webResourceResponse;
            }

            public final WebResourceResponse getErrorResponse() {
                return this.errorResponse;
            }

            public String toString() {
                return AbstractC8323vk.m35203n("AdaptyOnboardingError.Http(errorResponse=", UtilKt.toLog(this.errorResponse), ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$Ssl;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit;", "originalError", "Landroid/net/http/SslError;", "(Landroid/net/http/SslError;)V", "getOriginalError", "()Landroid/net/http/SslError;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Ssl extends WebKit {
            public static final int $stable = 8;
            private final SslError originalError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ssl(SslError sslError) {
                super(null);
                AbstractC10379bz0.m10865q(sslError, "originalError");
                this.originalError = sslError;
            }

            public final SslError getOriginalError() {
                return this.originalError;
            }

            public String toString() {
                return AbstractC8323vk.m35203n("Ssl(originalError=", UtilKt.toLog(this.originalError), ")");
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit$WebResource;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WebKit;", "originalError", "Landroid/webkit/WebResourceError;", "(Landroid/webkit/WebResourceError;)V", "getOriginalError", "()Landroid/webkit/WebResourceError;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class WebResource extends WebKit {
            public static final int $stable = 8;
            private final WebResourceError originalError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WebResource(WebResourceError webResourceError) {
                super(null);
                AbstractC10379bz0.m10865q(webResourceError, "originalError");
                this.originalError = webResourceError;
            }

            public final WebResourceError getOriginalError() {
                return this.originalError;
            }

            public String toString() {
                return AbstractC8323vk.m35203n("AdaptyOnboardingError.WebResource(originalError=", UtilKt.toLog(this.originalError), ")");
            }
        }

        public /* synthetic */ WebKit(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private WebKit() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError$WrongApiKey;", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class WrongApiKey extends AdaptyOnboardingError {
        public static final int $stable = 0;

        public WrongApiKey() {
            super(null);
        }
    }

    public /* synthetic */ AdaptyOnboardingError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyOnboardingError() {
    }
}
