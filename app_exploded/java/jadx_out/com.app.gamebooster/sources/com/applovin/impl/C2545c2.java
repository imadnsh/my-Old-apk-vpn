package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.applovin.impl.C2544c1;
import com.applovin.impl.C2827u7;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p000.ViewOnClickListenerC11818kp1;

/* renamed from: com.applovin.impl.c2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2545c2 extends C2575f2 {

    /* renamed from: n0 */
    private final C2827u7 f23383n0;

    /* renamed from: o0 */
    private final Set f23384o0;

    /* renamed from: com.applovin.impl.c2$a */
    public class a implements C2544c1.b {
        public a() {
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            float duration = C2545c2.this.f24093P.getDuration() - C2545c2.this.f24093P.getCurrentPosition();
            C2545c2 c2545c2 = C2545c2.this;
            long j = (long) (c2545c2.f24107d0 - duration);
            int m12253D = c2545c2.m12253D();
            HashSet hashSet = new HashSet();
            Iterator it = new HashSet(C2545c2.this.f23384o0).iterator();
            while (it.hasNext()) {
                C2571e8 c2571e8 = (C2571e8) it.next();
                if (c2571e8.m12176a(j, m12253D)) {
                    hashSet.add(c2571e8);
                    C2545c2.this.f23384o0.remove(c2571e8);
                }
            }
            C2545c2.this.m11891a(hashSet);
            if (m12253D >= 25 && m12253D < 50) {
                C2545c2.this.f23383n0.getAdEventTracker().m13831x();
                return;
            }
            if (m12253D >= 50 && m12253D < 75) {
                C2545c2.this.f23383n0.getAdEventTracker().m13832y();
            } else if (m12253D >= 75) {
                C2545c2.this.f23383n0.getAdEventTracker().m13824C();
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return !C2545c2.this.f24110g0;
        }
    }

    public C2545c2(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC2770b, activity, map, c2782l, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.f23384o0 = hashSet;
        C2827u7 c2827u7 = (C2827u7) abstractC2770b;
        this.f23383n0 = c2827u7;
        if (c2827u7.m15320r1()) {
            ImageView m11574a = C2505a8.m11574a(c2827u7.m15315l1().m11581e(), activity, c2782l);
            this.f24100W = m11574a;
            m11574a.setOnClickListener(new ViewOnClickListenerC11818kp1(this, abstractC2770b, c2782l, activity, 2));
        }
        C2827u7.d dVar = C2827u7.d.VIDEO;
        hashSet.addAll(c2827u7.m15308a(dVar, AbstractC2581f8.f24143a));
        m11887a(C2827u7.d.IMPRESSION);
        m11889a(dVar, "creativeView");
        c2827u7.getAdEventTracker().m12821g();
    }

    /* renamed from: X */
    private void m11883X() {
        if (!m12255H() || this.f23384o0.isEmpty()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f26338c.m15057k("AppLovinFullscreenActivity", "Firing " + this.f23384o0.size() + " un-fired video progress trackers when video was completed.");
        }
        m11891a(this.f23384o0);
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: C */
    public float mo11894C() {
        C2827u7 c2827u7 = this.f23383n0;
        C2601h8 m15318p1 = c2827u7.m15318p1();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (m15318p1 == null || m15318p1.m12531d() <= 0) {
            float f2 = this.f24107d0;
            if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT + f2;
            }
        } else {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT + m15318p1.m12531d();
        }
        if (!c2827u7.m14341W0()) {
            return f;
        }
        long m14394s = c2827u7.m14394s();
        return m14394s > 0 ? f + m14394s : f;
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: E */
    public void mo11895E() {
        m11889a(C2827u7.d.VIDEO, "skip");
        this.f23383n0.getAdEventTracker().m13823B();
        super.mo11895E();
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: F */
    public void mo11896F() {
        super.mo11896F();
        C2827u7 c2827u7 = this.f23383n0;
        if (c2827u7 != null) {
            c2827u7.getAdEventTracker().m13827i();
        }
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: R */
    public void mo11897R() {
        super.mo11897R();
        C2827u7 c2827u7 = this.f23383n0;
        if (c2827u7 != null) {
            c2827u7.getAdEventTracker().m13828j();
        }
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: S */
    public void mo11898S() {
        m11883X();
        if (!AbstractC2591g8.m12453a(this.f23383n0)) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            mo11828a("no_valid_companion_ad");
        } else {
            if (this.f24110g0) {
                return;
            }
            m11889a(C2827u7.d.COMPANION, "creativeView");
            this.f23383n0.getAdEventTracker().m13830w();
            super.mo11898S();
        }
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: V */
    public void mo11899V() {
        super.mo11899V();
        m11889a(C2827u7.d.VIDEO, this.f24106c0 ? "mute" : "unmute");
        this.f23383n0.getAdEventTracker().m13826b(this.f24106c0);
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: g */
    public void mo11901g(String str) {
        m11888a(C2827u7.d.ERROR, EnumC2873z7.MEDIA_FILE_ERROR);
        this.f23383n0.getAdEventTracker().m12816b(str);
        super.mo11901g(str);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: s */
    public void mo11831s() {
        super.mo11831s();
        m11889a(this.f24110g0 ? C2827u7.d.COMPANION : C2827u7.d.VIDEO, "pause");
        this.f23383n0.getAdEventTracker().m13833z();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: t */
    public void mo11832t() {
        super.mo11832t();
        m11889a(this.f24110g0 ? C2827u7.d.COMPANION : C2827u7.d.VIDEO, "resume");
        this.f23383n0.getAdEventTracker().m13822A();
    }

    @Override // com.applovin.impl.C2575f2, com.applovin.impl.AbstractC2858y1
    /* renamed from: v */
    public void mo11833v() {
        this.f24103Z.m11874c();
        super.mo11833v();
    }

    @Override // com.applovin.impl.C2575f2, com.applovin.impl.AbstractC2858y1
    /* renamed from: w */
    public void mo11834w() {
        mo11827a((ViewGroup) null);
    }

    /* renamed from: W */
    private boolean m11882W() {
        return this.f24100W != null && this.f23383n0.m15320r1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11886a(AbstractC2770b abstractC2770b, C2782l c2782l, Activity activity, View view) {
        Uri m11579c = this.f23383n0.m15315l1().m11579c();
        if (m11579c != null) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + m11579c);
            }
            m11887a(C2827u7.d.INDUSTRY_ICON_CLICK);
            if (abstractC2770b.isCustomTabsEnabled()) {
                c2782l.m14610A().m12335a(m11579c, m15749b().getController(), activity);
            } else {
                AbstractC2734q7.m13875b(m11579c, abstractC2770b, activity, c2782l);
            }
        }
    }

    @Override // com.applovin.impl.C2575f2, com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11828a(String str) {
        if (this.f23383n0 != null) {
            m11889a(C2827u7.d.VIDEO, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
            m11889a(C2827u7.d.COMPANION, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        }
        super.mo11828a(str);
    }

    @Override // com.applovin.impl.C2575f2, com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11827a(ViewGroup viewGroup) {
        super.mo11827a(viewGroup);
        if (m11882W()) {
            m11887a(C2827u7.d.INDUSTRY_ICON_IMPRESSION);
            this.f24100W.setVisibility(0);
        }
        this.f24103Z.m11872a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        C2496a c2496a = this.f24094Q;
        if (c2496a != null) {
            arrayList.add(new C2647m4(c2496a, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        C2518g c2518g = this.f24095R;
        if (c2518g != null) {
            arrayList.add(new C2647m4(c2518g, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        C2623k0 c2623k0 = this.f24096S;
        if (c2623k0 != null) {
            arrayList.add(new C2647m4(c2623k0, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.f24098U;
        if (progressBar != null) {
            arrayList.add(new C2647m4(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.f24099V;
        if (progressBar2 != null) {
            arrayList.add(new C2647m4(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.f24097T;
        if (imageView != null) {
            arrayList.add(new C2647m4(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        C2522k c2522k = this.f26345j;
        if (c2522k != null && c2522k.m11778a()) {
            C2522k c2522k2 = this.f26345j;
            arrayList.add(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier()));
        }
        this.f23383n0.getAdEventTracker().m12815b(this.f24093P, arrayList);
    }

    @Override // com.applovin.impl.C2575f2
    /* renamed from: a */
    public void mo11900a(MotionEvent motionEvent) {
        m11887a(C2827u7.d.VIDEO_CLICK);
        this.f23383n0.getAdEventTracker().m13829v();
        super.mo11900a(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11891a(Set set) {
        m11892a(set, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11887a(C2827u7.d dVar) {
        m11888a(dVar, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11889a(C2827u7.d dVar, String str) {
        m11890a(dVar, str, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11888a(C2827u7.d dVar, EnumC2873z7 enumC2873z7) {
        m11890a(dVar, "", enumC2873z7);
    }

    /* renamed from: a */
    private void m11890a(C2827u7.d dVar, String str, EnumC2873z7 enumC2873z7) {
        m11892a(this.f23383n0.m15307a(dVar, str), enumC2873z7);
    }

    /* renamed from: a */
    private void m11892a(Set set, EnumC2873z7 enumC2873z7) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long currentPosition = (long) this.f24093P.getCurrentPosition();
        C2611i8 m15319q1 = this.f23383n0.m15319q1();
        Uri m12669d = m15319q1 != null ? m15319q1.m12669d() : null;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC2591g8.m12449a(set, currentPosition, m12669d, enumC2873z7, this.f26337b);
    }
}
