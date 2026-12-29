package com.applovin.impl.mediation.nativeAds;

import android.view.View;
import com.applovin.impl.mediation.ads.C2672b;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxNativeAdImpl {
    private C2672b adViewTracker;
    private List<View> clickableViews;

    public C2672b getAdViewTracker() {
        return this.adViewTracker;
    }

    public List<View> getClickableViews() {
        return this.clickableViews;
    }

    public void setAdViewTracker(C2672b c2672b) {
        this.adViewTracker = c2672b;
    }

    public void setClickableViews(List<View> list) {
        this.clickableViews = list;
    }
}
