package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H¦B¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/OpenUrlWithFlags;", "", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "", "url", "", "Lcom/unity3d/ads/core/domain/LaunchFlag;", HandleInvocationsFromAdViewer.KEY_FLAGS, "", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/util/List;LyF;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface OpenUrlWithFlags {
    Object invoke(AdObject adObject, String str, List<LaunchFlag> list, InterfaceC8489yF interfaceC8489yF);
}
