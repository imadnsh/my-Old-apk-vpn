package com.unity3d.ads.core.data.manager;

import com.ironsource.C3447Ig;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "", "", C3447Ig.f28626b, "(LyF;)Ljava/lang/Object;", "", "isConnected", "placementName", "isAdReady", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "LTi2;", "loadAd", "Ly90;", "Lcom/unity3d/ads/core/domain/offerwall/OfferwallEventData;", C5607h.f39748aj, "(Ljava/lang/String;)Ly90;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface OfferwallManager {
    Object getVersion(InterfaceC8489yF interfaceC8489yF);

    Object isAdReady(String str, InterfaceC8489yF interfaceC8489yF);

    Object isConnected(InterfaceC8489yF interfaceC8489yF);

    Object loadAd(String str, InterfaceC8489yF interfaceC8489yF);

    InterfaceC13999y90 showAd(String placementName);
}
