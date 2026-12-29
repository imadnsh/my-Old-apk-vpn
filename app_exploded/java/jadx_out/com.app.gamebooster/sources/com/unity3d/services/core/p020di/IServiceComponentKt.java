package com.unity3d.services.core.p020di;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a:\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/unity3d/services/core/di/IServiceComponent;", "", "named", "get", "(Lcom/unity3d/services/core/di/IServiceComponent;Ljava/lang/String;)Ljava/lang/Object;", "LOM0;", C5126m4.a.f35779t, "Lkotlin/Lazy;", "inject", "(Lcom/unity3d/services/core/di/IServiceComponent;Ljava/lang/String;LOM0;)Lkotlin/Lazy;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class IServiceComponentKt {
    public static final <T> T get(IServiceComponent iServiceComponent, String str) {
        AbstractC10379bz0.m10865q(iServiceComponent, "<this>");
        AbstractC10379bz0.m10865q(str, "named");
        iServiceComponent.getServiceProvider().getRegistry();
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Object get$default(IServiceComponent iServiceComponent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        AbstractC10379bz0.m10865q(iServiceComponent, "<this>");
        AbstractC10379bz0.m10865q(str, "named");
        iServiceComponent.getServiceProvider().getRegistry();
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static final <T> Lazy inject(IServiceComponent iServiceComponent, String str, OM0 om0) {
        AbstractC10379bz0.m10865q(iServiceComponent, "<this>");
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10865q(om0, C5126m4.a.f35779t);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Lazy inject$default(IServiceComponent iServiceComponent, String str, OM0 om0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            om0 = OM0.f10863c;
        }
        AbstractC10379bz0.m10865q(iServiceComponent, "<this>");
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10865q(om0, C5126m4.a.f35779t);
        AbstractC10379bz0.m10849c0();
        throw null;
    }
}
