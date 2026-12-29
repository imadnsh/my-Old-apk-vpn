package com.iab.omid.library.applovin.messagelistener;

import android.net.Uri;
import android.webkit.WebView;
import com.iab.omid.library.applovin.utils.C3194d;
import com.iab.omid.library.applovin.utils.C3197g;
import com.iab.omid.library.applovin.utils.C3199i;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC14002yA0;
import p000.C12969rr2;
import p000.Lr2;
import p000.Or2;

/* renamed from: com.iab.omid.library.applovin.messagelistener.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3182a {

    /* renamed from: c */
    private static final C3199i f27689c = new C3199i();

    /* renamed from: a */
    private final WebView f27690a;

    /* renamed from: b */
    private final InterfaceC3183b f27691b;

    /* renamed from: com.iab.omid.library.applovin.messagelistener.a$a */
    public class a implements Lr2 {
        public a() {
        }

        @Override // p000.Lr2
        public void onPostMessage(WebView webView, C12969rr2 c12969rr2, Uri uri, boolean z, AbstractC14002yA0 abstractC14002yA0) {
            C3182a.this.m16984a(c12969rr2.m33967a());
        }
    }

    public C3182a(WebView webView, InterfaceC3183b interfaceC3183b) {
        C3197g.m17078a(webView, "WebView is null");
        this.f27690a = webView;
        this.f27691b = interfaceC3183b;
    }

    /* renamed from: a */
    public void m16985a() {
        try {
            if (!Or2.m5410b("WEB_MESSAGE_LISTENER")) {
                this.f27691b.onWebMessageListenerUnsupported();
                return;
            }
            try {
                m16986b();
                f27689c.m17096a(this.f27690a, this.f27691b.getListenerName(), new HashSet(Arrays.asList("*")), new a());
            } catch (Exception e) {
                C3194d.m17066a("Error adding WebView listener", e);
                this.f27691b.onWebMessageListenerUnsupported();
            }
        } catch (NoClassDefFoundError unused) {
        }
    }

    /* renamed from: b */
    public void m16986b() {
        f27689c.m17095a(this.f27690a, this.f27691b.getListenerName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16984a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f27691b.onMessageReceived(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
        } catch (JSONException e) {
            C3194d.m17066a("Error parsing JS message", e);
        }
    }
}
