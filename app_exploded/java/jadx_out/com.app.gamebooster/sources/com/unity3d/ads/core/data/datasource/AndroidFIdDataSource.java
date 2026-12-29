package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.unity3d.services.core.fid.FIdBridge;
import com.unity3d.services.core.fid.FIdStaticBridge;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.C12505p00;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidFIdDataSource;", "Lcom/unity3d/ads/core/data/datasource/FIdDataSource;", "contextProvider", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "bridge", "Lcom/unity3d/services/core/fid/FIdStaticBridge;", "invoke", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidFIdDataSource implements FIdDataSource {
    private FIdStaticBridge bridge;
    private final ApplicationContextProvider contextProvider;

    public AndroidFIdDataSource(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.bridge = new FIdStaticBridge();
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdDataSource
    public String invoke() {
        FIdBridge fIdStaticBridge;
        Task<String> appInstanceId;
        try {
            FIdStaticBridge fIdStaticBridge2 = this.bridge;
            Context applicationContext = this.contextProvider.getApplicationContext();
            if (applicationContext != null && (fIdStaticBridge = fIdStaticBridge2.getInstance(applicationContext)) != null && (appInstanceId = fIdStaticBridge.getAppInstanceId()) != null) {
                return (String) AbstractC13263th0.m34699T(C12505p00.f54523a, new AndroidFIdDataSource$invoke$1$1(appInstanceId, null));
            }
            return null;
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
            return null;
        }
    }
}
