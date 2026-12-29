package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.C2500a3;
import com.applovin.impl.C2536b3;
import com.applovin.impl.C2596h3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import p000.RunnableC0042Ae;
import p000.RunnableC12416oV0;
import p000.RunnableC6677hB;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxAdPlacer implements C2536b3.a {

    /* renamed from: a */
    private AppLovinSdkUtils.Size f26506a;

    /* renamed from: b */
    private MaxNativeAdViewBinder f26507b;

    /* renamed from: c */
    private final C2500a3 f26508c;

    /* renamed from: d */
    private final C2536b3 f26509d;

    /* renamed from: e */
    private Listener f26510e;
    protected final C2803p logger;
    protected final C2782l sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i);

        void onAdRemoved(int i);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings) {
        this(maxAdPlacerSettings, C2782l.m14609p());
    }

    public void clearAds() {
        m15923a(this.f26508c.m11521b(), new RunnableC12416oV0(this, 2));
    }

    public Collection<Integer> clearTrailingAds(int i) {
        Collection<Integer> m11527e = this.f26508c.m11527e(i);
        if (!m11527e.isEmpty()) {
            m15923a(m11527e, new RunnableC6677hB(this, i, m11527e, 6));
        }
        return m11527e;
    }

    public void destroy() {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.f26509d.m11841c();
    }

    public long getAdItemId(int i) {
        if (isFilledPosition(i)) {
            return -System.identityHashCode(this.f26508c.m11516a(i));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i) {
        if (isFilledPosition(i)) {
            boolean z = this.f26506a != AppLovinSdkUtils.Size.ZERO;
            C2596h3 c2596h3 = (C2596h3) this.f26508c.m11516a(i);
            if (z) {
                return this.f26506a;
            }
            if (c2596h3.m12490v0() != null) {
                View mainView = c2596h3.m12490v0().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int i) {
        return this.f26508c.m11520b(i);
    }

    public int getAdjustedPosition(int i) {
        return this.f26508c.m11524c(i);
    }

    public int getOriginalPosition(int i) {
        return this.f26508c.m11526d(i);
    }

    public void insertItem(int i) {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Inserting item at position: " + i);
        }
        this.f26508c.m11528f(i);
    }

    public boolean isAdPosition(int i) {
        return this.f26508c.m11529g(i);
    }

    public boolean isFilledPosition(int i) {
        return this.f26508c.m11530h(i);
    }

    public void loadAds() {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Loading ads");
        }
        this.f26509d.m11843e();
    }

    public void moveItem(int i, int i2) {
        this.f26508c.m11522b(i, i2);
    }

    @Override // com.applovin.impl.C2536b3.a
    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.f26510e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.impl.C2536b3.a
    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.f26510e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.impl.C2536b3.a
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (C2803p.m15039a()) {
            this.logger.m15053b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    @Override // com.applovin.impl.C2536b3.a
    public void onNativeAdLoaded() {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Native ad enqueued");
        }
        m15919a();
    }

    public void removeItem(int i) {
        m15923a(isFilledPosition(i) ? Collections.singletonList(Integer.valueOf(i)) : Collections.EMPTY_LIST, new RunnableC0042Ae(this, i, 8));
    }

    public void renderAd(int i, ViewGroup viewGroup) {
        MaxAd m11516a = this.f26508c.m11516a(i);
        if (m11516a == null) {
            if (C2803p.m15039a()) {
                this.logger.m15050a("MaxAdPlacer", "An ad is not available for position: " + i);
                return;
            }
            return;
        }
        MaxNativeAdView m12490v0 = ((C2596h3) m11516a).m12490v0();
        if (m12490v0 == null) {
            if (this.f26507b == null) {
                if (C2803p.m15039a()) {
                    this.logger.m15053b("MaxAdPlacer", "Unable to render ad at position: " + i + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                    return;
                }
                return;
            }
            m12490v0 = new MaxNativeAdView(this.f26507b, viewGroup.getContext());
            if (this.f26509d.m11839a(m12490v0, m11516a)) {
                if (C2803p.m15039a()) {
                    this.logger.m15050a("MaxAdPlacer", "Rendered ad at position: " + i);
                }
            } else if (C2803p.m15039a()) {
                this.logger.m15053b("MaxAdPlacer", "Unable to render ad at position: " + i);
            }
        } else if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Using pre-rendered ad at position: " + i);
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (m12490v0.getParent() != null) {
            ((ViewGroup) m12490v0.getParent()).removeView(m12490v0);
        }
        viewGroup.addView(m12490v0, -1, -1);
    }

    public void setAdSize(int i, int i2) {
        this.f26506a = new AppLovinSdkUtils.Size(i, i2);
    }

    public void setListener(Listener listener) {
        this.f26510e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.f26507b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i, int i2) {
        this.f26508c.m11525c(i, i2);
        if (i == -1 || i2 == -1) {
            return;
        }
        m15919a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15921a(int i, Collection collection) {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Clearing trailing ads after position " + i);
        }
        this.f26508c.m11519a(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15924b() {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.f26508c.m11517a();
        this.f26509d.m11837a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.f26506a = AppLovinSdkUtils.Size.ZERO;
        C2782l m15979a = appLovinSdk.m15979a();
        this.sdk = m15979a;
        C2803p m14635Q = m15979a.m14635Q();
        this.logger = m14635Q;
        this.f26508c = new C2500a3(maxAdPlacerSettings);
        this.f26509d = new C2536b3(maxAdPlacerSettings, context, this);
        if (C2803p.m15039a()) {
            m14635Q.m15050a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15920a(int i) {
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Removing item at position: " + i);
        }
        this.f26508c.m11531i(i);
    }

    /* renamed from: a */
    private void m15919a() {
        int m11523c;
        while (this.f26509d.m11842d() && (m11523c = this.f26508c.m11523c()) != -1) {
            if (C2803p.m15039a()) {
                this.logger.m15050a("MaxAdPlacer", "Placing ad at position: " + m11523c);
            }
            this.f26508c.m11518a(this.f26509d.m11840b(), m11523c);
            Listener listener = this.f26510e;
            if (listener != null) {
                listener.onAdLoaded(m11523c);
            }
        }
    }

    /* renamed from: a */
    private void m15923a(Collection collection, Runnable runnable) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.f26509d.m11838a(this.f26508c.m11516a(((Integer) it.next()).intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.f26510e != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.f26510e.onAdRemoved(((Integer) it2.next()).intValue());
            }
        }
    }
}
