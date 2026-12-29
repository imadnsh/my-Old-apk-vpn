package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C1399V7;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidGoogleAppIdDataSource;", "Lcom/unity3d/ads/core/data/datasource/GoogleAppIdDataSource;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "googleAppId", "", "getGoogleAppId", "()Ljava/lang/String;", "googleAppId$delegate", "Lkotlin/Lazy;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidGoogleAppIdDataSource implements GoogleAppIdDataSource {
    public static final String GOOGLE_APP_ID_RESOURCE_NAME = "google_app_id";
    private final ApplicationContextProvider contextProvider;

    /* renamed from: googleAppId$delegate, reason: from kotlin metadata */
    private final Lazy googleAppId;

    public AndroidGoogleAppIdDataSource(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.googleAppId = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new C1399V7(this, 11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String googleAppId_delegate$lambda$3(AndroidGoogleAppIdDataSource androidGoogleAppIdDataSource) {
        Object m34972o;
        Context applicationContext = androidGoogleAppIdDataSource.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        try {
            int identifier = applicationContext.getResources().getIdentifier(GOOGLE_APP_ID_RESOURCE_NAME, "string", applicationContext.getPackageName());
            Integer valueOf = Integer.valueOf(identifier);
            if (identifier == 0) {
                valueOf = null;
            }
            m34972o = valueOf != null ? applicationContext.getString(valueOf.intValue()) : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (String) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    @Override // com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource
    public String getGoogleAppId() {
        return (String) this.googleAppId.getValue();
    }
}
