package p000;

import android.webkit.WebView;

/* renamed from: xz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC13971xz2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f60859a;

    /* renamed from: b */
    public final /* synthetic */ WebView f60860b;

    /* renamed from: c */
    public final /* synthetic */ String f60861c;

    public /* synthetic */ RunnableC13971xz2(Object obj, WebView webView, String str, int i) {
        this.f60859a = i;
        this.f60860b = webView;
        this.f60861c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60859a) {
            case 0:
                C8364wN.m35371r(this.f60860b, this.f60861c);
                break;
            default:
                C6505eZ.m29148s(this.f60860b, this.f60861c);
                break;
        }
    }
}
