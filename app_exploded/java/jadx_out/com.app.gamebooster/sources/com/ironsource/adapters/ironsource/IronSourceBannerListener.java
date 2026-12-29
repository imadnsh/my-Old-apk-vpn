package com.ironsource.adapters.ironsource;

import android.widget.FrameLayout;
import com.ironsource.C4955da;
import com.ironsource.C5364u8;
import com.ironsource.C5402w8;
import com.ironsource.InterfaceC4977ed;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class IronSourceBannerListener implements InterfaceC4977ed {
    private WeakReference<IronSourceAdapter> mAdapter;
    private final String mDemandSourceName;
    private final BannerSmashListener mListener;

    public IronSourceBannerListener(IronSourceAdapter ironSourceAdapter, BannerSmashListener bannerSmashListener, String str) {
        this.mDemandSourceName = str;
        this.mListener = bannerSmashListener;
        this.mAdapter = new WeakReference<>(ironSourceAdapter);
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerClick() {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        this.mListener.onBannerAdClicked();
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerInitFailed(String str) {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerInitSuccess() {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerLoadFail(String str) {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        this.mListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("load failed - error = " + str));
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerLoadSuccess(C4955da c4955da, C5402w8 c5402w8) {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        if (this.mAdapter.get() != null) {
            if (c5402w8 == null) {
                this.mListener.onBannerAdLoadFailed(ErrorBuilder.adContainerIsNull(this.mAdapter.get().getProviderName()));
                return;
            }
            ConcurrentHashMap<String, ArrayList<C4955da>> concurrentHashMap = this.mAdapter.get().mDemandSourceToBnAd;
            if (concurrentHashMap.get(this.mDemandSourceName) == null) {
                concurrentHashMap.put(this.mDemandSourceName, new ArrayList<>());
            }
            concurrentHashMap.get(this.mDemandSourceName).add(c4955da);
            C5364u8 size = c5402w8.getSize();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size.m24372c(), size.m24370a());
            layoutParams.gravity = 17;
            this.mListener.onBannerAdLoaded(c5402w8, layoutParams);
        }
    }

    @Override // com.ironsource.InterfaceC4977ed
    public void onBannerShowSuccess() {
        AbstractC8432xM.m35735u(new StringBuilder(), this.mDemandSourceName, " onBannerShowSuccess", IronLog.ADAPTER_CALLBACK);
        BannerSmashListener bannerSmashListener = this.mListener;
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerAdShown();
        }
    }
}
