package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.ironsource.AbstractC5009g4;
import com.ironsource.C3306B1;
import com.ironsource.C3319Be;
import com.ironsource.C3327C4;
import com.ironsource.C3331C8;
import com.ironsource.C3337Ce;
import com.ironsource.C3368E9;
import com.ironsource.C3385F8;
import com.ironsource.C3403G8;
import com.ironsource.C3421H8;
import com.ironsource.C3475K8;
import com.ironsource.C3483Kg;
import com.ironsource.C3496Lb;
import com.ironsource.C3502M;
import com.ironsource.C3507M4;
import com.ironsource.C3511M8;
import com.ironsource.C3565P8;
import com.ironsource.C3597R5;
import com.ironsource.C3647U1;
import com.ironsource.C4933c7;
import com.ironsource.C4957dc;
import com.ironsource.C5017gc;
import com.ironsource.C5025h1;
import com.ironsource.C5032h8;
import com.ironsource.C5039hf;
import com.ironsource.C5044i1;
import com.ironsource.C5047i4;
import com.ironsource.C5048i5;
import com.ironsource.C5066j4;
import com.ironsource.C5067j5;
import com.ironsource.C5100l0;
import com.ironsource.C5126m4;
import com.ironsource.C5193n5;
import com.ironsource.C5201nd;
import com.ironsource.C5211o4;
import com.ironsource.C5220od;
import com.ironsource.C5230p4;
import com.ironsource.C5266r2;
import com.ironsource.C5335sh;
import com.ironsource.C5341t4;
import com.ironsource.C5361u5;
import com.ironsource.C5379v4;
import com.ironsource.C5392vh;
import com.ironsource.C5402w8;
import com.ironsource.C5404wa;
import com.ironsource.C5435y4;
import com.ironsource.C5444yd;
import com.ironsource.C5459za;
import com.ironsource.EnumC3404G9;
import com.ironsource.InterfaceC3342D1;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC3399G4;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.InterfaceC3417H4;
import com.ironsource.InterfaceC3435I4;
import com.ironsource.InterfaceC3453J4;
import com.ironsource.InterfaceC3477Ka;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.InterfaceC3608Rg;
import com.ironsource.InterfaceC3708X8;
import com.ironsource.InterfaceC5094kd;
import com.ironsource.InterfaceC5107l7;
import com.ironsource.InterfaceC5135md;
import com.ironsource.InterfaceC5214o7;
import com.ironsource.InterfaceC5360u4;
import com.ironsource.InterfaceC5373uh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5317k;
import com.ironsource.sdk.controller.InterfaceC5318l;
import com.ironsource.sdk.controller.InterfaceC5319m;
import com.ironsource.sdk.controller.InterfaceC5322p;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import io.sentry.android.core.RunnableC7022t;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC11656jp2;
import p000.AbstractC8323vk;
import p000.C11441iX1;
import p000.C13636vw2;
import p000.C14289zx2;
import p000.FA2;
import p000.G20;
import p000.MA2;
import p000.OA2;
import p000.PA2;
import p000.RunnableC10073a52;
import p000.RunnableC11393iA2;

