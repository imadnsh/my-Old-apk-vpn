package com.applovin.adview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractC2582g;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2562e;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2603i0;
import com.applovin.impl.C2739r2;
import com.applovin.impl.InterfaceC2701o1;
import com.applovin.impl.adview.activity.AppRestartDuringAdDetectionService;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.adview.activity.ServiceConnectionC2512a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.RunnableC7512k5;
import p000.RunnableC7579l;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AppLovinFullscreenActivity extends Activity implements InterfaceC2701o1 {

    /* renamed from: n */
    private static final Set f23078n = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: o */
    private static final Object f23079o = new Object();

    @SuppressLint({"StaticFieldLeak"})
    public static C2739r2 parentInterstitialWrapper;

    /* renamed from: a */
    private C2782l f23080a;

    /* renamed from: b */
    private AbstractC2858y1 f23081b;

    /* renamed from: c */
    private final AtomicBoolean f23082c = new AtomicBoolean(true);

    /* renamed from: d */
    private boolean f23083d;

    /* renamed from: e */
    private ServiceConnectionC2512a f23084e;

    /* renamed from: f */
    private C2491c f23085f;

    /* renamed from: g */
    private C2603i0 f23086g;

    /* renamed from: h */
    private long f23087h;

    /* renamed from: i */
    private boolean f23088i;

    /* renamed from: j */
    private boolean f23089j;

    /* renamed from: k */
    private boolean f23090k;

    /* renamed from: l */
    private boolean f23091l;

    /* renamed from: m */
    private boolean f23092m;

    /* renamed from: com.applovin.adview.AppLovinFullscreenActivity$a */
    public class ViewOnApplyWindowInsetsListenerC2489a implements View.OnApplyWindowInsetsListener {

        /* renamed from: a */
        final /* synthetic */ Boolean f23093a;

        public ViewOnApplyWindowInsetsListenerC2489a(Boolean bool) {
            this.f23093a = bool;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Insets insets;
            int i;
            int i2;
            int i3;
            int i4;
            int displayCutout;
            int i5;
            Insets insets2;
            int i6;
            int i7;
            int i8;
            int i9;
            int displayCutout2;
            if (this.f23093a.booleanValue()) {
                AppLovinFullscreenActivity.this.m11445a(windowInsets);
            }
            if (!AppLovinFullscreenActivity.this.f23092m) {
                insets = windowInsets.getInsets(((Integer) AppLovinFullscreenActivity.this.f23080a.m14652a(C2548c5.f23855z2)).intValue());
                i = insets.left;
                i2 = insets.top;
                i3 = insets.right;
                i4 = insets.bottom;
                view.setPadding(i, i2, i3, i4);
                return windowInsets;
            }
            int intValue = ((Integer) AppLovinFullscreenActivity.this.f23080a.m14652a(C2548c5.f23855z2)).intValue();
            if (AppLovinFullscreenActivity.this.f23091l) {
                displayCutout2 = WindowInsets.Type.displayCutout();
                i5 = intValue & (~displayCutout2);
            } else {
                displayCutout = WindowInsets.Type.displayCutout();
                i5 = intValue | displayCutout;
            }
            insets2 = windowInsets.getInsets(i5);
            i6 = insets2.left;
            i7 = insets2.top;
            i8 = insets2.right;
            i9 = insets2.bottom;
            view.setPadding(i6, i7, i8, i9);
            return windowInsets;
        }
    }

    /* renamed from: com.applovin.adview.AppLovinFullscreenActivity$c */
    public static class C2491c implements OnBackInvokedCallback {

        /* renamed from: a */
        private final Runnable f23096a;

        public C2491c(Runnable runnable) {
            this.f23096a = runnable;
        }

        public void onBackInvoked() {
            this.f23096a.run();
        }
    }

    public void configureSystemUiBars(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f23092m = z || z2 || z3;
        if (!AbstractC2710p0.m13656b() || !this.f23092m) {
            getWindow().setFlags(1024, 1024);
            AbstractC2552d.m12030c(this);
            return;
        }
        this.f23088i = z;
        this.f23089j = z2;
        this.f23090k = z3;
        this.f23091l = z4;
        if (z3) {
            this.f23088i = false;
            this.f23089j = false;
        }
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        if (this.f23088i) {
            AbstractC2552d.m12029b((Activity) this);
        } else {
            AbstractC2552d.m12033f(this);
        }
        if (this.f23089j) {
            AbstractC2552d.m12025a((Activity) this);
        } else {
            AbstractC2552d.m12032e(this);
        }
    }

    @Override // com.applovin.impl.InterfaceC2701o1
    public void dismiss(String str) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (AbstractC2710p0.m13665g() && this.f23085f != null) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f23085f);
            this.f23085f = null;
        }
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.mo11828a(str);
        } else {
            finishFromSdk();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41162a, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void finish() {
        C2782l c2782l = this.f23080a;
        if (c2782l != null && !this.f23083d) {
            if (((Boolean) c2782l.m14652a(C2548c5.f23663d7)).booleanValue()) {
                C2739r2 c2739r2 = parentInterstitialWrapper;
                Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) (c2739r2 != null ? c2739r2.m13973f() : null));
                CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, m11443a(c2782l), m12719a);
                c2782l.m14617E().m12568d(C2595h2.f24267Q0, m12719a);
            }
            if (((Boolean) c2782l.m14652a(C2548c5.f23672e7)).booleanValue()) {
                return;
            }
        }
        super.finish();
    }

    public void finishFromSdk() {
        this.f23083d = true;
        finish();
    }

    public boolean isAllowingAdRenderingWithinDisplayCutout() {
        return this.f23091l;
    }

    public boolean isHidingNavigationBar() {
        return this.f23089j;
    }

    public boolean isHidingStatusBar() {
        return this.f23088i;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        m11453c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15744a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (bundle != null && parentInterstitialWrapper == null) {
            C2803p.m15048j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss("activity_destroyed_while_in_background");
            return;
        }
        try {
            requestWindowFeature(1);
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinFullscreenActivity", "Failed to request window feature", th);
        }
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        View findViewById = findViewById(R.id.content);
        findViewById.setBackgroundColor(-16777216);
        if (TextUtils.isEmpty(getIntent().getStringExtra("com.applovin.interstitial.sdk_key"))) {
            C2739r2 c2739r2 = parentInterstitialWrapper;
            if (c2739r2 != null && c2739r2.m13973f() != null) {
                C2739r2.m13949a(parentInterstitialWrapper.m13973f(), parentInterstitialWrapper.m13971c(), "Empty SDK key", (Throwable) null, this);
            }
            finishFromSdk();
            return;
        }
        this.f23080a = AppLovinSdk.getInstance(this).m15979a();
        C2739r2 c2739r22 = parentInterstitialWrapper;
        AbstractC2770b m13973f = c2739r22 != null ? c2739r22.m13973f() : null;
        Boolean bool = (Boolean) this.f23080a.m14652a(C2548c5.f23523M4);
        if (m13973f != null) {
            this.f23088i = m13973f.m14337U0();
            this.f23089j = m13973f.m14333S0();
            this.f23090k = m13973f.m14335T0();
            this.f23091l = m13973f.m14312H0();
            this.f23092m = m13973f.m14319L0();
        }
        if (AbstractC2710p0.m13656b() && (bool.booleanValue() || this.f23092m)) {
            getWindow().setDecorFitsSystemWindows(false);
            findViewById.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC2489a(bool));
            configureSystemUiBars(this.f23088i, this.f23089j, this.f23090k, this.f23091l);
        } else {
            findViewById.setFitsSystemWindows(true);
            if (AbstractC2710p0.m13656b()) {
                AbstractC2621j8.m12752a(findViewById, this.f23080a);
            }
            configureSystemUiBars(this.f23088i, this.f23089j, this.f23090k, this.f23091l);
        }
        if (m13973f != null) {
            AbstractC2582g.m12304a(m13973f, this, this.f23080a);
        }
        if (AbstractC2710p0.m13665g() && ((Boolean) this.f23080a.m14652a(C2548c5.f23770p6)).booleanValue()) {
            this.f23085f = new C2491c(new RunnableC7512k5(this, 6));
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.f23085f);
        }
        m11444a();
        m11452b();
        Integer num = (Integer) this.f23080a.m14652a(C2548c5.f23541O6);
        if (num.intValue() > 0) {
            synchronized (f23079o) {
                Set set = f23078n;
                set.add(this);
                AbstractC2817t7.m15173a("AppLovinFullscreenActivity", set.size(), num.intValue(), this.f23080a.m14617E());
            }
        }
        C2739r2 c2739r23 = parentInterstitialWrapper;
        if (c2739r23 != null) {
            AbstractC2858y1.m15709a(c2739r23.m13973f(), parentInterstitialWrapper.m13970b(), parentInterstitialWrapper.m13971c(), parentInterstitialWrapper.m13972d(), parentInterstitialWrapper.m13974h(), this.f23080a, this, new C2490b());
            return;
        }
        Intent intent = new Intent(this, (Class<?>) FullscreenAdService.class);
        ServiceConnectionC2512a serviceConnectionC2512a = new ServiceConnectionC2512a(this, this.f23080a);
        this.f23084e = serviceConnectionC2512a;
        bindService(intent, serviceConnectionC2512a, 1);
        if (AbstractC2710p0.m13663e()) {
            String str = this.f23080a.m14700p0().getExtraParameters().get("disable_set_data_dir_suffix");
            if (StringUtils.isValidString(str) && Boolean.parseBoolean(str)) {
                return;
            }
            try {
                WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C2782l c2782l = this.f23080a;
        if (c2782l != null) {
            if (((Boolean) c2782l.m14652a(C2548c5.f23465F2)).booleanValue()) {
                this.f23080a.m14704r0().m12282b(C2568e5.f24000N);
                this.f23080a.m14704r0().m12282b(C2568e5.f24002P);
                this.f23080a.m14704r0().m12282b(C2568e5.f24003Q);
            }
            if (((Boolean) this.f23080a.m14652a(C2548c5.f23613X6)).booleanValue()) {
                stopService(new Intent(this, (Class<?>) AppRestartDuringAdDetectionService.class));
            }
        }
        if (this.f23086g != null) {
            this.f23080a.m14704r0().m12282b(C2568e5.f24001O);
            this.f23086g.m12541a();
            this.f23086g = null;
        }
        ServiceConnectionC2512a serviceConnectionC2512a = this.f23084e;
        if (serviceConnectionC2512a != null) {
            try {
                unbindService(serviceConnectionC2512a);
            } catch (Throwable unused) {
            }
        }
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            if (abstractC2858y1.m15757g()) {
                this.f23081b.mo12090r();
            } else {
                long m15741a = this.f23081b.m15741a();
                if (m15741a >= 0) {
                    if (m15741a == 0) {
                        this.f23081b.m15753c(true);
                    }
                    AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC7579l(14, this, parentInterstitialWrapper), m15741a);
                } else {
                    m11448a(this.f23081b, false, false);
                }
            }
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15742a(i, keyEvent);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.mo11831s();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        AbstractC2858y1 abstractC2858y1;
        try {
            super.onResume();
            if (this.f23082c.get() || (abstractC2858y1 = this.f23081b) == null) {
                return;
            }
            abstractC2858y1.mo11832t();
        } catch (IllegalArgumentException e) {
            this.f23080a.m14635Q();
            if (C2803p.m15039a()) {
                this.f23080a.m14635Q().m15051a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e);
            }
            this.f23080a.m14617E().m14049a("AppLovinFullscreenActivity", C5126m4.i.f36000x0, e);
            dismiss("activity_on_resume_error");
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15765u();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        C2782l c2782l = this.f23080a;
        if (c2782l != null && ((Boolean) c2782l.m14652a(C2548c5.f23613X6)).booleanValue()) {
            if (z) {
                stopService(new Intent(this, (Class<?>) AppRestartDuringAdDetectionService.class));
            } else {
                getApplicationContext().startService(new Intent(getApplicationContext(), (Class<?>) AppRestartDuringAdDetectionService.class));
            }
        }
        if (this.f23081b != null) {
            if (!this.f23082c.getAndSet(false)) {
                this.f23081b.mo12085a(z);
            }
            if (z) {
                configureSystemUiBars(this.f23088i, this.f23089j, this.f23090k, this.f23091l);
            }
        }
        super.onWindowFocusChanged(z);
    }

    public void setPresenter(AbstractC2858y1 abstractC2858y1) {
        this.f23081b = abstractC2858y1;
    }

    /* renamed from: com.applovin.adview.AppLovinFullscreenActivity$b */
    public class C2490b implements AbstractC2858y1.g {
        public C2490b() {
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11458a(AbstractC2858y1 abstractC2858y1) {
            AppLovinFullscreenActivity.this.f23081b = abstractC2858y1;
            abstractC2858y1.mo11834w();
        }

        @Override // com.applovin.impl.AbstractC2858y1.g
        /* renamed from: a */
        public void mo11459a(String str, Throwable th) {
            AbstractC2770b m13973f = AppLovinFullscreenActivity.parentInterstitialWrapper.m13973f();
            C2739r2.m13949a(m13973f, AppLovinFullscreenActivity.parentInterstitialWrapper.m13971c(), str, th, AppLovinFullscreenActivity.this);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "createAppLovinFullscreenActivity");
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            AppLovinFullscreenActivity.this.f23080a.m14683g().m12183a(C2595h2.f24250I, m13973f, hashMap);
        }
    }

    /* renamed from: b */
    private void m11452b() {
        C2782l c2782l = this.f23080a;
        if (c2782l == null || !((Boolean) c2782l.m14652a(C2548c5.f23473G2)).booleanValue()) {
            return;
        }
        Long l = (Long) this.f23080a.m14652a(C2548c5.f23481H2);
        this.f23086g = C2603i0.m12538a(l.longValue(), true, this.f23080a, new RunnableC7579l(13, this, l));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11453c() {
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15764q();
        }
        if (AbstractC2817t7.m15231g(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11445a(WindowInsets windowInsets) {
        AbstractC2710p0.a m13646a = AbstractC2710p0.m13646a(windowInsets, this.f23080a);
        AbstractC2710p0.a m13657c = AbstractC2710p0.m13657c(windowInsets, this.f23080a);
        AbstractC2710p0.a m13653b = AbstractC2710p0.m13653b(windowInsets, this.f23080a);
        String m15198b = AbstractC2817t7.m15198b(this);
        AbstractC2710p0.m13650a(m13646a, m15198b);
        AbstractC2710p0.m13659c(m13657c, m15198b);
        AbstractC2710p0.m13655b(m13653b, m15198b);
        AbstractC2858y1 abstractC2858y1 = this.f23081b;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15746a(m13646a, m13657c, m13653b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11447a(C2739r2 c2739r2) {
        boolean m15767y = this.f23081b.m15767y();
        boolean m13975i = (c2739r2 == null || !m15767y) ? false : c2739r2.m13975i();
        if (!m13975i) {
            this.f23081b.m15753c(false);
        }
        m11448a(this.f23081b, m15767y, m13975i);
    }

    /* renamed from: a */
    private String m11443a(C2782l c2782l) {
        Integer num = (Integer) c2782l.m14652a(C2548c5.f23681f7);
        if (num.intValue() < 0) {
            return null;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length <= num.intValue()) {
            return null;
        }
        return stackTrace[num.intValue()].toString();
    }

    /* renamed from: a */
    private void m11448a(AbstractC2858y1 abstractC2858y1, boolean z, boolean z2) {
        abstractC2858y1.mo11828a("activity_destroyed_by_app_relaunch");
        if (this.f23080a != null) {
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "onDestroyAppLovinFullScreenActivity");
            C2739r2 c2739r2 = parentInterstitialWrapper;
            AbstractC2770b m13973f = c2739r2 != null ? c2739r2.m13973f() : null;
            hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) m13973f));
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "reshow_attempted", z);
            JsonUtils.putBoolean(jSONObject, "reshow_success", z2);
            if (m13973f != null) {
                JsonUtils.putInt(jSONObject, "reshow_count", m13973f.m14334T());
                JsonUtils.putInt(jSONObject, "reshow_count_from_render_process_gone", m13973f.m14336U());
            }
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject.toString());
            this.f23080a.m14617E().m12568d(C2595h2.f24261N0, hashMap);
        }
        abstractC2858y1.mo12090r();
    }

    /* renamed from: a */
    private void m11444a() {
        C2739r2 c2739r2;
        C2782l c2782l = this.f23080a;
        if (c2782l == null || !((Boolean) c2782l.m14652a(C2548c5.f23465F2)).booleanValue() || (c2739r2 = parentInterstitialWrapper) == null || c2739r2.m13973f() == null) {
            return;
        }
        AbstractC2770b m13973f = parentInterstitialWrapper.m13973f();
        List m14379k = m13973f.m14379k();
        if (CollectionUtils.isEmpty(m14379k)) {
            return;
        }
        C2562e c2562e = (C2562e) m14379k.get(0);
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", c2562e.m12122c());
        JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", c2562e.m12120a());
        this.f23080a.m14704r0().m12283b(C2568e5.f24002P, jSONObject.toString());
        this.f23080a.m14704r0().m12283b(C2568e5.f24000N, Long.valueOf(System.currentTimeMillis()));
        this.f23080a.m14704r0().m12283b(C2568e5.f24003Q, CollectionUtils.toJsonString(AbstractC2615j2.m12719a((AppLovinAdImpl) m13973f), JsonUtils.EMPTY_JSON));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m11449a(Long l) {
        this.f23087h = l.longValue() + this.f23087h;
        this.f23080a.m14704r0().m12283b(C2568e5.f24001O, Long.valueOf(this.f23087h));
    }
}
