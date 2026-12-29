package p000;

import android.annotation.SuppressLint;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.reactnativecommunity.webview.C5503a;
import com.reactnativecommunity.webview.RNCWebViewMessagingModule;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: pw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12657pw1 extends WebView implements LifecycleEventListener {

    /* renamed from: a */
    public String f55211a;

    /* renamed from: b */
    public String f55212b;

    /* renamed from: c */
    public C12494ow1 f55213c;

    /* renamed from: d */
    public K71 f55214d;

    /* renamed from: e */
    public boolean f55215e;

    /* renamed from: f */
    public String f55216f;

    /* renamed from: g */
    public RNCWebViewMessagingModule f55217g;

    /* renamed from: h */
    public C5503a f55218h;

    /* renamed from: i */
    public boolean f55219i;

    /* renamed from: j */
    public C11459ie1 f55220j;

    /* renamed from: k */
    public boolean f55221k;

    /* renamed from: l */
    public boolean f55222l;

    /* renamed from: m */
    public CU1 f55223m;

    /* renamed from: n */
    public List f55224n;

    /* renamed from: o */
    public WebChromeClient f55225o;

    /* renamed from: p */
    public String f55226p;

    /* renamed from: a */
    public final void m33450a(WebView webView, AbstractC10552d20 abstractC10552d20) {
        LV1.m4412z(getThemedReactContext(), C8699Aw1.m391a(webView)).mo85g(abstractC10552d20);
    }

    /* renamed from: b */
    public final void m33451b() {
        String m4595l;
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb = new StringBuilder("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            if (this.f55226p == null) {
                m4595l = null;
            } else {
                m4595l = AbstractC0804Lz.m4595l(this.f55226p, "`", new StringBuilder("`"));
            }
            sb.append(m4595l);
            sb.append("; };\n})();");
            evaluateJavascript(sb.toString(), null);
        }
    }

    /* renamed from: c */
    public final void m33452c(String str, String str2) {
        getThemedReactContext();
        if (this.f55218h != null) {
            post(new RunnableC0863Mu(this, this, str2, str, 2));
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("data", str);
        if (this.f55217g == null) {
            m33450a(this, new C13152sy1(LV1.m4350F(this), C8699Aw1.m391a(this), createMap, 8, false));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", createMap);
        writableNativeMap.putString("messagingModuleName", this.f55216f);
        this.f55217g.onMessage(writableNativeMap);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        WebChromeClient webChromeClient = this.f55225o;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    public boolean getMessagingEnabled() {
        return this.f55215e;
    }

    public C5503a getRNCWebViewClient() {
        return this.f55218h;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().f13719a;
    }

    public S92 getThemedReactContext() {
        return (S92) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f55225o;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        setWebViewClient(null);
        destroy();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.f55221k) {
            if (this.f55220j == null) {
                this.f55220j = new C11459ie1();
            }
            if (this.f55220j.m30350a(i, i2)) {
                C11459ie1 c11459ie1 = this.f55220j;
                float f = c11459ie1.f47221c;
                float f2 = c11459ie1.f47222d;
                int computeHorizontalScrollRange = computeHorizontalScrollRange();
                int computeVerticalScrollRange = computeVerticalScrollRange();
                int width = getWidth();
                int height = getHeight();
                C13454uq1 c13454uq1 = C13054sN1.f56943k;
                m33450a(this, AbstractC1609YI.m8493B(LV1.m4350F(this), C8699Aw1.m391a(this), EnumC13543vN1.f59026d, i, i2, f, f2, computeHorizontalScrollRange, computeVerticalScrollRange, width, height));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f55219i) {
            m33450a(this, new C6420dF(LV1.m4350F(this), C8699Aw1.m391a(this), i, i2, 0));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f55222l) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(C10861ew1 c10861ew1) {
        this.f55218h.f38530c = c10861ew1;
    }

    public void setHasScrollEvent(boolean z) {
        this.f55221k = z;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.f55226p = str;
        m33451b();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.f55224n = list;
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void setMessagingEnabled(boolean z) {
        if (this.f55215e == z) {
            return;
        }
        this.f55215e = z;
        if (z) {
            if (Or2.m5410b("WEB_MESSAGE_LISTENER")) {
                if (this.f55214d == null) {
                    this.f55214d = new K71(this, 24);
                    HashSet hashSet = new HashSet(1);
                    Object obj = new Object[]{"*"}[0];
                    Objects.requireNonNull(obj);
                    if (!hashSet.add(obj)) {
                        throw new IllegalArgumentException(AbstractC8323vk.m35201l(obj, "duplicate element: "));
                    }
                    Mr2.m4831a(this, "ReactNativeWebView", Collections.unmodifiableSet(hashSet), this.f55214d);
                }
            } else if (this.f55213c == null) {
                C12494ow1 c12494ow1 = new C12494ow1();
                c12494ow1.f54433a = this;
                this.f55213c = c12494ow1;
                addJavascriptInterface(c12494ow1, "ReactNativeWebView");
            }
            m33451b();
        }
    }

    public void setNestedScrollEnabled(boolean z) {
        this.f55222l = z;
    }

    public void setSendContentSizeChangeEvents(boolean z) {
        this.f55219i = z;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f55225o = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof AbstractC12002lw1) {
            ((AbstractC12002lw1) webChromeClient).f51964j = this.f55223m;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C5503a) {
            C5503a c5503a = (C5503a) webViewClient;
            this.f55218h = c5503a;
            c5503a.f38529b = this.f55223m;
        }
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return this.f55224n == null ? super.startActionMode(callback, i) : super.startActionMode(new C12328nw1(this, callback), i);
    }
}
