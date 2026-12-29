package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.view.ViewGroup;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinFullscreenImmersiveActivity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.adview.activity.AppRestartDuringAdDetectionService;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.FA2;
import p000.HN0;
import p000.RunnableC0042Ae;
import p000.RunnableC8319vg;
import p000.Yz2;

/* renamed from: com.applovin.impl.r2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2739r2 implements AppLovinInterstitialAdDialog {

    /* renamed from: a */
    protected final C2782l f25368a;

    /* renamed from: b */
    private final WeakReference f25369b;

    /* renamed from: c */
    private final Map f25370c = AbstractC8432xM.m35727m();

    /* renamed from: d */
    private volatile AppLovinAdLoadListener f25371d;

    /* renamed from: e */
    private volatile AppLovinAdDisplayListener f25372e;

    /* renamed from: f */
    private volatile AppLovinAdVideoPlaybackListener f25373f;

    /* renamed from: g */
    private volatile AppLovinAdClickListener f25374g;

    /* renamed from: h */
    private volatile AbstractC2770b f25375h;

    /* renamed from: com.applovin.impl.r2$a */
    public class a implements AppLovinAdLoadListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            C2739r2.this.m13961b(appLovinAd);
            C2739r2.this.showAndRender(appLovinAd);
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i) {
            C2739r2.this.m13956b(i);
        }
    }

    public C2739r2(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        this.f25368a = appLovinSdk.m15979a();
        this.f25369b = new WeakReference(context);
    }

    /* renamed from: g */
    private long m13967g() {
        String str = this.f25368a.m14700p0().getExtraParameters().get("fullscreen_ad_display_delay_enabled");
        if (str == null || Boolean.parseBoolean(str)) {
            return Math.max(0L, ((Long) this.f25368a.m14652a(C2548c5.f23632a2)).longValue());
        }
        return 0L;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: h */
    public Map m13974h() {
        return this.f25370c;
    }

    /* renamed from: i */
    public boolean m13975i() {
        AbstractC2770b abstractC2770b = this.f25375h;
        if (abstractC2770b == null) {
            return false;
        }
        if (!((Boolean) this.f25368a.m14652a(C2548c5.f23613X6)).booleanValue()) {
            abstractC2770b.m14395s0();
        }
        abstractC2770b.setHasShown(false);
        AppLovinSdkUtils.runOnUiThread(true, new FA2(9, this, abstractC2770b));
        return true;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.f25374g = appLovinAdClickListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f25372e = appLovinAdDisplayListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f25371d = appLovinAdLoadListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f25373f = appLovinAdVideoPlaybackListener;
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void setExtraInfo(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        this.f25370c.put(str, obj);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void show() {
        m13952a(new a());
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd) {
        if (appLovinAd.getType() != AppLovinAdType.INCENTIVIZED) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
            CollectionUtils.putStringIfValid("source", "showInterstitialAd", m12719a);
            this.f25368a.m14683g().m12568d(C2595h2.f24244F, m12719a);
        }
        AppLovinAd m15147a = AbstractC2817t7.m15147a(appLovinAd, this.f25368a);
        Context m13964e = m13964e();
        String m13939a = m13939a(m15147a, appLovinAd, m13964e);
        if (StringUtils.isValidString(m13939a)) {
            m13953a("interstitialAdShowFailed", m13939a, appLovinAd);
            return;
        }
        AbstractC2770b abstractC2770b = (AbstractC2770b) m15147a;
        if (m13969a(abstractC2770b)) {
            return;
        }
        m13947a(abstractC2770b, m13964e);
    }

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }

    /* renamed from: e */
    private Context m13964e() {
        return (Context) this.f25369b.get();
    }

    /* renamed from: c */
    public AppLovinAdDisplayListener m13971c() {
        return this.f25372e;
    }

    /* renamed from: d */
    public AppLovinAdVideoPlaybackListener m13972d() {
        return this.f25373f;
    }

    /* renamed from: f */
    public AbstractC2770b m13973f() {
        return this.f25375h;
    }

    /* renamed from: b */
    public AppLovinAdClickListener m13970b() {
        return this.f25374g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13959b(AbstractC2770b abstractC2770b) {
        if (((Boolean) this.f25368a.m14652a(C2548c5.f23613X6)).booleanValue()) {
            if (AppRestartDuringAdDetectionService.m11713a()) {
                this.f25368a.m14716x0().m14007a(C2595h2.f24329p);
                return;
            }
            abstractC2770b.m14395s0();
        }
        this.f25368a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25368a.m14635Q().m15050a("InterstitialAdDialogWrapper", "Re-showing the current ad after app launch.");
        }
        showAndRender(abstractC2770b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13941a(HN0 hn0, AppLovinAd appLovinAd, ViewGroup viewGroup, Activity activity) {
        m13948a((AbstractC2770b) appLovinAd, viewGroup, new AppLovinFullscreenAdViewObserver(hn0, this), activity);
    }

    /* renamed from: a */
    public boolean m13969a(AbstractC2770b abstractC2770b) {
        List m15162a = AbstractC2817t7.m15162a(!abstractC2770b.mo14235D0(), abstractC2770b, this.f25368a, C2782l.m14609p());
        if (m15162a.isEmpty()) {
            return false;
        }
        if (((Boolean) this.f25368a.m14652a(C2548c5.f23607X0)).booleanValue() && !AbstractC2817t7.m15191a(m15162a, abstractC2770b)) {
            m13954a(m15162a, (C2769a) abstractC2770b);
            return false;
        }
        String str = "Missing ad resources: " + m15162a;
        if (((Boolean) this.f25368a.m14652a(C2548c5.f23671e6)).booleanValue()) {
            C2803p.m15046h("InterstitialAdDialogWrapper", "Failing ad display due to missing resources: " + m15162a);
            m13953a("missingCachedAdResources", str, abstractC2770b);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", str);
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "Failing ad display", hashMap);
            this.f25368a.m14617E().m12564a(C2595h2.f24283Y0, "missingCachedAdResources", hashMap);
            return true;
        }
        C2803p.m15046h("InterstitialAdDialogWrapper", "Streaming ad due to missing ad resources: " + m15162a);
        abstractC2770b.mo14236G0();
        HashMap<String, String> hashMap2 = CollectionUtils.hashMap("error_message", str);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "Streaming ad", hashMap2);
        this.f25368a.m14617E().m12564a(C2595h2.f24283Y0, "missingCachedAdResources", hashMap2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m13960b(AbstractC2770b abstractC2770b, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        appLovinFullscreenAdViewObserver.onDestroy();
        m13949a(abstractC2770b, appLovinAdDisplayListener, str, th, (AppLovinFullscreenActivity) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m13942a(Context context) {
        Intent intent = new Intent(context, (Class<?>) (this.f25375h.m14319L0() ? AppLovinFullscreenImmersiveActivity.class : AppLovinFullscreenActivity.class));
        intent.putExtra("com.applovin.interstitial.sdk_key", this.f25368a.m14692k0());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.f25368a.m14679e().m11862a() == null && ((Boolean) this.f25368a.m14652a(C2548c5.f23802t2)).booleanValue()) {
            intent.addFlags(8388608);
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (context instanceof Activity) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            ((Activity) context).overridePendingTransition(0, 0);
        } else {
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    @Override // com.applovin.adview.AppLovinInterstitialAdDialog
    public void showAndRender(AppLovinAd appLovinAd, ViewGroup viewGroup, HN0 hn0) {
        if (appLovinAd.getType() != AppLovinAdType.INCENTIVIZED) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
            CollectionUtils.putStringIfValid("source", "showInterstitialAdView", m12719a);
            this.f25368a.m14683g().m12568d(C2595h2.f24244F, m12719a);
        }
        if (viewGroup != null && hn0 != null) {
            AppLovinAd m15147a = AbstractC2817t7.m15147a(appLovinAd, this.f25368a);
            Activity m14714w0 = this.f25368a.m14714w0();
            String m13939a = m13939a(m15147a, appLovinAd, m14714w0);
            if (StringUtils.isValidString(m13939a)) {
                m13953a("interstitialAdShowFailed", m13939a, appLovinAd);
                return;
            } else {
                if (m13969a((AbstractC2770b) m15147a)) {
                    return;
                }
                AppLovinSdkUtils.runOnUiThread(new RunnableC8319vg(this, hn0, m15147a, viewGroup, m14714w0, 10));
                return;
            }
        }
        C2803p.m15046h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
        m13953a("interstitialAdShowFailed", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object", appLovinAd);
    }

    /* renamed from: com.applovin.impl.r2$b */
    public class b implements AbstractC2858y1.g {

        /* renamed from: a */
        final /* synthetic */ Activity f25377a;

        /* renamed from: b */
        final /* synthetic */ AppLovinFullscreenAdViewObserver f25378b;

        /* renamed from: c */
        final /* synthetic */ ViewGroup f25379c;

        public b(Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, ViewGroup viewGroup) {
            this.f25377a = activity;
            this.f25378b = appLovinFullscreenAdViewObserver;
            this.f25379c = viewGroup;
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11458a(AbstractC2858y1 abstractC2858y1) {
            if (AbstractC2552d.m12031d(this.f25377a)) {
                C2803p.m15046h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad when parent activity is finishing");
                C2739r2.m13960b(C2739r2.this.f25375h, C2739r2.this.f25372e, "Failed to show interstitial: attempting to show ad when parent activity is finishing", null, this.f25378b);
                HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "invalidActivity");
                CollectionUtils.putStringIfValid("error_message", "Failed to show interstitial: attempting to show ad when parent activity is finishing", hashMap);
                C2739r2.this.f25368a.m14683g().m12183a(C2595h2.f24250I, C2739r2.this.f25375h, hashMap);
                return;
            }
            this.f25378b.setPresenter(abstractC2858y1);
            try {
                abstractC2858y1.mo11827a(this.f25379c);
            } catch (Throwable th) {
                String str = "Failed to show interstitial: presenter threw exception " + th;
                C2803p.m15046h("InterstitialAdDialogWrapper", str);
                C2739r2.m13960b(C2739r2.this.f25375h, C2739r2.this.f25372e, str, th, this.f25378b);
                HashMap<String, String> hashMap2 = CollectionUtils.hashMap("source", "presentContainerView");
                CollectionUtils.putStringIfValid("error_message", str, hashMap2);
                CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap2);
                C2739r2.this.f25368a.m14683g().m12183a(C2595h2.f24250I, C2739r2.this.f25375h, hashMap2);
            }
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11459a(String str, Throwable th) {
            C2739r2.m13960b(C2739r2.this.f25375h, C2739r2.this.f25372e, str, th, this.f25378b);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "renderInterstitialAdView");
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            C2739r2.this.f25368a.m14683g().m12183a(C2595h2.f24250I, C2739r2.this.f25375h, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13961b(AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread(new FA2(8, this, appLovinAd));
    }

    /* renamed from: a */
    private void m13954a(List list, C2769a c2769a) {
        this.f25368a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25368a.m14635Q().m15050a("InterstitialAdDialogWrapper", "Restoring original URLs for missing non-required cached resources: " + list);
        }
        long currentTimeMillis = System.currentTimeMillis();
        c2769a.m14239b(list);
        HashMap<String, String> hashMap = CollectionUtils.hashMap("duration_ms", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, list.toString(), hashMap);
        this.f25368a.m14683g().m12183a(C2595h2.f24260N, c2769a, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13956b(int i) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC0042Ae(this, i, 16));
    }

    /* renamed from: a */
    public static void m13949a(AbstractC2770b abstractC2770b, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenActivity appLovinFullscreenActivity) {
        C2803p.m15043c("InterstitialAdDialogWrapper", str, th);
        if (appLovinAdDisplayListener instanceof InterfaceC2712p2) {
            AbstractC2850x2.m15560a(appLovinAdDisplayListener, str);
        } else {
            AbstractC2850x2.m15590b(appLovinAdDisplayListener, abstractC2770b);
        }
        if (appLovinFullscreenActivity != null) {
            appLovinFullscreenActivity.dismiss("failed_to_display_ad");
        }
    }

    /* renamed from: a */
    public void m13968a() {
        this.f25374g = null;
        this.f25371d = null;
        this.f25373f = null;
        this.f25372e = null;
    }

    /* renamed from: a */
    private void m13952a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f25368a.m14693l().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    /* renamed from: a */
    private String m13939a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2, Context context) {
        if (context == null) {
            C2803p.m15046h("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
            return "Failed to show interstitial: stale activity reference provided";
        }
        if (appLovinAd == null) {
            C2803p.m15046h("InterstitialAdDialogWrapper", "Unable to retrieve the loaded ad: " + appLovinAd2);
            return "Unable to retrieve the loaded ad";
        }
        if (!((AppLovinAdImpl) appLovinAd).hasShown() || !((Boolean) this.f25368a.m14652a(C2548c5.f23528N1)).booleanValue()) {
            return null;
        }
        C2803p.m15046h("InterstitialAdDialogWrapper", "Attempting to show ad again: " + appLovinAd);
        return "Attempting to show ad again";
    }

    /* renamed from: a */
    private void m13947a(AbstractC2770b abstractC2770b, Context context) {
        this.f25368a.m14681f().m14228a(abstractC2770b);
        this.f25375h = abstractC2770b;
        long m13967g = m13967g();
        this.f25368a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25368a.m14635Q().m15050a("InterstitialAdDialogWrapper", AbstractC9327Mm1.m4806m(m13967g, "Presenting ad with delay ", "ms..."));
        }
        if (((Boolean) this.f25368a.m14652a(C2548c5.f23648c1)).booleanValue()) {
            this.f25368a.m14687i().m14475a(this.f25375h);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new FA2(7, this, context), m13967g);
    }

    /* renamed from: a */
    private void m13948a(AbstractC2770b abstractC2770b, ViewGroup viewGroup, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, Activity activity) {
        this.f25368a.m14681f().m14228a(abstractC2770b);
        this.f25375h = abstractC2770b;
        long m13967g = m13967g();
        this.f25368a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25368a.m14635Q().m15050a("InterstitialAdDialogWrapper", AbstractC9327Mm1.m4806m(m13967g, "Presenting ad with delay ", "ms..."));
        }
        if (((Boolean) this.f25368a.m14652a(C2548c5.f23648c1)).booleanValue()) {
            this.f25368a.m14687i().m14475a(this.f25375h);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Yz2(this, viewGroup, activity, appLovinFullscreenAdViewObserver, 2), m13967g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13943a(ViewGroup viewGroup, Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        this.f25368a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25368a.m14635Q().m15050a("InterstitialAdDialogWrapper", "Presenting ad in a containerView(" + viewGroup + ")");
        }
        viewGroup.setBackgroundColor(-16777216);
        AbstractC2858y1.m15709a(this.f25375h, this.f25374g, this.f25372e, this.f25373f, this.f25370c, this.f25368a, activity, new b(activity, appLovinFullscreenAdViewObserver, viewGroup));
    }

    /* renamed from: a */
    private void m13953a(String str, String str2, AppLovinAd appLovinAd) {
        if (this.f25372e != null) {
            if (this.f25372e instanceof InterfaceC2712p2) {
                ((InterfaceC2712p2) this.f25372e).onAdDisplayFailed(str2);
            } else {
                this.f25372e.adHidden(appLovinAd);
            }
        }
        Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) appLovinAd);
        CollectionUtils.putStringIfValid("source", str, m12719a);
        CollectionUtils.putStringIfValid("error_message", str2, m12719a);
        this.f25368a.m14683g().m12568d(C2595h2.f24250I, m12719a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13951a(AppLovinAd appLovinAd) {
        if (this.f25371d != null) {
            this.f25371d.adReceived(appLovinAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13940a(int i) {
        if (this.f25371d != null) {
            this.f25371d.failedToReceiveAd(i);
        }
    }
}
