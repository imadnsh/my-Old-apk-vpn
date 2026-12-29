package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import com.ironsource.C3597R5;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.C1082QD;
import p000.C11411iI1;
import p000.C13157t00;
import p000.C1399V7;
import p000.GV0;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource;", "Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "bootConfig", "", "", "getBootConfig", "()Ljava/util/Map;", "bootConfig$delegate", "Lkotlin/Lazy;", "getValue", "key", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidUnityBootConfigDataSource implements UnityBootConfigDataSource {

    @Deprecated
    public static final String BOOT_CONFIG_PATH = "bin/Data/boot.config";
    private static final Companion Companion = new Companion(null);

    /* renamed from: bootConfig$delegate, reason: from kotlin metadata */
    private final Lazy bootConfig;
    private final ApplicationContextProvider contextProvider;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidUnityBootConfigDataSource$Companion;", "", "<init>", "()V", "BOOT_CONFIG_PATH", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidUnityBootConfigDataSource(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.bootConfig = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new C1399V7(this, 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map bootConfig_delegate$lambda$3(AndroidUnityBootConfigDataSource androidUnityBootConfigDataSource) {
        AssetManager assets;
        Context applicationContext = androidUnityBootConfigDataSource.contextProvider.getApplicationContext();
        if (applicationContext != null && (assets = applicationContext.getAssets()) != null) {
            try {
                InputStream open = assets.open(BOOT_CONFIG_PATH);
                try {
                    GV0 gv0 = new GV0();
                    AbstractC10379bz0.m10862n(open);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, AbstractC6595fw.f45310a), 8192);
                    try {
                        Iterator it = ((C1082QD) Uv2.m7482Q(bufferedReader)).iterator();
                        while (it.hasNext()) {
                            bootConfig_delegate$lambda$3$lambda$2$lambda$1$lambda$0(gv0, (String) it.next());
                        }
                        bufferedReader.close();
                        GV0 m2639b = gv0.m2639b();
                        open.close();
                        return m2639b;
                    } finally {
                    }
                } finally {
                }
            } catch (FileNotFoundException unused) {
            }
        }
        return C13157t00.f57499a;
    }

    private static final Ti2 bootConfig_delegate$lambda$3$lambda$2$lambda$1$lambda$0(Map map, String str) {
        AbstractC10379bz0.m10865q(str, "line");
        int m35596H0 = AbstractC13814x12.m35596H0(str, C3597R5.f29677U, 0, 6);
        if (m35596H0 >= 0) {
            String substring = str.substring(0, m35596H0);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            String substring2 = str.substring(m35596H0 + 1);
            AbstractC10379bz0.m10864p(substring2, "substring(...)");
            map.put(substring, substring2);
        }
        return Ti2.f14964a;
    }

    private final Map<String, String> getBootConfig() {
        return (Map) this.bootConfig.getValue();
    }

    @Override // com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource
    public String getValue(String key) {
        Object m34972o;
        AbstractC10379bz0.m10865q(key, "key");
        try {
            m34972o = (String) getBootConfig().get(key);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (String) m34972o;
    }
}
