package com.unity3d.services.core.network.mapper;

import com.unity3d.services.core.network.model.HttpRequest;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;

@Metadata(m32049d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0002\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\n\u001a\n\u0010\r\u001a\u00020\f*\u00020\n\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m32050d2 = {"generateOkHttpBody", "Lokhttp3/RequestBody;", "body", "", "PROTOBUF_MEDIA_TYPE", "", "generateOkHttpProtobufBody", "mediaType", "generateOkHttpHeaders", "Lokhttp3/Headers;", "Lcom/unity3d/services/core/network/model/HttpRequest;", "toOkHttpRequest", "Lokhttp3/Request;", "toOkHttpProtoRequest", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class HttpRequestToOkHttpRequestKt {
    private static final String PROTOBUF_MEDIA_TYPE = "application/x-protobuf";

    private static final RequestBody generateOkHttpBody(Object obj) {
        if (obj instanceof byte[]) {
            RequestBody create = RequestBody.create(MediaType.parse("text/plain;charset=utf-8"), (byte[]) obj);
            AbstractC10379bz0.m10864p(create, "create(...)");
            return create;
        }
        if (obj instanceof String) {
            RequestBody create2 = RequestBody.create(MediaType.parse("text/plain;charset=utf-8"), (String) obj);
            AbstractC10379bz0.m10864p(create2, "create(...)");
            return create2;
        }
        RequestBody create3 = RequestBody.create(MediaType.parse("text/plain;charset=utf-8"), "");
        AbstractC10379bz0.m10864p(create3, "create(...)");
        return create3;
    }

    private static final Headers generateOkHttpHeaders(HttpRequest httpRequest) {
        Headers.Builder builder = new Headers.Builder();
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            builder.add(entry.getKey(), AbstractC8207tz.m34802X0(entry.getValue(), ",", null, null, null, 62));
        }
        Headers build = builder.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    private static final RequestBody generateOkHttpProtobufBody(Object obj, String str) {
        if (obj instanceof byte[]) {
            RequestBody create = RequestBody.create(MediaType.parse(str), (byte[]) obj);
            AbstractC10379bz0.m10864p(create, "create(...)");
            return create;
        }
        if (obj instanceof String) {
            RequestBody create2 = RequestBody.create(MediaType.parse(str), (String) obj);
            AbstractC10379bz0.m10864p(create2, "create(...)");
            return create2;
        }
        RequestBody create3 = RequestBody.create(MediaType.parse(str), "");
        AbstractC10379bz0.m10864p(create3, "create(...)");
        return create3;
    }

    public static /* synthetic */ RequestBody generateOkHttpProtobufBody$default(Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = "application/x-protobuf";
        }
        return generateOkHttpProtobufBody(obj, str);
    }

    public static final Request toOkHttpProtoRequest(HttpRequest httpRequest) {
        RequestBody requestBody;
        AbstractC10379bz0.m10865q(httpRequest, "<this>");
        Request.Builder url = new Request.Builder().url(AbstractC13814x12.m35607S0(AbstractC13814x12.m35629o1(httpRequest.getBaseURL(), IOUtils.DIR_SEPARATOR_UNIX) + IOUtils.DIR_SEPARATOR_UNIX + AbstractC13814x12.m35629o1(httpRequest.getPath(), IOUtils.DIR_SEPARATOR_UNIX), "/"));
        String obj = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        if (body != null) {
            String contentType = httpRequest.getContentType();
            if (contentType == null) {
                contentType = "application/x-protobuf";
            }
            requestBody = generateOkHttpProtobufBody(body, contentType);
        } else {
            requestBody = null;
        }
        Request build = url.method(obj, requestBody).headers(generateOkHttpHeaders(httpRequest)).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    public static final Request toOkHttpRequest(HttpRequest httpRequest) {
        AbstractC10379bz0.m10865q(httpRequest, "<this>");
        Request.Builder url = new Request.Builder().url(AbstractC13814x12.m35607S0(AbstractC13814x12.m35629o1(httpRequest.getBaseURL(), IOUtils.DIR_SEPARATOR_UNIX) + IOUtils.DIR_SEPARATOR_UNIX + AbstractC13814x12.m35629o1(httpRequest.getPath(), IOUtils.DIR_SEPARATOR_UNIX), "/"));
        String obj = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        Request build = url.method(obj, body != null ? generateOkHttpBody(body) : null).headers(generateOkHttpHeaders(httpRequest)).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }
}
