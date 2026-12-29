package p000;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.AbstractC2532b;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2755s8;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2598h5;
import com.applovin.impl.C2608i5;
import com.applovin.impl.C2735q8;
import com.applovin.impl.C2825u5;
import com.applovin.impl.C2852x4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2802o;
import com.applovin.impl.sdk.network.C2801e;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.ironsource.C4955da;
import com.ironsource.C5090k9;
import com.ironsource.C5191n3;
import com.ironsource.C5216o9;
import com.ironsource.C5218ob;
import com.ironsource.C5239pd;
import com.ironsource.C5267r3;
import com.ironsource.C5402w8;
import com.ironsource.C5419x6;
import com.ironsource.C5433y2;
import com.ironsource.C5443yc;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.sdk.controller.C5328v;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.vungle.ads.internal.C5973j1;
import com.vungle.ads.internal.C6379x2;
import com.vungle.ads.internal.util.C6359r;
import com.vungle.ads.internal.util.C6362u;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: iA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC11393iA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46967a;

    /* renamed from: b */
    public final /* synthetic */ Object f46968b;

    /* renamed from: c */
    public final /* synthetic */ Object f46969c;

    /* renamed from: d */
    public final /* synthetic */ Object f46970d;

    public /* synthetic */ RunnableC11393iA2(Object obj, Object obj2, Object obj3, int i) {
        this.f46967a = i;
        this.f46968b = obj;
        this.f46969c = obj2;
        this.f46970d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46967a) {
            case 0:
                C5090k9.m22192a((C5090k9) this.f46968b, (String) this.f46969c, (LevelPlayImpressionDataListener) this.f46970d);
                break;
            case 1:
                C5191n3.a.m23095a((C5191n3) this.f46968b, (View) this.f46969c, (View) this.f46970d);
                break;
            case 2:
                ((C2802o) this.f46968b).m15019a((Long) this.f46969c, this.f46970d);
                break;
            case 3:
                C5218ob.m23245a((Activity) this.f46968b, (C5218ob) this.f46970d, (String) this.f46969c);
                break;
            case 4:
                C5218ob.m23254a((C5218ob) this.f46968b, (C12235nN0) this.f46969c, (C12400oN0) this.f46970d);
                break;
            case 5:
                C5218ob.m23256a((C5239pd) this.f46968b, (LevelPlayReward) this.f46970d, (String) this.f46969c);
                break;
            case 6:
                C5218ob.m23251a((C5218ob) this.f46968b, (LevelPlayReward) this.f46969c, (C12400oN0) this.f46970d);
                break;
            case 7:
                AbstractC2734q7.m13866a((C2782l) this.f46968b, (String) this.f46969c, (AbstractC2770b) this.f46970d);
                break;
            case 8:
                ((C2735q8) this.f46968b).m13889b((C2801e) this.f46969c, (AppLovinPostbackListener) this.f46970d);
                break;
            case 9:
                C6359r.m28553a((String) this.f46969c, (C6362u) this.f46968b, (Function1) this.f46970d);
                break;
            case 10:
                C5267r3.m23536a((C5267r3) this.f46968b, (C4955da) this.f46969c, (C5402w8) this.f46970d);
                break;
            case 11:
                AbstractC2755s8.m14140a((WebView) this.f46968b, (String) this.f46969c, (C2852x4) this.f46970d);
                break;
            case 12:
                ((C2825u5) this.f46968b).m15291b((C2608i5) this.f46969c, (C2598h5.a) this.f46970d);
                break;
            case 13:
                ((C5328v) this.f46968b).m23964a((Context) this.f46969c, (CountDownLatch) this.f46970d);
                break;
            case 14:
                C6379x2.m28601a((C6379x2) this.f46968b, (Context) this.f46970d, (String) this.f46969c);
                break;
            case 15:
                AbstractC2850x2.m15553a((MaxAdReviewListener) this.f46968b, (String) this.f46969c, (MaxAd) this.f46970d);
                break;
            case 16:
                ((C2852x4) this.f46968b).m15666b((Executor) this.f46969c, (C2852x4.b) this.f46970d);
                break;
            case 17:
                C5419x6.m24674a((Throwable) this.f46968b, (YE1) this.f46969c, (C5419x6) this.f46970d);
                break;
            case 18:
                ((AbstractC2858y1) this.f46968b).m15708a((AbstractC2532b) this.f46969c, (C2852x4) this.f46970d);
                break;
            case 19:
                C5433y2.m24722a((C5433y2) this.f46968b, (ImpressionDataListener) this.f46969c, (C5216o9) this.f46970d);
                break;
            default:
                C5443yc.m24838a((C5443yc) this.f46968b, (AdapterNativeAdData) this.f46969c, (AdapterNativeAdViewBinder) this.f46970d);
                break;
        }
    }

    public /* synthetic */ RunnableC11393iA2(Object obj, String str, int i, Object obj2) {
        this.f46967a = i;
        this.f46968b = obj;
        this.f46970d = obj2;
        this.f46969c = str;
    }

    public /* synthetic */ RunnableC11393iA2(String str, C6362u c6362u, C5973j1 c5973j1) {
        this.f46967a = 9;
        this.f46969c = str;
        this.f46968b = c6362u;
        this.f46970d = c5973j1;
    }
}
