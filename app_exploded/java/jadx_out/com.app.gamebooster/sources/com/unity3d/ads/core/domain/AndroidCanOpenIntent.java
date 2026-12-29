package com.unity3d.ads.core.domain;

import android.content.Context;
import androidx.media3.common.C1848C;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ=\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011H\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidCanOpenIntent;", "Lcom/unity3d/ads/core/domain/CanOpenIntent;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "intentCreation", "Lcom/unity3d/ads/core/domain/IntentCreation;", "logger", "Lcom/unity3d/ads/core/log/Logger;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;)V", "invoke", "", "url", "", "packageName", "action", HandleInvocationsFromAdViewer.KEY_EXTRAS, "", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidCanOpenIntent implements CanOpenIntent {
    private final ApplicationContextProvider contextProvider;
    private final IntentCreation intentCreation;
    private final Logger logger;

    public AndroidCanOpenIntent(ApplicationContextProvider applicationContextProvider, IntentCreation intentCreation, Logger logger) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(intentCreation, "intentCreation");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.contextProvider = applicationContextProvider;
        this.intentCreation = intentCreation;
        this.logger = logger;
    }

    @Override // com.unity3d.ads.core.domain.CanOpenIntent
    public boolean invoke(String url, String packageName, String action, Map<String, ? extends Object> extras) {
        Object m34972o;
        AbstractC10379bz0.m10865q(url, "url");
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            Logger.DefaultImpls.error$default(this.logger, "AndroidCanOpenIntent: ApplicationContext not initialized", null, 2, null);
            return false;
        }
        try {
            m34972o = Boolean.valueOf(applicationContext.getPackageManager().resolveActivity(this.intentCreation.invoke(url, packageName, action, extras), C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }
}
