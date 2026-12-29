package com.vungle.ads.internal.p022ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6377x0;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6039f4;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.omsdk.C6189d;
import com.vungle.ads.internal.omsdk.C6190e;
import com.vungle.ads.internal.p022ui.view.C6330j;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import com.vungle.ads.internal.presenter.C6204a;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.presenter.InterfaceC6213e0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import com.vungle.ads.internal.util.C6362u;
import com.vungle.ads.internal.util.C6366y;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10853et2;
import p000.AbstractC1139R2;
import p000.AbstractC12631pn2;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC1675ZH;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C0367Fb;
import p000.C14213zX1;
import p000.C6643gf;
import p000.C9670Sw0;
import p000.OM0;
import p000.Qt2;
import p000.Rt2;
import p000.Tt2;
import p000.Ut2;
import p000.Vt2;

/* renamed from: com.vungle.ads.internal.ui.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractActivityC6310l extends Activity {

    /* renamed from: i */
    public static volatile C6377x0 f42642i;

    /* renamed from: j */
    public static volatile C6204a f42643j;

    /* renamed from: a */
    public C6235u f42644a;

    /* renamed from: b */
    public C6039f4 f42645b;

    /* renamed from: c */
    public C6377x0 f42646c;

    /* renamed from: d */
    public Object f42647d;

    /* renamed from: f */
    public C6362u f42649f;

    /* renamed from: e */
    public final C6366y f42648e = new C6366y();

    /* renamed from: g */
    public final C6300b f42650g = new C6300b(this);

    /* renamed from: h */
    public final AtomicBoolean f42651h = new AtomicBoolean(false);

    static {
        new C6299a();
    }

    /* renamed from: b */
    public static final void m28418b(AbstractActivityC6310l abstractActivityC6310l) {
        AbstractC10379bz0.m10865q(abstractActivityC6310l, "this$0");
        C6235u c6235u = abstractActivityC6310l.f42644a;
        if (c6235u != null) {
            c6235u.m28275e();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41165d, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("AdActivity", new C6301c(i, i2, intent));
        if (i == 10001) {
            this.f42651h.set(false);
            C6235u c6235u = this.f42644a;
            if (c6235u != null) {
                String m4805l = AbstractC9327Mm1.m4805l(i2, "onActivityResultCode=");
                C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                c6003m2.f41936c = 3L;
                AnalyticsClient.INSTANCE.m27570a(c6003m2, c6235u.m28273c(), m4805l);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        C6235u c6235u = this.f42644a;
        if (c6235u != null) {
            c6235u.m28275e();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        try {
            super.onConfigurationChanged(configuration);
            int i = configuration.orientation;
            if (i == 2) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("AdActivity", C5126m4.i.f35922F);
            } else if (i == 1) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28583a("AdActivity", C5126m4.i.f35924G);
            }
            C6235u c6235u = this.f42644a;
            if (c6235u != null) {
                c6235u.m28278h();
            }
        } catch (Exception e) {
            boolean z3 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("onConfigurationChanged: ");
            m17298a.append(e.getLocalizedMessage());
            AbstractC6363v.m28588b("AdActivity", m17298a.toString());
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String watermark$vungle_ads_release;
        View decorView;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(16777216, 16777216);
        C6377x0 c6377x0 = f42642i;
        C6204a c6204a = f42643j;
        if (c6377x0 == null) {
            Intent intent = getIntent();
            AbstractC10379bz0.m10864p(intent, "intent");
            String m28412b = C6299a.m28412b(intent);
            if (m28412b == null) {
                m28412b = "";
            }
            if (c6204a != null) {
                c6204a.m28226a(new AdNotLoadedCantPlay(AbstractC8323vk.m35203n("Can not play fullscreen ad. placement=", m28412b, " pendingData is null")).setLogEntry$vungle_ads_release(this.f42649f).logError$vungle_ads_release(), m28412b);
            }
            finish();
            return;
        }
        this.f42646c = c6377x0;
        C6071m0 m28597a = c6377x0.m28597a();
        C6124w3 m28598b = c6377x0.m28598b();
        InterfaceC6213e0 m28599c = c6377x0.m28599c();
        this.f42649f = m28597a.m27964q();
        try {
            C6330j c6330j = new C6330j(this, m28597a.m27955h());
            AbstractC10853et2.m29216b(getWindow(), false);
            long j = getIntent().getBooleanExtra("ad_invisible_logged", false) ? 3L : 2L;
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
            c6003m2.m27871a(Long.valueOf(j));
            AnalyticsClient.m27563a(analyticsClient, c6003m2, this.f42649f, 4);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("AdActivity", "Log metric AD_VISIBILITY: " + j);
            OM0 om0 = OM0.f10861a;
            Lazy m34079V = AbstractC13019s81.m34079V(om0, new C6302d(this));
            Intent intent2 = getIntent();
            AbstractC10379bz0.m10864p(intent2, "intent");
            String m28409a = C6299a.m28409a(intent2);
            FrameLayout frameLayout = null;
            C6039f4 c6039f4 = m28409a != null ? new C6039f4(m28409a) : null;
            this.f42645b = c6039f4;
            if (c6039f4 != null) {
                ((C6269j) m34079V.getValue()).m28347a(c6039f4);
            }
            c6330j.setCloseDelegate(new C6306h(this, m34079V));
            c6330j.setOnViewTouchListener(new C6307i(this));
            c6330j.setOrientationDelegate(new C6308j(this));
            Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new C6303e(this));
            Lazy m34079V3 = AbstractC13019s81.m34079V(om0, new C6304f(this));
            C5940j m27776f = ((C5934d) ((InterfaceC5931a) m34079V2.getValue())).m27776f();
            ReentrantLock reentrantLock = AbstractC6225k0.f42425a;
            C6337x m28248a = AbstractC6225k0.m28248a(m28597a, m28598b, m27776f, (InterfaceC6202f) m34079V3.getValue());
            C6189d c6189d = (C6189d) AbstractC13019s81.m34079V(om0, new C6305g(this)).getValue();
            boolean m27973z = m28597a.m27973z();
            c6189d.getClass();
            C6190e m28180a = C6189d.m28180a(m27973z);
            C5940j m27774d = ((C5934d) ((InterfaceC5931a) m34079V2.getValue())).m27774d();
            m28248a.m28479a(m28180a);
            this.f42648e.m28592a(m28248a);
            C6235u c6235u = new C6235u(c6330j, m28597a, m28598b, m28248a, m27774d, m28180a, (InterfaceC6202f) m34079V3.getValue());
            c6235u.m28264a(c6204a);
            c6235u.m28265a(m28599c);
            c6235u.m28266a(new C6309k(this));
            c6235u.m28279i();
            setContentView(c6330j, c6330j.getLayoutParams());
            try {
                getWindow().getDecorView().setBackgroundColor(-16777216);
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
            C0367Fb c0367Fb = new C0367Fb(this, 8);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33424m(c6330j, c0367Fb);
            Window window = getWindow();
            C14213zX1 c14213zX1 = new C14213zX1(getWindow().getDecorView());
            int i = Build.VERSION.SDK_INT;
            Vt2 ut2 = i >= 35 ? new Ut2(window, c14213zX1) : i >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1);
            ut2.mo6493n();
            ut2.mo6489i(519);
            AdConfig m27957j = m28597a.m27957j();
            if (m27957j != null && (watermark$vungle_ads_release = m27957j.getWatermark$vungle_ads_release()) != null) {
                Window window2 = getWindow();
                if (window2 != null && (decorView = window2.getDecorView()) != null) {
                    frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
                }
                if (frameLayout != null) {
                    C6338y c6338y = new C6338y(this, watermark$vungle_ads_release);
                    frameLayout.addView(c6338y);
                    c6338y.bringToFront();
                }
            }
            this.f42644a = c6235u;
            if (Build.VERSION.SDK_INT >= 33) {
                m28419a();
            }
            C6345d c6345d = C6345d.f42751f;
            AbstractC6339a.m28496a(this.f42650g);
            try {
                registerReceiver(this.f42648e, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            } catch (Throwable th2) {
                AbstractC13426uh0.m34972o(th2);
            }
        } catch (InstantiationException e) {
            if (c6204a != null) {
                c6204a.m28226a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.f42649f).logError$vungle_ads_release(), m28598b.m28047b());
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            Object obj = this.f42647d;
            OnBackInvokedCallback m6181l = AbstractC1675ZH.m8894t(obj) ? AbstractC1139R2.m6181l(obj) : null;
            if (m6181l != null) {
                onBackInvokedDispatcher = getOnBackInvokedDispatcher();
                onBackInvokedDispatcher.unregisterOnBackInvokedCallback(m6181l);
            }
            this.f42647d = null;
        }
        C6235u c6235u = this.f42644a;
        if (c6235u != null) {
            c6235u.m28261a((isChangingConfigurations() ? 1 : 0) | 2);
        }
        C6235u c6235u2 = this.f42644a;
        if (c6235u2 != null) {
            c6235u2.m28266a((C6309k) null);
        }
        C6345d c6345d = C6345d.f42751f;
        AbstractC6339a.m28499b(this.f42650g);
        try {
            unregisterReceiver(this.f42648e);
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        this.f42644a = null;
        if (f42642i == this.f42646c) {
            f42643j = null;
            f42642i = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        super.onNewIntent(intent);
        Intent intent2 = getIntent();
        AbstractC10379bz0.m10864p(intent2, "getIntent()");
        String m28412b = C6299a.m28412b(intent2);
        String m28412b2 = C6299a.m28412b(intent);
        Intent intent3 = getIntent();
        AbstractC10379bz0.m10864p(intent3, "getIntent()");
        String m28409a = C6299a.m28409a(intent3);
        String m28409a2 = C6299a.m28409a(intent);
        if ((m28412b == null || m28412b2 == null || m28412b.equals(m28412b2)) && (m28409a == null || m28409a2 == null || m28409a.equals(m28409a2))) {
            f42642i = null;
            f42643j = null;
            return;
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("AdActivity", "Tried to play another placement " + m28412b2 + " while playing " + m28412b);
        C6377x0 c6377x0 = f42642i;
        C6204a c6204a = f42643j;
        VungleError logError$vungle_ads_release = new ConcurrentPlaybackUnsupported(AbstractC0804Lz.m4594k("Trying to show ", m28412b2, " but ", m28412b, " is already showing")).setLogEntry$vungle_ads_release(this.f42649f).logError$vungle_ads_release();
        if (c6204a != null) {
            c6204a.m28226a(logError$vungle_ads_release, m28412b2);
        }
        if (f42642i == c6377x0) {
            f42642i = null;
            f42643j = null;
        }
        StringBuilder m17298a = AbstractC3251l.m17298a("onConcurrentPlaybackError: ");
        m17298a.append(logError$vungle_ads_release.getLocalizedMessage());
        AbstractC6363v.m28588b("AdActivity", m17298a.toString());
    }

    @Override // android.app.Activity
    public final void onPause() {
        C6235u c6235u;
        super.onPause();
        C6235u c6235u2 = this.f42644a;
        if (c6235u2 != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MRAIDPresenter", "stop()");
            c6235u2.f42440a.m28452b();
            c6235u2.f42443d.m28487b(false);
        }
        if (!isFinishing() || (c6235u = this.f42644a) == null || c6235u.f42451l.getAndSet(true)) {
            return;
        }
        c6235u.m28272b();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        C6235u c6235u = this.f42644a;
        if (c6235u != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MRAIDPresenter", "start()");
            c6235u.f42440a.m28454d();
            c6235u.f42443d.m28487b(true);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            C14213zX1 c14213zX1 = new C14213zX1(getWindow().getDecorView());
            int i = Build.VERSION.SDK_INT;
            Vt2 ut2 = i >= 35 ? new Ut2(window, c14213zX1) : i >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1);
            ut2.mo6493n();
            ut2.mo6489i(519);
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        super.setRequestedOrientation(i);
    }

    /* renamed from: a */
    public static final C6269j m28416a(Lazy lazy) {
        return (C6269j) lazy.getValue();
    }

    /* renamed from: a */
    public static final Qt2 m28415a(AbstractActivityC6310l abstractActivityC6310l, View view, Qt2 qt2) {
        AbstractC10379bz0.m10865q(abstractActivityC6310l, "this$0");
        AbstractC10379bz0.m10865q(view, "v");
        AbstractC10379bz0.m10865q(qt2, "insets");
        if (!abstractActivityC6310l.f42651h.get()) {
            C9670Sw0 mo2445g = qt2.f12764a.mo2445g(647);
            AbstractC10379bz0.m10864p(mo2445g, "insets.getInsets(\n      …t()\n                    )");
            view.setPadding(mo2445g.f14252a, mo2445g.f14253b, mo2445g.f14254c, mo2445g.f14255d);
        }
        return qt2;
    }

    /* renamed from: a */
    public final void m28419a() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        C6643gf c6643gf = new C6643gf(this, 4);
        this.f42647d = c6643gf;
        onBackInvokedDispatcher = getOnBackInvokedDispatcher();
        onBackInvokedDispatcher.registerOnBackInvokedCallback(0, c6643gf);
    }
}
