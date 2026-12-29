package p000;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2739r2;
import com.applovin.impl.C2748s1;
import com.applovin.sdk.AppLovinAd;
import com.ironsource.C5218ob;
import com.ironsource.C5239pd;
import com.ironsource.InterfaceC4946d1;
import com.unity3d.mediation.rewarded.LevelPlayReward;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Yz2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18946a;

    /* renamed from: b */
    public final /* synthetic */ Object f18947b;

    /* renamed from: c */
    public final /* synthetic */ Object f18948c;

    /* renamed from: d */
    public final /* synthetic */ Object f18949d;

    /* renamed from: e */
    public final /* synthetic */ Object f18950e;

    public /* synthetic */ Yz2(C2748s1 c2748s1, String str, String str2, Throwable th) {
        this.f18946a = 3;
        this.f18948c = c2748s1;
        this.f18947b = str;
        this.f18950e = str2;
        this.f18949d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18946a) {
            case 0:
                ((C2612j) this.f18948c).m12673a((C2612j.b) this.f18949d, (String) this.f18947b, (String) this.f18950e);
                break;
            case 1:
                C5218ob.m23257a((C5239pd) this.f18948c, (LevelPlayReward) this.f18949d, (String) this.f18947b, (InterfaceC4946d1) this.f18950e);
                break;
            case 2:
                ((C2739r2) this.f18948c).m13943a((ViewGroup) this.f18949d, (Activity) this.f18947b, (AppLovinFullscreenAdViewObserver) this.f18950e);
                break;
            case 3:
                ((C2748s1) this.f18948c).m14049a((String) this.f18947b, (String) this.f18950e, (Throwable) this.f18949d);
                break;
            default:
                AbstractC2850x2.m15582b((AppLovinAdViewEventListener) this.f18948c, (AppLovinAd) this.f18949d, (AppLovinAdView) this.f18947b, (AppLovinAdViewDisplayErrorCode) this.f18950e);
                break;
        }
    }

    public /* synthetic */ Yz2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f18946a = i;
        this.f18948c = obj;
        this.f18949d = obj2;
        this.f18947b = obj3;
        this.f18950e = obj4;
    }
}
