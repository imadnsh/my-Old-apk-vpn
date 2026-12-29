package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8978Ga2;
import p000.C11037g02;
import p000.C7507k0;
import p000.C7647m;
import p000.Ti2;
import p000.W31;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;)V", "LTi2;", "invoke", "()V", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "LW31;", "", "isCollecting", "LW31;", "", "_appSetIdFlow", "getAppSetId", "()Ljava/lang/String;", "appSetId", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidAppSetIdDataSource {
    private final W31 _appSetIdFlow;
    private final ApplicationContextProvider contextProvider;
    private final W31 isCollecting;

    public AndroidAppSetIdDataSource(ApplicationContextProvider applicationContextProvider) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        this.contextProvider = applicationContextProvider;
        this.isCollecting = AbstractC8978Ga2.m2690d(Boolean.FALSE);
        this._appSetIdFlow = AbstractC8978Ga2.m2690d(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invoke$lambda$1(AndroidAppSetIdDataSource androidAppSetIdDataSource, AppSetIdInfo appSetIdInfo) {
        String id = appSetIdInfo.getId();
        AbstractC10379bz0.m10864p(id, "getId(...)");
        C11037g02 c11037g02 = (C11037g02) androidAppSetIdDataSource._appSetIdFlow;
        c11037g02.getClass();
        c11037g02.m29682k(null, id);
        return Ti2.f14964a;
    }

    public final String getAppSetId() {
        return (String) ((C11037g02) this._appSetIdFlow).getValue();
    }

    public final void invoke() {
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        W31 w31 = this.isCollecting;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        try {
            AbstractC10379bz0.m10862n(AppSet.getClient(applicationContext).getAppSetIdInfo().addOnSuccessListener(new C7647m(new C7507k0(this, 7), 2)));
        } catch (Throwable unused) {
        }
    }
}
