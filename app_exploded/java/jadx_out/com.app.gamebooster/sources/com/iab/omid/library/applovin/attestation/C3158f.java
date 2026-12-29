package com.iab.omid.library.applovin.attestation;

import android.webkit.WebView;
import com.iab.omid.library.applovin.internal.C3177g;
import com.iab.omid.library.applovin.messagelistener.C3182a;
import com.iab.omid.library.applovin.messagelistener.InterfaceC3183b;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3194d;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.attestation.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3158f implements InterfaceC3183b {

    /* renamed from: a */
    private final C3182a f27622a;

    private C3158f(WebView webView) {
        C3182a c3182a = new C3182a(webView, this);
        this.f27622a = c3182a;
        c3182a.m16985a();
    }

    /* renamed from: a */
    public static C3158f m16875a(WebView webView) {
        return new C3158f(webView);
    }

    @Override // com.iab.omid.library.applovin.messagelistener.InterfaceC3183b
    public String getListenerName() {
        return "omidJsAttestationListener";
    }

    @Override // com.iab.omid.library.applovin.messagelistener.InterfaceC3183b
    public void onMessageReceived(String str, JSONObject jSONObject) {
        if ("attest".equals(str)) {
            m16876a(jSONObject);
            return;
        }
        C3194d.m17067b("Unexpected method in AttestationMessageListener: " + str);
    }

    @Override // com.iab.omid.library.applovin.messagelistener.InterfaceC3183b
    public void onWebMessageListenerUnsupported() {
        C3194d.m17067b("The Attestation Webview Listener cannot be supported in this WebView version.");
    }

    /* renamed from: a */
    private void m16876a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("mechanism");
            String string2 = jSONObject.getString("version");
            Map<String, String> m17054b = C3193c.m17054b(jSONObject.getJSONObject("attestationArgs"));
            m17054b.put("version", string2);
            C3157e.m16874a(C3177g.m16946b().m16947a().getApplicationContext(), string, new C3153a(m17054b));
        } catch (Exception e) {
            C3194d.m17066a("Error processing attestation request", e);
        }
    }
}
