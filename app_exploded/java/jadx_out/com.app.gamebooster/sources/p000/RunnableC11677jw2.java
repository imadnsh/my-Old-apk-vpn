package p000;

import android.webkit.WebView;

/* renamed from: jw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC11677jw2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f50494a;

    /* renamed from: b */
    public final /* synthetic */ WebView f50495b;

    public /* synthetic */ RunnableC11677jw2(WebView webView, int i) {
        this.f50494a = i;
        this.f50495b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f50494a) {
            case 0:
                this.f50495b.setVisibility(0);
                break;
            default:
                this.f50495b.destroy();
                break;
        }
    }
}
