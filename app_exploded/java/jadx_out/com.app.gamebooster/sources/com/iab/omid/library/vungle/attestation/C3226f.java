package com.iab.omid.library.vungle.attestation;

import android.webkit.WebView;
import com.iab.omid.library.vungle.internal.C3246g;
import com.iab.omid.library.vungle.messagelistener.C3252a;
import com.iab.omid.library.vungle.messagelistener.InterfaceC3253b;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3264d;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.attestation.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3226f implements InterfaceC3253b {

    /* renamed from: a */
    private final C3252a f27790a;

    private C3226f(WebView webView) {
        C3252a c3252a = new C3252a(webView, this);
        this.f27790a = c3252a;
        c3252a.m17301a();
    }

    /* renamed from: a */
    public static C3226f m17187a(WebView webView) {
        return new C3226f(webView);
    }

    @Override // com.iab.omid.library.vungle.messagelistener.InterfaceC3253b
    public String getListenerName() {
        return "omidJsAttestationListener";
    }

    @Override // com.iab.omid.library.vungle.messagelistener.InterfaceC3253b
    public void onMessageReceived(String str, JSONObject jSONObject) {
        if ("attest".equals(str)) {
            m17188a(jSONObject);
            return;
        }
        C3264d.m17392b("Unexpected method in AttestationMessageListener: " + str);
    }

    @Override // com.iab.omid.library.vungle.messagelistener.InterfaceC3253b
    public void onWebMessageListenerUnsupported() {
        C3264d.m17392b("The Attestation Webview Listener cannot be supported in this WebView version.");
    }

    /* renamed from: a */
    private void m17188a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("mechanism");
            String string2 = jSONObject.getString("version");
            Map<String, String> m17375b = C3263c.m17375b(jSONObject.getJSONObject("attestationArgs"));
            m17375b.put("version", string2);
            C3225e.m17186a(C3246g.m17260b().m17261a().getApplicationContext(), string, new C3221a(m17375b));
        } catch (Exception e) {
            C3264d.m17391a("Error processing attestation request", e);
        }
    }
}
