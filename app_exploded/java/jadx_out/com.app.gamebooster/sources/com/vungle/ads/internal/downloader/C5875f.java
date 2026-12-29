package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.PathProvider;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.downloader.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5875f {

    /* renamed from: a */
    public static final C5875f f41652a = new C5875f();

    /* renamed from: b */
    public static volatile OkHttpClient f41653b;

    /* renamed from: a */
    public final synchronized OkHttpClient m27653a(PathProvider pathProvider) {
        OkHttpClient okHttpClient;
        try {
            AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
            okHttpClient = f41653b;
            if (okHttpClient == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                OkHttpClient.Builder followSslRedirects = builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).cache(null).followRedirects(true).followSslRedirects(true);
                ConfigManager.INSTANCE.getClass();
                long m27595g = ConfigManager.m27595g();
                int m27594f = ConfigManager.m27594f();
                String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
                AbstractC10379bz0.m10864p(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
                long min = Math.min(m27595g, (PathProvider.m28490a(absolutePath) * m27594f) / 100);
                if (min > 0) {
                    followSslRedirects.cache(new Cache(pathProvider.getCleverCacheDir(), min));
                } else {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28589c("AssetDownloader", "cache disk capacity size <=0, no clever cache active.");
                }
                okHttpClient = followSslRedirects.build();
                f41653b = okHttpClient;
            }
        } catch (Throwable th) {
            throw th;
        }
        return okHttpClient;
    }
}
