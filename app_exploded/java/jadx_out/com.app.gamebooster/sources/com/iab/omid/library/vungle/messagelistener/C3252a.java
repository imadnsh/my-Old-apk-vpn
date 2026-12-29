package com.iab.omid.library.vungle.messagelistener;

import android.net.Uri;
import android.webkit.WebView;
import com.iab.omid.library.vungle.utils.C3264d;
import com.iab.omid.library.vungle.utils.C3267g;
import com.iab.omid.library.vungle.utils.C3269i;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC14002yA0;
import p000.C12969rr2;
import p000.Lr2;
import p000.Or2;

/* renamed from: com.iab.omid.library.vungle.messagelistener.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3252a {

    /* renamed from: c */
    private static final C3269i f27857c = new C3269i();

    /* renamed from: a */
    private final WebView f27858a;

    /* renamed from: b */
    private final InterfaceC3253b f27859b;

    /* renamed from: com.iab.omid.library.vungle.messagelistener.a$a */
    public class a implements Lr2 {
        public a() {
        }

        @Override // p000.Lr2
        public void onPostMessage(WebView webView, C12969rr2 c12969rr2, Uri uri, boolean z, AbstractC14002yA0 abstractC14002yA0) {
            C3252a.this.m17300a(c12969rr2.m33967a());
        }
    }

    public C3252a(WebView webView, InterfaceC3253b interfaceC3253b) {
        C3267g.m17403a(webView, "WebView is null");
        this.f27858a = webView;
        this.f27859b = interfaceC3253b;
    }

    /* renamed from: a */
    public void m17301a() {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER")) {
                this.f27859b.onWebMessageListenerUnsupported();
                return;
            }
            try {
                m17302b();
                f27857c.m17421a(this.f27858a, this.f27859b.getListenerName(), new HashSet(Arrays.asList("*")), new a());
            } catch (Exception e) {
                C3264d.m17391a("Error adding WebView listener", e);
                this.f27859b.onWebMessageListenerUnsupported();
            }
        } catch (NoClassDefFoundError unused) {
        }
    }

    /* renamed from: b */
    public void m17302b() {
        f27857c.m17420a(this.f27858a, this.f27859b.getListenerName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17300a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f27859b.onMessageReceived(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
        } catch (JSONException e) {
            C3264d.m17391a("Error parsing JS message", e);
        }
    }
}
