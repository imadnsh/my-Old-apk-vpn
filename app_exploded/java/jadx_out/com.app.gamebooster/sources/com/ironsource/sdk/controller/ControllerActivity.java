package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.ironsource.C3319Be;
import com.ironsource.C3327C4;
import com.ironsource.C3331C8;
import com.ironsource.C3373Ee;
import com.ironsource.C3421H8;
import com.ironsource.C3511M8;
import com.ironsource.C3577Q2;
import com.ironsource.C3597R5;
import com.ironsource.C4930c4;
import com.ironsource.C4957dc;
import com.ironsource.C5044i1;
import com.ironsource.C5053ia;
import com.ironsource.C5080k;
import com.ironsource.C5099l;
import com.ironsource.C5126m4;
import com.ironsource.C5392vh;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.InterfaceC3608Rg;
import com.ironsource.InterfaceC5135md;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.C5328v;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import p000.AbstractC9327Mm1;
import p000.C6643gf;
import p000.RunnableC7512k5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ControllerActivity extends Activity implements InterfaceC5135md, InterfaceC3608Rg {

    /* renamed from: u */
    private static final String f37290u = "ControllerActivity";

    /* renamed from: v */
    private static final int f37291v = 1;

    /* renamed from: w */
    private static final String f37292w = "keepScreenOn";

    /* renamed from: x */
    private static final String f37293x = "adConfiguration";

    /* renamed from: y */
    private static String f37294y = "removeWebViewContainerView | mContainer is null";

    /* renamed from: z */
    private static String f37295z = "removeWebViewContainerView | view is null";

    /* renamed from: a */
    private String f37296a;

    /* renamed from: b */
    private C5328v f37297b;

    /* renamed from: c */
    private RelativeLayout f37298c;

    /* renamed from: d */
    private FrameLayout f37299d;

    /* renamed from: e */
    private InterfaceC3528N7 f37300e;

    /* renamed from: f */
    private OnBackInvokedCallback f37301f;

    /* renamed from: h */
    private String f37303h;

    /* renamed from: m */
    private C5044i1 f37308m;

    /* renamed from: n */
    private boolean f37309n;

    /* renamed from: o */
    private boolean f37310o;

    /* renamed from: p */
    private volatile boolean f37311p;

    /* renamed from: q */
    private boolean f37312q;

    /* renamed from: r */
    private Configuration f37313r;

    /* renamed from: s */
    private boolean f37314s;
    public int currentRequestedRotation = -1;

    /* renamed from: g */
    private boolean f37302g = false;

    /* renamed from: i */
    private Handler f37304i = new Handler();

    /* renamed from: j */
    private final Runnable f37305j = new RunnableC5297a();

    /* renamed from: k */
    private final C3373Ee f37306k = new C3373Ee();

    /* renamed from: l */
    final RelativeLayout.LayoutParams f37307l = new RelativeLayout.LayoutParams(-1, -1);

    /* renamed from: t */
    private final Runnable f37315t = new RunnableC7512k5(this, 21);

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$a */
    public class RunnableC5297a implements Runnable {
        public RunnableC5297a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f37302g));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$b */
    public class ViewOnSystemUiVisibilityChangeListenerC5298b implements View.OnSystemUiVisibilityChangeListener {
        public ViewOnSystemUiVisibilityChangeListenerC5298b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            if ((i & 4098) == 0) {
                ControllerActivity controllerActivity = ControllerActivity.this;
                controllerActivity.f37304i.removeCallbacks(controllerActivity.f37305j);
                ControllerActivity controllerActivity2 = ControllerActivity.this;
                controllerActivity2.f37304i.postDelayed(controllerActivity2.f37305j, 500L);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$c */
    public class RunnableC5299c implements Runnable {
        public RunnableC5299c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.ControllerActivity$d */
    public class RunnableC5300d implements Runnable {
        public RunnableC5300d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m23736g() {
        if (isFinishing()) {
            return;
        }
        this.f37312q = false;
        m23738i();
    }

    /* renamed from: h */
    private void m23737h() {
        C5326t.m23915a(this);
        C5328v c5328v = this.f37297b;
        if (c5328v != null) {
            c5328v.mo23827a((Context) this);
            if (!this.f37310o) {
                this.f37297b.m24052E();
            }
            this.f37297b.m24081b(false, C5126m4.i.f35958c0);
            this.f37297b.m24088h(this.f37303h, C5126m4.i.f35998w0);
        }
    }

    /* renamed from: i */
    private void m23738i() {
        C5328v c5328v = this.f37297b;
        if (c5328v != null) {
            c5328v.mo23844b(this);
            if (!this.f37310o) {
                this.f37297b.m24056I();
            }
            this.f37297b.m24081b(true, C5126m4.i.f35958c0);
            this.f37297b.m24088h(this.f37303h, C5126m4.i.f36000x0);
        }
        C5326t.m23917b(this);
    }

    /* renamed from: j */
    private void m23739j() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || this.f37301f == null) {
            return;
        }
        try {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f37301f);
            Logger.m24169i(f37290u, "OnBackInvokedCallback unregistered");
            this.f37301f = null;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("Failed to unregister OnBackInvokedCallback: " + e);
        }
    }

    /* renamed from: k */
    private void m23740k() {
        int mo19121K = this.f37300e.mo19121K(this);
        String str = f37290u;
        Logger.m24169i(str, "setInitiateLandscapeOrientation");
        if (mo19121K == 0) {
            Logger.m24169i(str, "ROTATION_0");
            setRequestedOrientation(0);
            return;
        }
        if (mo19121K == 2) {
            Logger.m24169i(str, "ROTATION_180");
            setRequestedOrientation(8);
        } else if (mo19121K == 3) {
            Logger.m24169i(str, "ROTATION_270 Right Landscape");
            setRequestedOrientation(8);
        } else if (mo19121K != 1) {
            Logger.m24169i(str, "No Rotation");
        } else {
            Logger.m24169i(str, "ROTATION_90 Left Landscape");
            setRequestedOrientation(0);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* renamed from: l */
    private void m23741l() {
        int mo19121K = this.f37300e.mo19121K(this);
        String str = f37290u;
        Logger.m24169i(str, "setInitiatePortraitOrientation");
        if (mo19121K == 0) {
            Logger.m24169i(str, "ROTATION_0");
            setRequestedOrientation(1);
            return;
        }
        if (mo19121K == 2) {
            Logger.m24169i(str, "ROTATION_180");
            setRequestedOrientation(9);
        } else if (mo19121K == 1) {
            Logger.m24169i(str, "ROTATION_270 Right Landscape");
            setRequestedOrientation(1);
        } else if (mo19121K != 3) {
            Logger.m24169i(str, "No Rotation");
        } else {
            Logger.m24169i(str, "ROTATION_90 Left Landscape");
            setRequestedOrientation(1);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41167f, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.ironsource.InterfaceC5135md
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.m24169i(f37290u, "onBackPressed");
        if (C3577Q2.m19376a().m19377a(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ironsource.InterfaceC5135md
    public void onCloseRequested() {
        finish();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f37313r = new Configuration(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f37313r = new Configuration(getResources().getConfiguration());
        this.f37300e = C4957dc.m21521o0().mo20255a();
        try {
            this.f37297b = (C5328v) C5053ia.m22031b((Context) this).mo22040a().m23852k();
            Intent intent = getIntent();
            this.f37303h = intent.getStringExtra(C5126m4.i.f35977m);
            this.f37302g = intent.getBooleanExtra(C5126m4.i.f36001y, false);
            this.f37296a = intent.getStringExtra("adViewId");
            this.f37309n = false;
            this.f37310o = intent.getBooleanExtra(C5126m4.i.f35917C0, false);
            new C5099l(this).mo19997a();
            new C5080k(this, C4957dc.m21521o0().mo20259h().mo18062D()).mo19997a();
            this.f37297b.m24097s().setId(1);
            this.f37297b.m24066a((InterfaceC5135md) this);
            this.f37297b.m24064a((InterfaceC3608Rg) this);
            boolean m23720a = m23720a(bundle);
            this.f37312q = m23720a;
            if (m23720a && bundle.getBoolean(f37292w)) {
                toggleKeepScreen(true);
            }
            if (this.f37302g) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC5298b());
                runOnUiThread(this.f37305j);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f37298c = relativeLayout;
            setContentView(relativeLayout, this.f37307l);
            this.f37306k.m18240a(this.f37298c);
            this.f37299d = m23715a(this.f37296a);
            if (this.f37298c.findViewById(1) == null && this.f37299d.getParent() != null) {
                finish();
            }
            String stringExtra = intent.getStringExtra(C5126m4.i.f35918D);
            if (m23720a && this.f37297b.m24098t() != null) {
                stringExtra = this.f37297b.m24098t();
            }
            m23724b(stringExtra);
            this.f37298c.addView(this.f37299d, this.f37307l);
            if (m23720a && !isFinishing()) {
                m23722b(bundle);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            this.f37314s = bundle != null && m23725b();
            finish();
        }
        m23716a();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        String str = f37290u;
        Logger.m24169i(str, "onDestroy");
        this.f37306k.m18242b(this.f37298c);
        boolean z = false;
        boolean z2 = !isFinishing() && isChangingConfigurations() && m23725b();
        m23739j();
        boolean m23721a = m23721a(z2);
        boolean z3 = z2 || this.f37314s;
        if (z2 && m23721a) {
            this.f37297b.m24053F();
            return;
        }
        if (this.f37309n) {
            return;
        }
        Logger.m24169i(str, "onDestroy | destroyedFromBackground");
        if (this.f37314s || (!isFinishing() && isChangingConfigurations())) {
            z = true;
        }
        m23719a(z, z3);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.f37297b.m24103y()) {
            this.f37297b.m24102x();
            return true;
        }
        if (this.f37302g && (i == 25 || i == 24)) {
            this.f37304i.removeCallbacks(this.f37305j);
            this.f37304i.postDelayed(this.f37305j, 500L);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ironsource.InterfaceC5135md
    public void onOrientationChanged(String str, int i) {
        m23718a(str, i);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        Logger.m24169i(f37290u, "onPause, isFinishing=" + isFinishing());
        if (this.f37312q) {
            this.f37312q = false;
            this.f37304i.removeCallbacks(this.f37315t);
        } else {
            m23737h();
        }
        if (isFinishing()) {
            this.f37309n = true;
            m23719a(false, false);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Logger.m24169i(f37290u, C5126m4.i.f36000x0);
        if (this.f37312q) {
            this.f37304i.post(this.f37315t);
        } else {
            m23738i();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(f37292w, this.f37311p);
        if (m23725b()) {
            bundle.putParcelable(f37293x, this.f37313r);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        Logger.m24169i(f37290u, "onStart");
        C5328v c5328v = this.f37297b;
        if (c5328v != null) {
            c5328v.m24088h(this.f37303h, "onStart");
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        Logger.m24169i(f37290u, "onStop");
        C5328v c5328v = this.f37297b;
        if (c5328v != null) {
            c5328v.m24088h(this.f37303h, "onStop");
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.m24169i(f37290u, "onUserLeaveHint");
        C5328v c5328v = this.f37297b;
        if (c5328v != null) {
            c5328v.m24088h(this.f37303h, "onUserLeaveHint");
        }
    }

    @Override // com.ironsource.InterfaceC3608Rg
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.InterfaceC3608Rg
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.InterfaceC3608Rg
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.InterfaceC3608Rg
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.InterfaceC3608Rg
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f37302g && z) {
            runOnUiThread(this.f37305j);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        if (this.currentRequestedRotation != i) {
            String str = f37290u;
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Rotation: Req = ", " Curr = ");
            m4814u.append(this.currentRequestedRotation);
            Logger.m24169i(str, m4814u.toString());
            this.currentRequestedRotation = i;
            super.setRequestedOrientation(i);
        }
    }

    public void toggleKeepScreen(boolean z) {
        this.f37311p = z;
        if (z) {
            m23733e();
        } else {
            m23727c();
        }
    }

    /* renamed from: a */
    private void m23716a() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f37301f = new C6643gf(this, 1);
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.f37301f);
        }
    }

    /* renamed from: b */
    private boolean m23725b() {
        C5328v c5328v = this.f37297b;
        return c5328v != null && c5328v.m24057K() && this.f37297b.m24100v() == C5328v.v.Display;
    }

    /* renamed from: c */
    private boolean m23729c(String str) {
        return (TextUtils.isEmpty(str) || str.equals(Integer.toString(1))) ? false : true;
    }

    /* renamed from: d */
    private boolean m23730d() {
        return this.f37296a == null;
    }

    /* renamed from: e */
    private void m23733e() {
        runOnUiThread(new RunnableC5299c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m23735f() {
        Logger.m24169i(f37290u, "OnBackInvokedCallback");
        if (C3577Q2.m19376a().m19377a(this)) {
            return;
        }
        super.onBackPressed();
    }

    /* renamed from: c */
    private static Configuration m23726c(Bundle bundle) {
        try {
            return (Configuration) bundle.getParcelable(f37293x);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private void m23727c() {
        runOnUiThread(new RunnableC5300d());
    }

    /* renamed from: b */
    private void m23724b(String str) {
        m23718a(str, getIntent().getIntExtra(C5126m4.i.f35920E, 0));
    }

    /* renamed from: a */
    private FrameLayout m23715a(String str) {
        if (!m23729c(str)) {
            return this.f37297b.m24097s();
        }
        return C5392vh.m24537a(getApplicationContext(), C3331C8.m17898a().mo17903a(str).getPresentingView());
    }

    /* renamed from: b */
    private void m23722b(Bundle bundle) {
        try {
            this.f37297b.m24087g(this.f37303h, C4930c4.m21291a(m23726c(bundle), this.f37313r));
        } catch (Exception e) {
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private boolean m23720a(Bundle bundle) {
        return bundle != null && m23725b();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    /* renamed from: a */
    private void m23718a(String str, int i) {
        if (str != null) {
            if (C5126m4.i.f35922F.equalsIgnoreCase(str)) {
                m23740k();
                return;
            }
            if (C5126m4.i.f35924G.equalsIgnoreCase(str)) {
                m23741l();
                return;
            }
            if (C5126m4.i.f35930J.equalsIgnoreCase(str)) {
                if (this.f37300e.mo19172x(this)) {
                    setRequestedOrientation(1);
                }
            } else if (getRequestedOrientation() == -1) {
                setRequestedOrientation(4);
            }
        }
    }

    /* renamed from: a */
    private void m23719a(boolean z, boolean z2) {
        String str = f37290u;
        Logger.m24169i(str, "clearWebviewController");
        C5328v c5328v = this.f37297b;
        if (c5328v == null) {
            Logger.m24169i(str, "clearWebviewController, null");
            return;
        }
        c5328v.m24073a(C5328v.v.Gone);
        this.f37297b.m24053F();
        this.f37297b.m24054G();
        if (z) {
            this.f37297b.m24075a(this.f37303h, z2);
        } else {
            this.f37297b.m24088h(this.f37303h, "onDestroy");
        }
    }

    /* renamed from: a */
    private boolean m23721a(boolean z) {
        ViewGroup viewGroup;
        try {
            if (this.f37298c != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f37299d.getParent();
                View m23714a = m23714a(viewGroup2);
                if (m23714a != null) {
                    if ((isFinishing() || z) && (viewGroup = (ViewGroup) m23714a.getParent()) != null) {
                        viewGroup.removeView(m23714a);
                    }
                    viewGroup2.removeView(this.f37299d);
                    return true;
                }
                throw new Exception(f37295z);
            }
            throw new Exception(f37294y);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            C3511M8.m19033a(C3319Be.f28175s, new C3421H8().m18526a(C3597R5.f29657A, e.getMessage()).m18527a());
            Logger.m24169i(f37290u, "removeWebViewContainerView fail " + e.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    private View m23714a(ViewGroup viewGroup) {
        if (m23730d()) {
            return viewGroup.findViewById(1);
        }
        return C3331C8.m17898a().mo17903a(this.f37296a).getPresentingView();
    }
}
