package com.adapty.p007ui.internal.cache;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/MediaSaver;", "", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "cacheFileManager", "<init>", "(Lcom/adapty/ui/internal/cache/CacheFileManager;)V", "Ljava/io/InputStream;", "inputStream", "Ljava/io/File;", "outputFile", "LTi2;", "copyStreamToFile", "(Ljava/io/InputStream;Ljava/io/File;)V", "", "url", "Ljava/net/HttpURLConnection;", "connection", "LjI1;", "save-gIAlu-s", "(Ljava/lang/String;Ljava/net/HttpURLConnection;)Ljava/lang/Object;", "save", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MediaSaver {
    private final CacheFileManager cacheFileManager;

    public MediaSaver(CacheFileManager cacheFileManager) {
        AbstractC10379bz0.m10865q(cacheFileManager, "cacheFileManager");
        this.cacheFileManager = cacheFileManager;
    }

    private final void copyStreamToFile(InputStream inputStream, File outputFile) {
        try {
            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(outputFile), outputFile);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read < 0) {
                        m31041k.flush();
                        m31041k.close();
                        inputStream.close();
                        return;
                    }
                    m31041k.write(bArr, 0, read);
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: save-gIAlu-s, reason: not valid java name */
    public final Object m36463savegIAlus(String url, HttpURLConnection connection) {
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(connection, "connection");
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        UtilsKt.log(adaptyLogLevel, new MediaSaver$save$1(url));
        try {
            File file = this.cacheFileManager.getFile(url, true);
            InputStream inputStream = connection.getInputStream();
            AbstractC10379bz0.m10864p(inputStream, "connection.inputStream");
            copyStreamToFile(inputStream, file);
            File file$default = CacheFileManager.getFile$default(this.cacheFileManager, url, false, 2, null);
            if (file.exists()) {
                file.renameTo(file$default);
            }
            UtilsKt.log(adaptyLogLevel, new MediaSaver$save$2(url));
            return file$default;
        } catch (Throwable th) {
            try {
                UtilsKt.log(AdaptyLogLevel.ERROR, new MediaSaver$save$3(url, th));
                return AbstractC13426uh0.m34972o(th);
            } finally {
                connection.disconnect();
            }
        }
    }
}
