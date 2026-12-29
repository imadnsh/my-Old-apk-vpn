package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.webkit.WebView;
import com.speedchecker.android.sdk.Public.EDebug;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Uy2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f15926a;

    /* renamed from: b */
    public final /* synthetic */ boolean f15927b;

    /* renamed from: c */
    public final /* synthetic */ int f15928c;

    /* renamed from: d */
    public final /* synthetic */ int f15929d;

    /* renamed from: e */
    public final /* synthetic */ String f15930e;

    /* renamed from: f */
    public final /* synthetic */ C10708dz2 f15931f;

    public Uy2(C10708dz2 c10708dz2, Context context, boolean z, int i, int i2, String str, boolean z2) {
        this.f15931f = c10708dz2;
        this.f15926a = context;
        this.f15927b = z;
        this.f15928c = i;
        this.f15929d = i2;
        this.f15930e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.f15926a;
        if (i >= 28) {
            String str = "sp_";
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == Process.myPid()) {
                    str = runningAppProcessInfo.processName;
                }
            }
            EDebug.m27038l("! ProbeWebView::directorySuffix -> " + str);
            try {
                WebView.setDataDirectorySuffix(str);
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
        WebView webView = new WebView(context);
        C10708dz2 c10708dz2 = this.f15931f;
        c10708dz2.f43738m = webView;
        webView.clearCache(this.f15927b);
        c10708dz2.f43738m.setDrawingCacheEnabled(true);
        WebView webView2 = c10708dz2.f43738m;
        int i2 = this.f15928c;
        int i3 = this.f15929d;
        webView2.measure(i2, i3);
        c10708dz2.f43738m.layout(0, 0, i2, i3);
        c10708dz2.f43738m.getSettings().setJavaScriptEnabled(true);
        c10708dz2.f43738m.addJavascriptInterface(new Wy2(c10708dz2), "SPEEDCHECKEROBJECT");
        c10708dz2.f43738m.getSettings().setMediaPlaybackRequiresUserGesture(false);
        c10708dz2.f43726a = c10708dz2.f43738m.getSettings().getUserAgentString();
        String str2 = this.f15930e;
        if (str2 != null) {
            c10708dz2.f43738m.getSettings().setUserAgentString(str2);
        }
        c10708dz2.f43738m.setWebViewClient(new C11839kw1(c10708dz2, 4));
        c10708dz2.f43733h = System.currentTimeMillis();
        c10708dz2.f43738m.loadUrl(c10708dz2.f43727b);
    }
}
