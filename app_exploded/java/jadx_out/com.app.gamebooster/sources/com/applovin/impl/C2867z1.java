package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2609i6;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.internal.special.SpecialsBridge;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.GD0;
import p000.RunnableC11070gB2;

/* renamed from: com.applovin.impl.z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2867z1 extends AbstractC2858y1 {

    /* renamed from: N */
    private final C2499a2 f26404N;

    /* renamed from: O */
    private C2603i0 f26405O;

    /* renamed from: P */
    private long f26406P;

    /* renamed from: Q */
    private final AtomicBoolean f26407Q;

    public C2867z1(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC2770b, activity, map, c2782l, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f26404N = new C2499a2(this.f26336a, this.f26339d, this.f26337b);
        this.f26407Q = new AtomicBoolean();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public /* synthetic */ void m15833G() {
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.f26407Q.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m15834H() {
        this.f26353r = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m15835I() {
        ArrayList arrayList = new ArrayList();
        C2518g c2518g = this.f26346k;
        if (c2518g != null) {
            arrayList.add(new C2647m4(c2518g, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        C2522k c2522k = this.f26345j;
        if (c2522k != null && c2522k.m11778a()) {
            C2522k c2522k2 = this.f26345j;
            arrayList.add(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier()));
        }
        this.f26336a.getAdEventTracker().m12815b(m15749b(), arrayList);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: A */
    public void mo12078A() {
        this.f26404N.mo11511a(this.f26347l);
        this.f26353r = SystemClock.elapsedRealtime();
        this.f26407Q.set(true);
    }

    /* renamed from: J */
    public void m15837J() {
        long m14330R;
        long j = 0;
        if (this.f26336a.m14328Q() >= 0 || this.f26336a.m14330R() >= 0) {
            if (this.f26336a.m14328Q() >= 0) {
                m14330R = this.f26336a.m14328Q();
            } else {
                if (this.f26336a.m14341W0()) {
                    int m14248k1 = (int) ((C2769a) this.f26336a).m14248k1();
                    if (m14248k1 > 0) {
                        j = TimeUnit.SECONDS.toMillis(m14248k1);
                    } else {
                        int m14394s = (int) this.f26336a.m14394s();
                        if (m14394s > 0) {
                            j = TimeUnit.SECONDS.toMillis(m14394s);
                        }
                    }
                }
                m14330R = (long) ((this.f26336a.m14330R() / 100.0d) * j);
            }
            m15752c(m14330R);
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11827a(ViewGroup viewGroup) {
        this.f26404N.m11512a(this.f26346k, this.f26345j, m15749b(), viewGroup);
        C2522k c2522k = this.f26345j;
        if (c2522k != null) {
            c2522k.m11779b();
        }
        SpecialsBridge.appLovinAdViewRenderAd(m15749b(), this.f26336a);
        mo12084a("javascript:al_onPoststitialShow();", this.f26336a.m14406y());
        if (m15758h()) {
            long m15826C = m15826C();
            this.f26406P = m15826C;
            if (m15826C > 0) {
                if (C2803p.m15039a()) {
                    this.f26338c.m15050a("AppLovinFullscreenActivity", GD0.m2527i(this.f26406P, "ms...", new StringBuilder("Scheduling timer for ad fully watched in ")));
                }
                this.f26405O = C2603i0.m12537a(this.f26406P, this.f26337b, new RunnableC11070gB2(this, 0));
            }
        }
        if (this.f26346k != null) {
            if (this.f26336a.m14394s() >= 0) {
                m15745a(this.f26346k, this.f26336a.m14394s(), new RunnableC11070gB2(this, 1));
            } else {
                this.f26346k.setVisibility(0);
            }
        }
        m15837J();
        this.f26337b.m14706s0().m12643a(new C2854x6(this.f26337b, "updateMainViewOM", new RunnableC11070gB2(this, 2)), C2609i6.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
        m15763p();
        super.m15750b(AbstractC2817t7.m15225e(this.f26337b));
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: b */
    public void mo12086b(long j) {
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: e */
    public void mo12087e() {
        super.mo12087e();
        mo12078A();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: f */
    public void mo12088f() {
        super.mo12088f();
        int m14306D = this.f26336a.m14306D();
        if (m14306D <= 0 || !(this.f26339d instanceof AppLovinFullscreenActivity)) {
            mo12078A();
            return;
        }
        if (this.f26336a.m14336U() >= m14306D) {
            mo12078A();
            return;
        }
        m15755d(true);
        this.f26336a.m14310F0();
        this.f26336a.setHasShown(false);
        mo11828a("attempting_reshow_from_render_process_gone");
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC11070gB2(this, 3), this.f26336a.m14374h());
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: m */
    public void mo12089m() {
        super.m15743a(m15828D(), false, m15836E(), -2L);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: v */
    public void mo11833v() {
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: w */
    public void mo11834w() {
        mo11827a((ViewGroup) null);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: x */
    public void mo15766x() {
        super.mo15766x();
        this.f26407Q.set(true);
    }

    /* renamed from: C */
    private long m15826C() {
        AbstractC2770b abstractC2770b = this.f26336a;
        if (!(abstractC2770b instanceof C2769a)) {
            return 0L;
        }
        float m14248k1 = ((C2769a) abstractC2770b).m14248k1();
        if (m14248k1 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m14248k1 = this.f26336a.m14394s();
        }
        return (long) ((this.f26336a.m14408z() / 100.0d) * AbstractC2817t7.m15208c(m14248k1));
    }

    /* renamed from: D */
    private int m15828D() {
        C2603i0 c2603i0;
        int i = 100;
        if (m15758h()) {
            if (((Boolean) this.f26337b.m14652a(C2548c5.f23738m1)).booleanValue() && !this.f26336a.hasShown()) {
                return 0;
            }
            if (!m15836E() && (c2603i0 = this.f26405O) != null) {
                i = (int) Math.min(100.0d, ((this.f26406P - c2603i0.m12542b()) / this.f26406P) * 100.0d);
            }
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Ad engaged at " + i + "%");
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public /* synthetic */ void m15831F() {
        AbstractC2858y1.m15709a(this.f26336a, this.f26328F, this.f26329G, this.f26330H, null, this.f26337b, this.f26339d, new a());
    }

    /* renamed from: E */
    public boolean m15836E() {
        if (!(this.f26333K && this.f26336a.m14356a1()) && m15758h()) {
            return this.f26407Q.get();
        }
        return true;
    }

    /* renamed from: com.applovin.impl.z1$a */
    public class a implements AbstractC2858y1.g {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11458a(AbstractC2858y1 abstractC2858y1) {
            ((AppLovinFullscreenActivity) C2867z1.this.f26339d).setPresenter(abstractC2858y1);
            C2867z1.this.mo12090r();
            abstractC2858y1.mo11834w();
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11459a(String str, Throwable th) {
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "recreateFullscreenAdPresenterAfterRenderProcessGone");
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            C2867z1.this.f26337b.m14683g().m12183a(C2595h2.f24250I, C2867z1.this.f26336a, hashMap);
            C2867z1.this.m15755d(false);
            C2867z1.this.f26339d.finish();
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11828a(String str) {
        if (!((Boolean) this.f26337b.m14652a(C2548c5.f23605W6)).booleanValue()) {
            AbstractC2770b abstractC2770b = this.f26336a;
            if (abstractC2770b != null) {
                abstractC2770b.m14352a(str);
            }
            mo12089m();
        }
        C2603i0 c2603i0 = this.f26405O;
        if (c2603i0 != null) {
            c2603i0.m12541a();
            this.f26405O = null;
        }
        super.mo11828a(str);
    }
}
