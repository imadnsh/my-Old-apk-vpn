package com.unity3d.ads.core.domain;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/SendWebViewClientErrorDiagnostics;", "", "", "Lcom/unity3d/ads/adplayer/model/WebViewClientError;", BackendInternalErrorDeserializer.ERRORS, "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "LTi2;", "invoke", "(Ljava/util/List;Lcom/unity3d/ads/core/data/model/AdObject;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface SendWebViewClientErrorDiagnostics {
    void invoke(List<WebViewClientError> errors, AdObject adObject);
}
