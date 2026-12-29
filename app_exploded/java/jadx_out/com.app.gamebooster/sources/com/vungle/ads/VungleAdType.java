package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m32050d2 = {"Lcom/vungle/ads/VungleAdType;", "", "adapterAdFormat", "", "getAdapterAdFormat", "()Ljava/lang/String;", "setAdapterAdFormat", "(Ljava/lang/String;)V", "mediationPartnerName", "getMediationPartnerName", "setMediationPartnerName", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface VungleAdType {
    String getAdapterAdFormat();

    String getMediationPartnerName();

    void setAdapterAdFormat(String str);

    void setMediationPartnerName(String str);
}
