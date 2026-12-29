package com.unity3d.services.core.properties;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lkotlin/Function0;", "initializer", "Lkotlin/Lazy;", "lazyOnceContextSet", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lte0;)Lkotlin/Lazy;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ApplicationContextProviderKt {
    public static final <T> Lazy lazyOnceContextSet(ApplicationContextProvider applicationContextProvider, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "<this>");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        return new ContextGatedLazy(applicationContextProvider, interfaceC13254te0);
    }
}
