package com.applovin.impl;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenImmersiveActivity;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2613j0;
import com.applovin.impl.adview.AbstractC2516e;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.adview.C2513b;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.adview.C2522k;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2780j;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import io.sentry.util.C7391g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.GD0;
import p000.RunnableC10254bB2;
import p000.RunnableC10417cB2;
import p000.RunnableC10581dB2;
import p000.RunnableC11393iA2;
import p000.ViewOnClickListenerC7924pv;

/* renamed from: com.applovin.impl.y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2858y1 implements AppLovinBroadcastManager.Receiver, C2508a.b {

    /* renamed from: A */
    protected int f26323A;

    /* renamed from: B */
    protected int f26324B;

    /* renamed from: C */
    protected boolean f26325C;

    /* renamed from: D */
    private ContentObserver f26326D;

    /* renamed from: E */
    private Float f26327E;

    /* renamed from: F */
    protected AppLovinAdClickListener f26328F;

    /* renamed from: G */
    protected AppLovinAdDisplayListener f26329G;

    /* renamed from: H */
    protected AppLovinAdVideoPlaybackListener f26330H;

    /* renamed from: I */
    protected C2650m7 f26331I;

    /* renamed from: J */
    protected C2650m7 f26332J;

    /* renamed from: K */
    protected boolean f26333K;

    /* renamed from: L */
    private final C2613j0 f26334L;

    /* renamed from: M */
    private boolean f26335M;

    /* renamed from: a */
    protected final AbstractC2770b f26336a;

    /* renamed from: b */
    protected final C2782l f26337b;

    /* renamed from: c */
    protected final C2803p f26338c;

    /* renamed from: d */
    protected Activity f26339d;

    /* renamed from: e */
    private final int f26340e;

    /* renamed from: f */
    private final Handler f26341f;

    /* renamed from: g */
    private final AbstractC2532b f26342g;

    /* renamed from: h */
    private final C2780j.a f26343h;

    /* renamed from: i */
    private AppLovinAdView f26344i;

    /* renamed from: j */
    protected C2522k f26345j;

    /* renamed from: k */
    protected final C2518g f26346k;

    /* renamed from: l */
    protected final C2518g f26347l;

    /* renamed from: m */
    protected final long f26348m;

    /* renamed from: n */
    private final AtomicBoolean f26349n;

    /* renamed from: o */
    private final AtomicBoolean f26350o;

    /* renamed from: p */
    private boolean f26351p;

    /* renamed from: q */
    private boolean f26352q;

    /* renamed from: r */
    protected long f26353r;

    /* renamed from: s */
    protected long f26354s;

    /* renamed from: t */
    private boolean f26355t;

    /* renamed from: u */
    protected boolean f26356u;

    /* renamed from: v */
    protected int f26357v;

    /* renamed from: w */
    protected boolean f26358w;

    /* renamed from: x */
    private int f26359x;

    /* renamed from: y */
    private final ArrayList f26360y;

    /* renamed from: z */
    protected int f26361z;

    /* renamed from: com.applovin.impl.y1$a */
    public class a implements AppLovinAdDisplayListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            C2803p c2803p = AbstractC2858y1.this.f26338c;
            if (C2803p.m15039a()) {
                AbstractC2858y1.this.f26338c.m15050a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            C2803p c2803p = AbstractC2858y1.this.f26338c;
            if (C2803p.m15039a()) {
                AbstractC2858y1.this.f26338c.m15050a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            AbstractC2858y1.this.mo11828a("web_view");
        }
    }

    /* renamed from: com.applovin.impl.y1$b */
    public class b implements C2780j.a {
        public b() {
        }

        @Override // com.applovin.impl.sdk.C2780j.a
        /* renamed from: a */
        public void mo14543a(int i) {
            AbstractC2858y1 abstractC2858y1 = AbstractC2858y1.this;
            if (abstractC2858y1.f26324B != C2780j.f25680h) {
                abstractC2858y1.f26325C = true;
            }
            C2513b m11697f = abstractC2858y1.f26344i.getController().m11697f();
            if (m11697f == null) {
                C2803p c2803p = AbstractC2858y1.this.f26338c;
                if (C2803p.m15039a()) {
                    AbstractC2858y1.this.f26338c.m15057k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (C2780j.m14534a(i) && !C2780j.m14534a(AbstractC2858y1.this.f26324B)) {
                m11697f.m11734a("javascript:al_muteSwitchOn();");
            } else if (i == 2) {
                m11697f.m11734a("javascript:al_muteSwitchOff();");
            }
            AbstractC2858y1.this.f26324B = i;
        }
    }

    /* renamed from: com.applovin.impl.y1$c */
    public class c extends AbstractC2532b {

        /* renamed from: a */
        final /* synthetic */ C2782l f26364a;

        public c(C2782l c2782l) {
            this.f26364a = c2782l;
        }

        /* renamed from: a */
        private boolean m15768a(Activity activity) {
            return activity.getClass().getName().equals(AbstractC2817t7.m15151a(activity.getApplicationContext(), "AppLovinFullscreenActivity", this.f26364a));
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!AbstractC2858y1.this.m15740z() && m15768a(activity)) {
                AbstractC2858y1.this.m15725d();
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (AbstractC2858y1.this.m15740z() && m15768a(activity)) {
                AbstractC2858y1.this.m15725d();
            }
        }
    }

    /* renamed from: com.applovin.impl.y1$d */
    public class d extends ContentObserver {

        /* renamed from: a */
        final /* synthetic */ C2782l f26366a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Handler handler, C2782l c2782l) {
            super(handler);
            this.f26366a = c2782l;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            Float m14540b = this.f26366a.m14701q().m14540b();
            if (m14540b == null || AbstractC2858y1.this.f26327E == null || m14540b.equals(AbstractC2858y1.this.f26327E)) {
                return;
            }
            String str = m14540b.floatValue() > AbstractC2858y1.this.f26327E.floatValue() ? "volume_up" : "volume_down";
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putDouble(jSONObject, "volume", m14540b.floatValue());
            AbstractC2858y1.this.m15756e("javascript:al_onVolumeChangedEvent('" + str + "'," + jSONObject + ");");
            AbstractC2858y1.this.f26327E = m14540b;
        }
    }

    /* renamed from: com.applovin.impl.y1$e */
    public class e extends AbstractC2532b {

        /* renamed from: a */
        final /* synthetic */ C2852x4 f26368a;

        public e(C2852x4 c2852x4) {
            this.f26368a = c2852x4;
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (activity instanceof AppLovinFullscreenActivity) {
                this.f26368a.m15676b(null);
                AbstractC2858y1.this.f26337b.m14679e().m11865b(this);
            }
        }
    }

    /* renamed from: com.applovin.impl.y1$g */
    public interface g {
        /* renamed from: a */
        void mo11458a(AbstractC2858y1 abstractC2858y1);

        /* renamed from: a */
        void mo11459a(String str, Throwable th);
    }

    /* renamed from: com.applovin.impl.y1$h */
    public class h implements AppLovinAdClickListener, View.OnClickListener {
        private h() {
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            C2803p c2803p = AbstractC2858y1.this.f26338c;
            if (C2803p.m15039a()) {
                AbstractC2858y1.this.f26338c.m15050a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            AbstractC2850x2.m15558a(AbstractC2858y1.this.f26328F, appLovinAd);
            AbstractC2858y1.this.f26323A++;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC2858y1 abstractC2858y1 = AbstractC2858y1.this;
            if (view != abstractC2858y1.f26346k || !((Boolean) abstractC2858y1.f26337b.m14652a(C2548c5.f23649c2)).booleanValue()) {
                C2803p c2803p = AbstractC2858y1.this.f26338c;
                if (C2803p.m15039a()) {
                    AbstractC2858y1.this.f26338c.m15053b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            AbstractC2858y1.m15729f(AbstractC2858y1.this);
            if (AbstractC2858y1.this.f26336a.m14325O0()) {
                AbstractC2858y1.this.m15756e("javascript:al_onCloseButtonTapped(" + AbstractC2858y1.this.f26359x + "," + AbstractC2858y1.this.f26361z + "," + AbstractC2858y1.this.f26323A + ");");
            }
            List m14311H = AbstractC2858y1.this.f26336a.m14311H();
            C2803p c2803p2 = AbstractC2858y1.this.f26338c;
            if (C2803p.m15039a()) {
                AbstractC2858y1.this.f26338c.m15050a("AppLovinFullscreenActivity", "Handling close button tap " + AbstractC2858y1.this.f26359x + " with multi close delay: " + m14311H);
            }
            if (m14311H == null || m14311H.size() <= AbstractC2858y1.this.f26359x) {
                AbstractC2858y1.this.mo11828a("native_close_button");
                return;
            }
            AbstractC2858y1.this.f26360y.add(Long.valueOf(SystemClock.elapsedRealtime() - AbstractC2858y1.this.f26353r));
            List m14309F = AbstractC2858y1.this.f26336a.m14309F();
            if (m14309F != null && m14309F.size() > AbstractC2858y1.this.f26359x) {
                AbstractC2858y1 abstractC2858y12 = AbstractC2858y1.this;
                abstractC2858y12.f26346k.m11775a((AbstractC2516e.a) m14309F.get(abstractC2858y12.f26359x));
            }
            C2803p c2803p3 = AbstractC2858y1.this.f26338c;
            if (C2803p.m15039a()) {
                AbstractC2858y1.this.f26338c.m15050a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + m14311H.get(AbstractC2858y1.this.f26359x));
            }
            AbstractC2858y1.this.f26346k.setVisibility(8);
            AbstractC2858y1 abstractC2858y13 = AbstractC2858y1.this;
            abstractC2858y13.m15745a(abstractC2858y13.f26346k, ((Integer) m14311H.get(abstractC2858y13.f26359x)).intValue(), new RunnableC2495D(this, 3));
        }

        public /* synthetic */ h(AbstractC2858y1 abstractC2858y1, a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m15769a() {
            AbstractC2858y1.this.f26353r = SystemClock.elapsedRealtime();
        }
    }

    public AbstractC2858y1(AbstractC2770b abstractC2770b, Activity activity, Map map, C2782l c2782l, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f26341f = handler;
        this.f26348m = SystemClock.elapsedRealtime();
        this.f26349n = new AtomicBoolean();
        this.f26350o = new AtomicBoolean();
        this.f26353r = -1L;
        this.f26359x = 0;
        this.f26360y = new ArrayList();
        this.f26361z = 0;
        this.f26323A = 0;
        this.f26324B = C2780j.f25680h;
        this.f26335M = false;
        this.f26336a = abstractC2770b;
        this.f26337b = c2782l;
        this.f26338c = c2782l.m14635Q();
        this.f26339d = activity;
        this.f26340e = abstractC2770b.m14334T();
        this.f26328F = appLovinAdClickListener;
        this.f26329G = appLovinAdDisplayListener;
        this.f26330H = appLovinAdVideoPlaybackListener;
        this.f26334L = new C2613j0(c2782l);
        h hVar = new h(this, null);
        if (((Boolean) c2782l.m14652a(C2548c5.f23793s2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) c2782l.m14652a(C2548c5.f23847y2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
        C2840w1 c2840w1 = new C2840w1(c2782l.m14611A0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.f26344i = c2840w1;
        c2840w1.setAdClickListener(hVar);
        this.f26344i.setAdDisplayListener(new a());
        abstractC2770b.m14376i().putString("ad_view_address", AbstractC2621j8.m12750a(this.f26344i));
        this.f26344i.getController().m11679a(this);
        C2585g2 c2585g2 = new C2585g2(map, c2782l);
        if (c2585g2.m12341c()) {
            this.f26345j = new C2522k(c2585g2, activity);
        }
        c2782l.m14693l().trackImpression(abstractC2770b);
        List m14311H = abstractC2770b.m14311H();
        if (abstractC2770b.m14394s() >= 0 || m14311H != null) {
            C2518g c2518g = new C2518g(abstractC2770b.m14390q(), activity);
            this.f26346k = c2518g;
            c2518g.setVisibility(8);
            c2518g.setOnClickListener(hVar);
        } else {
            this.f26346k = null;
        }
        C2518g c2518g2 = new C2518g(AbstractC2516e.a.WHITE_ON_TRANSPARENT, activity);
        this.f26347l = c2518g2;
        c2518g2.setOnClickListener(new ViewOnClickListenerC7924pv(this, 26));
        if (abstractC2770b.m14339V0()) {
            this.f26343h = new b();
        } else {
            this.f26343h = null;
        }
        this.f26342g = new c(c2782l);
        if (abstractC2770b.m14331R0()) {
            this.f26327E = c2782l.m14701q().m14540b();
            this.f26326D = new d(handler, c2782l);
            activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI.buildUpon().appendPath("volume_music_speaker").build(), false, this.f26326D);
        }
    }

    /* renamed from: B */
    private void m15702B() {
        if (this.f26343h != null) {
            this.f26337b.m14701q().m14539a(this.f26343h);
        }
        if (this.f26342g != null) {
            this.f26337b.m14679e().m11863a(this.f26342g);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ int m15729f(AbstractC2858y1 abstractC2858y1) {
        int i = abstractC2858y1.f26359x;
        abstractC2858y1.f26359x = i + 1;
        return i;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public boolean m15740z() {
        return m15741a() >= 0;
    }

    /* renamed from: A */
    public abstract void mo12078A();

    /* renamed from: a */
    public abstract void mo11827a(ViewGroup viewGroup);

    /* renamed from: b */
    public abstract void mo12086b(long j);

    /* renamed from: m */
    public abstract void mo12089m();

    /* renamed from: n */
    public void m15761n() {
        C2650m7 c2650m7 = this.f26331I;
        if (c2650m7 != null) {
            c2650m7.m13048d();
        }
    }

    /* renamed from: o */
    public void m15762o() {
        C2650m7 c2650m7 = this.f26331I;
        if (c2650m7 != null) {
            c2650m7.m13049e();
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        switch (action) {
            case "com.applovin.al_onPoststitialShow_evaluation_error":
                mo12087e();
                break;
            case "com.applovin.custom_intent_launch_failure":
            case "com.applovin.custom_intent_launch_success":
                m15711a(action, map);
                break;
            case "com.applovin.external_redirect_success":
            case "com.applovin.external_redirect_failure":
                m15723c(action, map);
                break;
            case "com.applovin.custom_tabs_failure":
            case "com.applovin.custom_tabs_hidden":
            case "com.applovin.custom_tabs_shown":
                m15717b(action, map);
                break;
            case "com.applovin.render_process_gone":
                if (!this.f26356u) {
                    mo12088f();
                    break;
                }
                break;
            case "com.applovin.preload_success":
            case "com.applovin.preload_failure":
                m15727d(action, map);
                break;
        }
    }

    /* renamed from: p */
    public void m15763p() {
        C2513b m11697f;
        if (this.f26344i == null || !this.f26336a.m14399u0() || (m11697f = this.f26344i.getController().m11697f()) == null) {
            return;
        }
        this.f26334L.m12709a(m11697f, new f());
    }

    /* renamed from: q */
    public void m15764q() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.f26335M) {
            mo11828a("back_button");
        }
        if (this.f26336a.m14325O0()) {
            m15756e("javascript:onBackPressed();");
        }
    }

    /* renamed from: r */
    public void mo12090r() {
        AppLovinAdView appLovinAdView = this.f26344i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.f26344i.destroy();
            this.f26344i = null;
            if ((parent instanceof ViewGroup) && m15759i()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        mo12089m();
        m15760l();
        this.f26328F = null;
        this.f26329G = null;
        this.f26330H = null;
        this.f26339d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    /* renamed from: s */
    public void mo11831s() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onPause()");
        }
        m15754d("javascript:al_onAppPaused();");
        m15761n();
    }

    /* renamed from: t */
    public void mo11832t() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onResume()");
        }
        m15754d("javascript:al_onAppResumed();");
        m15762o();
    }

    /* renamed from: u */
    public void m15765u() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    /* renamed from: v */
    public abstract void mo11833v();

    /* renamed from: w */
    public abstract void mo11834w();

    /* renamed from: x */
    public void mo15766x() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "Setting ad fully watched");
        }
        this.f26333K = true;
    }

    /* renamed from: y */
    public boolean m15767y() {
        return this.f26351p;
    }

    /* renamed from: f */
    private void m15730f(String str) {
        if (this.f26350o.get()) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC10254bB2(this, str, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void m15734j() {
        if (this.f26336a.m14334T() <= this.f26340e && !AbstractC2552d.m12031d(this.f26339d)) {
            if (C2803p.m15039a()) {
                this.f26338c.m15054d("AppLovinFullscreenActivity", "Ad reshow timed out. Will attempt to bring existing ad activity to front.");
            }
            this.f26351p = false;
            long m14362c = this.f26336a.m14362c();
            if (m14362c > 0) {
                m15704a(m14362c).m15673a(C2852x4.f26291i, new C7391g(this, 10));
            } else {
                m15730f("app_relaunch_reshow_timed_out");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m15736k() {
        if (this.f26336a.m14301A0().getAndSet(true)) {
            return;
        }
        this.f26337b.m14706s0().m12642a((AbstractRunnableC2695n5) new C2753s6(this.f26336a, this.f26337b), C2609i6.b.OTHER);
    }

    /* renamed from: e */
    public void m15756e(String str) {
        mo12084a(str, 0L);
    }

    /* renamed from: g */
    public boolean m15757g() {
        return this.f26355t;
    }

    /* renamed from: h */
    public boolean m15758h() {
        return AppLovinAdType.INCENTIVIZED == this.f26336a.getType();
    }

    /* renamed from: i */
    public boolean m15759i() {
        return this.f26339d instanceof AppLovinFullscreenActivity;
    }

    /* renamed from: l */
    public void m15760l() {
        if (this.f26351p || this.f26352q || !this.f26350o.compareAndSet(false, true)) {
            return;
        }
        AbstractC2850x2.m15590b(this.f26329G, this.f26336a);
        this.f26337b.m14626J().m15027b(this.f26336a);
        HashMap hashMap = new HashMap();
        AbstractC2770b abstractC2770b = this.f26336a;
        if (abstractC2770b != null) {
            CollectionUtils.putStringIfValid("source", abstractC2770b.m14402w(), hashMap);
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, AbstractC2615j2.m12723b(this.f26336a), hashMap);
        }
        this.f26337b.m14683g().m12183a(C2595h2.f24252J, this.f26336a, hashMap);
    }

    /* renamed from: b */
    public AppLovinAdView m15749b() {
        return this.f26344i;
    }

    /* renamed from: c */
    public void m15753c(boolean z) {
        this.f26351p = z;
    }

    /* renamed from: d */
    public void m15755d(boolean z) {
        this.f26352q = z;
    }

    /* renamed from: e */
    public void mo12087e() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    /* renamed from: com.applovin.impl.y1$f */
    public class f implements C2613j0.c {
        public f() {
        }

        @Override // com.applovin.impl.C2613j0.c
        /* renamed from: a */
        public void mo12713a(int i, int i2) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) AbstractC2858y1.this.f26336a);
            m12719a.putAll(AbstractC2615j2.m12720a(AbstractC2858y1.this.f26336a));
            m12719a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "detection_count=" + i + ",total_checks=" + i2);
            AbstractC2858y1.this.f26337b.m14617E().m12568d(C2595h2.f24279W0, m12719a);
        }

        @Override // com.applovin.impl.C2613j0.c
        /* renamed from: a */
        public void mo12714a(int i, int i2, int i3) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) AbstractC2858y1.this.f26336a);
            m12719a.putAll(AbstractC2615j2.m12720a(AbstractC2858y1.this.f26336a));
            m12719a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "detections_to_report=" + i + ",detection_count=" + i2 + ",total_checks=" + i3);
            AbstractC2858y1.this.f26337b.m14617E().m12568d(C2595h2.f24281X0, m12719a);
            if (((Boolean) AbstractC2858y1.this.f26337b.m14652a(C2548c5.f23429A6)).booleanValue()) {
                AbstractC2858y1.this.mo15766x();
            }
            if (((Boolean) AbstractC2858y1.this.f26337b.m14652a(C2548c5.f23551Q0)).booleanValue()) {
                AbstractC2858y1.this.f26337b.m14624I().m14850c(AbstractC2858y1.this.f26336a, C2782l.m14609p());
            }
            if (((Boolean) AbstractC2858y1.this.f26337b.m14652a(C2548c5.f23833w6)).booleanValue()) {
                AbstractC2858y1.this.mo11828a("black_view_auto_dismiss");
                return;
            }
            AbstractC2858y1 abstractC2858y1 = AbstractC2858y1.this;
            abstractC2858y1.f26335M = ((Boolean) abstractC2858y1.f26337b.m14652a(C2548c5.f23842x6)).booleanValue();
            if (((Boolean) AbstractC2858y1.this.f26337b.m14652a(C2548c5.f23851y6)).booleanValue()) {
                AbstractC2858y1.this.mo12078A();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m15722c(String str) {
        C2803p.m15046h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to " + str);
        try {
            mo11828a(str);
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinFullscreenActivity", "Failed to dismiss ad.", th);
            try {
                m15760l();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m15725d() {
        if (m15740z()) {
            if (C2803p.m15039a()) {
                this.f26338c.m15054d("AppLovinFullscreenActivity", "App relaunch detected with launcher activity. Will attempt to re-show the ad");
            }
            this.f26351p = true;
            long m14370f = this.f26336a.m14370f();
            if (m14370f < 0) {
                return;
            }
            m15747a(new RunnableC10581dB2(this, 0), m14370f);
            return;
        }
        m15730f("app_relaunch");
    }

    /* renamed from: b */
    public void m15750b(boolean z) {
        m15748a(z, ((Long) this.f26337b.m14652a(C2548c5.f23784r2)).longValue());
        if (!this.f26336a.m14397t0()) {
            AbstractC2850x2.m15559a(this.f26329G, this.f26336a);
        }
        this.f26337b.m14626J().m15022a(this.f26336a);
        if (!this.f26336a.m14397t0() && (this.f26336a.hasVideoUrl() || m15758h())) {
            AbstractC2850x2.m15563a(this.f26330H, this.f26336a);
        }
        new C2751s4(this.f26339d).m14111a(this.f26336a);
        this.f26336a.setHasShown(true);
    }

    /* renamed from: f */
    public void mo12088f() {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.f26356u = true;
    }

    /* renamed from: a */
    public static void m15709a(AbstractC2770b abstractC2770b, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, Map map, C2782l c2782l, Activity activity, g gVar) {
        Throwable th;
        AbstractC2858y1 c2535b2;
        Throwable th2;
        C2782l c2782l2 = c2782l;
        if (abstractC2770b instanceof C2827u7) {
            try {
                if (!Boolean.parseBoolean(c2782l2.m14700p0().getExtraParameters().get("should_use_web_video_player"))) {
                    try {
                        if (!((Boolean) c2782l2.m14652a(C2548c5.f23449D2)).booleanValue()) {
                            c2535b2 = new C2535b2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c2782l2 = c2782l;
                        gVar.mo11459a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c2782l2 + " and throwable: " + th.getMessage(), th);
                        return;
                    }
                }
                try {
                    c2782l2 = c2782l;
                    c2535b2 = new C2545c2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th4) {
                    try {
                        c2782l.m14617E().m14053a("AppLovinFullscreenActivity", "createFullscreenVastWebVideoAdPresenter", th4, AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
                        c2782l2 = c2782l;
                        c2535b2 = new C2535b2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    } catch (Throwable th5) {
                        th = th5;
                        c2782l2 = c2782l;
                        th = th;
                        gVar.mo11459a("Failed to create FullscreenVastVideoAdPresenter with sdk: " + c2782l2 + " and throwable: " + th.getMessage(), th);
                        return;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } else if (abstractC2770b.hasVideoUrl()) {
            try {
                if (!Boolean.parseBoolean(c2782l2.m14700p0().getExtraParameters().get("should_use_web_video_player"))) {
                    try {
                        if (!((Boolean) c2782l2.m14652a(C2548c5.f23449D2)).booleanValue()) {
                            c2535b2 = new C2555d2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        c2782l2 = c2782l;
                        gVar.mo11459a("Failed to create FullscreenVideoAdPresenter with sdk: " + c2782l2 + " and throwable: " + th2.getMessage(), th2);
                        return;
                    }
                }
                try {
                    c2782l2 = c2782l;
                    c2535b2 = new C2575f2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                } catch (Throwable th8) {
                    try {
                        c2782l.m14617E().m14053a("AppLovinFullscreenActivity", "createFullscreenWebVideoAdPresenter", th8, AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b));
                        c2782l2 = c2782l;
                        c2535b2 = new C2555d2(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
                    } catch (Throwable th9) {
                        th = th9;
                        c2782l2 = c2782l;
                        th2 = th;
                        gVar.mo11459a("Failed to create FullscreenVideoAdPresenter with sdk: " + c2782l2 + " and throwable: " + th2.getMessage(), th2);
                        return;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                th2 = th;
                gVar.mo11459a("Failed to create FullscreenVideoAdPresenter with sdk: " + c2782l2 + " and throwable: " + th2.getMessage(), th2);
                return;
            }
        } else {
            try {
                c2535b2 = new C2867z1(abstractC2770b, activity, map, c2782l2, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
            } catch (Throwable th11) {
                gVar.mo11459a("Failed to create FullscreenGraphicAdPresenter with sdk: " + c2782l2 + " and throwable: " + th11.getMessage(), th11);
                return;
            }
        }
        c2535b2.m15702B();
        gVar.mo11458a(c2535b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m15719c(C2518g c2518g, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC10417cB2(c2518g, runnable, 0));
    }

    /* renamed from: c */
    public int m15751c() {
        int m14398u = this.f26336a.m14398u();
        return (m14398u <= 0 && ((Boolean) this.f26337b.m14652a(C2548c5.f23775q2)).booleanValue()) ? this.f26357v + 1 : m14398u;
    }

    /* renamed from: d */
    public void m15754d(String str) {
        if (this.f26336a.m14403w0()) {
            mo12084a(str, 0L);
        }
    }

    /* renamed from: d */
    private void m15727d(String str, Map map) {
        m15756e(AbstractC2755s8.m14148d(str, map));
    }

    /* renamed from: c */
    public void m15752c(long j) {
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds...");
        }
        this.f26331I = C2650m7.m13035a(j, this.f26337b, new RunnableC10581dB2(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15716b(String str) {
        C2513b m11697f;
        AppLovinAdView appLovinAdView = this.f26344i;
        if (appLovinAdView == null || (m11697f = appLovinAdView.getController().m11697f()) == null) {
            return;
        }
        m11697f.m11734a(str);
    }

    /* renamed from: c */
    private void m15723c(String str, Map map) {
        m15756e(AbstractC2755s8.m14146c(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m15714b(C2518g c2518g, Runnable runnable) {
        AbstractC2621j8.m12751a(c2518g, 400L, new RunnableC10417cB2(c2518g, runnable, 1));
    }

    /* renamed from: b */
    private void m15717b(String str, Map map) {
        m15756e(AbstractC2755s8.m14143b(str, map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15706a(View view) {
        mo11828a("backup_close_button");
    }

    /* renamed from: a */
    public long m15741a() {
        AbstractC2770b abstractC2770b = this.f26336a;
        if (abstractC2770b == null) {
            return -1L;
        }
        return abstractC2770b.m14372g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15712a(boolean z, Void r2, Void r3) {
        if (z) {
            return;
        }
        m15730f("app_relaunch_bring_to_front_failed");
    }

    /* renamed from: a */
    private C2852x4 m15704a(long j) {
        C2852x4 c2852x4 = new C2852x4("bringAdActivityToFront");
        e eVar = new e(c2852x4);
        this.f26337b.m14679e().m11863a(eVar);
        Intent intent = new Intent(this.f26339d, (Class<?>) (this.f26336a.m14319L0() ? AppLovinFullscreenImmersiveActivity.class : AppLovinFullscreenActivity.class));
        intent.setFlags(131072);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f26339d, intent);
        m15747a(new RunnableC11393iA2(this, eVar, c2852x4, 18), j);
        return c2852x4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15708a(AbstractC2532b abstractC2532b, C2852x4 c2852x4) {
        this.f26337b.m14679e().m11865b(abstractC2532b);
        if (c2852x4.m15680d()) {
            return;
        }
        c2852x4.m15671a((Object) null);
    }

    /* renamed from: a */
    public void mo12085a(boolean z) {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z);
        }
        m15754d("javascript:al_onWindowFocusChanged( " + z + " );");
        C2650m7 c2650m7 = this.f26332J;
        if (c2650m7 != null) {
            if (z) {
                c2650m7.m13049e();
            } else {
                c2650m7.m13048d();
            }
        }
    }

    /* renamed from: a */
    public void m15746a(AbstractC2710p0.a aVar, AbstractC2710p0.a aVar2, AbstractC2710p0.a aVar3) {
        if (((Boolean) this.f26337b.m14652a(C2548c5.f23523M4)).booleanValue()) {
            HashMap hashMap = new HashMap();
            hashMap.put(C5126m4.i.f35979n, AbstractC2817t7.m15198b(this.f26339d));
            if (aVar != null) {
                hashMap.put("display_cutout_insets", aVar.m13673e());
            }
            if (aVar2 != null) {
                hashMap.put("status_bar_insets", aVar2.m13673e());
            }
            if (aVar3 != null) {
                hashMap.put("nav_bar_insets", aVar3.m13673e());
            }
            m15756e(AbstractC2755s8.m14137a(hashMap));
        }
    }

    /* renamed from: a */
    public void mo11828a(String str) {
        this.f26355t = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f26348m;
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "Dismissing ad after " + TimeUnit.MILLISECONDS.toSeconds(elapsedRealtime) + " seconds from source: " + str);
        }
        AbstractC2770b abstractC2770b = this.f26336a;
        if (abstractC2770b != null) {
            abstractC2770b.getAdEventTracker().m12820f();
        }
        AbstractC2770b abstractC2770b2 = this.f26336a;
        if ((abstractC2770b2 instanceof C2769a) && ((C2769a) abstractC2770b2).m14246i1() != null) {
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.sdk.ad_did_dismiss", this.f26336a);
        }
        this.f26341f.removeCallbacksAndMessages(null);
        mo12084a("javascript:al_onPoststitialDismiss();", this.f26336a != null ? r0.m14404x() : 0L);
        if (((Boolean) this.f26337b.m14652a(C2548c5.f23605W6)).booleanValue()) {
            AbstractC2770b abstractC2770b3 = this.f26336a;
            if (abstractC2770b3 != null) {
                abstractC2770b3.m14352a(str);
            }
            mo12089m();
        }
        m15760l();
        this.f26334L.m12710b();
        if (this.f26343h != null) {
            this.f26337b.m14701q().m14541b(this.f26343h);
        }
        if (this.f26342g != null) {
            this.f26337b.m14679e().m11865b(this.f26342g);
        }
        if (this.f26326D != null) {
            this.f26339d.getContentResolver().unregisterContentObserver(this.f26326D);
            this.f26326D = null;
        }
        if (m15759i()) {
            if (this.f26352q) {
                return;
            }
            ((AppLovinFullscreenActivity) this.f26339d).finishFromSdk();
        } else {
            this.f26337b.m14635Q();
            if (C2803p.m15039a()) {
                this.f26337b.m14635Q().m15050a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
            }
            mo12090r();
        }
    }

    /* renamed from: a */
    public void m15744a(Configuration configuration) {
        if (C2803p.m15039a()) {
            this.f26338c.m15054d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    /* renamed from: a */
    public void m15742a(int i, KeyEvent keyEvent) {
        if (this.f26338c == null || !C2803p.m15039a()) {
            return;
        }
        this.f26338c.m15054d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i + ", " + keyEvent);
    }

    /* renamed from: a */
    public void mo12084a(String str, long j) {
        if (j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        m15747a(new RunnableC10254bB2(this, str, 0), j);
    }

    /* renamed from: a */
    public void m15745a(C2518g c2518g, long j, Runnable runnable) {
        if (j >= ((Long) this.f26337b.m14652a(C2548c5.f23640b2)).longValue()) {
            return;
        }
        this.f26332J = C2650m7.m13035a(TimeUnit.SECONDS.toMillis(j), this.f26337b, new RunnableC10417cB2(c2518g, runnable, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15707a(C2518g c2518g, Runnable runnable) {
        c2518g.bringToFront();
        runnable.run();
    }

    /* renamed from: a */
    public void m15743a(int i, boolean z, boolean z2, long j) {
        if (this.f26351p || this.f26352q || !this.f26349n.compareAndSet(false, true)) {
            return;
        }
        if (this.f26336a.hasVideoUrl() || m15758h()) {
            AbstractC2850x2.m15564a(this.f26330H, this.f26336a, i, z2);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f26348m;
        this.f26337b.m14693l().trackVideoEnd(this.f26336a, TimeUnit.MILLISECONDS.toSeconds(elapsedRealtime), i, z);
        long elapsedRealtime2 = this.f26353r != -1 ? SystemClock.elapsedRealtime() - this.f26353r : -1L;
        this.f26337b.m14693l().trackFullScreenAdClosed(this.f26336a, elapsedRealtime2, this.f26360y, j, this.f26325C, this.f26324B);
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f26338c;
            StringBuilder sb = new StringBuilder("Video ad ended at percent: ");
            sb.append(i);
            sb.append("%, elapsedTime: ");
            sb.append(elapsedRealtime);
            AbstractC0804Lz.m4607x(sb, "ms, skipTimeMillis: ", j, "ms, closeTimeMillis: ");
            c2803p.m15050a("AppLovinFullscreenActivity", GD0.m2527i(elapsedRealtime2, "ms", sb));
        }
    }

    @Override // com.applovin.impl.adview.C2508a.b
    /* renamed from: a */
    public void mo11709a(C2508a c2508a) {
        if (C2803p.m15039a()) {
            this.f26338c.m15050a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.f26333K = true;
    }

    /* renamed from: a */
    public void m15748a(boolean z, long j) {
        if (this.f26336a.m14316J0()) {
            mo12084a(z ? "javascript:al_mute();" : "javascript:al_unmute();", j);
        }
    }

    /* renamed from: a */
    private void m15711a(String str, Map map) {
        m15756e(AbstractC2755s8.m14136a(str, map));
    }

    /* renamed from: a */
    public void m15747a(Runnable runnable, long j) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j, this.f26341f);
    }
}
