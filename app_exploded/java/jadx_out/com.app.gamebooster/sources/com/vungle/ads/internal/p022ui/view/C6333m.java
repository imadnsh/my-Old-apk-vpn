package com.vungle.ads.internal.p022ui.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.C5844R;
import com.vungle.ads.NativeVideoPlaybackError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import com.vungle.ads.internal.util.C6366y;
import com.vungle.ads.internal.util.InterfaceC6365x;
import com.vungle.ads.nativead.InterfaceC6388a;
import com.vungle.ads.nativead.InterfaceC6389b;
import io.sentry.util.C7391g;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Ti2;
import p000.ViewOnClickListenerC7924pv;

/* renamed from: com.vungle.ads.internal.ui.view.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6333m extends C6325e implements InterfaceC6388a, InterfaceC6389b, InterfaceC6365x {

    /* renamed from: d */
    public TextureViewSurfaceTextureListenerC6324d f42707d;

    /* renamed from: e */
    public ImageView f42708e;

    /* renamed from: f */
    public WeakReference f42709f;

    /* renamed from: g */
    public final AtomicBoolean f42710g;

    /* renamed from: h */
    public final AtomicBoolean f42711h;

    /* renamed from: i */
    public final AtomicBoolean f42712i;

    /* renamed from: j */
    public final AtomicBoolean f42713j;

    /* renamed from: k */
    public final AtomicBoolean f42714k;

    /* renamed from: l */
    public final AtomicBoolean f42715l;

    /* renamed from: m */
    public final C6143n2 f42716m;

    /* renamed from: n */
    public final C6366y f42717n;

    /* renamed from: o */
    public final AtomicBoolean f42718o;

    /* renamed from: p */
    public final AtomicBoolean f42719p;

    /* renamed from: q */
    public final C6332l f42720q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6333m(Context context, C6252r1 c6252r1) {
        super(context, c6252r1);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6252r1, RedirectEvent.f40731i);
        this.f42710g = new AtomicBoolean(false);
        this.f42711h = new AtomicBoolean(false);
        this.f42712i = new AtomicBoolean(false);
        this.f42713j = new AtomicBoolean(false);
        this.f42714k = new AtomicBoolean(false);
        this.f42715l = new AtomicBoolean(false);
        this.f42716m = new C6143n2(Sdk.SDKMetric.SDKMetricType.NATIVE_VIDEO_PREPARE_DURATION_MS);
        this.f42717n = new C6366y();
        this.f42718o = new AtomicBoolean(false);
        this.f42719p = new AtomicBoolean(false);
        this.f42720q = new C6332l(this);
    }

    public static /* synthetic */ void getVideoView$annotations() {
    }

    /* renamed from: b */
    public final void m28466b() {
        this.f42716m.mo28076d();
        AnalyticsClient.m27564a(AnalyticsClient.INSTANCE, this.f42716m, getInternal().f42624m, 4);
    }

    @Override // com.vungle.ads.internal.p022ui.view.C6325e, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public int getCurrentTime() {
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d != null) {
            return textureViewSurfaceTextureListenerC6324d.getCurrentPositionMs();
        }
        return 0;
    }

    public int getDuration() {
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d != null) {
            return textureViewSurfaceTextureListenerC6324d.getDurationMs();
        }
        return 0;
    }

    public final TextureViewSurfaceTextureListenerC6324d getVideoView() {
        return this.f42707d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Object m34972o;
        super.onAttachedToWindow();
        try {
            if (!this.f42718o.getAndSet(true)) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("NativeAd-VideoContentView", "registerReceiver()");
                this.f42719p.set(false);
                this.f42717n.m28592a(this);
                getContext().registerReceiver(this.f42717n, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-VideoContentView", "registerReceiver", m31478a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object m34972o;
        super.onDetachedFromWindow();
        try {
            if (this.f42718o.getAndSet(false)) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.f42717n.m28592a(null);
                getContext().unregisterReceiver(this.f42717n);
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-VideoContentView", "unregisterReceiver", m31478a);
        }
    }

    @Override // com.vungle.ads.internal.p022ui.view.C6325e, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setVideoView(TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d) {
        this.f42707d = textureViewSurfaceTextureListenerC6324d;
    }

    /* renamed from: a */
    public static final void m28462a(C6333m c6333m, View view) {
        AbstractC10379bz0.m10865q(c6333m, "this$0");
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = c6333m.f42707d;
        if (textureViewSurfaceTextureListenerC6324d != null) {
            boolean z = textureViewSurfaceTextureListenerC6324d.f42681o;
            textureViewSurfaceTextureListenerC6324d.setMuted(!z);
            if (z) {
                ImageView imageView = c6333m.f42708e;
                if (imageView != null) {
                    imageView.setImageResource(C5844R.drawable.liftoff_icon_unmute);
                    return;
                }
                return;
            }
            ImageView imageView2 = c6333m.f42708e;
            if (imageView2 != null) {
                imageView2.setImageResource(C5844R.drawable.liftoff_icon_mute);
            }
        }
    }

    @Override // com.vungle.ads.internal.p022ui.view.C6325e
    /* renamed from: a */
    public final void mo28443a(Context context) {
        Activity activity;
        AbstractC10379bz0.m10865q(context, "context");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-VideoContentView", "initView");
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(8);
        }
        C6345d c6345d = C6345d.f42751f;
        AbstractC6339a.m28496a(this.f42720q);
        boolean m28317t = getInternal().m28317t();
        AbstractC6363v.m28583a("NativeAd-VideoContentView", "startMuted=" + m28317t);
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = new TextureViewSurfaceTextureListenerC6324d(context);
        this.f42707d = textureViewSurfaceTextureListenerC6324d;
        textureViewSurfaceTextureListenerC6324d.setMuted(m28317t);
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d2 = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d2 != null) {
            textureViewSurfaceTextureListenerC6324d2.setLooping(false);
        }
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d3 = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d3 != null) {
            textureViewSurfaceTextureListenerC6324d3.m28441m();
        }
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d4 = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d4 != null) {
            textureViewSurfaceTextureListenerC6324d4.setVideoLifecycleCallback(this);
        }
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d5 = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d5 != null) {
            textureViewSurfaceTextureListenerC6324d5.setVideoTransformCallback$vungle_ads_release(new C7391g(this, 2));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d6 = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d6 != null) {
            textureViewSurfaceTextureListenerC6324d6.setLayoutParams(layoutParams);
        }
        addView(this.f42707d);
        this.f42708e = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(5);
        layoutParams2.addRule(6);
        ImageView imageView = this.f42708e;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams2);
        }
        ImageView imageView2 = this.f42708e;
        if (imageView2 != null) {
            imageView2.setClickable(true);
        }
        ImageView imageView3 = this.f42708e;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new ViewOnClickListenerC7924pv(this, 24));
        }
        if (m28317t) {
            ImageView imageView4 = this.f42708e;
            if (imageView4 != null) {
                imageView4.setImageResource(C5844R.drawable.liftoff_icon_mute);
            }
        } else {
            ImageView imageView5 = this.f42708e;
            if (imageView5 != null) {
                imageView5.setImageResource(C5844R.drawable.liftoff_icon_unmute);
            }
        }
        addView(this.f42708e);
        ImageView imageView6 = this.f42708e;
        if (imageView6 != null) {
            imageView6.bringToFront();
        }
        requestLayout();
        Object obj = null;
        try {
            if (!(context instanceof Activity)) {
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        AbstractC10379bz0.m10864p(context, "ctx.baseContext");
                    }
                }
            } else {
                activity = (Activity) context;
            }
            if (activity != null) {
                this.f42709f = new WeakReference(activity);
            }
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder sb = new StringBuilder();
            sb.append("adActivity=");
            WeakReference weakReference = this.f42709f;
            sb.append(weakReference != null ? (Activity) weakReference.get() : null);
            AbstractC6363v.m28583a("NativeAd-VideoContentView", sb.toString());
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        this.f42716m.mo28077e();
        try {
            Uri parse = Uri.parse(getInternal().m28311n());
            AbstractC10379bz0.m10864p(parse, "parse(this)");
            TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d7 = this.f42707d;
            if (textureViewSurfaceTextureListenerC6324d7 != null) {
                textureViewSurfaceTextureListenerC6324d7.setSource(parse);
            }
            TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d8 = this.f42707d;
            if (textureViewSurfaceTextureListenerC6324d8 != null) {
                textureViewSurfaceTextureListenerC6324d8.m28437i();
                obj = Ti2.f14964a;
            }
        } catch (Throwable th2) {
            obj = AbstractC13426uh0.m34972o(th2);
        }
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            m28464a(String.valueOf(m31478a.getLocalizedMessage()), -2);
        }
    }

    /* renamed from: a */
    public static final void m28461a(C6333m c6333m, float f, float f2) {
        AbstractC10379bz0.m10865q(c6333m, "this$0");
        ImageView imageView = c6333m.f42708e;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        ImageView imageView2 = c6333m.f42708e;
        if (imageView2 == null) {
            return;
        }
        imageView2.setTranslationY(f2);
    }

    @Override // com.vungle.ads.internal.util.InterfaceC6365x
    /* renamed from: a */
    public final void mo28465a(boolean z) {
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d;
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d2 = this.f42707d;
        Boolean valueOf = textureViewSurfaceTextureListenerC6324d2 != null ? Boolean.valueOf(textureViewSurfaceTextureListenerC6324d2.f42681o) : null;
        boolean z2 = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-VideoContentView", "silentModeEnabled=" + z + " currentIsMuted=" + valueOf);
        if (!this.f42719p.getAndSet(true) || valueOf == null || Boolean.valueOf(z).equals(valueOf) || (textureViewSurfaceTextureListenerC6324d = this.f42707d) == null) {
            return;
        }
        boolean z3 = textureViewSurfaceTextureListenerC6324d.f42681o;
        textureViewSurfaceTextureListenerC6324d.setMuted(!z3);
        if (!z3) {
            ImageView imageView = this.f42708e;
            if (imageView != null) {
                imageView.setImageResource(C5844R.drawable.liftoff_icon_mute);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f42708e;
        if (imageView2 != null) {
            imageView2.setImageResource(C5844R.drawable.liftoff_icon_unmute);
        }
    }

    /* renamed from: a */
    public final void m28463a(int i) {
        if (1 <= i && i < 25) {
            if (this.f42710g.compareAndSet(false, true)) {
                int duration = getDuration();
                Pair pair = new Pair("OM_KEY_DURATION", Integer.valueOf(duration));
                TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = this.f42707d;
                Map m29437j0 = AbstractC10949fW0.m29437j0(pair, new Pair("OM_KEY_VOLUME", Integer.valueOf(!AbstractC10379bz0.m10859k(textureViewSurfaceTextureListenerC6324d != null ? Boolean.valueOf(textureViewSurfaceTextureListenerC6324d.f42681o) : null, Boolean.TRUE) ? 1 : 0)));
                getInternal().m28301a(String.valueOf(duration));
                getInternal().m28296a(4, m29437j0);
                return;
            }
            return;
        }
        if (25 <= i && i < 50) {
            if (this.f42711h.compareAndSet(false, true)) {
                C6252r1.m28294a(getInternal(), "checkpoint.25");
                getInternal().m28296a(5, (Map) null);
                return;
            }
            return;
        }
        if (50 <= i && i < 75) {
            if (this.f42712i.compareAndSet(false, true)) {
                C6252r1.m28294a(getInternal(), "checkpoint.50");
                getInternal().m28296a(6, (Map) null);
                return;
            }
            return;
        }
        if (75 <= i && i < 100) {
            if (this.f42713j.compareAndSet(false, true)) {
                C6252r1.m28294a(getInternal(), "checkpoint.75");
                getInternal().m28296a(7, (Map) null);
                return;
            }
            return;
        }
        if (i < 100 || !this.f42714k.compareAndSet(false, true)) {
            return;
        }
        C6252r1.m28294a(getInternal(), "checkpoint.100");
    }

    /* renamed from: a */
    public final void m28464a(String str, int i) {
        AbstractC10379bz0.m10865q(str, "extra");
        if (this.f42715l.getAndSet(true)) {
            return;
        }
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "context");
        super.mo28443a(context);
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(0);
        }
        ImageView imageView = this.f42708e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d != null) {
            textureViewSurfaceTextureListenerC6324d.setVisibility(8);
        }
        new NativeVideoPlaybackError("w=" + i + " e=" + str + " url=" + getInternal().m28312o()).setLogEntry$vungle_ads_release(getInternal().m28400e()).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // com.vungle.ads.internal.p022ui.view.C6325e
    /* renamed from: a */
    public final void mo28442a() {
        Object m34972o;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-VideoContentView", "destroy()");
        try {
            if (this.f42718o.getAndSet(false)) {
                AbstractC6363v.m28583a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.f42717n.m28592a(null);
                getContext().unregisterReceiver(this.f42717n);
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-VideoContentView", "unregisterReceiver", m31478a);
        }
        WeakReference weakReference = this.f42709f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f42709f = null;
        C6345d c6345d = C6345d.f42751f;
        AbstractC6339a.m28499b(this.f42720q);
        TextureViewSurfaceTextureListenerC6324d textureViewSurfaceTextureListenerC6324d = this.f42707d;
        if (textureViewSurfaceTextureListenerC6324d != null) {
            textureViewSurfaceTextureListenerC6324d.m28440l();
        }
        this.f42707d = null;
        super.mo28442a();
    }
}
