package com.adapty.p007ui.onboardings.internal.util;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.webkit.WebResourceError;
import android.webkit.WebResourceResponse;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000\"\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0003H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0003H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\tH\u0000¨\u0006\n"}, m32050d2 = {"getDescriptionIfSupported", "", "kotlin.jvm.PlatformType", "Landroid/webkit/WebResourceError;", "getErrorCodeIfSupported", "", "toLog", "", "Landroid/net/http/SslError;", "Landroid/webkit/WebResourceResponse;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UtilKt {
    private static final CharSequence getDescriptionIfSupported(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    private static final int getErrorCodeIfSupported(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static final String toLog(WebResourceError webResourceError) {
        AbstractC10379bz0.m10865q(webResourceError, "<this>");
        return "WebResourceError(errorCode=" + getErrorCodeIfSupported(webResourceError) + ", description=" + ((Object) getDescriptionIfSupported(webResourceError)) + ")";
    }

    public static final String toLog(WebResourceResponse webResourceResponse) {
        AbstractC10379bz0.m10865q(webResourceResponse, "<this>");
        String mimeType = webResourceResponse.getMimeType();
        int statusCode = webResourceResponse.getStatusCode();
        return AbstractC8432xM.m35722h(AbstractC8323vk.m35206q("WebResourceResponse(mimeType=", mimeType, ", statusCode=", statusCode, ", reason="), webResourceResponse.getReasonPhrase(), ", headers={", AbstractC8207tz.m34802X0(webResourceResponse.getResponseHeaders().entrySet(), null, null, null, UtilKt$toLog$1.INSTANCE, 31), "})");
    }

    public static final String toLog(SslError sslError) {
        AbstractC10379bz0.m10865q(sslError, "<this>");
        int primaryError = sslError.getPrimaryError();
        String url = sslError.getUrl();
        SslCertificate certificate = sslError.getCertificate();
        String sslCertificate = certificate != null ? certificate.toString() : null;
        StringBuilder sb = new StringBuilder("SslError(primaryError=");
        sb.append(primaryError);
        sb.append(", url=");
        sb.append(url);
        sb.append(", certificate=");
        return AbstractC0804Lz.m4595l(sslCertificate, ")", sb);
    }
}
