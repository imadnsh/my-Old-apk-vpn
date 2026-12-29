package com.unity3d.ads.core.configuration;

import android.content.Context;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/configuration/AndroidManifestStringPropertyReader;", "", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "getPropertyByName", "", "propertyName", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidManifestStringPropertyReader {
    private final ApplicationContextProvider contextProvider;

    public AndroidManifestStringPropertyReader(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
    }

    public final String getPropertyByName(String propertyName) {
        AbstractC10379bz0.m10865q(propertyName, "propertyName");
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext == null) {
                return null;
            }
            return applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData.getString(propertyName);
        } catch (Exception unused) {
            return null;
        }
    }
}
