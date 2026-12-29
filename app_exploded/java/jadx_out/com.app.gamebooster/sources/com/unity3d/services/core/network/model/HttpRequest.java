package com.unity3d.services.core.network.model;

import androidx.media3.common.C1848C;
import com.ironsource.C5266r2;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\b\u0086\b\u0018\u0000 S2\u00020\u0001:\u0001SBá\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001b\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\tHÆ\u0003J\u0015\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010E\u001a\u00020\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u0011HÆ\u0003J\t\u0010G\u001a\u00020\u0011HÆ\u0003J\t\u0010H\u001a\u00020\u0011HÆ\u0003J\t\u0010I\u001a\u00020\u0017HÆ\u0003J\t\u0010J\u001a\u00020\u0019HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010L\u001a\u00020\u0011HÆ\u0003Jè\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u0010NJ\u0013\u0010O\u001a\u00020\u00172\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020\u0011HÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00105R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001c\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b:\u00101¨\u0006T"}, m32050d2 = {"Lcom/unity3d/services/core/network/model/HttpRequest;", "", "baseURL", "", "path", "method", "Lcom/unity3d/services/core/network/model/RequestType;", "body", "headers", "", "", "parameters", "bodyType", "Lcom/unity3d/services/core/network/model/BodyType;", "contentType", "scheme", "port", "", "connectTimeout", "readTimeout", "writeTimeout", "callTimeout", "isProtobuf", "", "operationType", "Lcom/unity3d/ads/core/data/model/OperationType;", "downloadDestination", "Ljava/io/File;", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/core/network/model/RequestType;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/services/core/network/model/BodyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIIIZLcom/unity3d/ads/core/data/model/OperationType;Ljava/io/File;I)V", "getBaseURL", "()Ljava/lang/String;", "getPath", "getMethod", "()Lcom/unity3d/services/core/network/model/RequestType;", "getBody", "()Ljava/lang/Object;", "getHeaders", "()Ljava/util/Map;", "getParameters", "getBodyType", "()Lcom/unity3d/services/core/network/model/BodyType;", "getContentType", "getScheme", "getPort", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getConnectTimeout", "()I", "getReadTimeout", "getWriteTimeout", "getCallTimeout", "()Z", "getOperationType", "()Lcom/unity3d/ads/core/data/model/OperationType;", "getDownloadDestination", "()Ljava/io/File;", "getPriority", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/core/network/model/RequestType;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/services/core/network/model/BodyType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IIIIZLcom/unity3d/ads/core/data/model/OperationType;Ljava/io/File;I)Lcom/unity3d/services/core/network/model/HttpRequest;", "equals", C5266r2.f37146d, "hashCode", "toString", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class HttpRequest {
    public static final String DEFAULT_SCHEME = "https";
    public static final int DEFAULT_TIMEOUT = 30000;
    private final String baseURL;
    private final Object body;
    private final BodyType bodyType;
    private final int callTimeout;
    private final int connectTimeout;
    private final String contentType;
    private final File downloadDestination;
    private final Map<String, List<String>> headers;
    private final boolean isProtobuf;
    private final RequestType method;
    private final OperationType operationType;
    private final Map<String, String> parameters;
    private final String path;
    private final Integer port;
    private final int priority;
    private final int readTimeout;
    private final String scheme;
    private final int writeTimeout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str) {
        this(str, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262142, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
    }

    public static /* synthetic */ HttpRequest copy$default(HttpRequest httpRequest, String str, String str2, RequestType requestType, Object obj, Map map, Map map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4, boolean z, OperationType operationType, File file, int i5, int i6, Object obj2) {
        int i7;
        File file2;
        String str5 = (i6 & 1) != 0 ? httpRequest.baseURL : str;
        String str6 = (i6 & 2) != 0 ? httpRequest.path : str2;
        RequestType requestType2 = (i6 & 4) != 0 ? httpRequest.method : requestType;
        Object obj3 = (i6 & 8) != 0 ? httpRequest.body : obj;
        Map map3 = (i6 & 16) != 0 ? httpRequest.headers : map;
        Map map4 = (i6 & 32) != 0 ? httpRequest.parameters : map2;
        BodyType bodyType2 = (i6 & 64) != 0 ? httpRequest.bodyType : bodyType;
        String str7 = (i6 & 128) != 0 ? httpRequest.contentType : str3;
        String str8 = (i6 & 256) != 0 ? httpRequest.scheme : str4;
        Integer num2 = (i6 & 512) != 0 ? httpRequest.port : num;
        int i8 = (i6 & 1024) != 0 ? httpRequest.connectTimeout : i;
        int i9 = (i6 & 2048) != 0 ? httpRequest.readTimeout : i2;
        int i10 = (i6 & 4096) != 0 ? httpRequest.writeTimeout : i3;
        int i11 = (i6 & 8192) != 0 ? httpRequest.callTimeout : i4;
        String str9 = str5;
        boolean z2 = (i6 & 16384) != 0 ? httpRequest.isProtobuf : z;
        OperationType operationType2 = (i6 & 32768) != 0 ? httpRequest.operationType : operationType;
        File file3 = (i6 & C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? httpRequest.downloadDestination : file;
        if ((i6 & 131072) != 0) {
            file2 = file3;
            i7 = httpRequest.priority;
        } else {
            i7 = i5;
            file2 = file3;
        }
        return httpRequest.copy(str9, str6, requestType2, obj3, map3, map4, bodyType2, str7, str8, num2, i8, i9, i10, i11, z2, operationType2, file2, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getBaseURL() {
        return this.baseURL;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getPort() {
        return this.port;
    }

    /* renamed from: component11, reason: from getter */
    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    /* renamed from: component12, reason: from getter */
    public final int getReadTimeout() {
        return this.readTimeout;
    }

    /* renamed from: component13, reason: from getter */
    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    /* renamed from: component14, reason: from getter */
    public final int getCallTimeout() {
        return this.callTimeout;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getIsProtobuf() {
        return this.isProtobuf;
    }

    /* renamed from: component16, reason: from getter */
    public final OperationType getOperationType() {
        return this.operationType;
    }

    /* renamed from: component17, reason: from getter */
    public final File getDownloadDestination() {
        return this.downloadDestination;
    }

    /* renamed from: component18, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component3, reason: from getter */
    public final RequestType getMethod() {
        return this.method;
    }

    /* renamed from: component4, reason: from getter */
    public final Object getBody() {
        return this.body;
    }

    public final Map<String, List<String>> component5() {
        return this.headers;
    }

    public final Map<String, String> component6() {
        return this.parameters;
    }

    /* renamed from: component7, reason: from getter */
    public final BodyType getBodyType() {
        return this.bodyType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* renamed from: component9, reason: from getter */
    public final String getScheme() {
        return this.scheme;
    }

    public final HttpRequest copy(String baseURL, String path, RequestType method, Object body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, BodyType bodyType, String contentType, String scheme, Integer port, int connectTimeout, int readTimeout, int writeTimeout, int callTimeout, boolean isProtobuf, OperationType operationType, File downloadDestination, int priority) {
        AbstractC10379bz0.m10865q(baseURL, "baseURL");
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(method, "method");
        AbstractC10379bz0.m10865q(headers, "headers");
        AbstractC10379bz0.m10865q(parameters, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(scheme, "scheme");
        AbstractC10379bz0.m10865q(operationType, "operationType");
        return new HttpRequest(baseURL, path, method, body, headers, parameters, bodyType, contentType, scheme, port, connectTimeout, readTimeout, writeTimeout, callTimeout, isProtobuf, operationType, downloadDestination, priority);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) other;
        return AbstractC10379bz0.m10859k(this.baseURL, httpRequest.baseURL) && AbstractC10379bz0.m10859k(this.path, httpRequest.path) && this.method == httpRequest.method && AbstractC10379bz0.m10859k(this.body, httpRequest.body) && AbstractC10379bz0.m10859k(this.headers, httpRequest.headers) && AbstractC10379bz0.m10859k(this.parameters, httpRequest.parameters) && this.bodyType == httpRequest.bodyType && AbstractC10379bz0.m10859k(this.contentType, httpRequest.contentType) && AbstractC10379bz0.m10859k(this.scheme, httpRequest.scheme) && AbstractC10379bz0.m10859k(this.port, httpRequest.port) && this.connectTimeout == httpRequest.connectTimeout && this.readTimeout == httpRequest.readTimeout && this.writeTimeout == httpRequest.writeTimeout && this.callTimeout == httpRequest.callTimeout && this.isProtobuf == httpRequest.isProtobuf && this.operationType == httpRequest.operationType && AbstractC10379bz0.m10859k(this.downloadDestination, httpRequest.downloadDestination) && this.priority == httpRequest.priority;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final Object getBody() {
        return this.body;
    }

    public final BodyType getBodyType() {
        return this.bodyType;
    }

    public final int getCallTimeout() {
        return this.callTimeout;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final File getDownloadDestination() {
        return this.downloadDestination;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final RequestType getMethod() {
        return this.method;
    }

    public final OperationType getOperationType() {
        return this.operationType;
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getPort() {
        return this.port;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int hashCode = (this.method.hashCode() + AbstractC13186t92.m34585c(this.baseURL.hashCode() * 31, 31, this.path)) * 31;
        Object obj = this.body;
        int hashCode2 = (this.bodyType.hashCode() + AbstractC0804Lz.m4588e(AbstractC0804Lz.m4588e((hashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.headers), 31, this.parameters)) * 31;
        String str = this.contentType;
        int m34585c = AbstractC13186t92.m34585c((hashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.scheme);
        Integer num = this.port;
        int hashCode3 = (this.operationType.hashCode() + AbstractC13186t92.m34587e(GD0.m2519a(this.callTimeout, GD0.m2519a(this.writeTimeout, GD0.m2519a(this.readTimeout, GD0.m2519a(this.connectTimeout, (m34585c + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), 31, this.isProtobuf)) * 31;
        File file = this.downloadDestination;
        return Integer.hashCode(this.priority) + ((hashCode3 + (file != null ? file.hashCode() : 0)) * 31);
    }

    public final boolean isProtobuf() {
        return this.isProtobuf;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HttpRequest(baseURL=");
        sb.append(this.baseURL);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", parameters=");
        sb.append(this.parameters);
        sb.append(", bodyType=");
        sb.append(this.bodyType);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", connectTimeout=");
        sb.append(this.connectTimeout);
        sb.append(", readTimeout=");
        sb.append(this.readTimeout);
        sb.append(", writeTimeout=");
        sb.append(this.writeTimeout);
        sb.append(", callTimeout=");
        sb.append(this.callTimeout);
        sb.append(", isProtobuf=");
        sb.append(this.isProtobuf);
        sb.append(", operationType=");
        sb.append(this.operationType);
        sb.append(", downloadDestination=");
        sb.append(this.downloadDestination);
        sb.append(", priority=");
        return AbstractC8323vk.m35204o(sb, this.priority, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2) {
        this(str, str2, null, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262140, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType) {
        this(str, str2, requestType, null, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262136, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj) {
        this(str, str2, requestType, obj, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262128, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map) {
        this(str, str2, requestType, obj, map, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262112, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2) {
        this(str, str2, requestType, obj, map, map2, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262080, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType) {
        this(str, str2, requestType, obj, map, map2, bodyType, null, null, null, 0, 0, 0, 0, false, null, null, 0, 262016, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, null, null, 0, 0, 0, 0, false, null, null, 0, 261888, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, null, 0, 0, 0, 0, false, null, null, 0, 261632, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, 0, 0, 0, 0, false, null, null, 0, 261120, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, 0, 0, 0, false, null, null, 0, 260096, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, 0, 0, false, null, null, 0, 258048, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, i3, 0, false, null, null, 0, 253952, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, i3, i4, false, null, null, 0, 245760, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4, boolean z) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, i3, i4, z, null, null, 0, 229376, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4, boolean z, OperationType operationType) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, i3, i4, z, operationType, null, 0, 196608, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
        AbstractC10379bz0.m10865q(operationType, "operationType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4, boolean z, OperationType operationType, File file) {
        this(str, str2, requestType, obj, map, map2, bodyType, str3, str4, num, i, i2, i3, i4, z, operationType, file, 0, 131072, null);
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
        AbstractC10379bz0.m10865q(operationType, "operationType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequest(String str, String str2, RequestType requestType, Object obj, Map<String, ? extends List<String>> map, Map<String, String> map2, BodyType bodyType, String str3, String str4, Integer num, int i, int i2, int i3, int i4, boolean z, OperationType operationType, File file, int i5) {
        AbstractC10379bz0.m10865q(str, "baseURL");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestType, "method");
        AbstractC10379bz0.m10865q(map, "headers");
        AbstractC10379bz0.m10865q(map2, "parameters");
        AbstractC10379bz0.m10865q(bodyType, "bodyType");
        AbstractC10379bz0.m10865q(str4, "scheme");
        AbstractC10379bz0.m10865q(operationType, "operationType");
        this.baseURL = str;
        this.path = str2;
        this.method = requestType;
        this.body = obj;
        this.headers = map;
        this.parameters = map2;
        this.bodyType = bodyType;
        this.contentType = str3;
        this.scheme = str4;
        this.port = num;
        this.connectTimeout = i;
        this.readTimeout = i2;
        this.writeTimeout = i3;
        this.callTimeout = i4;
        this.isProtobuf = z;
        this.operationType = operationType;
        this.downloadDestination = file;
        this.priority = i5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ HttpRequest(java.lang.String r20, java.lang.String r21, com.unity3d.services.core.network.model.RequestType r22, java.lang.Object r23, java.util.Map r24, java.util.Map r25, com.unity3d.services.core.network.model.BodyType r26, java.lang.String r27, java.lang.String r28, java.lang.Integer r29, int r30, int r31, int r32, int r33, boolean r34, com.unity3d.ads.core.data.model.OperationType r35, java.io.File r36, int r37, int r38, kotlin.jvm.internal.DefaultConstructorMarker r39) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.services.core.network.model.HttpRequest.<init>(java.lang.String, java.lang.String, com.unity3d.services.core.network.model.RequestType, java.lang.Object, java.util.Map, java.util.Map, com.unity3d.services.core.network.model.BodyType, java.lang.String, java.lang.String, java.lang.Integer, int, int, int, int, boolean, com.unity3d.ads.core.data.model.OperationType, java.io.File, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
