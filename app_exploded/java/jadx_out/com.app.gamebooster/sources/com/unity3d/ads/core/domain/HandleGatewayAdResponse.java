package com.unity3d.ads.core.domain;

import android.content.Context;
import com.ironsource.C5115lf;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8264us;
import p000.C8145t5;
import p000.EnumC7472jT;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JT\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H¦B¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lus;", "opportunityId", "Lt5;", C5115lf.f35640n, "Landroid/content/Context;", "context", "", "placementId", "LjT;", "adType", "", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "Lcom/unity3d/ads/core/data/model/LoadResult;", "invoke", "(Lcom/unity3d/ads/UnityAdsLoadOptions;Lus;Lt5;Landroid/content/Context;Ljava/lang/String;LjT;ZLcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface HandleGatewayAdResponse {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(HandleGatewayAdResponse handleGatewayAdResponse, UnityAdsLoadOptions unityAdsLoadOptions, AbstractC8264us abstractC8264us, C8145t5 c8145t5, Context context, String str, EnumC7472jT enumC7472jT, boolean z, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
            if (obj == null) {
                return handleGatewayAdResponse.invoke(unityAdsLoadOptions, abstractC8264us, c8145t5, context, str, enumC7472jT, z, (i & 128) != 0 ? null : loadContext, interfaceC8489yF);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
    }

    Object invoke(UnityAdsLoadOptions unityAdsLoadOptions, AbstractC8264us abstractC8264us, C8145t5 c8145t5, Context context, String str, EnumC7472jT enumC7472jT, boolean z, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF);
}
