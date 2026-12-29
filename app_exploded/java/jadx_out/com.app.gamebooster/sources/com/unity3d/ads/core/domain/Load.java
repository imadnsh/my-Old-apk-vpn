package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8264us;
import p000.C8002r5;
import p000.C8834Dj0;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JP\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH¦B¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/Load;", "", "Landroid/content/Context;", "context", "", "placement", "Lus;", "opportunityId", "LDj0;", "headerBiddingAdMarkup", "Lr5;", "bannerSize", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/core/domain/LoadContext;", "loadContext", "Lcom/unity3d/ads/core/data/model/LoadResult;", "invoke", "(Landroid/content/Context;Ljava/lang/String;Lus;LDj0;Lr5;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/LoadContext;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface Load {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static /* synthetic */ Object invoke$default(Load load, Context context, String str, AbstractC8264us abstractC8264us, C8834Dj0 c8834Dj0, C8002r5 c8002r5, UnityAdsLoadOptions unityAdsLoadOptions, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
            }
            if ((i & 16) != 0) {
                c8002r5 = null;
            }
            if ((i & 64) != 0) {
                loadContext = null;
            }
            return load.invoke(context, str, abstractC8264us, c8834Dj0, c8002r5, unityAdsLoadOptions, loadContext, interfaceC8489yF);
        }
    }

    Object invoke(Context context, String str, AbstractC8264us abstractC8264us, C8834Dj0 c8834Dj0, C8002r5 c8002r5, UnityAdsLoadOptions unityAdsLoadOptions, LoadContext loadContext, InterfaceC8489yF interfaceC8489yF);
}
