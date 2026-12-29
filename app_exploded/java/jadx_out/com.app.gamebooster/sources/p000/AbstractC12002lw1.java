package p000;

import android.content.ComponentCallbacks2;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.ironsource.C5126m4;
import com.reactnativecommunity.webview.RNCWebViewModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: lw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12002lw1 extends WebChromeClient implements LifecycleEventListener {

    /* renamed from: n */
    public static final FrameLayout.LayoutParams f51954n = new FrameLayout.LayoutParams(-1, -1, 17);

    /* renamed from: a */
    public final C12657pw1 f51955a;

    /* renamed from: b */
    public View f51956b;

    /* renamed from: c */
    public WebChromeClient.CustomViewCallback f51957c;

    /* renamed from: d */
    public PermissionRequest f51958d;

    /* renamed from: e */
    public ArrayList f51959e;

    /* renamed from: f */
    public GeolocationPermissions.Callback f51960f;

    /* renamed from: g */
    public String f51961g;

    /* renamed from: h */
    public boolean f51962h = false;

    /* renamed from: i */
    public final ArrayList f51963i = new ArrayList();

    /* renamed from: j */
    public CU1 f51964j = null;

    /* renamed from: k */
    public boolean f51965k = false;

    /* renamed from: l */
    public boolean f51966l = false;

    /* renamed from: m */
    public final WX0 f51967m = new WX0(this, 9);

    public AbstractC12002lw1(C12657pw1 c12657pw1) {
        this.f51955a = c12657pw1;
    }

    /* renamed from: a */
    public final synchronized void m32341a(List list) {
        if (this.f51962h) {
            this.f51963i.addAll(list);
            return;
        }
        ComponentCallbacks2 currentActivity = this.f51955a.getThemedReactContext().f13719a.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (!(currentActivity instanceof InterfaceC10507cn1)) {
            throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
        }
        this.f51962h = true;
        ((ReactActivity) ((InterfaceC10507cn1) currentActivity)).f26747c.requestPermissions((String[]) list.toArray(new String[0]), 3, this.f51967m);
        this.f51963i.clear();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f51966l) {
            webView2.setWebViewClient(new C11839kw1(webView, 0));
        }
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (AbstractC6490eM.m29076n(this.f51955a.getThemedReactContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            callback.invoke(str, true, false);
            return;
        }
        this.f51960f = callback;
        this.f51961g = str;
        m32341a(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        View view = this.f51956b;
        if (view == null || view.getSystemUiVisibility() == 7942) {
            return;
        }
        this.f51956b.setSystemUiVisibility(7942);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        this.f51959e = new ArrayList();
        ArrayList arrayList = new ArrayList();
        String[] resources = permissionRequest.getResources();
        int length = resources.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length) {
                break;
            }
            String str2 = resources[i];
            if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                str = "android.permission.RECORD_AUDIO";
            } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                str = "android.permission.CAMERA";
            } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (this.f51965k) {
                    this.f51959e.add(str2);
                } else {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
            }
            if (str != null) {
                if (AbstractC6490eM.m29076n(this.f51955a.getThemedReactContext(), str) == 0) {
                    this.f51959e.add(str2);
                } else {
                    arrayList.add(str);
                }
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            permissionRequest.grant((String[]) this.f51959e.toArray(new String[0]));
            this.f51959e = null;
        } else {
            this.f51958d = permissionRequest;
            m32341a(arrayList);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        String url = webView.getUrl();
        if (this.f51964j.f1940a) {
            return;
        }
        int m391a = C8699Aw1.m391a(webView);
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("target", m391a);
        createMap.putString(C5126m4.i.f35925G0, webView.getTitle());
        createMap.putString("url", url);
        createMap.putBoolean("canGoBack", webView.canGoBack());
        createMap.putBoolean("canGoForward", webView.canGoForward());
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i / 100.0f);
        LV1.m4412z(this.f51955a.getThemedReactContext(), m391a).mo85g(new C13152sy1(LV1.m4350F(webView), m391a, createMap, 6, false));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return ((RNCWebViewModule) this.f51955a.getThemedReactContext().getNativeModule(RNCWebViewModule.class)).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled());
    }
}
