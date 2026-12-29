package p000;

import android.view.View;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.ironsource.C3667V3;
import com.ironsource.C5218ob;
import com.ironsource.C5413x0;
import com.ironsource.sdk.controller.C5328v;
import com.vungle.ads.internal.network.C6172q;
import com.vungle.ads.internal.network.C6173r;
import io.sentry.android.replay.viewhierarchy.AbstractC7112g;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class G20 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f4739a;

    /* renamed from: b */
    public final /* synthetic */ boolean f4740b;

    /* renamed from: c */
    public final /* synthetic */ Object f4741c;

    /* renamed from: d */
    public final /* synthetic */ Object f4742d;

    /* renamed from: e */
    public final /* synthetic */ Object f4743e;

    public /* synthetic */ G20(C5328v.s sVar, boolean z, String str, String str2) {
        this.f4739a = 4;
        this.f4741c = sVar;
        this.f4740b = z;
        this.f4742d = str;
        this.f4743e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4739a) {
            case 0:
                ((EventServiceImpl) this.f4741c).m14204a((String) this.f4742d, (Map) this.f4743e, this.f4740b);
                return;
            case 1:
                C0834MR c0834mr = (C0834MR) this.f4741c;
                try {
                    c0834mr.m4724d((View) this.f4742d, (AbstractC7112g) this.f4743e, !this.f4740b);
                    return;
                } finally {
                    c0834mr.m4729j();
                }
            case 2:
                C5218ob.a.m23305a((C5413x0) this.f4741c, (String) this.f4742d, (C3667V3) this.f4743e, this.f4740b);
                return;
            case 3:
                C6173r.m28157a((C6173r) this.f4741c, (C6172q) this.f4743e, (String) this.f4742d, this.f4740b);
                return;
            case 4:
                ((C5328v.s) this.f4741c).m24118a(this.f4740b, (String) this.f4742d, (String) this.f4743e);
                return;
            case 5:
                AbstractC2850x2.m15571a(this.f4740b, (MaxAdExpirationListener) this.f4741c, (MaxAd) this.f4742d, (MaxAd) this.f4743e);
                return;
            case 6:
                AbstractC2850x2.m15574a(this.f4740b, (MaxAdListener) this.f4741c, (MaxAd) this.f4742d, (MaxReward) this.f4743e);
                return;
            case 7:
                AbstractC2850x2.m15580a(this.f4740b, (MaxNativeAdListener) this.f4741c, (String) this.f4742d, (MaxError) this.f4743e);
                return;
            case 8:
                AbstractC2850x2.m15573a(this.f4740b, (MaxAdListener) this.f4741c, (MaxAd) this.f4742d, (MaxError) this.f4743e);
                return;
            case 9:
                AbstractC2850x2.m15579a(this.f4740b, (MaxNativeAdListener) this.f4741c, (MaxNativeAdView) this.f4742d, (MaxAd) this.f4743e);
                return;
            default:
                AbstractC2850x2.m15575a(this.f4740b, (MaxAdListener) this.f4741c, (String) this.f4742d, (MaxError) this.f4743e);
                return;
        }
    }

    public /* synthetic */ G20(C6173r c6173r, C6172q c6172q, String str, boolean z) {
        this.f4739a = 3;
        this.f4741c = c6173r;
        this.f4743e = c6172q;
        this.f4742d = str;
        this.f4740b = z;
    }

    public /* synthetic */ G20(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.f4739a = i;
        this.f4741c = obj;
        this.f4742d = obj2;
        this.f4743e = obj3;
        this.f4740b = z;
    }

    public /* synthetic */ G20(boolean z, Object obj, Object obj2, Object obj3, int i) {
        this.f4739a = i;
        this.f4740b = z;
        this.f4741c = obj;
        this.f4742d = obj2;
        this.f4743e = obj3;
    }
}
