package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C2544c1;
import com.applovin.impl.C2609i6;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinWebVideoPlayerView;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.special.SpecialsBridge;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0804Lz;
import p000.GD0;
import p000.RunnableC10871ez2;
import p000.ViewOnTouchListenerC10375bx2;
import p000.Zn2;

/* renamed from: com.applovin.impl.f2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2575f2 extends AbstractC2858y1 implements AppLovinCommunicatorSubscriber {

    /* renamed from: N */
    private final C2565e2 f24091N;

    /* renamed from: O */
    private final View f24092O;

    /* renamed from: P */
    protected final AppLovinWebVideoPlayerView f24093P;

    /* renamed from: Q */
    protected final C2496a f24094Q;

    /* renamed from: R */
    protected final C2518g f24095R;

    /* renamed from: S */
    protected C2623k0 f24096S;

    /* renamed from: T */
    protected final ImageView f24097T;

    /* renamed from: U */
    protected final ProgressBar f24098U;

    /* renamed from: V */
    protected ProgressBar f24099V;

    /* renamed from: W */
    protected ImageView f24100W;

    /* renamed from: X */
    private final Handler f24101X;

    /* renamed from: Y */
    private final Handler f24102Y;

    /* renamed from: Z */
    protected final C2544c1 f24103Z;

    /* renamed from: a0 */
    protected final C2544c1 f24104a0;

    /* renamed from: b0 */
    private final boolean f24105b0;

    /* renamed from: c0 */
    protected boolean f24106c0;

    /* renamed from: d0 */
    protected float f24107d0;

    /* renamed from: e0 */
    private int f24108e0;

    /* renamed from: f0 */
    private float f24109f0;

    /* renamed from: g0 */
    protected boolean f24110g0;

    /* renamed from: h0 */
    private boolean f24111h0;

    /* renamed from: i0 */
    private final AtomicBoolean f24112i0;

    /* renamed from: j0 */
    private final AtomicBoolean f24113j0;

    /* renamed from: k0 */
    private final AtomicBoolean f24114k0;

    /* renamed from: l0 */
    private long f24115l0;

    /* renamed from: m0 */
    private long f24116m0;

    /* renamed from: com.applovin.impl.f2$a */
    public class a implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ int f24117a;

        public a(int i) {
            this.f24117a = i;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            C2575f2 c2575f2 = C2575f2.this;
            if (c2575f2.f24096S != null) {
                float currentPosition = this.f24117a - c2575f2.f24093P.getCurrentPosition();
                if (currentPosition <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    C2575f2.this.f26358w = true;
                } else if (C2575f2.this.m12257Q()) {
                    C2575f2.this.f24096S.setProgress((int) currentPosition);
                }
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return C2575f2.this.m12257Q();
        }
    }

    /* renamed from: com.applovin.impl.f2$b */
    public class b implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ Integer f24119a;

        public b(Integer num) {
            this.f24119a = num;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            C2575f2 c2575f2 = C2575f2.this;
            if (c2575f2.f24110g0) {
                c2575f2.f24098U.setVisibility(8);
            } else {
                C2575f2.this.f24098U.setProgress((int) ((c2575f2.f24093P.getCurrentPosition() / C2575f2.this.f24107d0) * this.f24119a.intValue()));
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return !C2575f2.this.f24110g0;
        }
    }

    /* renamed from: com.applovin.impl.f2$c */
    public class c implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ long f24121a;

        /* renamed from: b */
        final /* synthetic */ Integer f24122b;

        /* renamed from: c */
        final /* synthetic */ Long f24123c;

        public c(long j, Integer num, Long l) {
            this.f24121a = j;
            this.f24122b = num;
            this.f24123c = l;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            C2575f2.this.f24099V.setProgress((int) ((C2575f2.this.f26354s / this.f24121a) * this.f24122b.intValue()));
            C2575f2 c2575f2 = C2575f2.this;
            c2575f2.f26354s = this.f24123c.longValue() + c2575f2.f26354s;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return C2575f2.this.f26354s < this.f24121a;
        }
    }

    /* renamed from: com.applovin.impl.f2$d */
    public class d implements AppLovinWebVideoPlayerView.Listener, AppLovinTouchToClickListener.OnClickListener {
        private d() {
        }

        @Override // com.applovin.impl.adview.AppLovinWebVideoPlayerView.Listener
        public void onBuffering(boolean z) {
            C2803p c2803p = C2575f2.this.f26338c;
            if (C2803p.m15039a()) {
                C2575f2.this.f26338c.m15050a("AppLovinFullscreenActivity", "Video buffering: " + z);
            }
            if (z) {
                C2575f2.this.mo11897R();
            } else {
                C2575f2.this.mo11896F();
            }
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C2575f2.this.mo11900a(motionEvent);
        }

        @Override // com.applovin.impl.adview.AppLovinWebVideoPlayerView.Listener
        public void onError(String str) {
            C2575f2.this.mo11901g("Video view error (" + str + ")");
            C2575f2.this.f24093P.play();
        }

        @Override // com.applovin.impl.adview.AppLovinWebVideoPlayerView.Listener
        public void onPlaybackStateChanged(boolean z) {
            if (z && C2575f2.this.f24112i0.compareAndSet(false, true)) {
                C2575f2.this.f24103Z.m11873b();
                C2575f2 c2575f2 = C2575f2.this;
                if (c2575f2.f24095R != null) {
                    c2575f2.m12244P();
                }
                C2575f2.this.mo11896F();
            }
        }

        @Override // com.applovin.impl.adview.AppLovinWebVideoPlayerView.Listener
        public void onVideoEnded() {
            C2803p c2803p = C2575f2.this.f26338c;
            if (C2803p.m15039a()) {
                C2575f2.this.f26338c.m15050a("AppLovinFullscreenActivity", "Video completed");
            }
            C2575f2.this.f24111h0 = true;
            C2575f2 c2575f2 = C2575f2.this;
            if (!c2575f2.f26356u) {
                c2575f2.mo11898S();
            } else if (c2575f2.m15758h()) {
                C2575f2.this.mo12078A();
            }
        }

        @Override // com.applovin.impl.adview.AppLovinWebVideoPlayerView.Listener
        public void onVideoLoaded(float f) {
            C2575f2 c2575f2 = C2575f2.this;
            c2575f2.f24093P.setMuted(c2575f2.f24106c0);
            C2575f2 c2575f22 = C2575f2.this;
            c2575f22.f26357v = (int) f;
            c2575f22.f24107d0 = f;
            c2575f22.m12256O();
            C2803p c2803p = C2575f2.this.f26338c;
            if (C2803p.m15039a()) {
                C2575f2.this.f26338c.m15050a("AppLovinFullscreenActivity", "Video loaded");
            }
        }

        public /* synthetic */ d(C2575f2 c2575f2, a aVar) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.f2$e */
    public class e implements View.OnClickListener {
        private e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2575f2 c2575f2 = C2575f2.this;
            if (view == c2575f2.f24095R) {
                c2575f2.m12258T();
                return;
            }
            if (view == c2575f2.f24097T) {
                c2575f2.mo11899V();
            } else if (C2803p.m15039a()) {
                C2575f2.this.f26338c.m15053b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        public /* synthetic */ e(C2575f2 c2575f2, a aVar) {
            this();
        }
    }

    public C2575f2(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC2770b, activity, map, c2782l, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f24091N = new C2565e2(this.f26336a, this.f26339d, this.f26337b);
        a aVar = null;
        this.f24100W = null;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f24101X = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f24102Y = handler2;
        C2544c1 c2544c1 = new C2544c1(handler, this.f26337b);
        this.f24103Z = c2544c1;
        this.f24104a0 = new C2544c1(handler2, this.f26337b);
        boolean mo14235D0 = this.f26336a.mo14235D0();
        this.f24105b0 = mo14235D0;
        this.f24106c0 = AbstractC2817t7.m15225e(this.f26337b);
        this.f24109f0 = -1.0f;
        this.f24112i0 = new AtomicBoolean();
        this.f24113j0 = new AtomicBoolean();
        this.f24114k0 = new AtomicBoolean();
        this.f24115l0 = -2L;
        if (!abstractC2770b.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        AppLovinWebVideoPlayerView appLovinWebVideoPlayerView = new AppLovinWebVideoPlayerView(activity, c2782l);
        this.f24093P = appLovinWebVideoPlayerView;
        d dVar = new d(this, aVar);
        appLovinWebVideoPlayerView.setListener(dVar);
        abstractC2770b.m14376i().putString("video_view_address", AbstractC2621j8.m12750a(appLovinWebVideoPlayerView));
        View view = new View(activity);
        this.f24092O = view;
        boolean z = false;
        view.setBackgroundColor(Color.argb(TelnetCommand.DONT, 0, 0, 0));
        appLovinWebVideoPlayerView.setOnTouchListener(new AppLovinTouchToClickListener(c2782l, C2548c5.f23665e0, activity, dVar));
        view.setOnTouchListener(new ViewOnTouchListenerC10375bx2(2));
        e eVar = new e(this, aVar);
        if (abstractC2770b.m14371f0() >= 0) {
            C2518g c2518g = new C2518g(abstractC2770b.m14342X(), activity);
            this.f24095R = c2518g;
            c2518g.setVisibility(8);
            c2518g.setOnClickListener(eVar);
        } else {
            this.f24095R = null;
        }
        if (m12250a(this.f24106c0, c2782l)) {
            ImageView imageView = new ImageView(activity);
            this.f24097T = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(eVar);
            m12252e(this.f24106c0);
        } else {
            this.f24097T = null;
        }
        if (mo14235D0) {
            C2496a c2496a = new C2496a(activity, ((Integer) c2782l.m14652a(C2548c5.f23766p2)).intValue(), R.attr.progressBarStyleLarge);
            this.f24094Q = c2496a;
            c2496a.setColor(Color.parseColor("#75FFFFFF"));
            c2496a.setBackgroundColor(Color.parseColor("#00000000"));
            c2496a.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.f24094Q = null;
        }
        int m15751c = m15751c();
        if (((Boolean) c2782l.m14652a(C2548c5.f23624Z1)).booleanValue() && m15751c > 0) {
            z = true;
        }
        if (this.f24096S == null && z) {
            this.f24096S = new C2623k0(activity);
            int m14396t = abstractC2770b.m14396t();
            this.f24096S.setTextColor(m14396t);
            this.f24096S.setTextSize(((Integer) c2782l.m14652a(C2548c5.f23616Y1)).intValue());
            this.f24096S.setFinishedStrokeColor(m14396t);
            this.f24096S.setFinishedStrokeWidth(((Integer) c2782l.m14652a(C2548c5.f23608X1)).intValue());
            this.f24096S.setMax(m15751c);
            this.f24096S.setProgress(m15751c);
            c2544c1.m11872a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(m15751c));
        }
        if (!abstractC2770b.m14384m0()) {
            this.f24098U = null;
            return;
        }
        Long l = (Long) c2782l.m14652a(C2548c5.f23739m2);
        Integer num = (Integer) c2782l.m14652a(C2548c5.f23748n2);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.f24098U = progressBar;
        m12247a(progressBar, abstractC2770b.m14382l0(), num.intValue());
        c2544c1.m11872a("PROGRESS_BAR", l.longValue(), new b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void m12240K() {
        this.f24115l0 = -1L;
        this.f24116m0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ void m12241L() {
        C2496a c2496a = this.f24094Q;
        if (c2496a != null) {
            c2496a.m11462a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public /* synthetic */ void m12242M() {
        this.f26353r = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m12243N() {
        if (this.f24110g0) {
            if (C2803p.m15039a()) {
                this.f26338c.m15057k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (this.f26337b.m14699o0().isApplicationPaused()) {
            if (C2803p.m15039a()) {
                this.f26338c.m15057k("AppLovinFullscreenActivity", "Skip video resume - app paused");
                return;
            }
            return;
        }
        if (this.f24109f0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Invalid last video position");
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Resuming video at position " + this.f24109f0 + "s for VideoView: " + this.f24093P);
        }
        this.f24093P.seekTo(this.f24109f0);
        this.f24093P.play();
        this.f24103Z.m11873b();
        this.f24109f0 = -1.0f;
        m15747a(new RunnableC10871ez2(this, 5), 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m12244P() {
        if (this.f24114k0.compareAndSet(false, true)) {
            m15745a(this.f24095R, this.f26336a.m14371f0(), new RunnableC10871ez2(this, 1));
        }
    }

    /* renamed from: U */
    private void m12245U() {
        this.f24108e0 = m12253D();
        this.f24093P.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m12248a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: e */
    private void m12252e(boolean z) {
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f26339d.getDrawable(z ? C2912R.drawable.applovin_ic_unmute_to_mute : C2912R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable == null) {
            ImageViewUtils.setImageUri(this.f24097T, z ? this.f26336a.m14313I() : this.f26336a.m14367d0(), this.f26337b);
            return;
        }
        this.f24097T.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f24097T.setImageDrawable(animatedVectorDrawable);
        animatedVectorDrawable.start();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: A */
    public void mo12078A() {
        this.f24091N.mo11511a(this.f26347l);
        this.f26353r = SystemClock.elapsedRealtime();
    }

    /* renamed from: O */
    public void m12256O() {
        if (this.f26336a.m14328Q() >= 0 || this.f26336a.m14330R() >= 0) {
            if (this.f26336a.m14328Q() >= 0) {
                m15752c(this.f26336a.m14372g());
            } else {
                m15752c(AbstractC2817t7.m15208c((float) ((this.f26336a.m14330R() / 100.0d) * mo11894C())));
            }
        }
    }

    /* renamed from: Q */
    public boolean m12257Q() {
        return (this.f26358w || this.f24110g0 || !this.f24093P.isPlaying()) ? false : true;
    }

    /* renamed from: R */
    public void mo11897R() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC10871ez2(this, 0));
    }

    /* renamed from: S */
    public void mo11898S() {
        C2575f2 c2575f2;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        m12245U();
        long m14324O = this.f26336a.m14324O();
        if (m14324O > 0) {
            this.f26354s = 0L;
            Long l = (Long) this.f26337b.m14652a(C2548c5.f23811u2);
            Integer num = (Integer) this.f26337b.m14652a(C2548c5.f23838x2);
            ProgressBar progressBar = new ProgressBar(this.f26339d, null, R.attr.progressBarStyleHorizontal);
            this.f24099V = progressBar;
            m12247a(progressBar, this.f26336a.m14322N(), num.intValue());
            c2575f2 = this;
            this.f24104a0.m11872a("POSTITIAL_PROGRESS_BAR", l.longValue(), c2575f2.new c(m14324O, num, l));
            c2575f2.f24104a0.m11873b();
        } else {
            c2575f2 = this;
        }
        c2575f2.f24091N.m12135a(c2575f2.f26346k, c2575f2.f26345j, m15749b(), c2575f2.f24099V);
        StringBuilder sb = new StringBuilder("javascript:al_onPoststitialShow(");
        sb.append(c2575f2.f26361z);
        sb.append(",");
        mo12084a(AbstractC0804Lz.m4590g(c2575f2.f26323A, ");", sb), c2575f2.f26336a.m14406y());
        if (c2575f2.f26346k != null) {
            if (c2575f2.f26336a.m14394s() >= 0) {
                m15745a(c2575f2.f26346k, c2575f2.f26336a.m14394s(), new RunnableC10871ez2(this, 6));
            } else {
                c2575f2.f26346k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        C2518g c2518g = c2575f2.f26346k;
        if (c2518g != null) {
            arrayList.add(new C2647m4(c2518g, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        C2522k c2522k = c2575f2.f26345j;
        if (c2522k != null && c2522k.m11778a()) {
            C2522k c2522k2 = c2575f2.f26345j;
            arrayList.add(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier()));
        }
        ProgressBar progressBar2 = c2575f2.f24099V;
        if (progressBar2 != null) {
            arrayList.add(new C2647m4(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        c2575f2.f26336a.getAdEventTracker().m12815b(m15749b(), arrayList);
        m15763p();
        c2575f2.f24110g0 = true;
    }

    /* renamed from: T */
    public void m12258T() {
        this.f24115l0 = SystemClock.elapsedRealtime() - this.f24116m0;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", GD0.m2527i(this.f24115l0, "ms", new StringBuilder("Attempting to skip video with skip time: ")));
        }
        mo11895E();
    }

    /* renamed from: V */
    public void mo11899V() {
        boolean z = !this.f24106c0;
        this.f24106c0 = z;
        this.f24093P.setMuted(z);
        m12252e(this.f24106c0);
        m15748a(this.f24106c0, 0L);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: f */
    public void mo12088f() {
        super.mo12088f();
        this.f24091N.mo12133a((View) this.f24095R);
        if (!m15758h() || this.f24110g0) {
            mo12078A();
        }
    }

    /* renamed from: g */
    public void mo11901g(String str) {
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f26338c;
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Encountered media error: ", str, " for ad: ");
            m4597n.append(this.f26336a);
            c2803p.m15053b("AppLovinFullscreenActivity", m4597n.toString());
        }
        if (this.f24113j0.compareAndSet(false, true)) {
            if (((Boolean) this.f26337b.m14652a(C2548c5.f23543P0)).booleanValue()) {
                this.f26337b.m14624I().m14852d(this.f26336a, C2782l.m14609p());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.f26329G;
            if (appLovinAdDisplayListener instanceof InterfaceC2712p2) {
                ((InterfaceC2712p2) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            String str2 = this.f26336a instanceof C2827u7 ? "handleVastVideoError" : "handleVideoError";
            this.f26337b.m14617E().m14052a(str2, str, this.f26336a);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", str2);
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            this.f26337b.m14683g().m12183a(C2595h2.f24250I, this.f26336a, hashMap);
            mo11828a("media_error");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenWebVideoAdPresenter";
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: m */
    public void mo12089m() {
        super.m15743a(m12253D(), this.f24105b0, m12254G(), this.f24115l0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong(CreativeInfo.f40174c) == this.f26336a.getAdIdNumber() && this.f24105b0) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && !AbstractC2747s0.m14034a(i)) || this.f24111h0 || this.f24093P.isPlaying()) {
                    return;
                }
                mo11901g("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
            }
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: r */
    public void mo12090r() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (this.f24105b0) {
                AppLovinCommunicator.getInstance(this.f26339d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinWebVideoPlayerView appLovinWebVideoPlayerView = this.f24093P;
            if (appLovinWebVideoPlayerView != null) {
                AbstractC2755s8.m14138a(appLovinWebVideoPlayerView);
            }
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.mo12090r();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: v */
    public void mo11833v() {
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.f24109f0 = this.f24093P.getCurrentPosition();
        this.f24093P.pause();
        this.f24103Z.m11874c();
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Paused video at position " + this.f24109f0 + "s");
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: w */
    public void mo11834w() {
        mo11827a((ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m12236I() {
        C2496a c2496a = this.f24094Q;
        if (c2496a != null) {
            c2496a.m11463b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void m12238J() {
        C2496a c2496a = this.f24094Q;
        if (c2496a != null) {
            c2496a.m11462a();
            C2496a c2496a2 = this.f24094Q;
            Objects.requireNonNull(c2496a2);
            m15747a(new Zn2(c2496a2, 16), 2000L);
        }
    }

    /* renamed from: C */
    public float mo11894C() {
        float f = this.f24107d0;
        float f2 = f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 0.0f;
        C2769a c2769a = (C2769a) this.f26336a;
        if (!c2769a.m14341W0()) {
            return f2;
        }
        float m14248k1 = ((C2769a) this.f26336a).m14248k1();
        if (m14248k1 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return f2 + m14248k1;
        }
        int m14394s = (int) c2769a.m14394s();
        return m14394s > 0 ? f2 + m14394s : f2;
    }

    /* renamed from: D */
    public int m12253D() {
        if (this.f24111h0) {
            return 100;
        }
        float currentPosition = this.f24093P.getCurrentPosition();
        return currentPosition > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (int) ((currentPosition / this.f24107d0) * 100.0f) : this.f24108e0;
    }

    /* renamed from: E */
    public void mo11895E() {
        this.f26361z++;
        if (this.f26336a.m14400v()) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            mo11828a("video_skip");
        } else {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Skipping video...");
            }
            mo11898S();
        }
    }

    /* renamed from: F */
    public void mo11896F() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC10871ez2(this, 4));
    }

    /* renamed from: G */
    public boolean m12254G() {
        if (this.f26333K && this.f26336a.m14356a1()) {
            return true;
        }
        return m12255H();
    }

    /* renamed from: H */
    public boolean m12255H() {
        return m12253D() >= this.f26336a.m14375h0();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: b */
    public void mo12086b(long j) {
        m15747a(new RunnableC10871ez2(this, 3), j);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11827a(ViewGroup viewGroup) {
        this.f24091N.m12134a(this.f24097T, this.f24095R, this.f24094Q, this.f24098U, this.f24096S, this.f24093P, this.f24092O, m15749b(), this.f26345j, this.f24100W, viewGroup);
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        this.f24093P.loadVideo(this.f26336a.mo14251n0().toString(), true, this.f24106c0);
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        C2522k c2522k = this.f26345j;
        if (c2522k != null) {
            c2522k.m11779b();
        }
        if (this.f24105b0) {
            mo11897R();
        }
        SpecialsBridge.appLovinAdViewRenderAd(m15749b(), this.f26336a);
        if (this.f24095R != null) {
            this.f26337b.m14706s0().m12644a(new C2854x6(this.f26337b, "scheduleSkipButton", new RunnableC10871ez2(this, 2)), C2609i6.b.TIMEOUT, this.f26336a.m14373g0(), true);
        }
        super.m15750b(this.f24106c0);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: e */
    public void mo12087e() {
        super.mo12087e();
        mo12078A();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo12084a(String str, long j) {
        super.mo12084a(str, j);
    }

    /* renamed from: a */
    private void m12247a(ProgressBar progressBar, int i, int i2) {
        progressBar.setMax(i2);
        progressBar.setPadding(0, 0, 0, 0);
        progressBar.setProgressTintList(ColorStateList.valueOf(i));
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo12085a(boolean z) {
        super.mo12085a(z);
        if (z) {
            mo12086b(0L);
            if (this.f24110g0) {
                this.f24104a0.m11873b();
                return;
            }
            return;
        }
        if (this.f24110g0) {
            this.f24104a0.m11874c();
        } else {
            mo11833v();
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11828a(String str) {
        this.f24103Z.m11871a();
        this.f24104a0.m11871a();
        this.f24101X.removeCallbacksAndMessages(null);
        this.f24102Y.removeCallbacksAndMessages(null);
        if (!((Boolean) this.f26337b.m14652a(C2548c5.f23605W6)).booleanValue()) {
            AbstractC2770b abstractC2770b = this.f26336a;
            if (abstractC2770b != null) {
                abstractC2770b.m14352a(str);
            }
            mo12089m();
        }
        super.mo11828a(str);
    }

    /* renamed from: a */
    public void mo11900a(MotionEvent motionEvent) {
        Context context;
        if (this.f26336a.mo14305C0()) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri mo14241e0 = this.f26336a.mo14241e0();
            if (mo14241e0 != null) {
                if (!((Boolean) this.f26337b.m14652a(C2548c5.f23826w)).booleanValue() || (context = this.f26339d) == null) {
                    context = m15749b() != null ? m15749b().getContext() : C2782l.m14609p();
                }
                this.f26337b.m14693l().trackAndLaunchVideoClick(this.f26336a, mo14241e0, motionEvent, this, context);
                AbstractC2850x2.m15558a(this.f26328F, this.f26336a);
                this.f26323A++;
            }
        }
    }

    /* renamed from: a */
    private static boolean m12250a(boolean z, C2782l c2782l) {
        if (!((Boolean) c2782l.m14652a(C2548c5.f23667e2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c2782l.m14652a(C2548c5.f23676f2)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) c2782l.m14652a(C2548c5.f23694h2)).booleanValue();
    }
}