/* renamed from: com.ironsource.sdk.controller.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5328v implements InterfaceC5318l, InterfaceC5094kd, DownloadListener {

    /* renamed from: e0 */
    private static final String f37609e0 = "about:blank";

    /* renamed from: f0 */
    public static int f37610f0 = 0;

    /* renamed from: g0 */
    public static String f37611g0 = "is_store";

    /* renamed from: h0 */
    public static String f37612h0 = "external_url";

    /* renamed from: i0 */
    public static String f37613i0 = "secondary_web_view";

    /* renamed from: j0 */
    private static String f37614j0 = "success";

    /* renamed from: k0 */
    private static String f37615k0 = "fail";

    /* renamed from: A */
    private InterfaceC3417H4 f37616A;

    /* renamed from: B */
    private String f37617B;

    /* renamed from: C */
    private C5310d f37618C;

    /* renamed from: D */
    private InterfaceC3608Rg f37619D;

    /* renamed from: E */
    private C5044i1 f37620E;

    /* renamed from: H */
    private C5067j5 f37623H;

    /* renamed from: I */
    private C5321o f37624I;

    /* renamed from: J */
    private C5323q f37625J;

    /* renamed from: K */
    private C5327u f37626K;

    /* renamed from: L */
    private C5315i f37627L;

    /* renamed from: M */
    private C5307a f37628M;

    /* renamed from: N */
    private C5316j f37629N;

    /* renamed from: O */
    private C3306B1 f37630O;

    /* renamed from: P */
    private C3507M4 f37631P;

    /* renamed from: Q */
    private InterfaceC5373uh f37632Q;

    /* renamed from: R */
    private InterfaceC5309c f37633R;

    /* renamed from: S */
    private AbstractC5009g4 f37634S;

    /* renamed from: T */
    private JSONObject f37635T;

    /* renamed from: U */
    private InterfaceC5318l.a f37636U;

    /* renamed from: V */
    private InterfaceC5318l.b f37637V;

    /* renamed from: W */
    private C5435y4 f37638W;

    /* renamed from: X */
    private boolean f37639X;

    /* renamed from: Y */
    private final boolean f37640Y;

    /* renamed from: Z */
    private final boolean f37641Z;

    /* renamed from: a */
    private final C5032h8 f37642a;

    /* renamed from: a0 */
    private final InterfaceC3528N7 f37643a0;

    /* renamed from: b */
    private InterfaceC5360u4 f37644b;

    /* renamed from: b0 */
    C5230p4 f37645b0;

    /* renamed from: c0 */
    private volatile C5459za f37647c0;

    /* renamed from: d0 */
    private InterfaceC5135md f37649d0;

    /* renamed from: f */
    private String f37651f;

    /* renamed from: g */
    private String f37652g;

    /* renamed from: h */
    private final C5361u5 f37653h;

    /* renamed from: i */
    private boolean f37654i;

    /* renamed from: j */
    private q f37655j;

    /* renamed from: k */
    private boolean f37656k;

    /* renamed from: l */
    private CountDownTimer f37657l;

    /* renamed from: m */
    public CountDownTimer f37658m;

    /* renamed from: r */
    private final p f37663r;

    /* renamed from: s */
    private View f37664s;

    /* renamed from: t */
    private FrameLayout f37665t;

    /* renamed from: u */
    private WebChromeClient.CustomViewCallback f37666u;

    /* renamed from: v */
    private FrameLayout f37667v;

    /* renamed from: w */
    private volatile v f37668w;

    /* renamed from: x */
    private volatile String f37669x;

    /* renamed from: y */
    private InterfaceC3453J4 f37670y;

    /* renamed from: z */
    private InterfaceC3435I4 f37671z;

    /* renamed from: c */
    private String f37646c = "v";

    /* renamed from: d */
    private String f37648d = "IronSource";

    /* renamed from: e */
    private final String f37650e = "We're sorry, some error occurred. we will investigate it";

    /* renamed from: n */
    private final C5335sh f37659n = new C5335sh();

    /* renamed from: o */
    private int f37660o = 50;

    /* renamed from: p */
    private int f37661p = 50;

    /* renamed from: q */
    private String f37662q = C5126m4.e.f35833b;

    /* renamed from: F */
    private Object f37621F = new Object();

    /* renamed from: G */
    private boolean f37622G = false;

    /* renamed from: com.ironsource.sdk.controller.v$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m24059a(1);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m24059a(1);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3403G8 f37674a;

        public c(C3403G8 c3403g8) {
            this.f37674a = c3403g8;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.f37633R.mo23774c("controller html - failed to download - " + this.f37674a.m18425b());
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f37676a;

        public d(Context context) {
            this.f37676a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m23998f(this.f37676a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f37678a;

        public e(Context context) {
            this.f37678a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m24004g(this.f37678a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3385F8.e f37680a;

        /* renamed from: b */
        final /* synthetic */ String f37681b;

        public f(C3385F8.e eVar, String str) {
            this.f37680a = eVar;
            this.f37681b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3399G4 m23954a;
            C3385F8.e eVar = this.f37680a;
            if ((eVar == C3385F8.e.RewardedVideo || eVar == C3385F8.e.Interstitial) && (m23954a = C5328v.this.m23954a(eVar)) != null) {
                m23954a.mo18421b(this.f37680a, this.f37681b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$h */
    public class h implements InterfaceC5373uh {
        public h() {
        }

        @Override // com.ironsource.InterfaceC5373uh
        /* renamed from: a */
        public void mo24105a(String str, JSONObject jSONObject) {
            C5328v.this.m24009i(C5328v.this.m23994e(str, jSONObject.toString()));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f37685a;

        /* renamed from: b */
        final /* synthetic */ WebView f37686b;

        /* renamed from: c */
        final /* synthetic */ int f37687c;

        /* renamed from: d */
        final /* synthetic */ String f37688d;

        public i(JSONObject jSONObject, WebView webView, int i, String str) {
            this.f37685a = jSONObject;
            this.f37686b = webView;
            this.f37687c = i;
            this.f37688d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m23974a(this.f37685a, this.f37686b);
            if (C5328v.m23927B()) {
                C5328v.this.f37659n.m24193a(this.f37687c, this.f37688d);
                C5328v.this.m24019m("about:blank");
            } else {
                C5328v.this.m24019m("about:blank");
                C5328v.this.m24019m(this.f37688d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$j */
    public class j extends CountDownTimer {

        /* renamed from: a */
        final /* synthetic */ int f37690a;

        /* renamed from: b */
        final /* synthetic */ int f37691b;

        /* renamed from: com.ironsource.sdk.controller.v$j$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.f37633R.mo23774c(C5126m4.c.f35802j);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$j$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    IronLog.INTERNAL.verbose("Stopping WebView load before retry attempt $nextAttempt");
                    C5328v.this.f37647c0.stopLoading();
                } catch (Exception unused) {
                    IronLog.INTERNAL.verbose("Failed to stop WebView loading: $error");
                }
                j jVar = j.this;
                C5328v.this.m24059a(jVar.f37690a + 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j, long j2, int i, int i2) {
            super(j, j2);
            this.f37690a = i;
            this.f37691b = i2;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m24169i(C5328v.this.f37646c, "Loading Controller Timer Finish");
            if (this.f37690a >= this.f37691b) {
                C5328v.this.m24079b(new a());
            } else if (C5328v.m23927B()) {
                C5328v.this.m24082c(new b());
            } else {
                C5328v.this.m24059a(this.f37690a + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$k */
    public class k implements t {
        public k() {
        }

        @Override // com.ironsource.sdk.controller.C5328v.t
        /* renamed from: a */
        public void mo24106a(String str, C3385F8.e eVar, C5048i5 c5048i5) {
            C5328v.this.m23971a(str, eVar, c5048i5);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$l */
    public class l implements t {
        public l() {
        }

        @Override // com.ironsource.sdk.controller.C5328v.t
        /* renamed from: a */
        public void mo24106a(String str, C3385F8.e eVar, C5048i5 c5048i5) {
            C5328v.this.m23971a(str, eVar, c5048i5);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$m */
    public class m implements t {
        public m() {
        }

        @Override // com.ironsource.sdk.controller.C5328v.t
        /* renamed from: a */
        public void mo24106a(String str, C3385F8.e eVar, C5048i5 c5048i5) {
            C5328v.this.m23971a(str, eVar, c5048i5);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$n */
    public class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3385F8.e f37698a;

        /* renamed from: b */
        final /* synthetic */ C5048i5 f37699b;

        /* renamed from: c */
        final /* synthetic */ String f37700c;

        public n(C3385F8.e eVar, C5048i5 c5048i5, String str) {
            this.f37698a = eVar;
            this.f37699b = c5048i5;
            this.f37700c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5048i5 c5048i5;
            C3385F8.e eVar = C3385F8.e.RewardedVideo;
            C3385F8.e eVar2 = this.f37698a;
            if ((eVar != eVar2 && C3385F8.e.Interstitial != eVar2 && C3385F8.e.Banner != eVar2) || (c5048i5 = this.f37699b) == null || TextUtils.isEmpty(c5048i5.m22013h())) {
                return;
            }
            InterfaceC3399G4 m23954a = C5328v.this.m23954a(this.f37698a);
            Log.d(C5328v.this.f37646c, "onAdProductInitFailed (message:" + this.f37700c + ")(" + this.f37698a + ")");
            if (m23954a != null) {
                m23954a.mo18419a(this.f37698a, this.f37699b.m22013h(), this.f37700c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$o */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5328v.this.m24059a(1);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$p */
    public class p extends WebChromeClient {
        public /* synthetic */ p(C5328v c5328v, int i) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(C5328v.this.f37647c0.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.m24169i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$p;->onCreateWindow(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z");
            boolean safedk_v$p_onCreateWindow_d2efa889a446a540cd1ed9ca450be92c = safedk_v$p_onCreateWindow_d2efa889a446a540cd1ed9ca450be92c(webView, z, z2, message);
            BrandSafetyUtils.onWebChromeClientCreateWindow(C5666h.f41167f, webView, message, safedk_v$p_onCreateWindow_d2efa889a446a540cd1ed9ca450be92c);
            return safedk_v$p_onCreateWindow_d2efa889a446a540cd1ed9ca450be92c;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.m24169i("Test", "onHideCustomView");
            View view = C5328v.this.f37664s;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            C5328v c5328v = C5328v.this;
            c5328v.f37665t.removeView(c5328v.f37664s);
            C5328v c5328v2 = C5328v.this;
            c5328v2.f37664s = null;
            c5328v2.f37665t.setVisibility(8);
            C5328v.this.f37666u.onCustomViewHidden();
            C5328v.this.f37647c0.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.m24169i("Test", "onShowCustomView");
            C5328v.this.f37647c0.setVisibility(8);
            if (C5328v.this.f37664s != null) {
                Logger.m24169i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.m24169i("Test", "mCustomView == null");
            C5328v.this.f37665t.addView(view);
            C5328v c5328v = C5328v.this;
            c5328v.f37664s = view;
            c5328v.f37666u = customViewCallback;
            c5328v.f37665t.setVisibility(0);
        }

        public boolean safedk_v$p_onCreateWindow_d2efa889a446a540cd1ed9ca450be92c(WebView p0, boolean p1, boolean p2, Message p3) {
            WebView webView = new WebView(p0.getContext());
            webView.setWebChromeClient(this);
            webView.setWebViewClient(new r(C5328v.this, 0));
            ((WebView.WebViewTransport) p3.obj).setWebView(webView);
            p3.sendToTarget();
            Logger.m24169i("onCreateWindow", "onCreateWindow");
            return true;
        }

        private p() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$q */
    public static class q {

        /* renamed from: a */
        C3385F8.e f37704a;

        /* renamed from: b */
        String f37705b;

        public q(C3385F8.e eVar, String str) {
            this.f37704a = eVar;
            this.f37705b = str;
        }

        /* renamed from: a */
        public String m24107a() {
            return this.f37705b;
        }

        /* renamed from: b */
        public C3385F8.e m24108b() {
            return this.f37704a;
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$r */
    public class r extends WebViewClient {
        public /* synthetic */ r(C5328v c5328v, int i) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            com.safedk.android.utils.Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
            p0.startActivity(p1);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m24167e(C5328v.this.f37646c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        /* renamed from: safedk_v$r_shouldOverrideUrlLoading_ddfaabc0c09e6d6445eae92581de0812 */
        public boolean m24109x401e4352(WebView p0, String p1) {
            Context m24095q = C5328v.this.m24095q();
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(m24095q, new OpenUrlActivity.C5306e(new InterfaceC5317k.c()).m23760a(p1).m23762b(false).m23758a(m24095q));
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(C5666h.f41167f, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$r;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m24109x401e4352 = m24109x401e4352(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m24109x401e4352);
            return m24109x401e4352;
        }

        private r() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$s */
    public class s {

        /* renamed from: com.ironsource.sdk.controller.v$s$a */
        public class a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37708a;

            /* renamed from: b */
            final /* synthetic */ String f37709b;

            public a(String str, String str2) {
                this.f37708a = str;
                this.f37709b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f37708a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C5328v.this.f37646c, "onRVShowFail(message:" + this.f37708a + ")");
                C5328v.this.f37670y.mo18691b(this.f37709b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$b */
        public class b implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37711a;

            public b(String str) {
                this.f37711a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C5328v.this.f37646c, "onInterstitialInitSuccess()");
                C5328v.this.f37671z.mo18418a(C3385F8.e.Interstitial, this.f37711a, (C5025h1) null);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$c */
        public class c implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37713a;

            /* renamed from: b */
            final /* synthetic */ String f37714b;

            public c(String str, String str2) {
                this.f37713a = str;
                this.f37714b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f37713a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C5328v.this.f37646c, "onInterstitialInitFail(message:" + str + ")");
                C5328v.this.f37671z.mo18419a(C3385F8.e.Interstitial, this.f37714b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$d */
        public class d implements Runnable {

            /* renamed from: a */
            final /* synthetic */ InterfaceC3399G4 f37716a;

            /* renamed from: b */
            final /* synthetic */ C3385F8.e f37717b;

            /* renamed from: c */
            final /* synthetic */ String f37718c;

            public d(InterfaceC3399G4 interfaceC3399G4, C3385F8.e eVar, String str) {
                this.f37716a = interfaceC3399G4;
                this.f37717b = eVar;
                this.f37718c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f37716a.mo18417a(this.f37717b, this.f37718c);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$e */
        public class e implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37720a;

            /* renamed from: b */
            final /* synthetic */ JSONObject f37721b;

            public e(String str, JSONObject jSONObject) {
                this.f37720a = str;
                this.f37721b = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.f37671z.mo18588a(this.f37720a, this.f37721b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$f */
        public class f implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37723a;

            /* renamed from: b */
            final /* synthetic */ String f37724b;

            public f(String str, String str2) {
                this.f37723a = str;
                this.f37724b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f37723a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C5328v.this.f37671z.mo18587a(this.f37724b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$g */
        public class g implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37726a;

            public g(String str) {
                this.f37726a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C5328v.this.f37646c, "onBannerInitSuccess()");
                C5328v.this.f37616A.mo18418a(C3385F8.e.Banner, this.f37726a, (C5025h1) null);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$h */
        public class h implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37728a;

            /* renamed from: b */
            final /* synthetic */ String f37729b;

            public h(String str, String str2) {
                this.f37728a = str;
                this.f37729b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f37728a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C5328v.this.f37646c, "onBannerInitFail(message:" + str + ")");
                C5328v.this.f37616A.mo18419a(C3385F8.e.Banner, this.f37729b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$i */
        public class i implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37731a;

            /* renamed from: b */
            final /* synthetic */ C5402w8 f37732b;

            public i(String str, C5402w8 c5402w8) {
                this.f37731a = str;
                this.f37732b = c5402w8;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C5328v.this.f37646c, "onBannerLoadSuccess()");
                C5328v.this.f37616A.mo18522a(this.f37731a, this.f37732b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$j */
        public class j implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37734a;

            /* renamed from: b */
            final /* synthetic */ String f37735b;

            public j(String str, String str2) {
                this.f37734a = str;
                this.f37735b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C5328v.this.f37646c, "onLoadBannerFail()");
                String str = this.f37734a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C5328v.this.f37616A.mo18523c(this.f37735b, str);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$k */
        public class k implements Runnable {
            public k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.m24056I();
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$l */
        public class l implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37738a;

            public l(String str) {
                this.f37738a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IronSourceNetworkBridge.jsonObjectInit(this.f37738a).has(InterfaceC5312f.b.f37470b)) {
                        C5328v.this.f37636U.mo1120a(InterfaceC5312f.a.m23854a(this.f37738a));
                    } else {
                        C5328v.this.f37637V.mo3391a(C5017gc.m21829a(this.f37738a));
                    }
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    Logger.m24167e(C5328v.this.f37646c, "failed to parse received message");
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$m */
        public class m implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C3385F8.e f37740a;

            /* renamed from: b */
            final /* synthetic */ String f37741b;

            /* renamed from: c */
            final /* synthetic */ String f37742c;

            /* renamed from: d */
            final /* synthetic */ JSONObject f37743d;

            public m(C3385F8.e eVar, String str, String str2, JSONObject jSONObject) {
                this.f37740a = eVar;
                this.f37741b = str;
                this.f37742c = str2;
                this.f37743d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC3399G4 m23954a;
                C3385F8.e eVar = this.f37740a;
                if ((eVar == C3385F8.e.Interstitial || eVar == C3385F8.e.RewardedVideo || eVar == C3385F8.e.Banner) && (m23954a = C5328v.this.m23954a(eVar)) != null) {
                    m23954a.mo18420a(this.f37740a, this.f37741b, this.f37742c, this.f37743d);
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$n */
        public class n implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37745a;

            public n(String str) {
                this.f37745a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m24169i(C5328v.this.f37646c, "omidAPI(" + this.f37745a + ")");
                    C5328v.this.f37624I.m23898a(new C3337Ce(this.f37745a).toString(), s.this.new w());
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                    Logger.m24169i(C5328v.this.f37646c, "omidAPI failed with exception " + e.getMessage());
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$o */
        public class o implements Runnable {
            public o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.m24052E();
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$p */
        public class p implements Runnable {
            public p() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.f37647c0.removeJavascriptInterface(C5126m4.f35739e);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$q */
        public class q implements Runnable {
            public q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.f37647c0.getSettings().setMixedContentMode(0);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$r */
        public class r implements Runnable {

            /* renamed from: a */
            final /* synthetic */ int f37750a;

            /* renamed from: b */
            final /* synthetic */ String f37751b;

            /* renamed from: c */
            final /* synthetic */ C5025h1 f37752c;

            public r(int i, String str, C5025h1 c5025h1) {
                this.f37750a = i;
                this.f37751b = str;
                this.f37752c = c5025h1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f37750a <= 0) {
                    C5328v.this.f37670y.mo18692c(this.f37751b);
                } else {
                    Log.d(C5328v.this.f37646c, "onRVInitSuccess()");
                    C5328v.this.f37670y.mo18418a(C3385F8.e.RewardedVideo, this.f37751b, this.f37752c);
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$s, reason: collision with other inner class name */
        public class RunnableC8644s implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37754a;

            public RunnableC8644s(String str) {
                this.f37754a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C5328v.this.f37629N.m23893a(IronSourceNetworkBridge.jsonObjectInit(this.f37754a), s.this.new w());
                } catch (Exception e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                    Logger.m24169i(C5328v.this.f37646c, "fileSystemAPI failed with exception " + e.getMessage());
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$t */
        public class t implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37756a;

            /* renamed from: b */
            final /* synthetic */ String f37757b;

            /* renamed from: c */
            final /* synthetic */ int f37758c;

            public t(String str, String str2, int i) {
                this.f37756a = str;
                this.f37757b = str2;
                this.f37758c = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f37756a.equalsIgnoreCase(C3385F8.e.RewardedVideo.toString())) {
                    C5328v.this.f37670y.mo18690a(this.f37757b, this.f37758c);
                }
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$u */
        public class u implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37760a;

            /* renamed from: b */
            final /* synthetic */ int f37761b;

            public u(String str, int i) {
                this.f37760a = str;
                this.f37761b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5328v.this.f37671z.onInterstitialAdRewarded(this.f37760a, this.f37761b);
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$v */
        public class v implements Runnable {

            /* renamed from: a */
            final /* synthetic */ String f37763a;

            /* renamed from: b */
            final /* synthetic */ String f37764b;

            public v(String str, String str2) {
                this.f37763a = str;
                this.f37764b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f37763a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C5328v.this.f37646c, "onRVInitFail(message:" + str + ")");
                C5328v.this.f37670y.mo18419a(C3385F8.e.RewardedVideo, this.f37764b, str);
            }
        }

        public s() {
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            com.safedk.android.utils.Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
            p0.startActivity(p1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void m24148s(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "permissionsAPI(" + str + ")");
                C5328v.this.f37625J.m23906a(new C3337Ce(str).toString(), new w());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.m24169i(C5328v.this.f37646c, "permissionsAPI failed with exception " + e2.getMessage());
            }
        }

        @JavascriptInterface
        public void adClicked(String str) {
            Logger.m24169i(C5328v.this.f37646c, "adClicked(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d(C5126m4.i.f35977m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            C3385F8.e m24002g = C5328v.this.m24002g(m17945d);
            InterfaceC3399G4 m23954a = C5328v.this.m23954a(m24002g);
            if (m24002g == null || m23954a == null) {
                return;
            }
            C5328v.this.m24079b(new d(m23954a, m24002g, fetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            Log.d(C5328v.this.f37648d, "adCredited(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d(C5126m4.i.f35973k);
            int parseInt = m17945d != null ? Integer.parseInt(m17945d) : 0;
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            String m17945d2 = c3337Ce.m17945d(C5126m4.i.f35977m);
            if (TextUtils.isEmpty(m17945d2)) {
                Log.d(C5328v.this.f37648d, "adCredited | product type is missing");
            }
            if (C3385F8.e.Interstitial.toString().equalsIgnoreCase(m17945d2)) {
                m24112a(fetchDemandSourceId, parseInt);
            } else if (C5328v.this.m24034r(m17945d2)) {
                C5328v.this.m24079b(new t(m17945d2, fetchDemandSourceId, parseInt));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.m24169i(C5328v.this.f37646c, "adUnitsReady(" + str + ")");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C3337Ce(str));
            C5025h1 c5025h1 = new C5025h1(str);
            if (!c5025h1.m21860g()) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35810r, (String) null);
                return;
            }
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            String m21856d = c5025h1.m21856d();
            if (C3385F8.e.RewardedVideo.toString().equalsIgnoreCase(m21856d) && C5328v.this.m24034r(m21856d)) {
                C5328v.this.m24079b(new r(Integer.parseInt(c5025h1.m21855c()), fetchDemandSourceId, c5025h1));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 1), C5032h8.f35171l);
        }

        @JavascriptInterface
        public void androidSandboxApi(String str) {
            C5032h8.f35160a.m21891b(new PA2(this, str, 4));
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.m24169i(C5328v.this.f37646c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            C3385F8.e m24002g;
            try {
                Logger.m24169i(C5328v.this.f37646c, "cleanAdInstance(" + str + ")");
                C3337Ce c3337Ce = new C3337Ce(str);
                String m17945d = c3337Ce.m17945d(C5126m4.i.f35977m);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
                if (TextUtils.isEmpty(fetchDemandSourceId) || (m24002g = C5328v.this.m24002g(m17945d)) == null) {
                    return;
                }
                C5328v.this.f37623H.m22095b(m24002g, fetchDemandSourceId);
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> m24579a = C5404wa.m24577e().m24579a();
                C3337Ce c3337Ce = new C3337Ce(str);
                if (!m24579a.isEmpty()) {
                    c3337Ce.m17943b(C5126m4.i.f35913A0, m24579a.toString());
                }
                C5328v.this.m23973a(c3337Ce.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 8), "deleteFile");
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 0), "deleteFolder");
        }

        @JavascriptInterface
        public void destroyInlineStore(String str) {
            Logger.m24169i(C5328v.this.f37646c, "destroyInlineStore() called");
            try {
                AbstractC11656jp2 m36405b = new C14289zx2().m36405b(C5328v.this.m24095q(), EnumC3404G9.f28525b.m18429a(new C3337Ce(str).m17936a(C5126m4.f.f35843e, EnumC3404G9.f28526c.m18428c())));
                if (m36405b instanceof C13636vw2) {
                    C5328v.this.m23973a(str, false, ((C13636vw2) m36405b).f59411c, (String) null);
                } else {
                    C5328v.this.m23973a(str, true, (String) null, (String) null);
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getLocalizedMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 6), C5032h8.f35170k);
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            MA2.m4667p("displayWebView(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            C3337Ce c3337Ce = new C3337Ce(str);
            boolean booleanValue = ((Boolean) c3337Ce.m17942b("display")).booleanValue();
            String m17945d = c3337Ce.m17945d(C5126m4.i.f35977m);
            boolean m17944c = c3337Ce.m17944c(C5126m4.i.f35999x);
            String m17945d2 = c3337Ce.m17945d("adViewId");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            boolean m17944c2 = c3337Ce.m17944c(C5126m4.i.f35917C0);
            if (!booleanValue) {
                C5328v.this.m24073a(v.Gone);
                C5328v.this.m24025o();
                return;
            }
            C5328v.this.f37622G = c3337Ce.m17944c(C5126m4.i.f36001y);
            boolean m17944c3 = c3337Ce.m17944c(C5126m4.i.f35914B);
            v m24100v = C5328v.this.m24100v();
            v vVar = v.Display;
            if (m24100v == vVar) {
                Logger.m24169i(C5328v.this.f37646c, "State: " + C5328v.this.f37668w);
                return;
            }
            C5328v.this.m24073a(vVar);
            Logger.m24169i(C5328v.this.f37646c, "State: " + C5328v.this.f37668w);
            Context m24095q = C5328v.this.m24095q();
            String m24098t = C5328v.this.m24098t();
            int mo19121K = C5328v.this.f37643a0.mo19121K(m24095q);
            if (m17944c) {
                C5314h c5314h = new C5314h(m24095q);
                c5314h.addView(C5328v.this.f37667v);
                c5314h.m23881a(C5328v.this);
                return;
            }
            Intent intent = m17944c3 ? new Intent(m24095q, (Class<?>) InterstitialActivity.class) : new Intent(m24095q, (Class<?>) ControllerActivity.class);
            C3385F8.e eVar = C3385F8.e.RewardedVideo;
            if (eVar.toString().equalsIgnoreCase(m17945d)) {
                if ("application".equals(m24098t)) {
                    m24098t = SDKUtils.translateRequestedOrientation(C5328v.this.f37643a0.mo19123M(m24095q));
                }
                intent.putExtra(C5126m4.i.f35977m, eVar.toString());
                C5328v.this.f37620E.m21940a(eVar.ordinal());
                C5328v.this.f37620E.m21956f(fetchDemandSourceId);
                if (C5328v.this.m24034r(eVar.toString())) {
                    C5328v.this.f37670y.mo18422c(eVar, fetchDemandSourceId);
                }
            } else {
                C3385F8.e eVar2 = C3385F8.e.Interstitial;
                if (eVar2.toString().equalsIgnoreCase(m17945d)) {
                    if ("application".equals(m24098t)) {
                        m24098t = SDKUtils.translateRequestedOrientation(C5328v.this.f37643a0.mo19123M(m24095q));
                    }
                    intent.putExtra(C5126m4.i.f35977m, eVar2.toString());
                }
            }
            if (m17945d2 != null) {
                intent.putExtra("adViewId", m17945d2);
            }
            intent.putExtra(C5126m4.i.f35917C0, m17944c2);
            intent.setFlags(C1848C.BUFFER_FLAG_LAST_SAMPLE);
            intent.putExtra(C5126m4.i.f36001y, C5328v.this.f37622G);
            intent.putExtra(C5126m4.i.f35918D, m24098t);
            intent.putExtra(C5126m4.i.f35920E, mo19121K);
            C5328v c5328v = C5328v.this;
            c5328v.f37655j = new q(c5328v.m24002g(m17945d), fetchDemandSourceId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(m24095q, intent);
        }

        @JavascriptInterface
        public void dsSharedSignalsAPI(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 5), C5032h8.f35165f);
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            MA2.m4667p("fileSystemAPI(", str, ")", C5328v.this.f37646c);
            C5328v.this.m24074a(new RunnableC8644s(str));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L11;
         */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void getApplicationInfo(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r0 = com.ironsource.sdk.controller.C5328v.m23931E(r0)
                java.lang.String r1 = "getApplicationInfo("
                java.lang.String r2 = ")"
                p000.MA2.m4667p(r1, r5, r2, r0)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r0 = com.ironsource.sdk.controller.C5328v.m24015k0(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r1 = com.ironsource.sdk.controller.C5328v.m24010i0(r1, r5)
                com.ironsource.Ce r2 = new com.ironsource.Ce
                r2.<init>(r5)
                java.lang.String r5 = "productType"
                java.lang.String r5 = r2.m17945d(r5)
                java.lang.String r2 = com.ironsource.sdk.utils.SDKUtils.fetchDemandSourceId(r2)
                com.ironsource.sdk.controller.v r3 = com.ironsource.sdk.controller.C5328v.this
                java.lang.Object[] r5 = com.ironsource.sdk.controller.C5328v.m24023n0(r3, r5, r2)
                r2 = 0
                r2 = r5[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r5 = r5[r3]
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L46
                boolean r5 = android.text.TextUtils.isEmpty(r1)
                if (r5 != 0) goto L4d
                r0 = r1
                goto L4e
            L46:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L4d
                goto L4e
            L4d:
                r0 = 0
            L4e:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L63
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r1 = "onGetApplicationInfoSuccess"
                java.lang.String r3 = "onGetApplicationInfoFail"
                java.lang.String r5 = com.ironsource.sdk.controller.C5328v.m23991d0(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                com.ironsource.sdk.controller.C5328v.m24032q0(r0, r5)
            L63:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C5328v.s.getApplicationInfo(java.lang.String):void");
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 9), C5032h8.f35168i);
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String m23994e;
            Logger.m24169i(C5328v.this.f37646c, "getConnectivityInfo(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d(C5328v.f37614j0);
            String m17945d2 = c3337Ce.m17945d(C5328v.f37615k0);
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            C5328v c5328v = C5328v.this;
            AbstractC5009g4 abstractC5009g4 = c5328v.f37634S;
            if (abstractC5009g4 != null) {
                jsonObjectInit = abstractC5009g4.m21787a(c5328v.f37647c0.getContext());
            }
            if (jsonObjectInit.length() > 0) {
                m23994e = C5328v.this.m23994e(m17945d, jsonObjectInit.toString());
            } else {
                m23994e = C5328v.this.m23994e(m17945d2, C5328v.m23996e0(C5328v.this, "errMsg", C5126m4.c.f35787A, null, null, null, null, null, null));
            }
            C5328v.this.m24009i(m23994e);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.m24169i(C5328v.this.f37646c, "getControllerConfig(" + str + ")");
            String m17945d = new C3337Ce(str).m17945d(C5328v.f37614j0);
            if (TextUtils.isEmpty(m17945d)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            m24123c(controllerConfigAsJSONObject);
            C5328v.this.m24009i(C5328v.this.m23994e(m17945d, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String m23989d;
            Logger.m24169i(C5328v.this.f37646c, "getMediationState(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("demandSourceName");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            String m17945d2 = c3337Ce.m17945d(C5126m4.i.f35977m);
            if (m17945d2 == null || m17945d == null) {
                return;
            }
            try {
                C3385F8.e productType = SDKUtils.getProductType(m17945d2);
                if (productType != null) {
                    C5048i5 m22092a = C5328v.this.f37623H.m22092a(productType, fetchDemandSourceId);
                    JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                    jsonObjectInit.put(C5126m4.i.f35977m, m17945d2);
                    jsonObjectInit.put("demandSourceName", m17945d);
                    jsonObjectInit.put("demandSourceId", fetchDemandSourceId);
                    if (m22092a == null || m22092a.m22004a(-1)) {
                        m23989d = C5328v.this.m23989d(str);
                    } else {
                        m23989d = C5328v.this.m23993e(str);
                        jsonObjectInit.put("state", m22092a.m22015j());
                    }
                    m24113a(m23989d, jsonObjectInit.toString());
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void getDeviceStatus(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 3), C5032h8.f35163d);
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            MA2.m4667p("getDeviceVolume(", str, ")", C5328v.this.f37646c);
            try {
                Context context = C5328v.this.f37647c0.getContext();
                float m23107a = C5193n5.m23105b(context).m23107a(context);
                C3337Ce c3337Ce = new C3337Ce(str);
                c3337Ce.m17943b(C5126m4.j.f36021P, String.valueOf(m23107a));
                C5328v.this.m23973a(c3337Ce.toString(), true, (String) null, (String) null);
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.m24169i(C5328v.this.f37646c, "getInitSummery(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            c3337Ce.m17940a(C5126m4.j.f36064q0, C5328v.this.f37635T);
            C5328v.this.m23973a(c3337Ce.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            C3511M8.m19033a(C3319Be.f28182z, new C3421H8().m18526a(C3597R5.f29703y, str).m18527a());
            String m23993e = C5328v.this.m23993e(str);
            String jSONObject = SDKUtils.getOrientation(C5328v.this.f37647c0.getContext()).toString();
            if (TextUtils.isEmpty(m23993e)) {
                return;
            }
            C5328v.this.m24009i(C5328v.this.m23960a(m23993e, jSONObject, C5126m4.h.f35878X, C5126m4.h.f35879Y));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.m24169i(C5328v.this.f37646c, "getUserData(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            if (!c3337Ce.m17941a("key")) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35792F, (String) null);
                return;
            }
            String m23993e = C5328v.this.m23993e(str);
            String m17945d = c3337Ce.m17945d("key");
            C5328v.this.m24009i(C5328v.this.m23994e(m23993e, C5328v.m23996e0(C5328v.this, m17945d, C5404wa.m24577e().m24578a(m17945d), null, null, null, null, null, null)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 7), C5032h8.f35164e);
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.m24169i(C5328v.this.f37646c, "initController(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            CountDownTimer countDownTimer = C5328v.this.f37658m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                C5328v.this.f37658m = null;
            }
            if (c3337Ce.m17941a(C5126m4.i.f35991t)) {
                String m17945d = c3337Ce.m17945d(C5126m4.i.f35991t);
                if (C5126m4.i.f35995v.equalsIgnoreCase(m17945d)) {
                    C5328v c5328v = C5328v.this;
                    c5328v.f37654i = true;
                    c5328v.f37633R.mo23775d();
                } else if (C5126m4.i.f35993u.equalsIgnoreCase(m17945d)) {
                    C5328v.this.f37633R.mo23773c();
                } else if (!"failed".equalsIgnoreCase(m17945d)) {
                    Logger.m24169i(C5328v.this.f37646c, "No STAGE mentioned! should not get here!");
                } else {
                    C5328v.this.f37633R.mo23774c(AbstractC8323vk.m35202m("controller js failed to initialize : ", c3337Ce.m17945d("errMsg")));
                }
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            C5328v.this.m24082c(new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            MA2.m4667p("onAdWindowsClosed(", str, ")", C5328v.this.f37646c);
            C5328v.this.f37620E.m21939a();
            C5328v.this.f37620E.m21956f(null);
            C5328v.this.f37655j = null;
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d(C5126m4.i.f35977m);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            C3385F8.e m24002g = C5328v.this.m24002g(m17945d);
            Log.d(C5328v.this.f37648d, "onAdClosed() with type " + m24002g);
            if (C5328v.this.m24034r(m17945d)) {
                C5328v.this.m24062a(m24002g, fetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            MA2.m4667p("onGetApplicationInfoFail(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            MA2.m4667p("onGetApplicationInfoSuccess(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            MA2.m4667p("onGetCachedFilesMapFail(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            MA2.m4667p("onGetCachedFilesMapSuccess(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            MA2.m4667p("onGetDeviceStatusFail(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            MA2.m4667p("onGetDeviceStatusSuccess(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onInitBannerFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m24169i(C5328v.this.f37646c, "onInitBannerFail failed with no demand source");
                return;
            }
            C5067j5 c5067j5 = C5328v.this.f37623H;
            C3385F8.e eVar = C3385F8.e.Banner;
            C5048i5 m22092a = c5067j5.m22092a(eVar, fetchDemandSourceId);
            if (m22092a != null) {
                m22092a.m22006b(3);
            }
            if (C5328v.this.m24034r(eVar.toString())) {
                C5328v.this.m24079b(new h(m17945d, fetchDemandSourceId));
            }
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onInitBannerSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C3337Ce(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m24169i(C5328v.this.f37646c, "onInitBannerSuccess failed with no demand source");
            } else if (C5328v.this.m24034r(C3385F8.e.Banner.toString())) {
                C5328v.this.m24079b(new g(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onInitInterstitialFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m24169i(C5328v.this.f37646c, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            C5067j5 c5067j5 = C5328v.this.f37623H;
            C3385F8.e eVar = C3385F8.e.Interstitial;
            C5048i5 m22092a = c5067j5.m22092a(eVar, fetchDemandSourceId);
            if (m22092a != null) {
                m22092a.m22006b(3);
            }
            if (C5328v.this.m24034r(eVar.toString())) {
                C5328v.this.m24079b(new c(m17945d, fetchDemandSourceId));
            }
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onInitInterstitialSuccess()");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C3337Ce(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m24169i(C5328v.this.f37646c, "onInitInterstitialSuccess failed with no demand source");
            } else if (C5328v.this.m24034r(C3385F8.e.Interstitial.toString())) {
                C5328v.this.m24079b(new b(fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onInitRewardedVideoFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            C5067j5 c5067j5 = C5328v.this.f37623H;
            C3385F8.e eVar = C3385F8.e.RewardedVideo;
            C5048i5 m22092a = c5067j5.m22092a(eVar, fetchDemandSourceId);
            if (m22092a != null) {
                m22092a.m22006b(3);
            }
            if (C5328v.this.m24034r(eVar.toString())) {
                C5328v.this.m24079b(new v(m17945d, fetchDemandSourceId));
            }
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onLoadBannerFail()");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            if (!TextUtils.isEmpty(fetchDemandSourceId) && C5328v.this.m24034r(C3385F8.e.Banner.toString())) {
                C5328v.this.m24079b(new j(m17945d, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onLoadBannerSuccess()");
            C3337Ce c3337Ce = new C3337Ce(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            String m17945d = c3337Ce.m17945d("adViewId");
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            InterfaceC3708X8 mo17903a = C3331C8.m17898a().mo17903a(m17945d);
            if (mo17903a == null) {
                C5328v.this.f37616A.mo18523c(fetchDemandSourceId, "not found view for the current adViewId= " + m17945d);
                return;
            }
            if (mo17903a instanceof C5402w8) {
                C5402w8 c5402w8 = (C5402w8) mo17903a;
                if (C5328v.this.m24034r(C3385F8.e.Banner.toString())) {
                    C5328v.this.m24079b(new i(fetchDemandSourceId, c5402w8));
                }
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onLoadInterstitialFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            m24114a(fetchDemandSourceId, false);
            if (C5328v.this.m24034r(C3385F8.e.Interstitial.toString())) {
                C5328v.this.m24079b(new f(m17945d, fetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onLoadInterstitialSuccess(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            JSONObject m17939a = c3337Ce.m17939a();
            m24114a(fetchDemandSourceId, true);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            if (C5328v.this.m24034r(C3385F8.e.Interstitial.toString())) {
                C5328v.this.m24079b(new e(fetchDemandSourceId, m17939a));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            MA2.m4667p("onReceivedMessage(", str, ")", C5328v.this.f37646c);
            C5032h8.f35160a.m21891b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onShowInterstitialFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                return;
            }
            C5328v.this.m24079b(new G20(this, C5328v.this.m24034r(C3385F8.e.Interstitial.toString()), m17945d, fetchDemandSourceId));
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            MA2.m4667p("onShowInterstitialSuccess(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C3337Ce(str));
            if (TextUtils.isEmpty(fetchDemandSourceId)) {
                Logger.m24169i(C5328v.this.f37646c, "onShowInterstitialSuccess called with no demand");
                return;
            }
            C5044i1 c5044i1 = C5328v.this.f37620E;
            C3385F8.e eVar = C3385F8.e.Interstitial;
            c5044i1.m21940a(eVar.ordinal());
            C5328v.this.f37620E.m21956f(fetchDemandSourceId);
            C5328v.this.m24079b(new RunnableC10073a52(this, C5328v.this.m24034r(eVar.toString()), fetchDemandSourceId, 2));
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onShowRewardedVideoFail(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("errMsg");
            String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
            if (C5328v.this.m24034r(C3385F8.e.RewardedVideo.toString())) {
                C5328v.this.m24079b(new a(m17945d, fetchDemandSourceId));
            }
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            MA2.m4667p("onShowRewardedVideoSuccess(", str, ")", C5328v.this.f37646c);
            C5328v.this.m23973a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(C5328v.this.f37646c, "onVideoStatusChanged(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d(C5126m4.i.f35977m);
            if (C5328v.this.f37619D == null || TextUtils.isEmpty(m17945d)) {
                return;
            }
            String m17945d2 = c3337Ce.m17945d("status");
            if (C5126m4.i.f35966g0.equalsIgnoreCase(m17945d2)) {
                C5328v.this.f37619D.onVideoStarted();
                return;
            }
            if ("paused".equalsIgnoreCase(m17945d2)) {
                C5328v.this.f37619D.onVideoPaused();
                return;
            }
            if ("playing".equalsIgnoreCase(m17945d2)) {
                C5328v.this.f37619D.onVideoResumed();
                return;
            }
            if (C5126m4.i.f35972j0.equalsIgnoreCase(m17945d2)) {
                C5328v.this.f37619D.onVideoEnded();
                return;
            }
            if (C5126m4.i.f35974k0.equalsIgnoreCase(m17945d2)) {
                C5328v.this.f37619D.onVideoStopped();
                return;
            }
            Logger.m24169i(C5328v.this.f37646c, "onVideoStatusChanged: unknown status: " + m17945d2);
        }

        @JavascriptInterface
        public void openInlineStore(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "openInlineStore(" + str + ")");
                C3337Ce c3337Ce = new C3337Ce(str);
                AbstractC11656jp2 m36404a = new C14289zx2().m36404a(C5328v.this.m24095q(), new C3368E9(c3337Ce.m17945d("url"), c3337Ce.m17945d(C5126m4.f.f35841c), EnumC3404G9.f28525b.m18429a(c3337Ce.m17936a(C5126m4.f.f35843e, EnumC3404G9.f28526c.m18428c())), (!c3337Ce.m17941a(C5126m4.f.f35842d) || c3337Ce.m17946e(C5126m4.f.f35842d)) ? null : (JSONObject) c3337Ce.m17942b(C5126m4.f.f35842d)));
                if (m36404a instanceof C13636vw2) {
                    C5328v.this.m23973a(str, false, ((C13636vw2) m36404a).f59411c, (String) null);
                } else {
                    C5328v.this.m23973a(str, true, (String) null, (String) null);
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getLocalizedMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void openUrl(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "openUrl(" + str + ")");
                C3337Ce c3337Ce = new C3337Ce(str);
                InterfaceC5322p.c mo23899a = new InterfaceC5322p.a(c3337Ce.m17945d("method"), new C5220od(C5328v.this.f37622G, 805306368)).mo23899a(c3337Ce.m17944c(C5126m4.i.f35941O0) ? C5328v.this.f37647c0.getContext() : C5328v.this.m24095q(), new C5201nd(c3337Ce.m17945d("url"), c3337Ce.m17945d(C5126m4.i.f35952Y)));
                if (mo23899a instanceof InterfaceC5322p.c.a) {
                    C5328v.this.m23973a(str, false, ((InterfaceC5322p.c.a) mo23899a).m23904b(), (String) null);
                } else {
                    C5328v.this.m23973a(str, true, (String) null, (String) null);
                }
            } catch (Exception e2) {
                C5328v.this.m23973a(str, false, e2.getLocalizedMessage(), (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            C5328v.this.m24082c(new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            C5328v.this.f37642a.m21888a(new PA2(this, str, 2), C5032h8.f35169j);
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            Exception exc;
            C3337Ce c3337Ce;
            String m17945d;
            String str2;
            try {
                Logger.m24169i(C5328v.this.f37646c, "postAdEventNotification(" + str + ")");
                c3337Ce = new C3337Ce(str);
                m17945d = c3337Ce.m17945d(C5126m4.i.f35978m0);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                if (TextUtils.isEmpty(m17945d)) {
                    C5328v.this.m23973a(str, false, C5126m4.c.f35815w, (String) null);
                    return;
                }
                String m17945d2 = c3337Ce.m17945d(C5126m4.i.f35980n0);
                String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(c3337Ce);
                String str3 = !TextUtils.isEmpty(fetchDemandSourceId) ? fetchDemandSourceId : m17945d2;
                JSONObject jSONObject = (JSONObject) c3337Ce.m17942b(C5126m4.i.f35982o0);
                String m17945d3 = c3337Ce.m17945d(C5126m4.i.f35977m);
                C3385F8.e m24002g = C5328v.this.m24002g(m17945d3);
                try {
                    if (!C5328v.this.m24034r(m17945d3)) {
                        C5328v.this.m23973a(str, false, C5126m4.c.f35814v, (String) null);
                        return;
                    }
                    String m23993e = C5328v.this.m23993e(str);
                    if (TextUtils.isEmpty(m23993e)) {
                        str2 = str3;
                    } else {
                        str2 = str3;
                        C5328v.this.m24009i(C5328v.this.m23960a(m23993e, C5328v.m23996e0(C5328v.this, C5126m4.i.f35977m, m17945d3, C5126m4.i.f35978m0, m17945d, "demandSourceName", m17945d2, "demandSourceId", str2), C5126m4.h.f35883c0, C5126m4.h.f35885d0));
                    }
                    try {
                        C5328v.this.m24079b(new m(m24002g, str2, m17945d, jSONObject));
                    } catch (Exception e3) {
                        e = e3;
                        exc = e;
                        C3327C4.m17884d().m17887a(exc);
                        IronLog.INTERNAL.error(exc.toString());
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                exc = e5;
                C3327C4.m17884d().m17887a(exc);
                IronLog.INTERNAL.error(exc.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            MA2.m4667p("removeCloseEventHandler(", str, ")", C5328v.this.f37646c);
            CountDownTimer countDownTimer = C5328v.this.f37657l;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            C5328v.this.f37656k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            C5328v.this.m24082c(new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.m24169i(C5328v.this.f37646c, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            C5328v.this.m24082c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "saveFile(" + str + ")");
                C3337Ce c3337Ce = new C3337Ce(str);
                String m17945d = c3337Ce.m17945d("path");
                String m17945d2 = c3337Ce.m17945d("file");
                if (TextUtils.isEmpty(m17945d2)) {
                    C5328v.this.m23973a(str, false, C5126m4.c.f35799g, "1");
                    return;
                }
                C3565P8 c3565p8 = new C3565P8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C5328v.this.f37617B, m17945d), SDKUtils.getFileName(m17945d2));
                IronSourceStorageUtils.ensurePathSafety(c3565p8, C5328v.this.f37617B);
                C5328v c5328v = C5328v.this;
                if (c5328v.f37643a0.mo19125a(c5328v.f37617B) <= 0) {
                    C5328v.this.m23973a(str, false, C5211o4.f36830A, (String) null);
                    return;
                }
                if (c3565p8.exists()) {
                    C5328v.this.m23973a(str, false, C5211o4.f36863z, (String) null);
                    return;
                }
                if (!C5047i4.m21999h(C5328v.this.f37647c0.getContext())) {
                    C5328v.this.m23973a(str, false, C5211o4.f36832C, (String) null);
                    return;
                }
                C5328v.this.m23973a(str, true, (String) null, (String) null);
                C5328v.this.f37653h.mo19234a(c3565p8, m17945d2, c3337Ce.m17936a("connectionTimeout", 0), c3337Ce.m17936a("readTimeout", 0));
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.m24169i(C5328v.this.f37646c, "setBackButtonState(" + str + ")");
            C5404wa.m24577e().m24584c(new C3337Ce(str).m17945d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.m24169i(C5328v.this.f37646c, "setForceClose(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            String m17945d = c3337Ce.m17945d("width");
            String m17945d2 = c3337Ce.m17945d("height");
            C5328v.this.f37660o = Integer.parseInt(m17945d);
            C5328v.this.f37661p = Integer.parseInt(m17945d2);
            C5328v.this.f37662q = c3337Ce.m17945d(C5126m4.i.f35940O);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            MA2.m4667p("setMixedContentAlwaysAllow(", str, ")", C5328v.this.f37646c);
            C5328v.this.m24082c(new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "setOrientation(" + str + ")");
                String m17945d = new C3337Ce(str).m17945d(C5126m4.i.f35979n);
                C5328v.this.m24093o(m17945d);
                C5328v c5328v = C5328v.this;
                if (c5328v.f37649d0 != null) {
                    C5328v.this.f37649d0.onOrientationChanged(m17945d, c5328v.f37643a0.mo19121K(c5328v.f37647c0.getContext()));
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.m24169i(C5328v.this.f37646c, "setStoreSearchKeys(" + str + ")");
            C5404wa.m24577e().m24587e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.m24169i(C5328v.this.f37646c, "setUserData(" + str + ")");
            C3337Ce c3337Ce = new C3337Ce(str);
            if (!c3337Ce.m17941a("key")) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35792F, (String) null);
                return;
            }
            if (!c3337Ce.m17941a("value")) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35793G, (String) null);
                return;
            }
            String m17945d = c3337Ce.m17945d("key");
            String m17945d2 = c3337Ce.m17945d("value");
            C5404wa.m24577e().m24580a(m17945d, m17945d2);
            C5328v.this.m24009i(C5328v.this.m23994e(C5328v.this.m23993e(str), C5328v.m23996e0(C5328v.this, m17945d, m17945d2, null, null, null, null, null, null)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            MA2.m4667p("setWebviewBackgroundColor(", str, ")", C5328v.this.f37646c);
            C5328v.this.m24031q(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            MA2.m4667p("stillAlive(", str, ")", C5328v.this.f37646c);
            C5328v.this.f37644b.mo24340a();
        }

        /* renamed from: u */
        public void m24151u(String str) {
            C5328v.this.m24009i(C5328v.this.m23960a(C5126m4.h.f35884d, str, (String) null, (String) null));
        }

        /* renamed from: v */
        public void m24152v(String str) {
            C5328v.this.m24009i(C5328v.this.m23960a(C5126m4.h.f35886e, str, (String) null, (String) null));
        }

        /* renamed from: a */
        private void m24115a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", C5328v.this.f37618C.m23793f());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                Logger.m24165d(C5328v.this.f37646c, "Unable to add controller source data into controllerConfig");
            }
        }

        /* renamed from: b */
        private void m24120b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.m23742a().isEmpty()) {
                    return;
                }
                jSONObject.put(C5126m4.a.f35767h, new JSONArray((Collection) featuresManager.m23742a()));
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C3511M8.m19033a(C3319Be.f28172p, new C3421H8().m18526a(C3597R5.f29657A, e2.getMessage()).m18527a());
                Logger.m24165d(C5328v.this.f37646c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        /* renamed from: c */
        private void m24123c(JSONObject jSONObject) {
            m24120b(jSONObject);
            m24116a(jSONObject, SDKUtils.getTesterParameters());
            if (C5328v.this.f37639X) {
                return;
            }
            m24115a(jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void m24142m(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "deleteFolder(" + str + ")");
                String m17945d = new C3337Ce(str).m17945d("path");
                if (m17945d == null) {
                    C5328v.this.m23973a(str, false, C5126m4.c.f35799g, "1");
                    return;
                }
                C3565P8 c3565p8 = new C3565P8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C5328v.this.f37617B, m17945d));
                IronSourceStorageUtils.ensurePathSafety(c3565p8, C5328v.this.f37617B);
                if (!c3565p8.exists()) {
                    C5328v.this.m23973a(str, false, C5126m4.c.f35797e, "1");
                } else {
                    C5328v.this.m23973a(str, IronSourceStorageUtils.deleteFolder(c3565p8.getPath()), (String) null, (String) null);
                }
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void m24143n(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "deviceDataAPI(" + str + ")");
                C5328v.this.f37627L.m23884a(new C3337Ce(str).toString(), new w());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.m24169i(C5328v.this.f37646c, "deviceDataAPI failed with exception " + e2.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void m24144o(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "dsSharedSignalsAPI(" + str + ")");
                C5328v.this.f37631P.m19020a(new C3337Ce(str).toString(), new w());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.m24169i(C5328v.this.f37646c, "dsSharedSignalsAPI failed with exception " + e2.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void m24145p(String str) {
            MA2.m4667p("getCachedFilesMap(", str, ")", C5328v.this.f37646c);
            String m23993e = C5328v.this.m23993e(str);
            if (TextUtils.isEmpty(m23993e)) {
                return;
            }
            C3337Ce c3337Ce = new C3337Ce(str);
            if (!c3337Ce.m17941a("path")) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35811s, (String) null);
                return;
            }
            String str2 = (String) c3337Ce.m17942b("path");
            if (!IronSourceStorageUtils.isPathExist(C5328v.this.f37617B, str2)) {
                C5328v.this.m23973a(str, false, C5126m4.c.f35812t, (String) null);
                return;
            }
            C5328v.this.m24009i(C5328v.this.m23960a(m23993e, IronSourceStorageUtils.getCachedFilesMap(C5328v.this.f37617B, str2), C5126m4.h.f35901s, C5126m4.h.f35900r));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L11;
         */
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m24146q(java.lang.String r5) {
            /*
                r4 = this;
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r0 = com.ironsource.sdk.controller.C5328v.m23931E(r0)
                java.lang.String r1 = "getDeviceStatus("
                java.lang.String r2 = ")"
                p000.MA2.m4667p(r1, r5, r2, r0)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r0 = com.ironsource.sdk.controller.C5328v.m24015k0(r0, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r5 = com.ironsource.sdk.controller.C5328v.m24010i0(r1, r5)
                com.ironsource.sdk.controller.v r1 = com.ironsource.sdk.controller.C5328v.this
                com.ironsource.za r2 = com.ironsource.sdk.controller.C5328v.m23932F(r1)
                android.content.Context r2 = r2.getContext()
                java.lang.Object[] r1 = com.ironsource.sdk.controller.C5328v.m24012j0(r1, r2)
                r2 = 0
                r2 = r1[r2]
                java.lang.String r2 = (java.lang.String) r2
                r3 = 1
                r1 = r1[r3]
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 == 0) goto L3f
                boolean r0 = android.text.TextUtils.isEmpty(r5)
                if (r0 != 0) goto L46
                r0 = r5
                goto L47
            L3f:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L46
                goto L47
            L46:
                r0 = 0
            L47:
                boolean r5 = android.text.TextUtils.isEmpty(r0)
                if (r5 != 0) goto L5c
                com.ironsource.sdk.controller.v r5 = com.ironsource.sdk.controller.C5328v.this
                java.lang.String r1 = "onGetDeviceStatusSuccess"
                java.lang.String r3 = "onGetDeviceStatusFail"
                java.lang.String r5 = com.ironsource.sdk.controller.C5328v.m23991d0(r5, r0, r2, r1, r3)
                com.ironsource.sdk.controller.v r0 = com.ironsource.sdk.controller.C5328v.this
                com.ironsource.sdk.controller.C5328v.m24032q0(r0, r5)
            L5c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.controller.C5328v.s.m24146q(java.lang.String):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void m24147r(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "iabTokenAPI(" + str + ")");
                C5328v.this.f37626K.m23923a(new C3337Ce(str).toString(), new w());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.m24169i(C5328v.this.f37646c, "iabTokenAPI failed with exception " + e2.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public /* synthetic */ void m24139k(String str) {
            try {
                InterfaceC3342D1 m17960a = InterfaceC3342D1.m17960a(str);
                C5328v c5328v = C5328v.this;
                C3306B1.a m17702a = c5328v.f37630O.m17702a(c5328v.f37647c0.getContext(), m17960a);
                C5328v.this.m24009i(C5328v.this.m23994e(m17702a.m17710f(), m17702a.m17713i().toString()));
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        /* renamed from: com.ironsource.sdk.controller.v$s$w */
        public class w implements InterfaceC3405Ga {
            public w() {
            }

            @Override // com.ironsource.InterfaceC3405Ga
            /* renamed from: a */
            public void mo18431a(boolean z, String str, String str2) {
                C3337Ce c3337Ce = new C3337Ce();
                c3337Ce.m17943b(z ? C5328v.f37614j0 : C5328v.f37615k0, str);
                c3337Ce.m17943b("data", str2);
                C5328v.this.m23973a(c3337Ce.toString(), z, (String) null, (String) null);
            }

            @Override // com.ironsource.InterfaceC3405Ga
            /* renamed from: a */
            public void mo18430a(boolean z, String str, C3337Ce c3337Ce) {
                c3337Ce.m17943b(z ? C5328v.f37614j0 : C5328v.f37615k0, str);
                C5328v.this.m23973a(c3337Ce.toString(), z, (String) null, (String) null);
            }

            @Override // com.ironsource.InterfaceC3405Ga
            /* renamed from: a */
            public void mo18432a(boolean z, String str, JSONObject jSONObject) {
                String str2;
                try {
                    if (z) {
                        str2 = C5328v.f37614j0;
                    } else {
                        str2 = C5328v.f37615k0;
                    }
                    jSONObject.put(str2, str);
                    C5328v.this.m23973a(jSONObject.toString(), z, (String) null, (String) null);
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }

        /* renamed from: a */
        private void m24116a(JSONObject jSONObject, String str) {
            if (m24150b(str)) {
                try {
                    JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                    jSONObject.putOpt("testerABGroup", jsonObjectInit.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jsonObjectInit.get("testFriendlyName"));
                } catch (JSONException e2) {
                    C3327C4.m17884d().m17887a(e2);
                    Logger.m24165d(C5328v.this.f37646c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void m24141l(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "deleteFile(" + str + ")");
                C3337Ce c3337Ce = new C3337Ce(str);
                String m17945d = c3337Ce.m17945d("file");
                String m17945d2 = c3337Ce.m17945d("path");
                if (m17945d2 != null && !TextUtils.isEmpty(m17945d)) {
                    C3565P8 c3565p8 = new C3565P8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C5328v.this.f37617B, m17945d2), m17945d);
                    IronSourceStorageUtils.ensurePathSafety(c3565p8, C5328v.this.f37617B);
                    if (!c3565p8.exists()) {
                        C5328v.this.m23973a(str, false, C5126m4.c.f35798f, "1");
                        return;
                    } else {
                        C5328v.this.m23973a(str, IronSourceStorageUtils.deleteFile(c3565p8), (String) null, (String) null);
                        return;
                    }
                }
                C5328v.this.m23973a(str, false, C5126m4.c.f35799g, "1");
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                C5328v.this.m23973a(str, false, e2.getMessage(), (String) null);
                IronLog.INTERNAL.error(e2.toString());
            }
        }

        /* renamed from: a */
        private void m24113a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C5328v.this.m24009i(C5328v.this.m23994e(str, str2));
        }

        /* renamed from: b */
        public boolean m24150b(String str) {
            if (TextUtils.isEmpty(str) || str.contains(C5266r2.f37148f)) {
                return false;
            }
            try {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                if (jsonObjectInit.getString("testerABGroup").isEmpty()) {
                    return false;
                }
                return !jsonObjectInit.getString("testFriendlyName").isEmpty();
            } catch (JSONException e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                return false;
            }
        }

        /* renamed from: a */
        private void m24112a(String str, int i2) {
            C5048i5 m22092a;
            C5328v c5328v = C5328v.this;
            C3385F8.e eVar = C3385F8.e.Interstitial;
            if (c5328v.m24034r(eVar.toString()) && (m22092a = C5328v.this.f37623H.m22092a(eVar, str)) != null && m22092a.m22016k()) {
                C5328v.this.m24079b(new u(str, i2));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m24117a(boolean z, String str) {
            if (z) {
                C5328v.this.f37671z.mo18422c(C3385F8.e.Interstitial, str);
                C5328v.this.f37671z.mo18589b(str);
            }
            m24114a(str, false);
        }

        /* renamed from: a */
        private void m24114a(String str, boolean z) {
            C5048i5 m22092a = C5328v.this.f37623H.m22092a(C3385F8.e.Interstitial, str);
            if (m22092a != null) {
                m22092a.m22003a(z);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m24118a(boolean z, String str, String str2) {
            if (z) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C5328v.this.f37671z.mo18590d(str2, str);
            }
            m24114a(str2, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void m24137j(String str) {
            try {
                Logger.m24169i(C5328v.this.f37646c, "adViewAPI(" + str + ")");
                C5328v.this.f37628M.m23766a(new C3337Ce(str).toString(), new w());
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
                Logger.m24169i(C5328v.this.f37646c, "adViewAPI failed with exception " + e2.getMessage());
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.v$t */
    public interface t {
        /* renamed from: a */
        void mo24106a(String str, C3385F8.e eVar, C5048i5 c5048i5);
    }

    /* renamed from: com.ironsource.sdk.controller.v$u */
    public static class u {

        /* renamed from: a */
        String f37767a;

        /* renamed from: b */
        String f37768b;
    }

    /* renamed from: com.ironsource.sdk.controller.v$v */
    public enum v {
        Display,
        Gone
    }

    /* renamed from: com.ironsource.sdk.controller.v$w */
    public class w extends WebViewClient {
        public /* synthetic */ w(C5328v c5328v, int i) {
            this();
        }

        /* renamed from: a */
        private void m24154a() {
            String m24194b = C5328v.this.f37659n.m24194b();
            if (m24194b != null) {
                C5328v.this.m24019m(m24194b);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(C5666h.f41167f, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.m24169i("onPageFinished", str);
            if (C5328v.m23927B() && C5328v.this.f37659n.m24195c() && str.equals("about:blank")) {
                m24154a();
            }
            if (str.contains("adUnit") || str.contains("index.html")) {
                C5328v.this.m24051D();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$w;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
            BrandSafetyUtils.onWebViewPageStarted(C5666h.f41167f, webView, str);
            safedk_v$w_onPageStarted_00019339693c2db60c9fb3d685a60e98(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$w;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
            BrandSafetyUtils.onWebViewReceivedError(C5666h.f41167f, webView, i, str, str2);
            safedk_v$w_onReceivedError_b23118ad6c1137d5448613e879d09ee2(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(C5328v.this.f37646c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            InterfaceC5309c interfaceC5309c = C5328v.this.f37633R;
            if (interfaceC5309c != null) {
                interfaceC5309c.mo23772b(str);
            }
            C5328v.this.m24101w();
            return true;
        }

        public void safedk_v$w_onPageStarted_00019339693c2db60c9fb3d685a60e98(WebView p0, String p1, Bitmap p2) {
            Logger.m24169i("onPageStarted", p1);
            super.onPageStarted(p0, p1, p2);
        }

        public void safedk_v$w_onReceivedError_b23118ad6c1137d5448613e879d09ee2(WebView p0, int p1, String p2, String p3) {
            InterfaceC5309c interfaceC5309c;
            Logger.m24169i("onReceivedError", p3 + " " + p2);
            if (p3.contains(C5126m4.f35740f) && (interfaceC5309c = C5328v.this.f37633R) != null) {
                interfaceC5309c.mo23774c("controller html - web-view receivedError on loading - " + p2 + " (errorCode: " + p1 + ")");
            }
            super.onReceivedError(p0, p1, p2, p3);
        }

        /* renamed from: safedk_v$w_shouldInterceptRequest_db9d825c1b199e8d268f5f6da9a7d7c1 */
        public WebResourceResponse m24155xa05955a0(WebView p0, String p1) {
            boolean z;
            Logger.m24169i("shouldInterceptRequest", p1);
            try {
                z = new URL(p1).getFile().contains("mraid.js");
            } catch (MalformedURLException e) {
                C3327C4.m17884d().m17887a(e);
                z = false;
            }
            if (z) {
                StringBuilder sb = new StringBuilder("file://");
                sb.append(C5328v.this.f37617B);
                String m4595l = AbstractC0804Lz.m4595l(File.separator, "mraid.js", sb);
                try {
                    new FileInputStream(new File(m4595l));
                    return new WebResourceResponse("text/javascript", Constants.ENCODING, getClass().getResourceAsStream(m4595l));
                } catch (FileNotFoundException e2) {
                    C3327C4.m17884d().m17887a(e2);
                }
            }
            return super.shouldInterceptRequest(p0, p1);
        }

        /* renamed from: safedk_v$w_shouldOverrideUrlLoading_6bef201be90a53a277b071cc2e5aa040 */
        public boolean m24156xf8a01f94(WebView p0, String p1) {
            Logger.m24169i("shouldOverrideUrlLoading", p1);
            try {
                if (C5328v.this.m24089h(p1)) {
                    C5328v.this.m24050A();
                    return true;
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            return super.shouldOverrideUrlLoading(p0, p1);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$w;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse(C5666h.f41167f, webView, str, m24155xa05955a0(webView, str));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.safedk.android.utils.Logger.m26786d("IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/v$w;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean m24156xf8a01f94 = m24156xf8a01f94(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(C5666h.f41167f, webView, str, m24156xf8a01f94);
            return m24156xf8a01f94;
        }

        private w() {
        }
    }

    public C5328v(Context context, C5067j5 c5067j5, C5230p4 c5230p4, InterfaceC5309c interfaceC5309c, C5032h8 c5032h8, int i2, C5361u5 c5361u5, String str, InterfaceC5318l.a aVar, InterfaceC5318l.b bVar, String str2, String str3) throws Throwable {
        CountDownLatch countDownLatch;
        int i3 = 0;
        p pVar = new p(this, i3);
        this.f37663r = pVar;
        this.f37633R = interfaceC5309c;
        boolean mo18101w = C4957dc.m21521o0().mo20259h().mo18101w();
        this.f37640Y = C4957dc.m21521o0().mo20259h().mo18071M();
        this.f37641Z = C4957dc.m21521o0().mo20259h().mo18099u();
        if (mo18101w) {
            countDownLatch = new CountDownLatch(1);
            m23963a(context, c5032h8, countDownLatch);
        } else {
            countDownLatch = null;
        }
        this.f37643a0 = C4957dc.m21521o0().mo20255a();
        if (!mo18101w) {
            this.f37647c0 = new C5459za(context, new InterfaceC3477Ka.a());
        }
        Logger.m24169i(this.f37646c, "C'tor");
        this.f37645b0 = c5230p4;
        this.f37642a = c5032h8;
        this.f37623H = c5067j5;
        if (!mo18101w) {
            m23962a(context, this.f37647c0);
        }
        this.f37617B = str;
        this.f37620E = new C5044i1();
        this.f37635T = IronSourceNetworkBridge.jsonObjectInit();
        this.f37653h = c5361u5;
        this.f37636U = aVar;
        this.f37637V = bVar;
        boolean optBoolean = SDKUtils.getNetworkConfiguration().optBoolean(C5126m4.a.f35768i, false);
        this.f37639X = optBoolean;
        if (optBoolean) {
            this.f37638W = new C5435y4(new C5379v4(SDKUtils.getControllerUrl(), this.f37617B, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new C5444yd(SDKUtils.getControllerUrl())), new C11441iX1(this, 16), c5361u5, new InterfaceC3363E4.a());
        } else {
            c5361u5.mo19236a(this);
            this.f37618C = new C5310d(SDKUtils.getNetworkConfiguration(), this.f37617B, SDKUtils.getControllerUrl(), c5361u5);
        }
        if (!mo18101w) {
            this.f37647c0.setWebViewClient(new w(this, i3));
            this.f37647c0.setWebChromeClient(pVar);
            C5392vh.m24539a(this.f37647c0);
            m23966a(this.f37647c0);
            this.f37647c0.setDownloadListener(this);
        }
        this.f37634S = m23981c(context);
        mo23844b(context);
        m24078b(i2);
        this.f37651f = str2;
        this.f37652g = str3;
        if (mo18101w) {
            try {
                countDownLatch.await();
                if (this.f37647c0 == null) {
                    IronLog.INTERNAL.error("WebView initialization failed");
                    this.f37633R.mo23774c("WebView initialization failed");
                    return;
                }
            } catch (InterruptedException e2) {
                IronLog.INTERNAL.error("WebView initialization was interrupted", e2);
                C3327C4.m17884d().m17887a(e2);
                Thread.currentThread().interrupt();
                this.f37633R.mo23774c("WebView initialization was interrupted");
                return;
            }
        }
        this.f37644b = InterfaceC5360u4.m24339a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    /* renamed from: e0 */
    public static /* bridge */ /* synthetic */ String m23996e0(C5328v c5328v, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return c5328v.m23961a(str, str2, str3, str4, str5, str6, str7, str8, null, false);
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
        Logger.m24169i(this.f37646c, str + " " + str4);
    }

    /* renamed from: com.ironsource.sdk.controller.v$g */
    public class g extends AbstractC5009g4 {
        public g(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        @Override // com.ironsource.AbstractC5009g4, com.ironsource.InterfaceC3438I7
        /* renamed from: a */
        public void mo18594a(String str, JSONObject jSONObject) {
            C5328v c5328v = C5328v.this;
            if (c5328v.f37654i) {
                c5328v.m24092n(str);
            }
        }

        @Override // com.ironsource.AbstractC5009g4, com.ironsource.InterfaceC3438I7
        /* renamed from: b */
        public void mo18595b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !C5328v.this.f37654i) {
                return;
            }
            try {
                jSONObject.put("connectionType", str);
                C5328v.this.m24086d(jSONObject);
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        @Override // com.ironsource.AbstractC5009g4, com.ironsource.InterfaceC3438I7
        /* renamed from: a */
        public void mo18593a() {
            C5328v c5328v = C5328v.this;
            if (c5328v.f37654i) {
                c5328v.m24092n("none");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public static boolean m23927B() {
        return C4957dc.m21521o0().mo20259h().mo18086h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public /* synthetic */ void m23929C() {
        ViewParent parent = this.f37647c0.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f37647c0);
        }
        this.f37647c0.destroy();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: J */
    private void m23936J() {
    }

    /* renamed from: a */
    private void m23963a(Context context, C5032h8 c5032h8, CountDownLatch countDownLatch) {
        c5032h8.m21895d(new RunnableC11393iA2(this, context, countDownLatch, 13));
    }

    /* renamed from: c */
    private AbstractC5009g4 m23981c(Context context) {
        return new g(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public Object[] m24000f(String str, String str2) {
        boolean z;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        boolean z2 = true;
        Map<String, String> map = null;
        if (TextUtils.isEmpty(str)) {
            z = true;
        } else {
            C5048i5 m22092a = this.f37623H.m22092a(m24002g(str), str2);
            if (m22092a != null) {
                map = m22092a.m22012g();
                map.put("demandSourceName", m22092a.m22011f());
                map.put("demandSourceId", m22092a.m22013h());
            }
            try {
                jsonObjectInit.put(C5126m4.i.f35977m, str);
            } catch (JSONException e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error(e2.toString());
            }
            z = false;
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jsonObjectInit = SDKUtils.mergeJSONObjects(jsonObjectInit, new JSONObject(initSDKParams));
                }
            } catch (Exception e3) {
                C3327C4.m17884d().m17887a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
        if (!TextUtils.isEmpty(this.f37652g)) {
            try {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36041f), SDKUtils.encodeString(this.f37652g));
            } catch (JSONException e4) {
                C3327C4.m17884d().m17887a(e4);
                IronLog.INTERNAL.error(e4.toString());
            }
        }
        if (!TextUtils.isEmpty(this.f37651f)) {
            try {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36043g), SDKUtils.encodeString(this.f37651f));
            } catch (JSONException e5) {
                C3327C4.m17884d().m17887a(e5);
                IronLog.INTERNAL.error(e5.toString());
            }
            z2 = z;
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    m24028p(entry.getValue());
                }
                try {
                    jsonObjectInit.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e6) {
                    C3327C4.m17884d().m17887a(e6);
                    IronLog.INTERNAL.error(e6.toString());
                }
            }
        }
        return new Object[]{jsonObjectInit.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m24009i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m24082c(new FA2(20, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m24014k(String str) {
        this.f37647c0.mo18953a(new InterfaceC5319m.b(str, m24096r()).mo23894a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m24019m(String str) {
        try {
            Logger.m24169i(this.f37646c, "load(): " + str);
            IronSourceNetworkBridge.webviewLoadUrl(this.f37647c0, str);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            Logger.m24167e(this.f37646c, "WebViewController::load: " + th);
        }
    }

    /* renamed from: n */
    private void m24022n() {
        CountDownTimer countDownTimer;
        if (!C4957dc.m21521o0().mo20259h().mo18087i() || (countDownTimer = this.f37658m) == null) {
            return;
        }
        countDownTimer.cancel();
        this.f37658m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m24031q(String str) {
        C3337Ce c3337Ce = new C3337Ce(str);
        String m17945d = c3337Ce.m17945d(C5126m4.i.f35949V);
        String m17945d2 = c3337Ce.m17945d("adViewId");
        int parseColor = !C5126m4.i.f35950W.equalsIgnoreCase(m17945d) ? Color.parseColor(m17945d) : 0;
        if (m17945d2 == null) {
            this.f37647c0.setBackgroundColor(parseColor);
            return;
        }
        WebView presentingView = C3331C8.m17898a().mo17903a(m17945d2).getPresentingView();
        if (presentingView != null) {
            presentingView.setBackgroundColor(parseColor);
        }
    }

    /* renamed from: A */
    public void m24050A() {
        m24009i(m23997f(C5126m4.h.f35880Z));
    }

    /* renamed from: D */
    public void m24051D() {
        m24009i(m23997f(C5126m4.h.f35855A));
    }

    /* renamed from: E */
    public void m24052E() {
        try {
            this.f37647c0.onPause();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            Logger.m24169i(this.f37646c, "WebViewController: onPause() - " + th);
        }
    }

    /* renamed from: F */
    public void m24053F() {
        this.f37619D = null;
    }

    /* renamed from: G */
    public void m24054G() {
        this.f37647c0.m24955a();
        this.f37649d0 = null;
    }

    /* renamed from: H */
    public void m24055H() {
        this.f37647c0.requestFocus();
    }

    /* renamed from: I */
    public void m24056I() {
        try {
            this.f37647c0.onResume();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            Logger.m24169i(this.f37646c, "WebViewController: onResume() - " + th);
        }
    }

    /* renamed from: K */
    public boolean m24057K() {
        return this.f37641Z;
    }

    /* renamed from: b */
    public C5324r m24077b(C5325s c5325s) {
        return new C5324r(c5325s);
    }

    /* renamed from: d */
    public void m24085d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = C5126m4.c.f35818z;
        }
        m24009i(m23994e(C5126m4.h.f35881a0, m23961a("errMsg", str, "url", str2, null, null, null, null, null, false)));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: e */
    public void mo23848e() {
        m24009i(m23997f(C5126m4.h.f35902t));
    }

    /* renamed from: g */
    public void m24087g(String str, String str2) {
        m24009i(m23994e(C5126m4.h.f35877W, C3496Lb.m18954a(str, str2)));
    }

    /* renamed from: h */
    public void m24088h(String str, String str2) {
        m24009i(m23994e(C5126m4.h.f35877W, m23961a(C5126m4.i.f35983p, str2, C5126m4.i.f35977m, str, null, null, null, null, null, false)));
    }

    /* renamed from: j */
    public void m24090j(String str) {
        m24009i(m23994e(C5126m4.f.f35848j, m23961a("errMsg", str, null, null, null, null, null, null, null, false)));
    }

    /* renamed from: l */
    public void m24091l(String str) {
        m24009i(m23994e(C5126m4.h.f35905w, m23961a("action", str, null, null, null, null, null, null, null, false)));
    }

    /* renamed from: o */
    public void m24093o(String str) {
        this.f37669x = str;
    }

    /* renamed from: p */
    public InterfaceC5373uh m24094p() {
        if (this.f37632Q == null) {
            this.f37632Q = new h();
        }
        return this.f37632Q;
    }

    /* renamed from: r */
    public int m24096r() {
        return f37610f0;
    }

    /* renamed from: s */
    public FrameLayout m24097s() {
        return this.f37667v;
    }

    /* renamed from: t */
    public String m24098t() {
        return this.f37669x;
    }

    /* renamed from: u */
    public C5044i1 m24099u() {
        return this.f37620E;
    }

    /* renamed from: v */
    public v m24100v() {
        return this.f37668w;
    }

    /* renamed from: w */
    public void m24101w() {
        if (this.f37655j == null) {
            return;
        }
        m24025o();
        C3385F8.e m24108b = this.f37655j.m24108b();
        String m24107a = this.f37655j.m24107a();
        if (m24034r(m24108b.toString())) {
            m24062a(m24108b, m24107a);
        }
    }

    /* renamed from: x */
    public void m24102x() {
        this.f37663r.onHideCustomView();
    }

    /* renamed from: y */
    public boolean m24103y() {
        return this.f37664s != null;
    }

    /* renamed from: z */
    public void m24104z() {
        m24009i(m23997f(C5126m4.f.f35846h));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m23964a(Context context, CountDownLatch countDownLatch) {
        try {
            try {
                this.f37647c0 = new C5459za(context, new InterfaceC3477Ka.a());
                m23962a(context, this.f37647c0);
                this.f37647c0.setWebViewClient(new w(this, 0));
                this.f37647c0.setWebChromeClient(this.f37663r);
                C5392vh.m24539a(this.f37647c0);
                m23966a(this.f37647c0);
                this.f37647c0.setDownloadListener(this);
            } catch (Exception e2) {
                InterfaceC5309c interfaceC5309c = this.f37633R;
                if (interfaceC5309c != null) {
                    interfaceC5309c.mo23774c("Failed to create WebView on UI thread");
                }
                IronLog.INTERNAL.error("Failed to create WebView on UI thread", e2);
                C3327C4.m17884d().m17887a(e2);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m24025o() {
        InterfaceC5135md interfaceC5135md = this.f37649d0;
        if (interfaceC5135md != null) {
            interfaceC5135md.onCloseRequested();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public boolean m24034r(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            Logger.m24165d(this.f37646c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(C3385F8.e.Interstitial.toString()) ? !(!str.equalsIgnoreCase(C3385F8.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(C3385F8.e.Banner.toString()) || this.f37616A == null : this.f37670y == null) : this.f37671z != null) {
            z = true;
        }
        if (!z) {
            Logger.m24165d(this.f37646c, "Trying to trigger a listener - no listener was found for product ".concat(str));
        }
        return z;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23843b() {
        if (this.f37639X) {
            this.f37638W.mo18700b();
            return;
        }
        this.f37618C.m23790a(new C3421H8());
        if (this.f37618C.m23795k()) {
            m24059a(1);
        }
    }

    /* renamed from: c */
    public void m24084c(String str, String str2) {
        String str3;
        try {
            str3 = str;
            try {
                m24009i(m23994e(C5126m4.h.f35898p, m23961a("file", str3, "path", m23977b(str2), null, null, null, null, null, false)));
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                C3327C4.m17884d().m17887a(exc);
                m24080b(str3, str2, exc.getMessage());
            }
        } catch (Exception e3) {
            e = e3;
            str3 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m23993e(String str) {
        return new C3337Ce(str).m17945d(f37614j0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public C3385F8.e m24002g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C3385F8.e eVar = C3385F8.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C3385F8.e eVar2 = C3385F8.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        C3385F8.e eVar3 = C3385F8.e.Banner;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public String m23989d(String str) {
        return new C3337Ce(str).m17945d(f37615k0);
    }

    /* renamed from: p */
    private void m24028p(String str) {
        if (str.equalsIgnoreCase("0")) {
            this.f37647c0.getSettings().setCacheMode(2);
        } else {
            this.f37647c0.getSettings().setCacheMode(-1);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: h */
    public C3385F8.c mo23851h() {
        return C3385F8.c.Web;
    }

    /* renamed from: e */
    private String m23992e(Context context) {
        String[] strArr = {"com.android.vending", "com.google.market"};
        for (int i2 = 0; i2 < 2; i2++) {
            String m23956a = m23956a(context, strArr[i2]);
            if (!TextUtils.isEmpty(m23956a)) {
                return m23956a;
            }
        }
        return "";
    }

    /* renamed from: h */
    public boolean m24089h(String str) {
        try {
            if (!new C5039hf(str, C5404wa.m24577e().m24585d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().mo20242b()).m21932a()) {
                return false;
            }
            C3483Kg.m18897a(m24095q(), str);
            return true;
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
            return false;
        }
    }

    /* renamed from: n */
    public void m24092n(String str) {
        String m22087d;
        try {
            m22087d = C5066j4.m22087d(this.f37647c0.getContext());
            Logger.m24169i(this.f37646c, "device status changed, connection type " + str);
            C3475K8.m18844a(str);
            C3475K8.m18845b(m22087d);
        } catch (Exception e2) {
            e = e2;
        }
        try {
            m24009i(m23994e(C5126m4.h.f35906x, m23961a("connectionType", str, "rawConnectionType", m22087d, null, null, null, null, null, false)));
        } catch (Exception e3) {
            e = e3;
            Exception exc = e;
            C3327C4.m17884d().m17887a(exc);
            IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(exc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Object[] m23990d(Context context) {
        C5193n5 m23105b = C5193n5.m23105b(context);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        boolean z = false;
        try {
            jsonObjectInit.put(C5126m4.j.f36074z, "none");
            jsonObjectInit.put(C5126m4.j.f36006A, SDKUtils.translateDeviceOrientation(this.f37643a0.mo19111A(context)));
            String m23111d = m23105b.m23111d();
            if (m23111d != null) {
                jsonObjectInit.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(m23111d));
            }
            String m23110c = m23105b.m23110c();
            if (m23110c != null) {
                jsonObjectInit.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(m23110c));
            } else {
                z = true;
            }
            SDKUtils.loadGoogleAdvertiserInfo(context);
            String advertiserId = SDKUtils.getAdvertiserId();
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.m24169i(this.f37646c, "add AID");
                jsonObjectInit.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
            }
            String limitAdTracking = SDKUtils.getLimitAdTracking();
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.m24169i(this.f37646c, "add LAT");
                jsonObjectInit.put(C5126m4.j.f36018M, Boolean.parseBoolean(limitAdTracking));
            }
            String m23112e = m23105b.m23112e();
            if (m23112e != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36055m), SDKUtils.encodeString(m23112e));
            } else {
                z = true;
            }
            String m23113f = m23105b.m23113f();
            if (m23113f != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36057n), m23113f.replaceAll("[^0-9/.]", ""));
            } else {
                z = true;
            }
            String m23113f2 = m23105b.m23113f();
            if (m23113f2 != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36059o), SDKUtils.encodeString(m23113f2));
            }
            String valueOf = String.valueOf(m23105b.m23108a());
            if (valueOf != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36061p), valueOf);
            } else {
                z = true;
            }
            jsonObjectInit.put(C4933c7.f34703j0, String.valueOf(C5100l0.m22221a()));
            String sDKVersion = SDKUtils.getSDKVersion();
            if (sDKVersion != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36063q), SDKUtils.encodeString(sDKVersion));
            }
            if (m23105b.m23109b() != null && m23105b.m23109b().length() > 0) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36065r), SDKUtils.encodeString(m23105b.m23109b()));
            }
            String m22084b = C5066j4.m22084b(context);
            if (m22084b.equals("none")) {
                z = true;
            } else {
                jsonObjectInit.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(m22084b));
            }
            String m22087d = C5066j4.m22087d(context);
            if (m22087d != null) {
                jsonObjectInit.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(m22087d));
            } else {
                z = true;
            }
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36070v), C5066j4.m22088e(context));
            jsonObjectInit.put("uxt", IronSourceStorageUtils.isUxt());
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36072x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            jsonObjectInit.put(C5126m4.j.f36073y, SDKUtils.encodeString(String.valueOf(this.f37643a0.mo19125a(this.f37617B))));
            String valueOf2 = String.valueOf(this.f37643a0.mo19157o());
            if (TextUtils.isEmpty(valueOf2)) {
                z = true;
            } else {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36012G) + C5126m4.j.f36037d + SDKUtils.encodeString("width") + C5126m4.j.f36039e, SDKUtils.encodeString(valueOf2));
            }
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36012G) + C5126m4.j.f36037d + SDKUtils.encodeString("height") + C5126m4.j.f36039e, SDKUtils.encodeString(String.valueOf(this.f37643a0.mo19129b())));
            String m19839g = C3647U1.m19839g(this.f37647c0.getContext());
            if (!TextUtils.isEmpty(m19839g)) {
                jsonObjectInit.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(m19839g));
            }
            String valueOf3 = String.valueOf(this.f37643a0.mo19163r());
            if (!TextUtils.isEmpty(valueOf3)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36016K), SDKUtils.encodeString(valueOf3));
            }
            String valueOf4 = String.valueOf(this.f37643a0.mo19160p());
            if (!TextUtils.isEmpty(valueOf4)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36020O), SDKUtils.encodeString(valueOf4));
            }
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36021P), C5193n5.m23105b(context).m23107a(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36030Y), this.f37643a0.mo19151l(context));
            jsonObjectInit.put(SDKUtils.encodeString("mcc"), C5047i4.m21993b(context));
            jsonObjectInit.put(SDKUtils.encodeString("mnc"), C5047i4.m21994c(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36024S), C5047i4.m21997f(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36023R), SDKUtils.encodeString(C5047i4.m21998g(context)));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36027V), C3647U1.m19838f(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36029X), C3647U1.m19835d(context));
            jsonObjectInit.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(C3647U1.m19831b(context)));
            String m19837e = C3647U1.m19837e(context);
            if (!TextUtils.isEmpty(m19837e)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36036c0), SDKUtils.encodeString(m19837e));
            }
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36060o0), SDKUtils.encodeString(m23992e(this.f37647c0.getContext())));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36062p0), this.f37643a0.mo19169u(context));
        } catch (JSONException e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return new Object[]{jsonObjectInit.toString(), Boolean.valueOf(z)};
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: g */
    public void mo23850g() {
        m24009i(m23997f(C5126m4.h.f35903u));
    }

    /* renamed from: b */
    public void m24078b(int i2) {
        f37610f0 = i2;
    }

    /* renamed from: c */
    private String m23983c(JSONObject jSONObject) {
        C5193n5 m23105b = C5193n5.m23105b(this.f37647c0.getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            AbstractC0804Lz.m4606w("SDKVersion=", sDKVersion, sb, C5126m4.j.f36035c);
        }
        String m23112e = m23105b.m23112e();
        if (!TextUtils.isEmpty(m23112e)) {
            sb.append("deviceOs=");
            sb.append(m23112e);
        }
        Uri parse = Uri.parse(SDKUtils.getControllerUrl());
        if (parse != null) {
            String str = parse.getScheme() + ":";
            String host = parse.getHost();
            int port = parse.getPort();
            if (port != -1) {
                host = host + ":" + port;
            }
            AbstractC8323vk.m35210u(sb, "&protocol=", str, "&domain=", host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String jSONObject2 = new JSONObject(jSONObject, new String[]{C5126m4.j.f36031Z, C5126m4.j.f36043g}).toString();
                    if (!TextUtils.isEmpty(jSONObject2)) {
                        sb.append(C5126m4.j.f36035c);
                        sb.append("controllerConfig");
                        sb.append("=");
                        sb.append(jSONObject2);
                    }
                } catch (JSONException e2) {
                    C3327C4.m17884d().m17887a(e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
            }
            sb.append("&debug=");
            sb.append(m24096r());
            boolean featureFlagLoadControllerAndPlayerFromBundle = FeaturesManager.getInstance().getFeatureFlagLoadControllerAndPlayerFromBundle();
            boolean m24239b = C5341t4.m24239b(this.f37647c0.getContext());
            if (featureFlagLoadControllerAndPlayerFromBundle && m24239b) {
                sb.append("&chfb=true");
                IronLog.INTERNAL.verbose("controller html was loaded from bundle, setting in html params");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m23994e(String str, String str2) {
        return new InterfaceC5319m.a(str, str2).mo23894a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m24004g(Context context) {
        try {
            AbstractC5009g4 abstractC5009g4 = this.f37634S;
            if (abstractC5009g4 == null) {
                return;
            }
            abstractC5009g4.m21790c(context);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23846b(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        m23967a(c5048i5, map);
    }

    /* renamed from: q */
    public Context m24095q() {
        return this.f37645b0.m23391a();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23845b(C5048i5 c5048i5) {
        Map<String, String> m22005b = c5048i5.m22005b();
        if (m22005b != null) {
            m24009i(m23994e(C5126m4.h.f35874T, SDKUtils.flatMapToJsonAsString(m22005b)));
        }
        this.f37623H.m22095b(C3385F8.e.Interstitial, c5048i5.m22013h());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23847b(JSONObject jSONObject) {
        m24009i(m23994e(C5126m4.h.f35887e0, jSONObject != null ? jSONObject.toString() : null));
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* renamed from: a */
    private void m23966a(WebView webView) {
        C5325s c5325s = new C5325s(C5325s.m23909a());
        IronSourceNetworkBridge.webviewAddJavascriptInterface(webView, m24058a(c5325s), C5126m4.f35738d);
        IronSourceNetworkBridge.webviewAddJavascriptInterface(webView, m24077b(c5325s), C5126m4.f35739e);
    }

    /* renamed from: b */
    private String m23977b(String str) {
        String str2 = this.f37617B + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    /* renamed from: b */
    public void m24080b(String str, String str2, String str3) {
        try {
            try {
                m24009i(m23994e(C5126m4.h.f35899q, m23961a("file", str, "path", m23977b(str2), "errMsg", str3, null, null, null, false)));
            } catch (Exception e2) {
                e = e2;
                C3327C4.m17884d().m17887a(e);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    public C5313g m24058a(C5325s c5325s) {
        return new C5313g(new C5308b(new s()), c5325s);
    }

    /* renamed from: a */
    public void m24070a(C5321o c5321o) {
        this.f37624I = c5321o;
    }

    /* renamed from: a */
    public void m24071a(C5323q c5323q) {
        this.f37625J = c5323q;
    }

    /* renamed from: b */
    public void m24081b(boolean z, String str) {
        m24009i(m23994e(C5126m4.h.f35876V, m23961a(C5126m4.i.f35938N, str, null, null, null, null, null, null, C5126m4.i.f35981o, z)));
    }

    /* renamed from: a */
    public void m24072a(C5327u c5327u) {
        this.f37626K = c5327u;
    }

    /* renamed from: a */
    public void m24068a(C5315i c5315i) {
        this.f37627L = c5315i;
    }

    /* renamed from: b */
    private String m23978b(String str, String str2) {
        return m23959a(str, str2, "errMsg");
    }

    /* renamed from: a */
    public void m24067a(C5307a c5307a) {
        this.f37628M = c5307a;
        c5307a.m23765a(m24094p());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23844b(Context context) {
        m24074a(new d(context));
    }

    /* renamed from: a */
    public void m24069a(C5316j c5316j) {
        this.f37629N = c5316j;
    }

    /* renamed from: b */
    public void m24079b(Runnable runnable) {
        C5032h8 c5032h8 = this.f37642a;
        if (c5032h8 != null) {
            c5032h8.m21893c(runnable);
        }
    }

    /* renamed from: a */
    public void m24061a(C3306B1 c3306b1) {
        this.f37630O = c3306b1;
    }

    /* renamed from: a */
    public void m24075a(String str, boolean z) {
        m24009i(m23994e(C5126m4.h.f35877W, C3496Lb.m18955a(str, z)));
    }

    /* renamed from: a */
    private void m23962a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f37667v = new FrameLayout(context);
        this.f37665t = new FrameLayout(context);
        this.f37665t.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f37665t.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.f37667v.addView(this.f37665t, layoutParams);
        this.f37667v.addView(frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m23998f(Context context) {
        try {
            AbstractC5009g4 abstractC5009g4 = this.f37634S;
            if (abstractC5009g4 == null) {
                return;
            }
            abstractC5009g4.m21789b(context);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* renamed from: f */
    private String m23997f(String str) {
        return new InterfaceC5319m.a(str).mo23894a();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: f */
    public void mo23849f() {
        m24065a(this.f37620E);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private void m23965a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    /* renamed from: a */
    public void m24063a(C3507M4 c3507m4) {
        this.f37631P = c3507m4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public InterfaceC3399G4 m23954a(C3385F8.e eVar) {
        if (eVar == C3385F8.e.Interstitial) {
            return this.f37671z;
        }
        if (eVar == C3385F8.e.RewardedVideo) {
            return this.f37670y;
        }
        if (eVar == C3385F8.e.Banner) {
            return this.f37616A;
        }
        return null;
    }

    /* renamed from: c */
    private boolean m23985c(C3565P8 c3565p8) {
        int i2;
        boolean copyFileFromBundleToStorage = SDKUtils.copyFileFromBundleToStorage(this.f37647c0.getContext(), c3565p8);
        if (!copyFileFromBundleToStorage) {
            return false;
        }
        byte[] m24237a = C5341t4.m24237a(this.f37647c0.getContext(), C5126m4.f35741g);
        String m24234a = C5341t4.m24234a(this.f37647c0.getContext());
        if (m24234a == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c3565p8.getParent());
        String str = File.separator;
        AbstractC8323vk.m35210u(sb, str, "controller_", m24234a, str);
        sb.append(C5126m4.f35741g);
        String sb2 = sb.toString();
        if (m24237a == null || m24237a.length == 0) {
            return copyFileFromBundleToStorage;
        }
        try {
            i2 = IronSourceStorageUtils.saveFile(m24237a, sb2);
        } catch (Exception e2) {
            IronLog.INTERNAL.error("exception: " + e2.getMessage());
            copyFileFromBundleToStorage = false;
            i2 = 0;
        }
        if (i2 != 0) {
            return copyFileFromBundleToStorage;
        }
        IronLog.INTERNAL.verbose("failed to read bytes for " + c3565p8.getName());
        return false;
    }

    /* renamed from: a */
    public void m24064a(InterfaceC3608Rg interfaceC3608Rg) {
        this.f37619D = interfaceC3608Rg;
    }

    /* renamed from: a */
    public void m24059a(int i2) {
        String uri;
        if (!this.f37639X && !this.f37618C.m23796m()) {
            Logger.m24169i(this.f37646c, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String m23983c = m23983c(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            m23983c = String.format("%s&sessionid=%s", m23983c, initSDKParams.get("sessionid"));
        }
        if (this.f37639X) {
            uri = this.f37638W.mo18701c().toURI().toString();
        } else {
            uri = this.f37618C.m23794g().toURI().toString();
        }
        String m35212w = AbstractC8323vk.m35212w(uri, "?", m23983c);
        this.f37642a.m21895d(new i(controllerConfigAsJSONObject, this.f37647c0, i2, m35212w));
        m24022n();
        this.f37658m = new j(1000 * C4957dc.m21521o0().mo20259h().mo18075Q(), 1000L, i2, C4957dc.m21521o0().mo20259h().mo18081c()).start();
    }

    /* renamed from: c */
    public void m24083c(String str) {
        if (str.equals(C5126m4.i.f35969i)) {
            m24025o();
        }
        m24009i(m23994e(C5126m4.h.f35908z, m23961a("action", str, null, null, null, null, null, null, null, false)));
    }

    /* renamed from: c */
    private String m23982c(String str, String str2, String str3) {
        return new InterfaceC5319m.a(str, null, str2, str3).mo23894a();
    }

    /* renamed from: c */
    public void m24082c(Runnable runnable) {
        C5032h8 c5032h8 = this.f37642a;
        if (c5032h8 != null) {
            c5032h8.m21895d(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23974a(JSONObject jSONObject, WebView webView) {
        boolean optBoolean = jSONObject.optBoolean("inspectWebview");
        if (optBoolean) {
            WebView.setWebContentsDebuggingEnabled(optBoolean);
        }
    }

    /* renamed from: a */
    private void m23972a(String str, C3385F8.e eVar, C5048i5 c5048i5, t tVar) {
        if (TextUtils.isEmpty(str)) {
            tVar.mo24106a("Application key are missing", eVar, c5048i5);
        } else {
            m24009i(m23955a(eVar, c5048i5).f37768b);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23837a(String str, String str2, C5048i5 c5048i5, InterfaceC3453J4 interfaceC3453J4) {
        this.f37651f = str;
        this.f37652g = str2;
        this.f37670y = interfaceC3453J4;
        this.f37620E.m21961i(str);
        this.f37620E.m21962j(str2);
        m23972a(str, C3385F8.e.RewardedVideo, c5048i5, new k());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23836a(String str, String str2, C5048i5 c5048i5, InterfaceC3435I4 interfaceC3435I4) {
        this.f37651f = str;
        this.f37652g = str2;
        this.f37671z = interfaceC3435I4;
        this.f37620E.m21958g(str);
        this.f37620E.m21960h(this.f37652g);
        m23972a(this.f37651f, C3385F8.e.Interstitial, c5048i5, new l());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23833a(String str, InterfaceC3435I4 interfaceC3435I4) {
        HashMap hashMap = new HashMap();
        hashMap.put("demandSourceName", str);
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        this.f37620E.m21951d(str, true);
        m24009i(m23960a(C5126m4.h.f35859E, flatMapToJsonAsString, C5126m4.h.f35860F, C5126m4.h.f35861G));
    }

    /* renamed from: a */
    private void m23967a(C5048i5 c5048i5, Map<String, String> map) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c5048i5.m22005b()});
        if (map.containsKey("adm")) {
            this.f37644b.mo24341a(new OA2(this));
        }
        this.f37620E.m21951d(c5048i5.m22013h(), true);
        m24009i(m23960a(C5126m4.h.f35859E, SDKUtils.flatMapToJsonAsString(mergeHashMaps), C5126m4.h.f35860F, C5126m4.h.f35861G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m23969a(InterfaceC5214o7 interfaceC5214o7) {
        interfaceC5214o7.mo23218a(new OA2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m23968a(InterfaceC5107l7 interfaceC5107l7) {
        try {
            this.f37633R.mo5182a(interfaceC5107l7);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            Logger.m24167e(this.f37646c, "handleLoadAd: " + e2);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23840a(JSONObject jSONObject, InterfaceC3435I4 interfaceC3435I4) {
        m24009i(m23957a(C3385F8.e.Interstitial, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23830a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        m24009i(m23957a(C3385F8.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, c5048i5.m22005b()}))));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public boolean mo23842a(String str) {
        C5048i5 m22092a = this.f37623H.m22092a(C3385F8.e.Interstitial, str);
        return m22092a != null && m22092a.m22009d();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23835a(String str, String str2, C5048i5 c5048i5, InterfaceC3417H4 interfaceC3417H4) {
        this.f37651f = str;
        this.f37652g = str2;
        this.f37616A = interfaceC3417H4;
        m23972a(str, C3385F8.e.Banner, c5048i5, new m());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23829a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3417H4 interfaceC3417H4) {
        Map<String, String> mergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c5048i5.m22005b()});
        if (map != null) {
            m24009i(m23960a(C5126m4.h.f35868N, SDKUtils.flatMapToJsonAsString(mergeHashMaps), C5126m4.h.f35869O, C5126m4.h.f35872R));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23828a(C5048i5 c5048i5) {
        Map<String, String> m22005b = c5048i5.m22005b();
        if (m22005b != null) {
            m24009i(m23960a(C5126m4.h.f35873S, SDKUtils.flatMapToJsonAsString(m22005b), C5126m4.h.f35870P, C5126m4.h.f35871Q));
        }
        this.f37623H.m22095b(C3385F8.e.Banner, c5048i5.m22013h());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23839a(JSONObject jSONObject, InterfaceC3417H4 interfaceC3417H4) {
        m24009i(m23960a(C5126m4.h.f35868N, jSONObject.toString(), C5126m4.h.f35869O, C5126m4.h.f35872R));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23831a(InterfaceC5312f.c cVar, InterfaceC5318l.a aVar) {
        m24009i(m23960a(cVar.m23868e(), cVar.m23871h(), C5126m4.h.f35875U, C5126m4.h.f35875U));
    }

    /* renamed from: a */
    private u m23955a(C3385F8.e eVar, C5048i5 c5048i5) {
        u uVar = new u();
        if (eVar != C3385F8.e.RewardedVideo && eVar != C3385F8.e.Interstitial && eVar != C3385F8.e.Banner) {
            return uVar;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C5126m4.j.f36043g, this.f37651f);
        if (!TextUtils.isEmpty(this.f37652g)) {
            hashMap.put(C5126m4.j.f36041f, this.f37652g);
        }
        if (c5048i5 != null) {
            if (c5048i5.m22012g() != null) {
                hashMap.putAll(c5048i5.m22012g());
                hashMap.put(C5126m4.i.f35915B0, String.valueOf(C3502M.f28907a.m18980c(c5048i5.m22013h())));
            }
            hashMap.put("demandSourceName", c5048i5.m22011f());
            hashMap.put("demandSourceId", c5048i5.m22013h());
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        C5126m4.h m22389a = C5126m4.h.m22389a(eVar);
        String m23960a = m23960a(m22389a.f35909a, flatMapToJsonAsString, m22389a.f35910b, m22389a.f35911c);
        uVar.f37767a = m22389a.f35909a;
        uVar.f37768b = m23960a;
        return uVar;
    }

    /* renamed from: a */
    private String m23957a(C3385F8.e eVar, JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String optString = jSONObject.optString("demandSourceName");
        String fetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        C5048i5 m22092a = this.f37623H.m22092a(eVar, fetchDemandSourceId);
        if (m22092a != null) {
            if (m22092a.m22012g() != null) {
                hashMap.putAll(m22092a.m22012g());
            }
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put("demandSourceName", optString);
            }
            if (!TextUtils.isEmpty(fetchDemandSourceId)) {
                hashMap.put("demandSourceId", fetchDemandSourceId);
            }
        }
        String flatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(hashMap);
        C5126m4.h m22390b = C5126m4.h.m22390b(eVar);
        return m23960a(m22390b.f35909a, flatMapToJsonAsString, m22390b.f35910b, m22390b.f35911c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Object m23987d(C3565P8 c3565p8) {
        this.f37653h.mo19236a(this);
        if (c3565p8 != null && c3565p8.exists()) {
            mo21258a(c3565p8);
            return null;
        }
        mo21259a(new C3565P8(C5126m4.f35740f), new C3403G8(1, "Unable to download Html file"));
        return null;
    }

    /* renamed from: d */
    public void m24086d(JSONObject jSONObject) {
        Logger.m24169i(this.f37646c, "device connection info changed: " + jSONObject.toString());
        m24009i(m23994e(C5126m4.h.f35907y, m23961a(C5126m4.j.f36046h0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23971a(String str, C3385F8.e eVar, C5048i5 c5048i5) {
        if (m24034r(eVar.toString())) {
            m24079b(new n(eVar, c5048i5, str));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23841a(JSONObject jSONObject, InterfaceC3453J4 interfaceC3453J4) {
        m24009i(m23957a(C3385F8.e.RewardedVideo, jSONObject));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23838a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f37635T = jSONObject;
        }
    }

    /* renamed from: a */
    public void m24076a(boolean z, String str) {
        m24009i(m23994e(C5126m4.h.f35876V, m23961a(C5126m4.i.f35943P0, str, null, null, null, null, null, null, C5126m4.i.f35981o, z)));
    }

    /* renamed from: a */
    public void m24060a(int i2, boolean z) {
        m24009i(m23994e(C5126m4.f.f35847i, m23961a(C5126m4.f.f35844f, String.valueOf(i2), null, null, null, null, null, null, C5126m4.f.f35845g, z)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23973a(String str, boolean z, String str2, String str3) {
        String m17945d = new C3337Ce(str).m17945d(z ? f37614j0 : f37615k0);
        if (TextUtils.isEmpty(m17945d)) {
            return;
        }
        m24009i(m23994e(m17945d, m23958a(m23978b(str, str2), str3)));
    }

    /* renamed from: a */
    private String m23958a(String str, String str2) {
        return m23959a(str, str2, C5126m4.i.f35965g);
    }

    /* renamed from: a */
    private String m23959a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                return IronSourceNetworkBridge.jsonObjectInit(str).put(str3, str2).toString();
            } catch (JSONException e2) {
                C3327C4.m17884d().m17887a(e2);
            }
        }
        return str;
    }

    /* renamed from: a */
    private String m23961a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jsonObjectInit.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jsonObjectInit.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jsonObjectInit.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jsonObjectInit.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jsonObjectInit.put(str9, z);
            }
        } catch (JSONException e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        return jsonObjectInit.toString();
    }

    /* renamed from: a */
    private String m23956a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21258a(C3565P8 c3565p8) {
        if (this.f37639X && this.f37638W.mo18699a(c3565p8)) {
            m24059a(1);
        } else {
            if (c3565p8.getName().contains(C5126m4.f35740f)) {
                C5341t4.m24236a(this.f37647c0.getContext(), false);
                IronLog.INTERNAL.verbose("controller html was loaded from server");
                this.f37618C.m23791a(new o());
                return;
            }
            m24084c(c3565p8.getName(), c3565p8.getParent());
        }
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21259a(C3565P8 c3565p8, C3403G8 c3403g8) {
        if (this.f37639X && this.f37638W.mo18699a(c3565p8)) {
            this.f37633R.mo23774c("controller html - failed to download - " + c3403g8.m18425b());
            return;
        }
        boolean z = false;
        if (c3565p8.getName().contains(C5126m4.f35740f)) {
            if (FeaturesManager.getInstance().getFeatureFlagLoadControllerAndPlayerFromBundle() && c3565p8.getName().equals(C5126m4.f35740f)) {
                IronLog.INTERNAL.verbose("copying from bundle to storage " + c3565p8.getName() + " and sdk_controller.min.gz.js");
                z = m23985c(c3565p8);
            }
            if (z) {
                C3511M8.m19032a(C3319Be.f28156C);
                C5341t4.m24236a(this.f37647c0.getContext(), true);
                this.f37618C.m23791a(new a());
                return;
            }
            this.f37618C.m23792a(new b(), new c(c3403g8));
            return;
        }
        if (FeaturesManager.getInstance().getFeatureFlagLoadControllerAndPlayerFromBundle() && m23975a((File) c3565p8)) {
            IronLog.INTERNAL.verbose("copying from bundle to storage " + c3565p8.getName());
            z = SDKUtils.copyFileFromBundleToStorage(this.f37647c0.getContext(), c3565p8);
        }
        if (z) {
            m24084c(c3565p8.getName(), c3565p8.getParent());
        } else {
            m24080b(c3565p8.getName(), c3565p8.getParent(), c3403g8.m18425b());
        }
    }

    /* renamed from: a */
    private boolean m23975a(File file) {
        return C5341t4.m24235a().contains(file.getName());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23827a(Context context) {
        m24074a(new e(context));
    }

    /* renamed from: a */
    public void m24066a(InterfaceC5135md interfaceC5135md) {
        this.f37649d0 = interfaceC5135md;
        this.f37647c0.m24956a(interfaceC5135md);
    }

    /* renamed from: a */
    public void m24073a(v vVar) {
        this.f37668w = vVar;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23825a() {
        if (this.f37640Y) {
            if (this.f37647c0 != null) {
                this.f37642a.m21895d(new RunnableC7022t(this, 28));
            }
        } else if (this.f37647c0 != null) {
            this.f37647c0.destroy();
        }
        C5361u5 c5361u5 = this.f37653h;
        if (c5361u5 != null) {
            c5361u5.m24352d();
        }
        AbstractC5009g4 abstractC5009g4 = this.f37634S;
        if (abstractC5009g4 != null) {
            abstractC5009g4.m21788b();
        }
        CountDownTimer countDownTimer = this.f37658m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m23960a(String str, String str2, String str3, String str4) {
        return new InterfaceC5319m.a(str, str2, str3, str4).mo23894a();
    }

    /* renamed from: a */
    public void m24062a(C3385F8.e eVar, String str) {
        m24079b(new f(eVar, str));
    }

    /* renamed from: a */
    public void m24065a(C5044i1 c5044i1) {
        synchronized (this.f37621F) {
            try {
                if (c5044i1.m21963j() && this.f37654i) {
                    Log.d(this.f37646c, "restoreState(state:" + c5044i1 + ")");
                    int m21947c = c5044i1.m21947c();
                    if (m21947c != -1) {
                        C3385F8.e eVar = C3385F8.e.RewardedVideo;
                        if (m21947c == eVar.ordinal()) {
                            Log.d(this.f37646c, "onRVAdClosed()");
                            String m21944b = c5044i1.m21944b();
                            InterfaceC3399G4 m23954a = m23954a(eVar);
                            if (m23954a != null && !TextUtils.isEmpty(m21944b)) {
                                m23954a.mo18421b(eVar, m21944b);
                            }
                        } else {
                            C3385F8.e eVar2 = C3385F8.e.Interstitial;
                            if (m21947c == eVar2.ordinal()) {
                                Log.d(this.f37646c, "onInterstitialAdClosed()");
                                String m21944b2 = c5044i1.m21944b();
                                InterfaceC3399G4 m23954a2 = m23954a(eVar2);
                                if (m23954a2 != null && !TextUtils.isEmpty(m21944b2)) {
                                    m23954a2.mo18421b(eVar2, m21944b2);
                                }
                            }
                        }
                        c5044i1.m21940a(-1);
                        c5044i1.m21956f(null);
                    } else {
                        Log.d(this.f37646c, "No ad was opened");
                    }
                    String m21950d = c5044i1.m21950d();
                    String m21955f = c5044i1.m21955f();
                    for (C5048i5 c5048i5 : this.f37623H.m22094a(C3385F8.e.Interstitial)) {
                        if (c5048i5.m22010e() == 2) {
                            Log.d(this.f37646c, "initInterstitial(appKey:" + m21950d + ", userId:" + m21955f + ", demandSource:" + c5048i5.m22011f() + ")");
                            mo23836a(m21950d, m21955f, c5048i5, this.f37671z);
                        }
                    }
                    String m21957g = c5044i1.m21957g();
                    String m21959h = c5044i1.m21959h();
                    for (C5048i5 c5048i52 : this.f37623H.m22094a(C3385F8.e.RewardedVideo)) {
                        if (c5048i52.m22010e() == 2) {
                            String m22011f = c5048i52.m22011f();
                            Log.d(this.f37646c, "onRVNoMoreOffers()");
                            this.f37670y.mo18692c(m22011f);
                            Log.d(this.f37646c, "initRewardedVideo(appKey:" + m21957g + ", userId:" + m21959h + ", demandSource:" + m22011f + ")");
                            mo23837a(m21957g, m21959h, c5048i52, this.f37670y);
                        }
                    }
                    c5044i1.m21943a(false);
                }
                this.f37620E = c5044i1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m24074a(Runnable runnable) {
        C5032h8 c5032h8 = this.f37642a;
        if (c5032h8 != null) {
            c5032h8.m21891b(runnable);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23826a(Activity activity) {
        this.f37645b0.m23392a(activity);
    }
}
