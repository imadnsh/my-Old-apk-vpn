package com.applovin.impl.mediation.ads;

import android.content.Context;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2595h2;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxRewardedAdImpl extends MaxFullscreenAdImpl {

    /* renamed from: com.applovin.impl.mediation.ads.MaxRewardedAdImpl$b */
    public class C2670b extends MaxFullscreenAdImpl.C2663b implements MaxRewardedAdListener {
        private C2670b() {
            super();
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.C2663b, com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            MaxRewardedAdImpl.this.m13250a((C2586g3) maxAd, maxError);
            super.onAdDisplayFailed(maxAd, maxError);
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.C2663b, com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            MaxRewardedAdImpl.this.m13250a((C2586g3) maxAd, (MaxError) null);
            super.onAdHidden(maxAd);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            C2803p c2803p = MaxRewardedAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxRewardedAdImpl maxRewardedAdImpl = MaxRewardedAdImpl.this;
                C2803p c2803p2 = maxRewardedAdImpl.logger;
                String str = maxRewardedAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxRewardedAdListener.onUserRewarded(ad=");
                sb.append(maxAd);
                sb.append(", reward=");
                sb.append(maxReward);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxRewardedAdImpl.this.adListener, c2803p2, str);
            }
            AbstractC2850x2.m15545a(MaxRewardedAdImpl.this.adListener, maxAd, maxReward, true);
        }
    }

    public MaxRewardedAdImpl(String str, MaxAdFormat maxAdFormat, MaxFullscreenAdImpl.InterfaceC2662a interfaceC2662a, String str2, C2782l c2782l, Context context) {
        super(str, maxAdFormat, interfaceC2662a, str2, c2782l, context);
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl
    public MaxFullscreenAdImpl.C2663b createAdListenerWrapper() {
        return new C2670b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13250a(C2586g3 c2586g3, MaxError maxError) {
        if (c2586g3.m12360w0().get() || !c2586g3.m12362y0().compareAndSet(false, true)) {
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "User not rewarded for ad: " + c2586g3 + " with error: " + maxError);
        }
        this.sdk.m14637R().m12093a(C2595h2.f24235A0, c2586g3, maxError);
    }
}
