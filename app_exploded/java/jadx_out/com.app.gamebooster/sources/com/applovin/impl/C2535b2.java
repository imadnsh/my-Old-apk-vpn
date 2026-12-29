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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p000.ViewOnClickListenerC11818kp1;

/* renamed from: com.applovin.impl.b2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2535b2 extends C2555d2 {

    /* renamed from: o0 */
    private final C2827u7 f23344o0;

    /* renamed from: p0 */
    private final Set f23345p0;

    /* renamed from: com.applovin.impl.b2$a */
    public class a implements C2544c1.b {
        public a() {
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(C2535b2.this.f23932f0 - (C2535b2.this.f23917Q.getDuration() - C2535b2.this.f23917Q.getCurrentPosition()));
            int m12079C = C2535b2.this.m12079C();
            HashSet hashSet = new HashSet();
            Iterator it = new HashSet(C2535b2.this.f23345p0).iterator();
            while (it.hasNext()) {
                C2571e8 c2571e8 = (C2571e8) it.next();
                if (c2571e8.m12176a(seconds, m12079C)) {
                    hashSet.add(c2571e8);
                    C2535b2.this.f23345p0.remove(c2571e8);
                }
            }
            C2535b2.this.m11817a(hashSet);
            if (m12079C >= 25 && m12079C < 50) {
                C2535b2.this.f23344o0.getAdEventTracker().m13831x();
                return;
            }
            if (m12079C >= 50 && m12079C < 75) {
                C2535b2.this.f23344o0.getAdEventTracker().m13832y();
            } else if (m12079C >= 75) {
                C2535b2.this.f23344o0.getAdEventTracker().m13824C();
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return !C2535b2.this.f23935i0;
        }
    }

    public C2535b2(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC2770b, activity, map, c2782l, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        HashSet hashSet = new HashSet();
        this.f23345p0 = hashSet;
        C2827u7 c2827u7 = (C2827u7) abstractC2770b;
        this.f23344o0 = c2827u7;
        if (c2827u7.m15320r1()) {
            ImageView m11574a = C2505a8.m11574a(c2827u7.m15315l1().m11581e(), activity, c2782l);
            this.f23924X = m11574a;
            m11574a.setOnClickListener(new ViewOnClickListenerC11818kp1(this, abstractC2770b, c2782l, activity, 1));
        }
        C2827u7.d dVar = C2827u7.d.VIDEO;
        hashSet.addAll(c2827u7.m15308a(dVar, AbstractC2581f8.f24143a));
        m11813a(C2827u7.d.IMPRESSION);
        m11815a(dVar, "creativeView");
        c2827u7.getAdEventTracker().m12821g();
    }

    /* renamed from: V */
    private void m11809V() {
        if (!m12081G() || this.f23345p0.isEmpty()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f26338c.m15057k("AppLovinFullscreenActivity", "Firing " + this.f23345p0.size() + " un-fired video progress trackers when video was completed.");
        }
        m11817a(this.f23345p0);
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: D */
    public void mo11820D() {
        m11815a(C2827u7.d.VIDEO, "skip");
        this.f23344o0.getAdEventTracker().m13823B();
        super.mo11820D();
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: E */
    public void mo11821E() {
        super.mo11821E();
        C2827u7 c2827u7 = this.f23344o0;
        if (c2827u7 != null) {
            c2827u7.getAdEventTracker().m13827i();
        }
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: N */
    public void mo11822N() {
        long m14330R;
        int m14394s;
        long j = 0;
        if (this.f23344o0.m14328Q() >= 0 || this.f23344o0.m14330R() >= 0) {
            if (this.f23344o0.m14328Q() >= 0) {
                m14330R = this.f23344o0.m14328Q();
            } else {
                C2827u7 c2827u7 = this.f23344o0;
                C2601h8 m15318p1 = c2827u7.m15318p1();
                if (m15318p1 == null || m15318p1.m12531d() <= 0) {
                    long j2 = this.f23932f0;
                    if (j2 > 0) {
                        j = j2;
                    }
                } else {
                    j = TimeUnit.SECONDS.toMillis(m15318p1.m12531d());
                }
                if (c2827u7.m14341W0() && (m14394s = (int) c2827u7.m14394s()) > 0) {
                    j += TimeUnit.SECONDS.toMillis(m14394s);
                }
                m14330R = (long) ((this.f23344o0.m14330R() / 100.0d) * j);
            }
            m15752c(m14330R);
        }
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: Q */
    public void mo11823Q() {
        super.mo11823Q();
        C2827u7 c2827u7 = this.f23344o0;
        if (c2827u7 != null) {
            c2827u7.getAdEventTracker().m13828j();
        }
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: R */
    public void mo11824R() {
        m11809V();
        if (!AbstractC2591g8.m12453a(this.f23344o0)) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
            }
            mo11828a("no_valid_companion_ad");
        } else {
            if (this.f23935i0) {
                return;
            }
            m11815a(C2827u7.d.COMPANION, "creativeView");
            this.f23344o0.getAdEventTracker().m13830w();
            super.mo11824R();
        }
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: T */
    public void mo11825T() {
        super.mo11825T();
        m11815a(C2827u7.d.VIDEO, this.f23931e0 ? "mute" : "unmute");
        this.f23344o0.getAdEventTracker().m13826b(this.f23931e0);
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: d */
    public void mo11829d(long j) {
        super.mo11829d(j);
        this.f23344o0.getAdEventTracker().m13825b(TimeUnit.MILLISECONDS.toSeconds(j), AbstractC2817t7.m15225e(this.f26337b));
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: g */
    public void mo11830g(String str) {
        m11814a(C2827u7.d.ERROR, EnumC2873z7.MEDIA_FILE_ERROR);
        this.f23344o0.getAdEventTracker().m12816b(str);
        super.mo11830g(str);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: s */
    public void mo11831s() {
        super.mo11831s();
        m11815a(this.f23935i0 ? C2827u7.d.COMPANION : C2827u7.d.VIDEO, "pause");
        this.f23344o0.getAdEventTracker().m13833z();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: t */
    public void mo11832t() {
        super.mo11832t();
        m11815a(this.f23935i0 ? C2827u7.d.COMPANION : C2827u7.d.VIDEO, "resume");
        this.f23344o0.getAdEventTracker().m13822A();
    }

    @Override // com.applovin.impl.C2555d2, com.applovin.impl.AbstractC2858y1
    /* renamed from: v */
    public void mo11833v() {
        this.f23928b0.m11874c();
        super.mo11833v();
    }

    @Override // com.applovin.impl.C2555d2, com.applovin.impl.AbstractC2858y1
    /* renamed from: w */
    public void mo11834w() {
        mo11827a((ViewGroup) null);
    }

    /* renamed from: U */
    private boolean m11808U() {
        return this.f23924X != null && this.f23344o0.m15320r1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11812a(AbstractC2770b abstractC2770b, C2782l c2782l, Activity activity, View view) {
        Uri m11579c = this.f23344o0.m15315l1().m11579c();
        if (m11579c != null) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Industry Icon clicked, opening URL: " + m11579c);
            }
            m11813a(C2827u7.d.INDUSTRY_ICON_CLICK);
            if (abstractC2770b.isCustomTabsEnabled()) {
                c2782l.m14610A().m12335a(m11579c, m15749b().getController(), activity);
            } else {
                AbstractC2734q7.m13875b(m11579c, abstractC2770b, activity, c2782l);
            }
        }
    }

    @Override // com.applovin.impl.C2555d2, com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11828a(String str) {
        if (this.f23344o0 != null) {
            m11815a(C2827u7.d.VIDEO, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
            m11815a(C2827u7.d.COMPANION, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        }
        super.mo11828a(str);
    }

    @Override // com.applovin.impl.C2555d2, com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11827a(ViewGroup viewGroup) {
        super.mo11827a(viewGroup);
        if (m11808U()) {
            m11813a(C2827u7.d.INDUSTRY_ICON_IMPRESSION);
            this.f23924X.setVisibility(0);
        }
        this.f23928b0.m11872a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1L), new a());
        ArrayList arrayList = new ArrayList();
        C2496a c2496a = this.f23918R;
        if (c2496a != null) {
            arrayList.add(new C2647m4(c2496a, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
        }
        C2518g c2518g = this.f23919S;
        if (c2518g != null) {
            arrayList.add(new C2647m4(c2518g, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
        }
        C2623k0 c2623k0 = this.f23920T;
        if (c2623k0 != null) {
            arrayList.add(new C2647m4(c2623k0, FriendlyObstructionPurpose.OTHER, "countdown clock"));
        }
        ProgressBar progressBar = this.f23922V;
        if (progressBar != null) {
            arrayList.add(new C2647m4(progressBar, FriendlyObstructionPurpose.OTHER, "progress bar"));
        }
        ProgressBar progressBar2 = this.f23923W;
        if (progressBar2 != null) {
            arrayList.add(new C2647m4(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        ImageView imageView = this.f23921U;
        if (imageView != null) {
            arrayList.add(new C2647m4(imageView, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
        }
        C2522k c2522k = this.f26345j;
        if (c2522k != null && c2522k.m11778a()) {
            C2522k c2522k2 = this.f26345j;
            arrayList.add(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier()));
        }
        this.f23344o0.getAdEventTracker().m12815b(this.f23917Q, arrayList);
    }

    @Override // com.applovin.impl.C2555d2
    /* renamed from: a */
    public void mo11826a(MotionEvent motionEvent) {
        m11813a(C2827u7.d.VIDEO_CLICK);
        this.f23344o0.getAdEventTracker().m13829v();
        super.mo11826a(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11817a(Set set) {
        m11818a(set, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11813a(C2827u7.d dVar) {
        m11814a(dVar, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11815a(C2827u7.d dVar, String str) {
        m11816a(dVar, str, EnumC2873z7.UNSPECIFIED);
    }

    /* renamed from: a */
    private void m11814a(C2827u7.d dVar, EnumC2873z7 enumC2873z7) {
        m11816a(dVar, "", enumC2873z7);
    }

    /* renamed from: a */
    private void m11816a(C2827u7.d dVar, String str, EnumC2873z7 enumC2873z7) {
        m11818a(this.f23344o0.m15307a(dVar, str), enumC2873z7);
    }

    /* renamed from: a */
    private void m11818a(Set set, EnumC2873z7 enumC2873z7) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.f23917Q.getCurrentPosition());
        C2611i8 m15319q1 = this.f23344o0.m15319q1();
        Uri m12669d = m15319q1 != null ? m15319q1.m12669d() : null;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC2591g8.m12449a(set, seconds, m12669d, enumC2873z7, this.f26337b);
    }
}
