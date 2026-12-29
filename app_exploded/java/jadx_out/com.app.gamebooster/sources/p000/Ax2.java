package p000;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Ax2 extends AbstractC0535I5 {

    /* renamed from: g */
    public WebView f711g;

    /* renamed from: h */
    public Long f712h;

    /* renamed from: i */
    public final Map f713i;

    public Ax2(String str, Map map) {
        super(str, 1);
        this.f712h = null;
        this.f713i = map;
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: c */
    public final void mo399c(Xw2 xw2, Xx2 xx2) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap((HashMap) xx2.f18151d);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (it.hasNext()) {
            unmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        m3419d(xw2, xx2, jSONObject);
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: f */
    public final void mo400f() {
        super.mo400f();
        new Handler().postDelayed(new RunnableC11517ix2(this), Math.max(4000 - (this.f712h == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f712h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f711g = null;
    }

    @Override // p000.AbstractC0535I5
    /* renamed from: i */
    public final void mo401i() {
        WebView webView = new WebView(Ez2.f3890b.f3891a);
        this.f711g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f711g.getSettings().setAllowContentAccess(false);
        this.f711g.getSettings().setAllowFileAccess(false);
        this.f711g.setWebViewClient(new C11839kw1(this, 3));
        this.f6184e = new C11825kr2(this.f711g);
        WebView webView2 = this.f711g;
        if (webView2 != null) {
            try {
                if (!TextUtils.isEmpty(null)) {
                    try {
                        webView2.evaluateJavascript(null, null);
                    } catch (IllegalStateException unused) {
                        webView2.loadUrl("javascript: null");
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        Map map = this.f713i;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
        this.f712h = Long.valueOf(System.nanoTime());
    }
}
