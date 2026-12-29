package com.vungle.ads.internal.p022ui.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.LiftoffMonetizeVideoBridge;
import com.safedk.android.utils.C5666h;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.p022ui.view.TextureViewSurfaceTextureListenerC6324d;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.nativead.InterfaceC6389b;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10987fk0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C9565Qx1;
import p000.C9619Rx1;
import p000.GD0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.ui.view.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TextureViewSurfaceTextureListenerC6324d extends FrameLayout implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public boolean f42667a;

    /* renamed from: b */
    public final ViewTreeObserver.OnScrollChangedListener f42668b;

    /* renamed from: c */
    public final ViewTreeObserver.OnGlobalLayoutListener f42669c;

    /* renamed from: d */
    public float f42670d;

    /* renamed from: e */
    public TextureView f42671e;

    /* renamed from: f */
    public Surface f42672f;

    /* renamed from: g */
    public MediaPlayer f42673g;

    /* renamed from: h */
    public Uri f42674h;

    /* renamed from: i */
    public AtomicBoolean f42675i;

    /* renamed from: j */
    public AtomicBoolean f42676j;

    /* renamed from: k */
    public boolean f42677k;

    /* renamed from: l */
    public boolean f42678l;

    /* renamed from: m */
    public int f42679m;

    /* renamed from: n */
    public int f42680n;

    /* renamed from: o */
    public boolean f42681o;

    /* renamed from: p */
    public boolean f42682p;

    /* renamed from: q */
    public boolean f42683q;

    /* renamed from: r */
    public int f42684r;

    /* renamed from: s */
    public int f42685s;

    /* renamed from: t */
    public InterfaceC6389b f42686t;

    /* renamed from: u */
    public InterfaceC6322b f42687u;

    /* renamed from: v */
    public int f42688v;

    /* renamed from: w */
    public final Handler f42689w;

    /* renamed from: x */
    public final RunnableC6321a f42690x;

    /* renamed from: y */
    public InterfaceC13254te0 f42691y;

    public /* synthetic */ TextureViewSurfaceTextureListenerC6324d(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static final void m28423a(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        textureViewSurfaceTextureListenerC6324d.m28431c();
    }

    /* renamed from: b */
    public static final void m28426b(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        textureViewSurfaceTextureListenerC6324d.m28431c();
    }

    public static /* synthetic */ void getMediaPlayerFactory$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getSurface$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTexture$vungle_ads_release$annotations() {
    }

    /* renamed from: c */
    public final void m28431c() {
        MediaPlayer mediaPlayer;
        Surface surface;
        if (this.f42667a) {
            if (!m28433e() || !this.f42677k || this.f42678l) {
                if (this.f42675i.get() && (mediaPlayer = this.f42673g) != null && mediaPlayer.isPlaying()) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("NativeAd-Video", "auto-pause: visibility NOT enough");
                    m28435g();
                    return;
                }
                return;
            }
            if (!this.f42675i.get() || (surface = this.f42672f) == null || !surface.isValid()) {
                m28439k();
                return;
            }
            MediaPlayer mediaPlayer2 = this.f42673g;
            if ((mediaPlayer2 == null || !mediaPlayer2.isPlaying()) && !this.f42683q) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("auto-resume: visibility OK, start() at pos=");
                MediaPlayer mediaPlayer3 = this.f42673g;
                m17298a.append(mediaPlayer3 != null ? Integer.valueOf(mediaPlayer3.getCurrentPosition()) : null);
                m17298a.append(" ms");
                AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
                MediaPlayer mediaPlayer4 = this.f42673g;
                if (mediaPlayer4 != null) {
                    LiftoffMonetizeVideoBridge.MediaPlayerStart(mediaPlayer4);
                }
                m28434f();
            }
        }
    }

    /* renamed from: d */
    public final void m28432d() {
        if (this.f42673g != null) {
            return;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) this.f42691y.invoke();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        mediaPlayer.setOnPreparedListener(new C9565Qx1(this, 1));
        mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: ay2
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                TextureViewSurfaceTextureListenerC6324d.m28425a(TextureViewSurfaceTextureListenerC6324d.this, mediaPlayer2, i, i2);
            }
        });
        mediaPlayer.setOnCompletionListener(new C9619Rx1(this, 1));
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: by2
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return TextureViewSurfaceTextureListenerC6324d.m28428b(TextureViewSurfaceTextureListenerC6324d.this, mediaPlayer2, i, i2);
            }
        });
        this.f42673g = mediaPlayer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* renamed from: e */
    public final boolean m28433e() {
        if (!isShown()) {
            return false;
        }
        if (!getGlobalVisibleRect(new Rect())) {
            return false;
        }
        long height = getHeight() * getWidth();
        return height > 0 && ((float) (r0.height() * r0.width())) / ((float) height) >= this.f42670d;
    }

    /* renamed from: f */
    public final void m28434f() {
        NativeVideoListener nativeVideoListener;
        this.f42689w.removeCallbacks(this.f42690x);
        this.f42689w.post(this.f42690x);
        InterfaceC6389b interfaceC6389b = this.f42686t;
        if (interfaceC6389b == null || (nativeVideoListener = ((C6333m) interfaceC6389b).getNativeVideoListener()) == null) {
            return;
        }
        nativeVideoListener.onVideoPlay();
    }

    /* renamed from: g */
    public final void m28435g() {
        Object m34972o;
        NativeVideoListener nativeVideoListener;
        MediaPlayer mediaPlayer = this.f42673g;
        if (mediaPlayer != null && this.f42675i.get() && mediaPlayer.isPlaying()) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("pauseInternal(): pos=");
            m17298a.append(mediaPlayer.getCurrentPosition());
            m17298a.append(" ms");
            AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
            LiftoffMonetizeVideoBridge.MediaPlayerPause(mediaPlayer);
            this.f42689w.removeCallbacks(this.f42690x);
            m28430b();
            InterfaceC6389b interfaceC6389b = this.f42686t;
            if (interfaceC6389b != null && (nativeVideoListener = ((C6333m) interfaceC6389b).getNativeVideoListener()) != null) {
                nativeVideoListener.onVideoPause();
            }
        } else {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("NativeAd-Video", "pauseInternal(): no-op (not playing or no player)");
        }
        try {
            m34972o = Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.f42679m);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object valueOf = Integer.valueOf(this.f42679m);
        if (m34972o instanceof C11411iI1) {
            m34972o = valueOf;
        }
        this.f42679m = ((Number) m34972o).intValue();
    }

    public final int getCurrentPositionMs() {
        Object m34972o;
        if (!this.f42675i.get()) {
            int i = this.f42679m;
            if (i < 0) {
                return 0;
            }
            return i;
        }
        try {
            MediaPlayer mediaPlayer = this.f42673g;
            m34972o = Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.f42679m);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object valueOf = Integer.valueOf(this.f42679m);
        if (m34972o instanceof C11411iI1) {
            m34972o = valueOf;
        }
        int intValue = ((Number) m34972o).intValue();
        if (intValue < 0) {
            return 0;
        }
        return intValue;
    }

    public final int getDurationMs() {
        return this.f42680n;
    }

    public final InterfaceC13254te0 getMediaPlayerFactory$vungle_ads_release() {
        return this.f42691y;
    }

    public final Surface getSurface$vungle_ads_release() {
        return this.f42672f;
    }

    public final TextureView getTexture$vungle_ads_release() {
        return this.f42671e;
    }

    /* renamed from: h */
    public final void m28436h() {
        this.f42678l = true;
        m28435g();
    }

    /* renamed from: i */
    public final void m28437i() {
        Surface surface;
        this.f42677k = true;
        this.f42678l = false;
        this.f42683q = false;
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("play(): prepared=");
        m17298a.append(this.f42675i);
        m17298a.append(", surfaceValid=");
        Surface surface2 = this.f42672f;
        m17298a.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        m17298a.append(", visible=");
        m17298a.append(m28433e());
        AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
        if (!this.f42675i.get() || (surface = this.f42672f) == null || !surface.isValid() || !m28433e()) {
            m28439k();
            return;
        }
        MediaPlayer mediaPlayer = this.f42673g;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            StringBuilder m17298a2 = AbstractC3251l.m17298a("play(): pos=");
            MediaPlayer mediaPlayer2 = this.f42673g;
            m17298a2.append(mediaPlayer2 != null ? Integer.valueOf(mediaPlayer2.getCurrentPosition()) : null);
            m17298a2.append(" ms");
            AbstractC6363v.m28583a("NativeAd-Video", m17298a2.toString());
            MediaPlayer mediaPlayer3 = this.f42673g;
            if (mediaPlayer3 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerStart(mediaPlayer3);
            }
            m28434f();
        }
    }

    /* renamed from: j */
    public final void m28438j() {
        if (this.f42677k && this.f42678l && !this.f42683q) {
            m28437i();
        }
    }

    /* renamed from: k */
    public final void m28439k() {
        Object m34972o;
        Uri uri;
        try {
            uri = this.f42674h;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (uri != null && !this.f42675i.get() && !this.f42676j.get()) {
            m28432d();
            this.f42676j.set(true);
            this.f42675i.set(false);
            MediaPlayer mediaPlayer = this.f42673g;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            MediaPlayer mediaPlayer2 = this.f42673g;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setLooping(this.f42682p);
            }
            MediaPlayer mediaPlayer3 = this.f42673g;
            if (mediaPlayer3 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerSetSurface(mediaPlayer3, this.f42672f);
            }
            MediaPlayer mediaPlayer4 = this.f42673g;
            if (mediaPlayer4 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerSetDataSource(mediaPlayer4, getContext(), uri);
            }
            boolean z = AbstractC6364w.f42790a;
            StringBuilder sb = new StringBuilder("prepareAsync(): uri=");
            sb.append(uri);
            sb.append(", surfaceValid=");
            Surface surface = this.f42672f;
            m34972o = null;
            sb.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
            AbstractC6363v.m28583a("NativeAd-Video", sb.toString());
            MediaPlayer mediaPlayer5 = this.f42673g;
            if (mediaPlayer5 != null) {
                mediaPlayer5.prepareAsync();
                m34972o = Ti2.f14964a;
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                String valueOf = String.valueOf(m31478a.getLocalizedMessage());
                InterfaceC6389b interfaceC6389b = this.f42686t;
                if (interfaceC6389b != null) {
                    ((C6333m) interfaceC6389b).m28464a(valueOf, -1);
                }
            }
        }
    }

    /* renamed from: l */
    public final void m28440l() {
        Object m34972o;
        Object m34972o2;
        Object obj = Ti2.f14964a;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "release()");
        StringBuilder sb = new StringBuilder("pause() at pos=");
        MediaPlayer mediaPlayer = this.f42673g;
        sb.append(mediaPlayer != null ? Integer.valueOf(mediaPlayer.getCurrentPosition()) : null);
        sb.append(" ms");
        AbstractC6363v.m28583a("NativeAd-Video", sb.toString());
        this.f42678l = true;
        this.f42677k = false;
        m28435g();
        this.f42689w.removeCallbacks(this.f42690x);
        try {
            MediaPlayer mediaPlayer2 = this.f42673g;
            if (mediaPlayer2 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerSetSurface(mediaPlayer2, null);
                m34972o = obj;
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-Video", "Failed to clear Surface", m31478a);
        }
        try {
            MediaPlayer mediaPlayer3 = this.f42673g;
            if (mediaPlayer3 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerStop(mediaPlayer3);
                m34972o2 = obj;
            } else {
                m34972o2 = null;
            }
        } catch (Throwable th2) {
            m34972o2 = AbstractC13426uh0.m34972o(th2);
        }
        Throwable m31478a2 = C11574jI1.m31478a(m34972o2);
        if (m31478a2 != null) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-Video", "Failed to stop MediaPlayer", m31478a2);
        }
        try {
            MediaPlayer mediaPlayer4 = this.f42673g;
            if (mediaPlayer4 != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerRelease(mediaPlayer4);
            } else {
                obj = null;
            }
        } catch (Throwable th3) {
            obj = AbstractC13426uh0.m34972o(th3);
        }
        Throwable m31478a3 = C11574jI1.m31478a(obj);
        if (m31478a3 != null) {
            boolean z4 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-Video", "Failed to release MediaPlayer", m31478a3);
        }
        this.f42673g = null;
        Surface surface = this.f42672f;
        if (surface != null) {
            surface.release();
        }
        this.f42672f = null;
        this.f42675i.set(false);
        this.f42676j.set(false);
    }

    /* renamed from: m */
    public final void m28441m() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "setAutoVisibility enabled=true threshold=0.01");
        this.f42667a = true;
        this.f42670d = C10987fk0.m29585q(0.01f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        m28431c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "onAttachedToWindow()");
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.f42668b);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f42669c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "onDetachedFromWindow()");
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.f42668b);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f42669c);
        m28435g();
        Surface surface = this.f42672f;
        if (surface != null) {
            surface.release();
        }
        this.f42672f = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Object m34972o;
        AbstractC10379bz0.m10865q(surfaceTexture, "st");
        Surface surface = this.f42672f;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f42672f = surface2;
        try {
            MediaPlayer mediaPlayer = this.f42673g;
            if (mediaPlayer != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerSetSurface(mediaPlayer, surface2);
                m34972o = Ti2.f14964a;
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-Video", "Failed to set surface", m31478a);
        }
        boolean z2 = m34972o instanceof C11411iI1;
        boolean z3 = AbstractC6364w.f42790a;
        StringBuilder m2533o = GD0.m2533o(i, "onSurfaceTextureAvailable(): ", i2, " x ", ", prepared=");
        m2533o.append(this.f42675i);
        m2533o.append(", wantPlay=");
        m2533o.append(this.f42677k);
        m2533o.append(", surfaceRet=");
        m2533o.append(!z2);
        AbstractC6363v.m28583a("NativeAd-Video", m2533o.toString());
        if (!z2 && this.f42675i.get() && this.f42677k) {
            StringBuilder m17298a = AbstractC3251l.m17298a("onSurfaceTextureAvailable and videoCompleted=");
            m17298a.append(this.f42683q);
            AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
            if (this.f42683q) {
                int i3 = this.f42680n;
                if (i3 < 0) {
                    i3 = 0;
                }
                this.f42679m = i3;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("seekTo ");
                m17298a2.append(this.f42679m);
                AbstractC6363v.m28583a("NativeAd-Video", m17298a2.toString());
                if (this.f42675i.get()) {
                    MediaPlayer mediaPlayer2 = this.f42673g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(this.f42679m);
                    }
                    m28430b();
                }
                MediaPlayer mediaPlayer3 = this.f42673g;
                if (mediaPlayer3 != null) {
                    LiftoffMonetizeVideoBridge.MediaPlayerStart(mediaPlayer3);
                }
                MediaPlayer mediaPlayer4 = this.f42673g;
                if (mediaPlayer4 != null) {
                    LiftoffMonetizeVideoBridge.MediaPlayerPause(mediaPlayer4);
                }
            } else {
                MediaPlayer mediaPlayer5 = this.f42673g;
                if (mediaPlayer5 != null) {
                    LiftoffMonetizeVideoBridge.MediaPlayerStart(mediaPlayer5);
                }
                m28434f();
            }
        } else {
            m28439k();
        }
        m28429a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Object m34972o;
        AbstractC10379bz0.m10865q(surfaceTexture, "st");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "onSurfaceTextureDestroyed()");
        m28435g();
        try {
            MediaPlayer mediaPlayer = this.f42673g;
            if (mediaPlayer != null) {
                LiftoffMonetizeVideoBridge.MediaPlayerSetSurface(mediaPlayer, null);
                m34972o = Ti2.f14964a;
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-Video", "Failed to clear surface", m31478a);
        }
        Surface surface = this.f42672f;
        if (surface != null) {
            surface.release();
        }
        this.f42672f = null;
        this.f42689w.removeCallbacks(this.f42690x);
        m28430b();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        AbstractC10379bz0.m10865q(surfaceTexture, "st");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "onSurfaceTextureSizeChanged() width=" + i + " height=" + i2);
        m28429a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        AbstractC10379bz0.m10865q(surfaceTexture, "st");
    }

    public final void setLooping(boolean z) {
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("setLooping to ");
        m17298a.append(this.f42682p);
        AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
        this.f42682p = z;
        MediaPlayer mediaPlayer = this.f42673g;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setLooping(z);
    }

    public final void setMediaPlayerFactory$vungle_ads_release(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "<set-?>");
        this.f42691y = interfaceC13254te0;
    }

    public final void setMuted(boolean z) {
        boolean z2 = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "setMuted to " + z);
        this.f42681o = z;
        float f = z ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f;
        MediaPlayer mediaPlayer = this.f42673g;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
        InterfaceC6389b interfaceC6389b = this.f42686t;
        if (interfaceC6389b != null) {
            C6333m c6333m = (C6333m) interfaceC6389b;
            if (z) {
                C6252r1.m28294a(c6333m.getInternal(), "video.mute");
                c6333m.getInternal().m28296a(9, (Map) null);
                NativeVideoListener nativeVideoListener = c6333m.getNativeVideoListener();
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoMute();
                    return;
                }
                return;
            }
            C6252r1.m28294a(c6333m.getInternal(), "video.unmute");
            c6333m.getInternal().m28296a(10, (Map) null);
            NativeVideoListener nativeVideoListener2 = c6333m.getNativeVideoListener();
            if (nativeVideoListener2 != null) {
                nativeVideoListener2.onVideoUnmute();
            }
        }
    }

    public final void setSource(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "uri");
        this.f42674h = uri;
        this.f42675i.set(false);
        this.f42676j.set(false);
        this.f42684r = 0;
        this.f42685s = 0;
        m28439k();
    }

    public final void setSurface$vungle_ads_release(Surface surface) {
        this.f42672f = surface;
    }

    public final void setTexture$vungle_ads_release(TextureView textureView) {
        AbstractC10379bz0.m10865q(textureView, "<set-?>");
        this.f42671e = textureView;
    }

    public final void setVideoLifecycleCallback(InterfaceC6389b interfaceC6389b) {
        AbstractC10379bz0.m10865q(interfaceC6389b, "lifecycleCallback");
        this.f42686t = interfaceC6389b;
    }

    public final void setVideoTransformCallback$vungle_ads_release(InterfaceC6322b interfaceC6322b) {
        this.f42687u = interfaceC6322b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureViewSurfaceTextureListenerC6324d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC10379bz0.m10865q(context, "context");
        this.f42668b = new ViewTreeObserver.OnScrollChangedListener() { // from class: cy2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                TextureViewSurfaceTextureListenerC6324d.m28426b(TextureViewSurfaceTextureListenerC6324d.this);
            }
        };
        this.f42669c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: dy2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                TextureViewSurfaceTextureListenerC6324d.m28423a(TextureViewSurfaceTextureListenerC6324d.this);
            }
        };
        this.f42670d = 0.01f;
        TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(this);
        this.f42671e = textureView;
        this.f42675i = new AtomicBoolean(false);
        this.f42676j = new AtomicBoolean(false);
        this.f42688v = -1;
        this.f42689w = new Handler(Looper.getMainLooper());
        this.f42690x = new RunnableC6321a(this);
        this.f42691y = C6323c.f42666a;
        setClickable(false);
        setFocusable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.f42671e, new FrameLayout.LayoutParams(-1, -1));
    }

    /* renamed from: a */
    public static final void m28424a(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d, MediaPlayer mediaPlayer) {
        Surface surface;
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        InterfaceC6389b interfaceC6389b = textureViewSurfaceTextureListenerC6324d.f42686t;
        if (interfaceC6389b != null) {
            ((C6333m) interfaceC6389b).m28466b();
        }
        textureViewSurfaceTextureListenerC6324d.f42680n = mediaPlayer.getDuration();
        textureViewSurfaceTextureListenerC6324d.f42676j.set(false);
        textureViewSurfaceTextureListenerC6324d.f42675i.set(true);
        int i = textureViewSurfaceTextureListenerC6324d.f42679m;
        if (i > 0) {
            mediaPlayer.seekTo(i);
        }
        float f = textureViewSurfaceTextureListenerC6324d.f42681o ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f;
        MediaPlayer mediaPlayer2 = textureViewSurfaceTextureListenerC6324d.f42673g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(f, f);
        }
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("onPrepared(): duration=");
        m17298a.append(textureViewSurfaceTextureListenerC6324d.f42680n);
        m17298a.append(" ms lastPos=");
        m17298a.append(textureViewSurfaceTextureListenerC6324d.f42679m);
        m17298a.append(" wantPlay=");
        m17298a.append(textureViewSurfaceTextureListenerC6324d.f42677k);
        AbstractC6363v.m28583a("NativeAd-Video", m17298a.toString());
        if (textureViewSurfaceTextureListenerC6324d.f42677k && (surface = textureViewSurfaceTextureListenerC6324d.f42672f) != null && surface.isValid()) {
            AbstractC6363v.m28583a("NativeAd-Video", "start video on prepared.");
            LiftoffMonetizeVideoBridge.MediaPlayerStart(mediaPlayer);
            textureViewSurfaceTextureListenerC6324d.m28434f();
        }
    }

    /* renamed from: b */
    public static final void m28427b(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d, MediaPlayer mediaPlayer) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-Video", "onCompletion()");
        textureViewSurfaceTextureListenerC6324d.f42679m = textureViewSurfaceTextureListenerC6324d.f42680n;
        textureViewSurfaceTextureListenerC6324d.f42683q = true;
        textureViewSurfaceTextureListenerC6324d.f42689w.removeCallbacks(textureViewSurfaceTextureListenerC6324d.f42690x);
        textureViewSurfaceTextureListenerC6324d.m28430b();
        textureViewSurfaceTextureListenerC6324d.f42688v = 100;
        InterfaceC6389b interfaceC6389b = textureViewSurfaceTextureListenerC6324d.f42686t;
        if (interfaceC6389b != null) {
            ((C6333m) interfaceC6389b).m28463a(100);
        }
        InterfaceC6389b interfaceC6389b2 = textureViewSurfaceTextureListenerC6324d.f42686t;
        if (interfaceC6389b2 != null) {
            C6333m c6333m = (C6333m) interfaceC6389b2;
            C6252r1.m28294a(c6333m.getInternal(), "video.close");
            c6333m.getInternal().m28296a(3, (Map) null);
            NativeVideoListener nativeVideoListener = c6333m.getNativeVideoListener();
            if (nativeVideoListener != null) {
                nativeVideoListener.onVideoEnd();
            }
        }
    }

    /* renamed from: b */
    public static final boolean m28428b(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d, MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28589c("NativeAd-Video", "onError(): what=" + i + ", extra=" + i2);
        textureViewSurfaceTextureListenerC6324d.f42676j.set(false);
        textureViewSurfaceTextureListenerC6324d.f42675i.set(false);
        String valueOf = String.valueOf(i2);
        InterfaceC6389b interfaceC6389b = textureViewSurfaceTextureListenerC6324d.f42686t;
        if (interfaceC6389b == null) {
            return true;
        }
        ((C6333m) interfaceC6389b).m28464a(valueOf, i);
        return true;
    }

    /* renamed from: a */
    public static final void m28425a(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d, MediaPlayer mediaPlayer, int i, int i2) {
        AbstractC10379bz0.m10865q(textureViewSurfaceTextureListenerC6324d, "this$0");
        if (i <= 0 || i2 <= 0) {
            return;
        }
        textureViewSurfaceTextureListenerC6324d.f42684r = i;
        textureViewSurfaceTextureListenerC6324d.f42685s = i2;
        SurfaceTexture surfaceTexture = textureViewSurfaceTextureListenerC6324d.f42671e.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        textureViewSurfaceTextureListenerC6324d.m28429a();
    }

    /* renamed from: b */
    public final void m28430b() {
        int m29587r;
        int i = this.f42680n;
        if (i <= 0 || !this.f42675i.get() || (m29587r = C10987fk0.m29587r((int) ((getCurrentPositionMs() * 100) / i), 0, 100)) == this.f42688v) {
            return;
        }
        this.f42688v = m29587r;
        InterfaceC6389b interfaceC6389b = this.f42686t;
        if (interfaceC6389b != null) {
            ((C6333m) interfaceC6389b).m28463a(m29587r);
        }
    }

    /* renamed from: a */
    public final void m28429a() {
        float f;
        if (this.f42684r <= 0 || this.f42685s <= 0) {
            return;
        }
        int width = this.f42671e.getWidth();
        int height = this.f42671e.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f2 = width;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = this.f42684r / this.f42685s;
        Matrix matrix = new Matrix();
        if (f4 > f5) {
            f = f3 / this.f42685s;
        } else {
            f = f2 / this.f42684r;
        }
        matrix.setScale((this.f42684r * f) / f2, (this.f42685s * f) / f3, f2 / 2.0f, f3 / 2.0f);
        this.f42671e.setTransform(matrix);
        this.f42671e.invalidate();
        float f6 = (f2 - (this.f42684r * f)) / 2.0f;
        float f7 = (f3 - (this.f42685s * f)) / 2.0f;
        InterfaceC6322b interfaceC6322b = this.f42687u;
        if (interfaceC6322b != null) {
            interfaceC6322b.mo28422a(this.f42671e.getX() + f6, this.f42671e.getY() + f7);
        }
    }
}
