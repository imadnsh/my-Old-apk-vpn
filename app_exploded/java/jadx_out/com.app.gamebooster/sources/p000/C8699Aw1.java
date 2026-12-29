package p000;

import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* renamed from: Aw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8699Aw1 extends FrameLayout {

    /* renamed from: a */
    public final C12657pw1 f697a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8699Aw1(S92 s92, C12657pw1 c12657pw1) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        c12657pw1.setBackgroundColor(0);
        addView(c12657pw1);
        View childAt = getChildAt(0);
        AbstractC10379bz0.m10863o(childAt, "null cannot be cast to non-null type com.reactnativecommunity.webview.RNCWebView");
        this.f697a = (C12657pw1) childAt;
    }

    /* renamed from: a */
    public static final int m391a(WebView webView) {
        AbstractC10379bz0.m10865q(webView, "webView");
        Object parent = webView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            return view.getId();
        }
        return -1;
    }

    public final C12657pw1 getWebView() {
        return this.f697a;
    }
}
