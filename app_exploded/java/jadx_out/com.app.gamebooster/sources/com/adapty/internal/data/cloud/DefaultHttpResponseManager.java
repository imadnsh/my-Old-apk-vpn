package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.ResponseCacheKeys;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.BackendError;
import com.adapty.internal.utils.Logger;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.C11411iI1;
import p000.C13972y00;
import p000.Rg2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\f\u0010\u001a\u001a\u00020\u0019*\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/DefaultHttpResponseManager;", "Lcom/adapty/internal/data/cloud/HttpResponseManager;", "bodyConverter", "Lcom/adapty/internal/data/cloud/ResponseBodyConverter;", "cacheRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "analyticsTracker", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "requestBlockingManager", "Lcom/adapty/internal/data/cloud/RequestBlockingManager;", "(Lcom/adapty/internal/data/cloud/ResponseBodyConverter;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cloud/RequestBlockingManager;)V", "handleResponse", "Lcom/adapty/internal/data/cloud/Response;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "connection", "Ljava/net/HttpURLConnection;", "request", "Lcom/adapty/internal/data/cloud/Request;", "typeOfT", "Ljava/lang/reflect/Type;", "toStringUtf8", "", "inputStream", "Ljava/io/InputStream;", "isInGzip", "", "isSuccessful", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DefaultHttpResponseManager implements HttpResponseManager {
    private final AnalyticsTracker analyticsTracker;
    private final ResponseBodyConverter bodyConverter;
    private final CacheRepository cacheRepository;
    private final RequestBlockingManager requestBlockingManager;

    public DefaultHttpResponseManager(ResponseBodyConverter responseBodyConverter, CacheRepository cacheRepository, AnalyticsTracker analyticsTracker, RequestBlockingManager requestBlockingManager) {
        AbstractC10379bz0.m10865q(responseBodyConverter, "bodyConverter");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        AbstractC10379bz0.m10865q(requestBlockingManager, "requestBlockingManager");
        this.bodyConverter = responseBodyConverter;
        this.cacheRepository = cacheRepository;
        this.analyticsTracker = analyticsTracker;
        this.requestBlockingManager = requestBlockingManager;
    }

    private final boolean isSuccessful(HttpURLConnection httpURLConnection) {
        int responseCode = httpURLConnection.getResponseCode();
        return 200 <= responseCode && responseCode < 300;
    }

    private final String toStringUtf8(InputStream inputStream, boolean isInGzip) {
        if (isInGzip) {
            inputStream = new GZIPInputStream(inputStream);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC6595fw.f45310a), 8192);
        try {
            String m7497c0 = Uv2.m7497c0(bufferedReader);
            bufferedReader.close();
            return m7497c0;
        } finally {
        }
    }

    @Override // com.adapty.internal.data.cloud.HttpResponseManager
    public <T> Response<T> handleResponse(HttpURLConnection connection, Request request, Type typeOfT) {
        Object m34972o;
        String stringUtf8;
        String responseKey;
        AbstractC10379bz0.m10865q(connection, "connection");
        AbstractC10379bz0.m10865q(request, "request");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        String headerField = connection.getHeaderField("Content-Encoding");
        boolean m35631y0 = headerField != null ? AbstractC13814x12.m35631y0(headerField, "gzip", true) : false;
        String headerField2 = connection.getHeaderField("request-id");
        if (headerField2 == null) {
            headerField2 = "";
        }
        String str = headerField2;
        if (isSuccessful(connection)) {
            String requestProperty = connection.getRequestProperty("ADAPTY-SDK-PREVIOUS-RESPONSE-HASH");
            String headerField3 = connection.getHeaderField("X-Response-Hash");
            String headerField4 = connection.getHeaderField("CF-Cache-Status");
            if (headerField4 != null) {
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.INFO;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, "CF-Cache-Status: ".concat(headerField4), logger.getLogExecutor());
                }
            }
            ResponseCacheKeys responseCacheKeys = request.getResponseCacheKeys();
            if (requestProperty == null || requestProperty.length() == 0 || !requestProperty.equals(headerField3)) {
                InputStream inputStream = connection.getInputStream();
                AbstractC10379bz0.m10864p(inputStream, "connection.inputStream");
                stringUtf8 = toStringUtf8(inputStream, m35631y0);
                if (responseCacheKeys != null && headerField3 != null) {
                    this.cacheRepository.saveRequestOrResponseLatestData$adapty_release(AbstractC10949fW0.m29437j0(new Pair(responseCacheKeys.getResponseKey(), stringUtf8), new Pair(responseCacheKeys.getResponseHashKey(), headerField3)));
                }
            } else if (responseCacheKeys == null || (responseKey = responseCacheKeys.getResponseKey()) == null || (stringUtf8 = this.cacheRepository.getString$adapty_release(responseKey)) == null) {
                InputStream inputStream2 = connection.getInputStream();
                AbstractC10379bz0.m10864p(inputStream2, "connection.inputStream");
                stringUtf8 = toStringUtf8(inputStream2, m35631y0);
            }
            Logger logger2 = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.VERBOSE;
            if (logger2.canLog(adaptyLogLevel2.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel2, "Request is successful. " + connection.getURL() + " Response: " + stringUtf8, logger2.getLogExecutor());
            }
            AnalyticsEvent.BackendAPIRequestData systemLog = request.getSystemLog();
            if (systemLog != null) {
                AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.BackendAPIResponseData.INSTANCE.create(str, connection.getHeaderFields(), systemLog), null, 2, null);
            }
            return new Response<>(this.bodyConverter.convert(stringUtf8, typeOfT), request);
        }
        InputStream errorStream = connection.getErrorStream();
        AbstractC10379bz0.m10864p(errorStream, "connection.errorStream");
        String stringUtf82 = toStringUtf8(errorStream, m35631y0);
        String str2 = connection.getResponseCode() == 444 ? "Server is temporarily unavailable (status code 444)" : stringUtf82;
        String str3 = "Request is unsuccessful. " + connection.getURL() + " Code: " + connection.getResponseCode() + ", Response: " + str2;
        Logger logger3 = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel3 = AdaptyLogLevel.ERROR;
        if (logger3.canLog(adaptyLogLevel3.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel3, str3, logger3.getLogExecutor());
        }
        AdaptyErrorCode fromNetwork$adapty_release = AdaptyErrorCode.INSTANCE.fromNetwork$adapty_release(connection.getResponseCode());
        int responseCode = connection.getResponseCode();
        try {
            ResponseBodyConverter responseBodyConverter = this.bodyConverter;
            Type type = new Rg2<Set<? extends BackendError.InternalError>>() { // from class: com.adapty.internal.data.cloud.DefaultHttpResponseManager$handleResponse$e$1$1
            }.getType();
            AbstractC10379bz0.m10864p(type, "object : TypeToken<Set<B…InternalError>>() {}.type");
            m34972o = (Set) responseBodyConverter.convert(stringUtf82, type);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Set set = (Set) m34972o;
        if (set == null) {
            set = C13972y00.f60869a;
        }
        Response.Error error = new Response.Error(null, str3, fromNetwork$adapty_release, new BackendError(responseCode, stringUtf82, set), request, 1, null);
        this.requestBlockingManager.handleError(error);
        AnalyticsEvent.BackendAPIRequestData systemLog2 = request.getSystemLog();
        if (systemLog2 == null) {
            throw error;
        }
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.BackendAPIResponseData.INSTANCE.create(str, systemLog2, error), null, 2, null);
        throw error;
    }
}
