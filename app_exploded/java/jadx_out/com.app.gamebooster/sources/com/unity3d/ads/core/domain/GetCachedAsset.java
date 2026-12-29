package com.unity3d.ads.core.domain;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.ironsource.C3597R5;
import com.ironsource.InterfaceC5284s1;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC9327Mm1;
import p000.C11411iI1;
import p000.C12505p00;
import p000.C13157t00;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0003J\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0087\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0003J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0003J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0003JH\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010 \u001a\u00020!H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetCachedAsset;", "", "cacheRepository", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "cacheWebViewAssets", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "getAssetFileName", "Lcom/unity3d/ads/core/domain/GetAssetFileName;", "<init>", "(Lcom/unity3d/ads/core/data/repository/CacheRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/CacheWebViewAssets;Lcom/unity3d/ads/core/domain/GetAssetFileName;)V", "getNotFoundResponse", "Landroid/webkit/WebResourceResponse;", "invoke", "uri", "Landroid/net/Uri;", "webviewType", "", "getLegacyCachedAsset", "getBundledAsset", "tryGetWebViewAsset", "buildWebResourceResponse", "mimeType", CreativeInfoManager.f39331b, "statusCode", "", "reasonPhrase", "responseHeaders", "", "data", "Ljava/io/InputStream;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GetCachedAsset {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CacheRepository cacheRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final ApplicationContextProvider contextProvider;
    private final GetAssetFileName getAssetFileName;
    private final SessionRepository sessionRepository;

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\t¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetCachedAsset$Companion;", "", "<init>", "()V", "reasonPhraseOrDefault", "", "reasonPhrase", "statusCode", "", "reasonPhraseOrDefault$unity_ads_defaultRelease", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String reasonPhraseOrDefault$unity_ads_defaultRelease(String reasonPhrase, int statusCode) {
            AbstractC10379bz0.m10865q(reasonPhrase, "reasonPhrase");
            return AbstractC13814x12.m35599K0(reasonPhrase) ? AbstractC9327Mm1.m4805l(statusCode, "Status ") : reasonPhrase;
        }

        private Companion() {
        }
    }

    public GetCachedAsset(CacheRepository cacheRepository, SessionRepository sessionRepository, ApplicationContextProvider applicationContextProvider, CacheWebViewAssets cacheWebViewAssets, GetAssetFileName getAssetFileName) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(cacheWebViewAssets, "cacheWebViewAssets");
        AbstractC10379bz0.m10865q(getAssetFileName, "getAssetFileName");
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this.contextProvider = applicationContextProvider;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.getAssetFileName = getAssetFileName;
    }

    private final WebResourceResponse buildWebResourceResponse(String mimeType, String encoding, int statusCode, String reasonPhrase, Map<String, String> responseHeaders, InputStream data) {
        return new WebResourceResponse(mimeType, encoding, statusCode, INSTANCE.reasonPhraseOrDefault$unity_ads_defaultRelease(reasonPhrase, statusCode), responseHeaders, data);
    }

    private final WebResourceResponse getBundledAsset(Uri uri) {
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return getNotFoundResponse();
        }
        String m35617c1 = AbstractC13814x12.m35617c1(String.valueOf(uri.getPath()), "/");
        try {
            InputStream open = applicationContext.getAssets().open(m35617c1);
            AbstractC10379bz0.m10864p(open, "open(...)");
            return new WebResourceResponse(StringExtensionsKt.guessMimeType(m35617c1), null, open);
        } catch (Exception unused) {
            return getNotFoundResponse();
        }
    }

    private final WebResourceResponse getLegacyCachedAsset(Uri uri) {
        Object m34972o;
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        CacheResult cacheResult = (CacheResult) AbstractC13263th0.m34699T(C12505p00.f54523a, new GetCachedAsset$getLegacyCachedAsset$result$1(this, AbstractC13814x12.m35619e1(uri2, "/"), null));
        if (!(cacheResult instanceof CacheResult.Success)) {
            return getNotFoundResponse();
        }
        File file = ((CacheResult.Success) cacheResult).getCachedFile().getFile();
        if (file != null) {
            try {
                m34972o = AbstractC7152a.m31037g(new FileInputStream(file), file);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            FileInputStream fileInputStream = (FileInputStream) m34972o;
            if (fileInputStream != null) {
                String absolutePath = file.getAbsolutePath();
                AbstractC10379bz0.m10862n(absolutePath);
                return new WebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, fileInputStream);
            }
        }
        return null;
    }

    private final WebResourceResponse getNotFoundResponse() {
        return buildWebResourceResponse("text/html", C3597R5.f29671O, InterfaceC5284s1.a.b.f37199d, "Not Found", C13157t00.f57499a, new ByteArrayInputStream(new byte[0]));
    }

    public static /* synthetic */ WebResourceResponse invoke$default(GetCachedAsset getCachedAsset, Uri uri, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return getCachedAsset.invoke(uri, str);
    }

    private final WebResourceResponse tryGetWebViewAsset(Uri uri, String webviewType) {
        Object m34972o;
        File file;
        Object m34972o2;
        StringBuilder sb = new StringBuilder();
        sb.append(webviewType);
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        sb.append(AbstractC13814x12.m35619e1(AbstractC13814x12.m35621g1(uri2, "?"), "/"));
        String sb2 = sb.toString();
        File file2 = this.cacheWebViewAssets.getCached().get(sb2);
        if (file2 != null) {
            try {
                m34972o = AbstractC7152a.m31037g(new FileInputStream(file2), file2);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            FileInputStream fileInputStream = (FileInputStream) m34972o;
            if (fileInputStream != null) {
                return new WebResourceResponse(StringExtensionsKt.guessMimeType(sb2), null, fileInputStream);
            }
        } else {
            String uri3 = uri.toString();
            AbstractC10379bz0.m10864p(uri3, "toString(...)");
            CacheResult cacheResult = (CacheResult) AbstractC13263th0.m34699T(C12505p00.f54523a, new GetCachedAsset$tryGetWebViewAsset$result$1(this, this.getAssetFileName.invoke(uri3), null));
            if ((cacheResult instanceof CacheResult.Success) && (file = ((CacheResult.Success) cacheResult).getCachedFile().getFile()) != null) {
                try {
                    m34972o2 = AbstractC7152a.m31037g(new FileInputStream(file), file);
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = null;
                }
                FileInputStream fileInputStream2 = (FileInputStream) m34972o2;
                if (fileInputStream2 != null) {
                    String absolutePath = file.getAbsolutePath();
                    AbstractC10379bz0.m10862n(absolutePath);
                    return buildWebResourceResponse(StringExtensionsKt.guessMimeType(absolutePath), null, 200, "OK", AbstractC0804Lz.m4599p("Access-Control-Allow-Origin", "*"), fileInputStream2);
                }
            }
        }
        return null;
    }

    public final WebResourceResponse invoke(Uri uri, String webviewType) {
        AbstractC10379bz0.m10865q(uri, "uri");
        AbstractC10379bz0.m10865q(webviewType, "webviewType");
        boolean m28707k = this.sessionRepository.getFeatureFlags().m28707k();
        String host = uri.getHost();
        if (host != null) {
            int hashCode = host.hashCode();
            if (hashCode != -1921537799) {
                if (hashCode == -1920242293 && host.equals(UnityAdsConstants.DefaultUrls.AD_CACHE_DOMAIN)) {
                    return m28707k ? tryGetWebViewAsset(uri, webviewType) : getLegacyCachedAsset(uri);
                }
            } else if (host.equals(UnityAdsConstants.DefaultUrls.AD_ASSET_DOMAIN)) {
                return getBundledAsset(uri);
            }
        }
        return tryGetWebViewAsset(uri, webviewType);
    }
}
