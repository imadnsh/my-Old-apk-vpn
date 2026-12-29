package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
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
import com.applovin.impl.adview.AppLovinVideoView;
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
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0804Lz;
import p000.GD0;
import p000.RunnableC14292zy2;
import p000.ViewOnTouchListenerC10375bx2;
import p000.Zn2;

/* renamed from: com.applovin.impl.d2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2555d2 extends AbstractC2858y1 implements AppLovinCommunicatorSubscriber {

    /* renamed from: N */
    private final C2565e2 f23914N;

    /* renamed from: O */
    private MediaPlayer f23915O;

    /* renamed from: P */
    private final View f23916P;

    /* renamed from: Q */
    protected final AppLovinVideoView f23917Q;

    /* renamed from: R */
    protected final C2496a f23918R;

    /* renamed from: S */
    protected final C2518g f23919S;

    /* renamed from: T */
    protected C2623k0 f23920T;

    /* renamed from: U */
    protected final ImageView f23921U;

    /* renamed from: V */
    protected final ProgressBar f23922V;

    /* renamed from: W */
    protected ProgressBar f23923W;

    /* renamed from: X */
    protected ImageView f23924X;

    /* renamed from: Y */
    private final d f23925Y;

    /* renamed from: Z */
    private final Handler f23926Z;

    /* renamed from: a0 */
    private final Handler f23927a0;

    /* renamed from: b0 */
    protected final C2544c1 f23928b0;

    /* renamed from: c0 */
    protected final C2544c1 f23929c0;

    /* renamed from: d0 */
    private final boolean f23930d0;

    /* renamed from: e0 */
    protected boolean f23931e0;

    /* renamed from: f0 */
    protected long f23932f0;

    /* renamed from: g0 */
    private int f23933g0;

    /* renamed from: h0 */
    private int f23934h0;

    /* renamed from: i0 */
    protected boolean f23935i0;

    /* renamed from: j0 */
    private boolean f23936j0;

    /* renamed from: k0 */
    private final AtomicBoolean f23937k0;

    /* renamed from: l0 */
    private final AtomicBoolean f23938l0;

    /* renamed from: m0 */
    private long f23939m0;

    /* renamed from: n0 */
    private long f23940n0;

    /* renamed from: com.applovin.impl.d2$a */
    public class a implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ int f23941a;

        public a(int i) {
            this.f23941a = i;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            if (C2555d2.this.f23920T != null) {
                long seconds = this.f23941a - TimeUnit.MILLISECONDS.toSeconds(r0.f23917Q.getCurrentPosition());
                if (seconds <= 0) {
                    C2555d2.this.f26358w = true;
                } else if (C2555d2.this.m12082P()) {
                    C2555d2.this.f23920T.setProgress((int) seconds);
                }
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return C2555d2.this.m12082P();
        }
    }

    /* renamed from: com.applovin.impl.d2$b */
    public class b implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ Integer f23943a;

        public b(Integer num) {
            this.f23943a = num;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            C2555d2 c2555d2 = C2555d2.this;
            if (c2555d2.f23935i0) {
                c2555d2.f23922V.setVisibility(8);
            } else {
                C2555d2.this.f23922V.setProgress((int) ((c2555d2.f23917Q.getCurrentPosition() / C2555d2.this.f23932f0) * this.f23943a.intValue()));
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return !C2555d2.this.f23935i0;
        }
    }

    /* renamed from: com.applovin.impl.d2$c */
    public class c implements C2544c1.b {

        /* renamed from: a */
        final /* synthetic */ long f23945a;

        /* renamed from: b */
        final /* synthetic */ Integer f23946b;

        /* renamed from: c */
        final /* synthetic */ Long f23947c;

        public c(long j, Integer num, Long l) {
            this.f23945a = j;
            this.f23946b = num;
            this.f23947c = l;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            C2555d2.this.f23923W.setProgress((int) ((C2555d2.this.f26354s / this.f23945a) * this.f23946b.intValue()));
            C2555d2 c2555d2 = C2555d2.this;
            c2555d2.f26354s = this.f23947c.longValue() + c2555d2.f26354s;
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return C2555d2.this.f26354s < this.f23945a;
        }
    }

    /* renamed from: com.applovin.impl.d2$d */
    public class d implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private d() {
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            C2555d2.this.mo11826a(motionEvent);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/d2$d;->onCompletion(Landroid/media/MediaPlayer;)V");
            CreativeInfoManager.onVideoCompleted(C5666h.f41162a, mediaPlayer, "media-player");
            safedk_d2$d_onCompletion_92854d29803500430cfc4920a4041798(mediaPlayer);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            C2555d2.this.mo11830g(GD0.m2525g(i, "Video view error (", i2, ",", ")"));
            AppLovinVideoBridge.VideoViewPlay(C2555d2.this.f23917Q);
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            C2803p c2803p = C2555d2.this.f26338c;
            if (C2803p.m15039a()) {
                C2555d2.this.f26338c.m15050a("AppLovinFullscreenActivity", GD0.m2525g(i, "MediaPlayer Info: (", i2, ", ", ")"));
            }
            if (i == 701) {
                C2555d2.this.mo11823Q();
                return false;
            }
            if (i != 3) {
                if (i != 702) {
                    return false;
                }
                C2555d2.this.mo11821E();
                return false;
            }
            C2555d2.this.f23928b0.m11873b();
            C2555d2 c2555d2 = C2555d2.this;
            if (c2555d2.f23919S != null) {
                c2555d2.m12067O();
            }
            C2555d2.this.mo11821E();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            C2555d2.this.f23915O = mediaPlayer;
            mediaPlayer.setOnInfoListener(C2555d2.this.f23925Y);
            mediaPlayer.setOnErrorListener(C2555d2.this.f23925Y);
            float f = !C2555d2.this.f23931e0 ? 1 : 0;
            mediaPlayer.setVolume(f, f);
            C2555d2.this.f26357v = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            C2555d2.this.mo11829d(mediaPlayer.getDuration());
            C2555d2.this.mo11822N();
            C2803p c2803p = C2555d2.this.f26338c;
            if (C2803p.m15039a()) {
                C2555d2.this.f26338c.m15050a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + C2555d2.this.f23915O);
            }
        }

        public void safedk_d2$d_onCompletion_92854d29803500430cfc4920a4041798(MediaPlayer p0) {
            C2803p c2803p = C2555d2.this.f26338c;
            if (C2803p.m15039a()) {
                C2555d2.this.f26338c.m15050a("AppLovinFullscreenActivity", "Video completed");
            }
            C2555d2.this.f23936j0 = true;
            C2555d2 c2555d2 = C2555d2.this;
            if (!c2555d2.f26356u) {
                c2555d2.mo11824R();
            } else if (c2555d2.m15758h()) {
                C2555d2.this.mo12078A();
            }
        }

        public /* synthetic */ d(C2555d2 c2555d2, a aVar) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.d2$e */
    public class e implements View.OnClickListener {
        private e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2555d2 c2555d2 = C2555d2.this;
            if (view == c2555d2.f23919S) {
                c2555d2.m12083S();
                return;
            }
            if (view == c2555d2.f23921U) {
                c2555d2.mo11825T();
            } else if (C2803p.m15039a()) {
                C2555d2.this.f26338c.m15053b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        public /* synthetic */ e(C2555d2 c2555d2, a aVar) {
            this();
        }
    }

    public C2555d2(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(abstractC2770b, activity, map, c2782l, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f23914N = new C2565e2(this.f26336a, this.f26339d, this.f26337b);
        a aVar = null;
        this.f23924X = null;
        d dVar = new d(this, aVar);
        this.f23925Y = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f23926Z = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f23927a0 = handler2;
        C2544c1 c2544c1 = new C2544c1(handler, this.f26337b);
        this.f23928b0 = c2544c1;
        this.f23929c0 = new C2544c1(handler2, this.f26337b);
        boolean mo14235D0 = this.f26336a.mo14235D0();
        this.f23930d0 = mo14235D0;
        this.f23931e0 = AbstractC2817t7.m15225e(this.f26337b);
        this.f23934h0 = -1;
        this.f23937k0 = new AtomicBoolean();
        this.f23938l0 = new AtomicBoolean();
        this.f23939m0 = -2L;
        this.f23940n0 = 0L;
        if (!abstractC2770b.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
        this.f23917Q = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(dVar);
        appLovinVideoView.setOnCompletionListener(dVar);
        appLovinVideoView.setOnErrorListener(dVar);
        abstractC2770b.m14376i().putString("video_view_address", AbstractC2621j8.m12750a(appLovinVideoView));
        View view = new View(activity);
        this.f23916P = view;
        boolean z = false;
        view.setBackgroundColor(Color.argb(TelnetCommand.DONT, 0, 0, 0));
        if (((Boolean) c2782l.m14652a(C2548c5.f23783r1)).booleanValue()) {
            view.setOnTouchListener(new AppLovinTouchToClickListener(c2782l, C2548c5.f23665e0, activity, dVar));
        } else {
            appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(c2782l, C2548c5.f23665e0, activity, dVar));
            view.setOnTouchListener(new ViewOnTouchListenerC10375bx2(1));
        }
        e eVar = new e(this, aVar);
        if (abstractC2770b.m14371f0() >= 0) {
            C2518g c2518g = new C2518g(abstractC2770b.m14342X(), activity);
            this.f23919S = c2518g;
            c2518g.setVisibility(8);
            c2518g.setOnClickListener(eVar);
        } else {
            this.f23919S = null;
        }
        if (m12073a(this.f23931e0, c2782l)) {
            ImageView imageView = new ImageView(activity);
            this.f23921U = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(eVar);
            m12076e(this.f23931e0);
        } else {
            this.f23921U = null;
        }
        if (mo14235D0) {
            C2496a c2496a = new C2496a(activity, ((Integer) c2782l.m14652a(C2548c5.f23766p2)).intValue(), R.attr.progressBarStyleLarge);
            this.f23918R = c2496a;
            c2496a.setColor(Color.parseColor("#75FFFFFF"));
            c2496a.setBackgroundColor(Color.parseColor("#00000000"));
            c2496a.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.f23918R = null;
        }
        int m15751c = m15751c();
        if (((Boolean) c2782l.m14652a(C2548c5.f23624Z1)).booleanValue() && m15751c > 0) {
            z = true;
        }
        if (this.f23920T == null && z) {
            this.f23920T = new C2623k0(activity);
            int m14396t = abstractC2770b.m14396t();
            this.f23920T.setTextColor(m14396t);
            this.f23920T.setTextSize(((Integer) c2782l.m14652a(C2548c5.f23616Y1)).intValue());
            this.f23920T.setFinishedStrokeColor(m14396t);
            this.f23920T.setFinishedStrokeWidth(((Integer) c2782l.m14652a(C2548c5.f23608X1)).intValue());
            this.f23920T.setMax(m15751c);
            this.f23920T.setProgress(m15751c);
            c2544c1.m11872a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(m15751c));
        }
        if (!abstractC2770b.m14384m0()) {
            this.f23922V = null;
            return;
        }
        Long l = (Long) c2782l.m14652a(C2548c5.f23739m2);
        Integer num = (Integer) c2782l.m14652a(C2548c5.f23748n2);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.f23922V = progressBar;
        m12070a(progressBar, abstractC2770b.m14382l0(), num.intValue());
        c2544c1.m11872a("PROGRESS_BAR", l.longValue(), new b(num));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public /* synthetic */ void m12064K() {
        C2496a c2496a = this.f23918R;
        if (c2496a != null) {
            c2496a.m11462a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ void m12065L() {
        this.f26353r = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m12066M() {
        if (this.f23935i0) {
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
        if (this.f23934h0 < 0) {
            if (C2803p.m15039a()) {
                this.f26338c.m15050a("AppLovinFullscreenActivity", "Invalid last video position");
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Resuming video at position " + this.f23934h0 + "ms for MediaPlayer: " + this.f23915O);
        }
        this.f23917Q.seekTo(this.f23934h0);
        AppLovinVideoBridge.VideoViewPlay(this.f23917Q);
        this.f23928b0.m11873b();
        this.f23934h0 = -1;
        m15747a(new RunnableC14292zy2(this, 3), 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m12067O() {
        if (this.f23938l0.compareAndSet(false, true)) {
            m15745a(this.f23919S, this.f26336a.m14371f0(), new RunnableC14292zy2(this, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m12071a(View view, MotionEvent motionEvent) {
        return true;
    }

    /* renamed from: e */
    private void m12076e(boolean z) {
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f26339d.getDrawable(z ? C2912R.drawable.applovin_ic_unmute_to_mute : C2912R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable == null) {
            ImageViewUtils.setImageUri(this.f23921U, z ? this.f26336a.m14313I() : this.f26336a.m14367d0(), this.f26337b);
            return;
        }
        this.f23921U.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f23921U.setImageDrawable(animatedVectorDrawable);
        animatedVectorDrawable.start();
    }

    /* renamed from: f */
    private void m12077f(boolean z) {
        this.f23933g0 = m12079C();
        if (z) {
            AppLovinVideoBridge.VideoViewPause(this.f23917Q);
        } else {
            AppLovinVideoBridge.VideoViewStop(this.f23917Q);
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: A */
    public void mo12078A() {
        this.f23914N.mo11511a(this.f26347l);
        this.f26353r = SystemClock.elapsedRealtime();
    }

    /* renamed from: N */
    public void mo11822N() {
        long m14330R;
        long millis;
        if (this.f26336a.m14328Q() >= 0 || this.f26336a.m14330R() >= 0) {
            if (this.f26336a.m14328Q() >= 0) {
                m14330R = this.f26336a.m14328Q();
            } else {
                C2769a c2769a = (C2769a) this.f26336a;
                long j = this.f23932f0;
                long j2 = j > 0 ? j : 0L;
                if (c2769a.m14341W0()) {
                    int m14248k1 = (int) ((C2769a) this.f26336a).m14248k1();
                    if (m14248k1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(m14248k1);
                    } else {
                        int m14394s = (int) c2769a.m14394s();
                        if (m14394s > 0) {
                            millis = TimeUnit.SECONDS.toMillis(m14394s);
                        }
                    }
                    j2 += millis;
                }
                m14330R = (long) ((this.f26336a.m14330R() / 100.0d) * j2);
            }
            m15752c(m14330R);
        }
    }

    /* renamed from: P */
    public boolean m12082P() {
        return (this.f26358w || this.f23935i0 || !this.f23917Q.isPlaying()) ? false : true;
    }

    /* renamed from: Q */
    public void mo11823Q() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC14292zy2(this, 0));
    }

    /* renamed from: R */
    public void mo11824R() {
        C2555d2 c2555d2;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        m12077f(this.f26336a.m14368d1());
        long m14324O = this.f26336a.m14324O();
        if (m14324O > 0) {
            this.f26354s = 0L;
            Long l = (Long) this.f26337b.m14652a(C2548c5.f23811u2);
            Integer num = (Integer) this.f26337b.m14652a(C2548c5.f23838x2);
            ProgressBar progressBar = new ProgressBar(this.f26339d, null, R.attr.progressBarStyleHorizontal);
            this.f23923W = progressBar;
            m12070a(progressBar, this.f26336a.m14322N(), num.intValue());
            c2555d2 = this;
            this.f23929c0.m11872a("POSTITIAL_PROGRESS_BAR", l.longValue(), c2555d2.new c(m14324O, num, l));
            c2555d2.f23929c0.m11873b();
        } else {
            c2555d2 = this;
        }
        c2555d2.f23914N.m12135a(c2555d2.f26346k, c2555d2.f26345j, m15749b(), c2555d2.f23923W);
        StringBuilder sb = new StringBuilder("javascript:al_onPoststitialShow(");
        sb.append(c2555d2.f26361z);
        sb.append(",");
        mo12084a(AbstractC0804Lz.m4590g(c2555d2.f26323A, ");", sb), c2555d2.f26336a.m14406y());
        if (c2555d2.f26346k != null) {
            if (c2555d2.f26336a.m14394s() >= 0) {
                m15745a(c2555d2.f26346k, c2555d2.f26336a.m14394s(), new RunnableC14292zy2(this, 6));
            } else {
                c2555d2.f26346k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        C2518g c2518g = c2555d2.f26346k;
        if (c2518g != null) {
            arrayList.add(new C2647m4(c2518g, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        C2522k c2522k = c2555d2.f26345j;
        if (c2522k != null && c2522k.m11778a()) {
            C2522k c2522k2 = c2555d2.f26345j;
            arrayList.add(new C2647m4(c2522k2, FriendlyObstructionPurpose.NOT_VISIBLE, c2522k2.getIdentifier()));
        }
        ProgressBar progressBar2 = c2555d2.f23923W;
        if (progressBar2 != null) {
            arrayList.add(new C2647m4(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        c2555d2.f26336a.getAdEventTracker().m12815b(m15749b(), arrayList);
        m15763p();
        c2555d2.f23935i0 = true;
    }

    /* renamed from: S */
    public void m12083S() {
        this.f23939m0 = SystemClock.elapsedRealtime() - this.f23940n0;
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", GD0.m2527i(this.f23939m0, "ms", new StringBuilder("Attempting to skip video with skip time: ")));
        }
        mo11820D();
    }

    /* renamed from: T */
    public void mo11825T() {
        MediaPlayer mediaPlayer = this.f23915O;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f = this.f23931e0 ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f, f);
            boolean z = !this.f23931e0;
            this.f23931e0 = z;
            m12076e(z);
            m15748a(this.f23931e0, 0L);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void mo11829d(long j) {
        this.f23932f0 = j;
    }

    /* renamed from: g */
    public void mo11830g(String str) {
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f26338c;
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Encountered media error: ", str, " for ad: ");
            m4597n.append(this.f26336a);
            c2803p.m15053b("AppLovinFullscreenActivity", m4597n.toString());
        }
        if (this.f23937k0.compareAndSet(false, true)) {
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
        return "FullscreenVideoAdPresenter";
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: m */
    public void mo12089m() {
        super.m15743a(m12079C(), this.f23930d0, m12080F(), this.f23939m0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong(CreativeInfo.f40174c) == this.f26336a.getAdIdNumber() && this.f23930d0) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && !AbstractC2747s0.m14034a(i)) || this.f23936j0 || this.f23917Q.isPlaying()) {
                    return;
                }
                mo11830g("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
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
            if (this.f23930d0) {
                AppLovinCommunicator.getInstance(this.f26339d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.f23917Q;
            if (appLovinVideoView != null) {
                AppLovinVideoBridge.VideoViewPause(appLovinVideoView);
                AppLovinVideoBridge.VideoViewStop(this.f23917Q);
            }
            MediaPlayer mediaPlayer = this.f23915O;
            if (mediaPlayer != null) {
                AppLovinVideoBridge.MediaPlayerRelease(mediaPlayer);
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
        this.f23934h0 = this.f23917Q.getCurrentPosition();
        AppLovinVideoBridge.VideoViewPause(this.f23917Q);
        this.f23928b0.m11874c();
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Paused video at position " + this.f23934h0 + "ms");
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: w */
    public void mo11834w() {
        mo11827a((ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public /* synthetic */ void m12058H() {
        C2496a c2496a = this.f23918R;
        if (c2496a != null) {
            c2496a.m11463b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public /* synthetic */ void m12060I() {
        C2496a c2496a = this.f23918R;
        if (c2496a != null) {
            c2496a.m11462a();
            C2496a c2496a2 = this.f23918R;
            Objects.requireNonNull(c2496a2);
            m15747a(new Zn2(c2496a2, 16), 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public /* synthetic */ void m12062J() {
        this.f23939m0 = -1L;
        this.f23940n0 = SystemClock.elapsedRealtime();
    }

    /* renamed from: C */
    public int m12079C() {
        long currentPosition = this.f23917Q.getCurrentPosition();
        if (this.f23936j0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.f23932f0) * 100.0f) : this.f23933g0;
    }

    /* renamed from: D */
    public void mo11820D() {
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
            mo11824R();
        }
    }

    /* renamed from: E */
    public void mo11821E() {
        AppLovinSdkUtils.runOnUiThread(new RunnableC14292zy2(this, 4));
    }

    /* renamed from: F */
    public boolean m12080F() {
        if (this.f26333K && this.f26336a.m14356a1()) {
            return true;
        }
        return m12081G();
    }

    /* renamed from: G */
    public boolean m12081G() {
        return m12079C() >= this.f26336a.m14375h0();
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: b */
    public void mo12086b(long j) {
        m15747a(new RunnableC14292zy2(this, 2), j);
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: f */
    public void mo12088f() {
        super.mo12088f();
        this.f23914N.mo12133a((View) this.f23919S);
        if (!m15758h() || this.f23935i0) {
            mo12078A();
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11827a(ViewGroup viewGroup) {
        String str;
        this.f23914N.m12134a(this.f23921U, this.f23919S, this.f23918R, this.f23922V, this.f23920T, this.f23917Q, this.f23916P, m15749b(), this.f26345j, this.f23924X, viewGroup);
        if (AbstractC2710p0.m13662d() && (str = this.f26337b.m14700p0().getExtraParameters().get("audio_focus_request")) != null) {
            this.f23917Q.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        AppLovinVideoBridge.VideoViewSetVideoUri(this.f23917Q, this.f26336a.mo14251n0());
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        C2522k c2522k = this.f26345j;
        if (c2522k != null) {
            c2522k.m11779b();
        }
        AppLovinVideoBridge.VideoViewPlay(this.f23917Q);
        if (this.f23930d0) {
            mo11823Q();
        }
        SpecialsBridge.appLovinAdViewRenderAd(m15749b(), this.f26336a);
        if (this.f23919S != null) {
            this.f26337b.m14706s0().m12644a(new C2854x6(this.f26337b, "scheduleSkipButton", new RunnableC14292zy2(this, 5)), C2609i6.b.TIMEOUT, this.f26336a.m14373g0(), true);
        }
        super.m15750b(this.f23931e0);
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
    private void m12070a(ProgressBar progressBar, int i, int i2) {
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
            if (this.f23935i0) {
                this.f23929c0.m11873b();
                return;
            }
            return;
        }
        if (this.f23935i0) {
            this.f23929c0.m11874c();
        } else {
            mo11833v();
        }
    }

    @Override // com.applovin.impl.AbstractC2858y1
    /* renamed from: a */
    public void mo11828a(String str) {
        this.f23928b0.m11871a();
        this.f23929c0.m11871a();
        this.f23926Z.removeCallbacksAndMessages(null);
        this.f23927a0.removeCallbacksAndMessages(null);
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
    public void mo11826a(MotionEvent motionEvent) {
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
    private static boolean m12073a(boolean z, C2782l c2782l) {
        if (!((Boolean) c2782l.m14652a(C2548c5.f23667e2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) c2782l.m14652a(C2548c5.f23676f2)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) c2782l.m14652a(C2548c5.f23694h2)).booleanValue();
    }
}
