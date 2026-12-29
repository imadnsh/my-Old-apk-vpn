package com.adapty.p007ui.internal.cache;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C3335Cc;
import com.vungle.ads.internal.protos.Sdk;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/MediaDownloader;", "", "<init>", "()V", "", "url", "LjI1;", "Ljava/net/HttpURLConnection;", "download-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "download", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MediaDownloader {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int TIMEOUT = 30000;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/MediaDownloader$Companion;", "", "()V", "TIMEOUT", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* renamed from: download-IoAF18A, reason: not valid java name */
    public final Object m36461downloadIoAF18A(String url) {
        AdaptyErrorCode fromNetwork$adapty_release;
        AbstractC10379bz0.m10865q(url, "url");
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        UtilsKt.log(adaptyLogLevel, new MediaDownloader$download$1(url));
        try {
            URLConnection openConnection = new URL(url).openConnection();
            AbstractC10379bz0.m10863o(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setRequestMethod(C3335Cc.f28222a);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (200 <= responseCode && responseCode < 300) {
                UtilsKt.log(adaptyLogLevel, new MediaDownloader$download$2(url));
                return httpURLConnection;
            }
            UtilsKt.log(AdaptyLogLevel.ERROR, new MediaDownloader$download$3(url, httpURLConnection));
            String str = "Request failed with code " + httpURLConnection.getResponseCode();
            fromNetwork$adapty_release = AdaptyErrorCode.INSTANCE.fromNetwork$adapty_release(httpURLConnection.getResponseCode());
            return AbstractC13426uh0.m34972o(LibraryGroupInternalsKt.adaptyError$default(null, str, fromNetwork$adapty_release, 1, null));
        } catch (Exception e) {
            UtilsKt.log(AdaptyLogLevel.ERROR, new MediaDownloader$download$4(url, e));
            return AbstractC13426uh0.m34972o(e);
        }
    }
}
