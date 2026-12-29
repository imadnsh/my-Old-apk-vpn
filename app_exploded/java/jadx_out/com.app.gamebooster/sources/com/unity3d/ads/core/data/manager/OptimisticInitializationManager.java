package com.unity3d.ads.core.data.manager;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/data/manager/OptimisticInitializationManager;", "", "", "tryOptimisticCompletion", "(LyF;)Ljava/lang/Object;", "success", "LTi2;", "onInitializationFinished", "(Z)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface OptimisticInitializationManager {
    void onInitializationFinished(boolean success);

    Object tryOptimisticCompletion(InterfaceC8489yF interfaceC8489yF);
}
