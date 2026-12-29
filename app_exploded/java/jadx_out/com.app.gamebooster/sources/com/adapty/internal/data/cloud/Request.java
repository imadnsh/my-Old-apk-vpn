package com.adapty.internal.data.cloud;

import com.adapty.internal.data.cache.ResponseCacheKeys;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.utils.C2180ID;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3335Cc;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.Uv2;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001:\u0004\"#$%B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006&"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request;", "", "url", "", "method", "Lcom/adapty/internal/data/cloud/Request$Method;", "body", "headers", "", "Lcom/adapty/internal/data/cloud/Request$Header;", "baseUrl", "endpointTemplate", "responseCacheKeys", "Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "currentDataWhenSent", "Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "systemLog", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "(Ljava/lang/String;Lcom/adapty/internal/data/cloud/Request$Method;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/cache/ResponseCacheKeys;Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;)V", "getBaseUrl", "()Ljava/lang/String;", "getBody", "getCurrentDataWhenSent", "()Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "getEndpointTemplate", "getHeaders", "()Ljava/util/Set;", "getMethod", "()Lcom/adapty/internal/data/cloud/Request$Method;", "getResponseCacheKeys", "()Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "getSystemLog", "()Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "getUrl", "Builder", "CurrentDataWhenSent", "Header", "Method", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Request {
    private final String baseUrl;
    private final String body;
    private final CurrentDataWhenSent currentDataWhenSent;
    private final String endpointTemplate;
    private final Set<Header> headers;
    private final Method method;
    private final ResponseCacheKeys responseCacheKeys;
    private final AnalyticsEvent.BackendAPIRequestData systemLog;
    private final String url;

    @Metadata(m32049d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0014\u001a\u0004\b<\u0010\u0018\"\u0004\b=\u0010\u001aR<\u0010@\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f0>j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request$Builder;", "", "", "baseUrl", "Lcom/adapty/internal/data/cloud/Request$Method;", "method", "<init>", "(Ljava/lang/String;Lcom/adapty/internal/data/cloud/Request$Method;)V", "", FirebaseAnalytics.Param.INDEX, "queryDelimiter", "(I)Ljava/lang/String;", "Lkotlin/Pair;", "param", "LTi2;", "addQueryParam", "(Lkotlin/Pair;)V", "Lcom/adapty/internal/data/cloud/Request;", "build", "()Lcom/adapty/internal/data/cloud/Request;", "Ljava/lang/String;", "Lcom/adapty/internal/data/cloud/Request$Method;", "endPoint", "getEndPoint", "()Ljava/lang/String;", "setEndPoint", "(Ljava/lang/String;)V", "body", "getBody", "setBody", "", "Lcom/adapty/internal/data/cloud/Request$Header;", "headers", "Ljava/util/Set;", "getHeaders", "()Ljava/util/Set;", "setHeaders", "(Ljava/util/Set;)V", "Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "currentDataWhenSent", "Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "getCurrentDataWhenSent", "()Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "setCurrentDataWhenSent", "(Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;)V", "Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "responseCacheKeys", "Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "getResponseCacheKeys", "()Lcom/adapty/internal/data/cache/ResponseCacheKeys;", "setResponseCacheKeys", "(Lcom/adapty/internal/data/cache/ResponseCacheKeys;)V", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "systemLog", "Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "getSystemLog", "()Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;", "setSystemLog", "(Lcom/adapty/internal/data/models/AnalyticsEvent$BackendAPIRequestData;)V", "endpointTemplate", "getEndpointTemplate", "setEndpointTemplate", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "queryParams", "Ljava/util/ArrayList;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Builder {
        private final String baseUrl;
        private String body;
        private CurrentDataWhenSent currentDataWhenSent;
        private String endPoint;
        private String endpointTemplate;
        private Set<Header> headers;
        private final Method method;
        private final ArrayList<Pair<String, String>> queryParams;
        private ResponseCacheKeys responseCacheKeys;
        private AnalyticsEvent.BackendAPIRequestData systemLog;

        public Builder(String str, Method method) {
            AbstractC10379bz0.m10865q(str, "baseUrl");
            AbstractC10379bz0.m10865q(method, "method");
            this.baseUrl = str;
            this.method = method;
            this.headers = new LinkedHashSet();
            this.queryParams = new ArrayList<>();
        }

        private final String queryDelimiter(int index) {
            return index == 0 ? "?" : C5126m4.j.f36035c;
        }

        public final void addQueryParam(Pair<String, String> param) {
            AbstractC10379bz0.m10865q(param, "param");
            this.queryParams.add(param);
        }

        public final Request build() {
            StringBuilder sb = new StringBuilder(this.baseUrl);
            String str = this.endPoint;
            if (str != null) {
                sb.append(str);
            }
            int i = 0;
            for (Object obj : this.queryParams) {
                int i2 = i + 1;
                if (i < 0) {
                    Uv2.m7523p0();
                    throw null;
                }
                Pair pair = (Pair) obj;
                AbstractC8323vk.m35210u(sb, queryDelimiter(i), (String) pair.f51157a, "=", (String) pair.f51158b);
                i = i2;
            }
            String sb2 = sb.toString();
            AbstractC10379bz0.m10864p(sb2, "StringBuilder(baseUrl).a…\n            }.toString()");
            return new Request(sb2, this.method, this.body, this.headers, this.baseUrl, this.endpointTemplate, this.responseCacheKeys, this.currentDataWhenSent, this.systemLog);
        }

        public final String getBody() {
            return this.body;
        }

        public final CurrentDataWhenSent getCurrentDataWhenSent() {
            return this.currentDataWhenSent;
        }

        public final String getEndPoint() {
            return this.endPoint;
        }

        public final String getEndpointTemplate() {
            return this.endpointTemplate;
        }

        public final Set<Header> getHeaders() {
            return this.headers;
        }

        public final ResponseCacheKeys getResponseCacheKeys() {
            return this.responseCacheKeys;
        }

        public final AnalyticsEvent.BackendAPIRequestData getSystemLog() {
            return this.systemLog;
        }

        public final void setBody(String str) {
            this.body = str;
        }

        public final void setCurrentDataWhenSent(CurrentDataWhenSent currentDataWhenSent) {
            this.currentDataWhenSent = currentDataWhenSent;
        }

        public final void setEndPoint(String str) {
            this.endPoint = str;
        }

        public final void setEndpointTemplate(String str) {
            this.endpointTemplate = str;
        }

        public final void setHeaders(Set<Header> set) {
            AbstractC10379bz0.m10865q(set, "<set-?>");
            this.headers = set;
        }

        public final void setResponseCacheKeys(ResponseCacheKeys responseCacheKeys) {
            this.responseCacheKeys = responseCacheKeys;
        }

        public final void setSystemLog(AnalyticsEvent.BackendAPIRequestData backendAPIRequestData) {
            this.systemLog = backendAPIRequestData;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB(\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003ø\u0001\u0000¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "", "profileId", "Lcom/adapty/internal/utils/ID;", "", "customerUserId", "(Ljava/lang/String;Ljava/lang/String;)V", "getCustomerUserId", "()Ljava/lang/String;", "getProfileId", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class CurrentDataWhenSent {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String customerUserId;
        private final String profileId;

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;", "profileId", "", "customerUserId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final CurrentDataWhenSent create(String profileId) {
                AbstractC10379bz0.m10865q(profileId, "profileId");
                return new CurrentDataWhenSent(C2180ID.m36448constructorimpl(profileId), C2180ID.INSTANCE.m36454getUNSPECIFIEDsonumTQ(), null);
            }

            private Companion() {
            }

            public final CurrentDataWhenSent create(String profileId, String customerUserId) {
                AbstractC10379bz0.m10865q(profileId, "profileId");
                return new CurrentDataWhenSent(C2180ID.m36448constructorimpl(profileId), C2180ID.m36448constructorimpl(customerUserId), null);
            }
        }

        public /* synthetic */ CurrentDataWhenSent(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        public final String getCustomerUserId() {
            return this.customerUserId;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        private CurrentDataWhenSent(String str, String str2) {
            this.profileId = str;
            this.customerUserId = str2;
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request$Header;", "", "key", "", "value", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "equals", "", C5266r2.f37146d, "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Header {
        private final String key;
        private final String value;

        public Header(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "key");
            this.key = str;
            this.value = str2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Header.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.cloud.Request.Header");
            return AbstractC10379bz0.m10859k(this.key, ((Header) other).key);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.key.hashCode();
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/Request$Method;", "", "(Ljava/lang/String;I)V", C3335Cc.f28222a, "POST", "PATCH", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Method {
        GET,
        POST,
        PATCH
    }

    public Request(String str, Method method, String str2, Set<Header> set, String str3, String str4, ResponseCacheKeys responseCacheKeys, CurrentDataWhenSent currentDataWhenSent, AnalyticsEvent.BackendAPIRequestData backendAPIRequestData) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(method, "method");
        AbstractC10379bz0.m10865q(set, "headers");
        AbstractC10379bz0.m10865q(str3, "baseUrl");
        this.url = str;
        this.method = method;
        this.body = str2;
        this.headers = set;
        this.baseUrl = str3;
        this.endpointTemplate = str4;
        this.responseCacheKeys = responseCacheKeys;
        this.currentDataWhenSent = currentDataWhenSent;
        this.systemLog = backendAPIRequestData;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final String getBody() {
        return this.body;
    }

    public final CurrentDataWhenSent getCurrentDataWhenSent() {
        return this.currentDataWhenSent;
    }

    public final String getEndpointTemplate() {
        return this.endpointTemplate;
    }

    public final Set<Header> getHeaders() {
        return this.headers;
    }

    public final Method getMethod() {
        return this.method;
    }

    public final ResponseCacheKeys getResponseCacheKeys() {
        return this.responseCacheKeys;
    }

    public final AnalyticsEvent.BackendAPIRequestData getSystemLog() {
        return this.systemLog;
    }

    public final String getUrl() {
        return this.url;
    }
}
