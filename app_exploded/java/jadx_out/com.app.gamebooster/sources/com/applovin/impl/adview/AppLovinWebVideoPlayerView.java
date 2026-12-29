package com.applovin.impl.adview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adjust.sdk.Constants;
import com.applovin.impl.AbstractC2755s8;
import com.applovin.impl.C2548c5;
import com.applovin.impl.adview.AppLovinWebVideoPlayerView;
import com.applovin.impl.sdk.C2782l;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.safedk.android.utils.C5666h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"ViewConstructor"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinWebVideoPlayerView extends WebView {

    /* renamed from: a */
    private final C2782l f23204a;

    /* renamed from: b */
    private Listener f23205b;

    /* renamed from: c */
    private boolean f23206c;

    /* renamed from: d */
    private final List f23207d;

    /* renamed from: e */
    private boolean f23208e;

    /* renamed from: f */
    private float f23209f;

    /* renamed from: g */
    private float f23210g;

    public interface Listener {
        default void onBuffering(boolean z) {
        }

        default void onError(String str) {
        }

        default void onPlaybackStateChanged(boolean z) {
        }

        default void onTimeUpdate(float f, float f2) {
        }

        default void onVideoEnded() {
        }

        default void onVideoLoaded(float f) {
        }
    }

    /* renamed from: com.applovin.impl.adview.AppLovinWebVideoPlayerView$a */
    public class C2506a extends WebViewClient {

        /* renamed from: a */
        final /* synthetic */ C2782l f23211a;

        public C2506a(C2782l c2782l) {
            this.f23211a = c2782l;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41162a, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            AppLovinWebVideoPlayerView.this.f23206c = true;
            Iterator it = AppLovinWebVideoPlayerView.this.f23207d.iterator();
            while (it.hasNext()) {
                AbstractC2755s8.m14134a(AppLovinWebVideoPlayerView.this, (String) it.next(), this.f23211a);
            }
            AppLovinWebVideoPlayerView.this.f23207d.clear();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41162a, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41162a, view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41162a, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean shouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41162a, view, url, shouldOverrideUrlLoading);
            return shouldOverrideUrlLoading;
        }
    }

    /* renamed from: com.applovin.impl.adview.AppLovinWebVideoPlayerView$b */
    public class C2507b {
        private C2507b() {
        }

        @JavascriptInterface
        public void onBuffering(final boolean z) {
            AppLovinWebVideoPlayerView.this.post(new Runnable() { // from class: com.applovin.impl.adview.p
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinWebVideoPlayerView.C2507b.this.m11603a(z);
                }
            });
        }

        @JavascriptInterface
        public void onEnded() {
            AppLovinWebVideoPlayerView.this.post(new RunnableC2529r(this, 2));
        }

        @JavascriptInterface
        public void onError(final String str) {
            AppLovinWebVideoPlayerView.this.post(new Runnable() { // from class: com.applovin.impl.adview.n
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinWebVideoPlayerView.C2507b.this.m11602a(str);
                }
            });
        }

        @JavascriptInterface
        public void onLoaded(final float f) {
            AppLovinWebVideoPlayerView.this.post(new Runnable() { // from class: com.applovin.impl.adview.o
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinWebVideoPlayerView.C2507b.this.m11599a(f);
                }
            });
        }

        @JavascriptInterface
        public void onPause() {
            AppLovinWebVideoPlayerView.this.post(new RunnableC2529r(this, 0));
        }

        @JavascriptInterface
        public void onPlay() {
            AppLovinWebVideoPlayerView.this.post(new RunnableC2529r(this, 1));
        }

        @JavascriptInterface
        public void onTimeUpdate(final float f, final float f2) {
            AppLovinWebVideoPlayerView.this.post(new Runnable() { // from class: com.applovin.impl.adview.q
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinWebVideoPlayerView.C2507b.this.m11600a(f, f2);
                }
            });
        }

        public /* synthetic */ C2507b(AppLovinWebVideoPlayerView appLovinWebVideoPlayerView, C2506a c2506a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m11603a(boolean z) {
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onBuffering(z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public /* synthetic */ void m11604b() {
            AppLovinWebVideoPlayerView.this.f23208e = false;
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onPlaybackStateChanged(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void m11606c() {
            AppLovinWebVideoPlayerView.this.f23208e = true;
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onPlaybackStateChanged(true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m11599a(float f) {
            AppLovinWebVideoPlayerView.this.f23210g = f;
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onVideoLoaded(f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m11600a(float f, float f2) {
            AppLovinWebVideoPlayerView.this.f23209f = f;
            AppLovinWebVideoPlayerView.this.f23210g = f2;
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onTimeUpdate(f, AppLovinWebVideoPlayerView.this.f23210g);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m11602a(String str) {
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onError(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m11598a() {
            if (AppLovinWebVideoPlayerView.this.f23205b != null) {
                AppLovinWebVideoPlayerView.this.f23205b.onVideoEnded();
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public AppLovinWebVideoPlayerView(Context context, C2782l c2782l) {
        super(context);
        this.f23207d = new ArrayList();
        this.f23210g = -1.0f;
        this.f23204a = c2782l;
        getSettings().setJavaScriptEnabled(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setUseWideViewPort(true);
        AppLovinNetworkBridge.webviewAddJavascriptInterface(this, new C2507b(this, null), "AndroidBridge");
        setWebViewClient(new C2506a(c2782l));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public float getCurrentPosition() {
        return this.f23209f;
    }

    public float getDuration() {
        return this.f23210g;
    }

    public boolean isPlaying() {
        return this.f23208e;
    }

    public void loadVideo(String str, boolean z, boolean z2) {
        this.f23206c = false;
        this.f23207d.clear();
        AppLovinNetworkBridge.webviewLoadDataWithBaseURL(this, null, m11590a(str, z, z2), "text/html", Constants.ENCODING, null);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void pause() {
        m11592a("video.pause()");
    }

    public void play() {
        m11592a("video.play()");
    }

    public void seekTo(float f) {
        m11592a("video.currentTime = " + f);
    }

    public void setListener(Listener listener) {
        this.f23205b = listener;
    }

    public void setMuted(boolean z) {
        m11592a("video.muted = " + z);
    }

    public void toggleMute() {
        m11592a("video.muted = !video.muted");
    }

    /* renamed from: a */
    private void m11592a(String str) {
        if (this.f23206c) {
            AbstractC2755s8.m14134a(this, str, this.f23204a);
        } else {
            this.f23207d.add(str);
        }
    }

    /* renamed from: a */
    private String m11590a(String str, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder("id=\"video\" playsinline");
        if (z) {
            sb.append(" autoplay");
        }
        if (z2) {
            sb.append(" muted");
        }
        return ((String) this.f23204a.m14652a(C2548c5.f23457E2)).replace("{SOURCE}", str).replace("{ATTRS}", sb.toString());
    }
}
