package p000;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: kx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11843kx2 extends AbstractC0535I5 {

    /* renamed from: g */
    public WebView f51280g;

    /* renamed from: h */
    public Long f51281h;

    /* renamed from: i */
    public final Map f51282i;

    public C11843kx2(String str, Map map) {
        super(str, 0);
        this.f51281h = null;
        this.f51282i = map;
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: a */
    public final void mo3417a(Ww2 ww2, C0333F5 c0333f5) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap(c0333f5.f3969d);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            unmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        m3418b(ww2, c0333f5, jSONObject);
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: f */
    public final void mo400f() {
        super.mo400f();
        new Handler().postDelayed(new RunnableC11517ix2(this), Math.max(4000 - (this.f51281h == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f51281h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f51280g = null;
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: i */
    public final void mo401i() {
        WebView webView = new WebView(C11034fz2.f45324b.f45325a);
        this.f51280g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f51280g.getSettings().setAllowContentAccess(false);
        this.f51280g.getSettings().setAllowFileAccess(false);
        this.f51280g.setWebViewClient(new C11839kw1(this, 2));
        this.f6184e = new C11825kr2(this.f51280g);
        WebView webView2 = this.f51280g;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            try {
                webView2.evaluateJavascript(null, null);
            } catch (IllegalStateException unused) {
                webView2.loadUrl("javascript: null");
            }
        }
        Map map = this.f51282i;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        this.f51281h = Long.valueOf(System.nanoTime());
    }
}
