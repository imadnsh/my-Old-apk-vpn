package p000;

import android.webkit.WebView;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: kr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C11823kr0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f51188a;

    /* renamed from: b */
    public final /* synthetic */ String f51189b;

    public /* synthetic */ C11823kr0(String str, int i) {
        this.f51188a = i;
        this.f51189b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f51188a) {
            case 0:
                YP1 yp1 = (YP1) obj;
                WP1.m7939b(yp1, this.f51189b);
                WP1.m7941d(yp1, 5);
                return Ti2.f14964a;
            default:
                WebViewActivity webViewActivity = (WebViewActivity) obj;
                AbstractC10379bz0.m10865q(webViewActivity, "it");
                String str = this.f51189b;
                AbstractC10379bz0.m10865q(str, "json");
                C11665js2 c11665js2 = webViewActivity.f26647c;
                if (c11665js2 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                if (c11665js2.f50443t.length() != 0) {
                    C11665js2 c11665js22 = webViewActivity.f26647c;
                    if (c11665js22 == null) {
                        AbstractC10379bz0.m10851d0("options");
                        throw null;
                    }
                    String str2 = c11665js22.f50443t;
                    String quote = JSONObject.quote(str);
                    WebView webView = webViewActivity.f26650f;
                    if (webView == null) {
                        AbstractC10379bz0.m10851d0("webView");
                        throw null;
                    }
                    webView.evaluateJavascript(AbstractC0804Lz.m4594k("(function(){ var h = window.", str2, "; if (h && typeof h.onMessage === 'function') { h.onMessage(", quote, "); } })();"), null);
                }
                return Ti2.f14964a;
        }
    }
}
