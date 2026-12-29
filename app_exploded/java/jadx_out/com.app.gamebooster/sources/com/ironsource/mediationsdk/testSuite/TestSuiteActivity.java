package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.C3327C4;
import com.ironsource.C5002fg;
import com.ironsource.C5223og;
import com.ironsource.C5353tg;
import com.ironsource.InterfaceC5052i9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.G62;
import p000.H62;
import p000.ViewOnApplyWindowInsetsListenerC6767iZ;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TestSuiteActivity extends Activity implements InterfaceC5052i9 {

    /* renamed from: a */
    private RelativeLayout f36612a;

    /* renamed from: b */
    private C5353tg f36613b;

    /* renamed from: c */
    private C5223og f36614c;

    /* renamed from: d */
    private OnBackInvokedCallback f36615d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final WindowInsets m22985a(View view, WindowInsets windowInsets) {
        int systemBars;
        Insets insets;
        int i;
        int i2;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(windowInsets, "insets");
        systemBars = WindowInsets.Type.systemBars();
        insets = windowInsets.getInsets(systemBars);
        AbstractC10379bz0.m10864p(insets, "getInsets(...)");
        i = insets.top;
        i2 = insets.bottom;
        view.setPadding(0, i, 0, i2);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m22988b() {
    }

    /* renamed from: d */
    private final JSONObject m22992d() {
        String m21753b = new C5002fg().m21753b(this);
        if (m21753b != null) {
            try {
                if (m21753b.length() != 0) {
                    return IronSourceNetworkBridge.jsonObjectInit(m21753b);
                }
            } catch (Exception unused) {
                return IronSourceNetworkBridge.jsonObjectInit();
            }
        }
        return IronSourceNetworkBridge.jsonObjectInit();
    }

    /* renamed from: e */
    private final RelativeLayout.LayoutParams m22993e() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    /* renamed from: f */
    private final void m22994f() {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedCallback = this.f36615d) == null) {
            return;
        }
        try {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f36615d = null;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("Failed to unregister OnBackInvokedCallback: " + e);
        }
    }

    /* renamed from: g */
    private final void m22995g() {
        if (Build.VERSION.SDK_INT >= 35) {
            RelativeLayout relativeLayout = this.f36612a;
            if (relativeLayout == null) {
                AbstractC10379bz0.m10851d0("mContainer");
                throw null;
            }
            relativeLayout.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6767iZ(1));
            RelativeLayout relativeLayout2 = this.f36612a;
            if (relativeLayout2 != null) {
                relativeLayout2.requestApplyInsets();
            } else {
                AbstractC10379bz0.m10851d0("mContainer");
                throw null;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, C5666h.f41167f, me);
        return super.dispatchTouchEvent(me);
    }

    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.f36612a;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        AbstractC10379bz0.m10851d0("mContainer");
        throw null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.ironsource.InterfaceC5052i9
    public void onClosed() {
        runOnUiThread(new H62(this, 0));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f36612a = relativeLayout;
        setContentView(relativeLayout, m22993e());
        m22995g();
        C5353tg c5353tg = new C5353tg(this, this, m22992d(), m22990c());
        this.f36613b = c5353tg;
        C5223og c5223og = new C5223og(c5353tg);
        this.f36614c = c5223og;
        c5223og.m23356d();
        RelativeLayout relativeLayout2 = this.f36612a;
        if (relativeLayout2 == null) {
            AbstractC10379bz0.m10851d0("mContainer");
            throw null;
        }
        C5353tg c5353tg2 = this.f36613b;
        if (c5353tg2 == null) {
            AbstractC10379bz0.m10851d0("mWebViewWrapper");
            throw null;
        }
        relativeLayout2.addView(c5353tg2.m24309d(), m22993e());
        m22986a();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        m22994f();
        C5223og c5223og = this.f36614c;
        if (c5223og == null) {
            AbstractC10379bz0.m10851d0("mNativeBridge");
            throw null;
        }
        c5223og.m23355a();
        RelativeLayout relativeLayout = this.f36612a;
        if (relativeLayout == null) {
            AbstractC10379bz0.m10851d0("mContainer");
            throw null;
        }
        relativeLayout.removeAllViews();
        C5353tg c5353tg = this.f36613b;
        if (c5353tg == null) {
            AbstractC10379bz0.m10851d0("mWebViewWrapper");
            throw null;
        }
        c5353tg.m24305a();
        super.onDestroy();
    }

    @Override // com.ironsource.InterfaceC5052i9
    public void onUIReady() {
        runOnUiThread(new H62(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m22989b(TestSuiteActivity testSuiteActivity) {
        C5353tg c5353tg = testSuiteActivity.f36613b;
        if (c5353tg == null) {
            AbstractC10379bz0.m10851d0("mWebViewWrapper");
            throw null;
        }
        if (c5353tg.m24308c().getParent() == null) {
            RelativeLayout relativeLayout = testSuiteActivity.f36612a;
            if (relativeLayout == null) {
                AbstractC10379bz0.m10851d0("mContainer");
                throw null;
            }
            C5353tg c5353tg2 = testSuiteActivity.f36613b;
            if (c5353tg2 == null) {
                AbstractC10379bz0.m10851d0("mWebViewWrapper");
                throw null;
            }
            relativeLayout.removeView(c5353tg2.m24309d());
            RelativeLayout relativeLayout2 = testSuiteActivity.f36612a;
            if (relativeLayout2 == null) {
                AbstractC10379bz0.m10851d0("mContainer");
                throw null;
            }
            C5353tg c5353tg3 = testSuiteActivity.f36613b;
            if (c5353tg3 == null) {
                AbstractC10379bz0.m10851d0("mWebViewWrapper");
                throw null;
            }
            relativeLayout2.addView(c5353tg3.m24308c(), testSuiteActivity.m22993e());
            C5353tg c5353tg4 = testSuiteActivity.f36613b;
            if (c5353tg4 != null) {
                c5353tg4.m24307b();
            } else {
                AbstractC10379bz0.m10851d0("mWebViewWrapper");
                throw null;
            }
        }
    }

    /* renamed from: c */
    private final String m22990c() {
        Bundle extras;
        if (getIntent() == null || getIntent().getExtras() == null || (extras = getIntent().getExtras()) == null) {
            return null;
        }
        return extras.getString("controllerUrl");
    }

    /* renamed from: a */
    private final void m22986a() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            G62 g62 = new G62();
            this.f36615d = g62;
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, g62);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22987a(TestSuiteActivity testSuiteActivity) {
        testSuiteActivity.finish();
    }
}
