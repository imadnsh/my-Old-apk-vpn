package com.vungle.ads;

import com.vungle.ads.internal.util.C6362u;
import kotlin.Metadata;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, m32050d2 = {"vungle-ads_release"}, m32051k = 2, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VungleMediationLoggerKt {
    public static final C6362u access$getAdLogEntry(VungleAdType vungleAdType) {
        if (vungleAdType instanceof BaseAd) {
            return ((BaseAd) vungleAdType).getLogEntry();
        }
        if (vungleAdType instanceof VungleBannerView) {
            return ((VungleBannerView) vungleAdType).getLogEntry$vungle_ads_release();
        }
        return null;
    }
}
