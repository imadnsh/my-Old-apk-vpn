package com.vungle.ads.internal.p022ui.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.model.C6056j0;
import com.vungle.ads.internal.p022ui.C6308j;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.platform.AbstractC6203g;
import com.vungle.ads.internal.util.AbstractC6344c0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6358q;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.ViewOnTouchListenerC0438Gb;

/* renamed from: com.vungle.ads.internal.ui.view.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6330j extends RelativeLayout {

    /* renamed from: a */
    public final String f42696a;

    /* renamed from: b */
    public WebView f42697b;

    /* renamed from: c */
    public InterfaceC6328h f42698c;

    /* renamed from: d */
    public InterfaceC6326f f42699d;

    /* renamed from: e */
    public InterfaceC6329i f42700e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6330j(Context context, String str) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f42696a = str;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(layoutParams);
        WebView m28511a = AbstractC6344c0.m28511a(context, str);
        this.f42697b = m28511a;
        if (m28511a != null) {
            m28511a.setLayoutParams(layoutParams);
        }
        WebView webView = this.f42697b;
        if (webView != null) {
            webView.setTag("VungleWebView");
        }
        addView(this.f42697b, layoutParams);
        m28448a();
        m28453c();
    }

    public static /* synthetic */ void getCloseDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOnViewTouchListener$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getOrientationDelegate$vungle_ads_release$annotations() {
    }

    /* renamed from: c */
    public final void m28453c() {
        WebView webView = this.f42697b;
        if (webView != null) {
            webView.setBackgroundColor(0);
            webView.setVisibility(8);
        }
    }

    /* renamed from: d */
    public final void m28454d() {
        WebView webView = this.f42697b;
        if (webView != null) {
            webView.setVisibility(0);
        }
        WebView webView2 = this.f42697b;
        if (webView2 != null) {
            webView2.onResume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final InterfaceC6326f getCloseDelegate$vungle_ads_release() {
        return this.f42699d;
    }

    public final String getEventId() {
        return this.f42696a;
    }

    public final InterfaceC6328h getOnViewTouchListener$vungle_ads_release() {
        return this.f42698c;
    }

    public final InterfaceC6329i getOrientationDelegate$vungle_ads_release() {
        return this.f42700e;
    }

    public final String getUrl() {
        WebView webView = this.f42697b;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewGroup.LayoutParams layoutParams;
        super.onAttachedToWindow();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -1;
            layoutParams2.width = -1;
        }
        WebView webView = this.f42697b;
        if (webView == null || (layoutParams = webView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
        layoutParams.width = -1;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void setCloseDelegate(InterfaceC6326f interfaceC6326f) {
        AbstractC10379bz0.m10865q(interfaceC6326f, "closeDelegate");
        this.f42699d = interfaceC6326f;
    }

    public final void setCloseDelegate$vungle_ads_release(InterfaceC6326f interfaceC6326f) {
        this.f42699d = interfaceC6326f;
    }

    public final void setOnViewTouchListener(InterfaceC6328h interfaceC6328h) {
        this.f42698c = interfaceC6328h;
    }

    public final void setOnViewTouchListener$vungle_ads_release(InterfaceC6328h interfaceC6328h) {
        this.f42698c = interfaceC6328h;
    }

    public final void setOrientation(int i) {
        InterfaceC6329i interfaceC6329i = this.f42700e;
        if (interfaceC6329i != null) {
            ((C6308j) interfaceC6329i).f42640a.setRequestedOrientation(i);
        }
    }

    public final void setOrientationDelegate(InterfaceC6329i interfaceC6329i) {
        this.f42700e = interfaceC6329i;
    }

    public final void setOrientationDelegate$vungle_ads_release(InterfaceC6329i interfaceC6329i) {
        this.f42700e = interfaceC6329i;
    }

    /* renamed from: a */
    public final void m28448a() {
        WebView webView = this.f42697b;
        if (webView != null) {
            webView.setOnTouchListener(new ViewOnTouchListenerC0438Gb(this, 3));
        }
    }

    /* renamed from: b */
    public final void m28452b() {
        WebView webView = this.f42697b;
        if (webView != null) {
            webView.onPause();
        }
    }

    /* renamed from: a */
    public static final boolean m28446a(C6330j c6330j, View view, MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(c6330j, "this$0");
        InterfaceC6328h interfaceC6328h = c6330j.f42698c;
        if (interfaceC6328h != null) {
            return interfaceC6328h.onTouch(motionEvent);
        }
        return false;
    }

    /* renamed from: a */
    public final void m28450a(C6337x c6337x, C6056j0 c6056j0) {
        AbstractC10379bz0.m10865q(c6337x, "vngWebViewClient");
        WebView webView = this.f42697b;
        if (webView != null) {
            AbstractC6203g.m28225a(webView, c6056j0);
            webView.setWebViewClient(c6337x);
        }
    }

    /* renamed from: a */
    public final void m28451a(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("MRAIDAdWidget", "loadUrl: ".concat(str));
        WebView webView = this.f42697b;
        if (webView != null) {
            LiftoffMonetizeNetworkBridge.webviewLoadUrl(webView, str);
        }
    }

    /* renamed from: a */
    public final void m28449a(long j) {
        try {
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        try {
            removeAllViews();
        } catch (Throwable th2) {
            AbstractC13426uh0.m34972o(th2);
        }
        if (j <= 0) {
            new RunnableC6327g(this).run();
        } else {
            new C6358q().m28551a(new RunnableC6327g(this), j);
        }
    }
}
