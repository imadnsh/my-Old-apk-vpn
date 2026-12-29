package com.ironsource.adapters.ironsource.nativeAd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.C3618S8;
import com.ironsource.C3636T8;
import com.ironsource.C3690W8;
import com.ironsource.InterfaceC3672V8;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdOptionsPosition;
import com.ironsource.mediationsdk.adunit.adapter.utility.NativeAdProperties;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.mediation.C5329R;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class IronSourceNativeAdViewBinder extends AdapterNativeAdViewBinder {
    private final InterfaceC3672V8 nativeAd;
    private final NativeAdProperties nativeAdProperties;
    private C3618S8 networkNativeAdView;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdOptionsPosition.values().length];
            try {
                iArr[AdOptionsPosition.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdOptionsPosition.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdOptionsPosition.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdOptionsPosition.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public IronSourceNativeAdViewBinder(InterfaceC3672V8 interfaceC3672V8, NativeAdProperties nativeAdProperties) {
        AbstractC10379bz0.m10865q(interfaceC3672V8, "nativeAd");
        AbstractC10379bz0.m10865q(nativeAdProperties, "nativeAdProperties");
        this.nativeAd = interfaceC3672V8;
        this.nativeAdProperties = nativeAdProperties;
    }

    @SuppressLint({"RtlHardcoded"})
    private final FrameLayout.LayoutParams getPrivacyIconLayoutParams() {
        int i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.nativeAdProperties.getAdOptionsPosition().ordinal()];
        if (i2 == 1) {
            i = 51;
        } else if (i2 == 2) {
            i = 53;
        } else if (i2 == 3) {
            i = 83;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = 85;
        }
        layoutParams.gravity = i;
        return layoutParams;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinderInterface
    public void setNativeAdView(View view) {
        if (view == null) {
            IronLog.INTERNAL.error("nativeAdView is null");
            return;
        }
        if (this.nativeAd.mo19468c() == null) {
            IronLog.INTERNAL.error("nativeAd.adData is null");
            return;
        }
        LevelPlayMediaView mediaView = getNativeAdViewHolder().getMediaView();
        if (mediaView != null) {
            C3636T8 mo19468c = this.nativeAd.mo19468c();
            AbstractC10379bz0.m10862n(mo19468c);
            WebView m19694l = mo19468c.m19694l();
            if (m19694l != null) {
                mediaView.addView(m19694l, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        C3636T8 mo19468c2 = this.nativeAd.mo19468c();
        AbstractC10379bz0.m10862n(mo19468c2);
        View m19695m = mo19468c2.m19695m();
        m19695m.setId(C5329R.id.privacy_icon_button);
        m19695m.setLayoutParams(getPrivacyIconLayoutParams());
        Context context = view.getContext();
        AbstractC10379bz0.m10862n(context);
        C3618S8 c3618s8 = new C3618S8(context);
        c3618s8.addView(view);
        c3618s8.addView(m19695m);
        this.networkNativeAdView = c3618s8;
        C3618S8 networkNativeAdView = getNetworkNativeAdView();
        AbstractC10379bz0.m10862n(networkNativeAdView);
        this.nativeAd.mo19466a(new C3690W8(networkNativeAdView, getNativeAdViewHolder().getTitleView(), getNativeAdViewHolder().getAdvertiserView(), getNativeAdViewHolder().getIconView(), getNativeAdViewHolder().getBodyView(), getNativeAdViewHolder().getMediaView(), getNativeAdViewHolder().getCallToActionView(), m19695m));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinderInterface
    public C3618S8 getNetworkNativeAdView() {
        return this.networkNativeAdView;
    }
}
