package com.vungle.ads;

import com.iab.omid.library.vungle.AbstractC3234d;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/vungle/ads/AdMarkupJsonError;", "Lcom/vungle/ads/VungleError;", "message", "", "(Ljava/lang/String;)V", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdMarkupJsonError extends VungleError {
    public AdMarkupJsonError(String str) {
        super(Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD, AbstractC3234d.m17210a("Unable to decode payload into BidPayload object. Error: ", str), null);
    }
}
