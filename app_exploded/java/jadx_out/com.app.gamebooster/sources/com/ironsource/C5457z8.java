package com.ironsource;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.z8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5457z8 {

    /* renamed from: a */
    private InterfaceC5421x8 f38367a;

    /* renamed from: c */
    private WebView f38369c;

    /* renamed from: d */
    private String f38370d;

    /* renamed from: e */
    private String f38371e = "z8";

    /* renamed from: f */
    private String[] f38372f = {"handleGetViewVisibility"};

    /* renamed from: g */
    private final String[] f38373g = {C5383v8.f38074h, C5383v8.f38075i, C5383v8.f38073g, "handleGetViewVisibility", C5383v8.f38076j};

    /* renamed from: b */
    private C3644Tg f38368b = new C3644Tg();

    /* renamed from: com.ironsource.z8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f38374a;

        /* renamed from: b */
        final /* synthetic */ String f38375b;

        /* renamed from: c */
        final /* synthetic */ String f38376c;

        /* renamed from: d */
        final /* synthetic */ JSONObject f38377d;

        public a(String str, String str2, String str3, JSONObject jSONObject) {
            this.f38374a = str;
            this.f38375b = str2;
            this.f38376c = str3;
            this.f38377d = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!C5457z8.this.m24933b(this.f38374a)) {
                    String str = "ISNAdViewLogic | handleMessageFromController | cannot handle command: " + this.f38374a;
                    Log.e(C5457z8.this.f38371e, str);
                    C5457z8.this.m24943a(this.f38375b, str);
                    return;
                }
                if (this.f38374a.equalsIgnoreCase("handleGetViewVisibility")) {
                    C5457z8.this.m24952e(this.f38376c);
                    return;
                }
                if (!this.f38374a.equalsIgnoreCase(C5383v8.f38076j) && !this.f38374a.equalsIgnoreCase(C5383v8.f38075i)) {
                    return;
                }
                C5457z8.this.m24944a(this.f38377d.getString("params"), this.f38376c, this.f38375b);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
                String str2 = "ISNAdViewLogic | handleMessageFromController | Error while trying handle message: " + this.f38374a;
                Log.e(C5457z8.this.f38371e, str2);
                C5457z8.this.m24943a(this.f38375b, str2);
            }
        }
    }

    /* renamed from: com.ironsource.z8$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f38379a;

        /* renamed from: b */
        final /* synthetic */ String f38380b;

        public b(String str, String str2) {
            this.f38379a = str;
            this.f38380b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                IronSourceNetworkBridge.webViewEvaluateJavaScript(C5457z8.this.f38369c, this.f38379a, null);
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                Log.e(C5457z8.this.f38371e, "injectJavaScriptIntoWebView | Error while trying inject JS into external adUnit: " + this.f38380b + "Android API level: " + Build.VERSION.SDK_INT);
            }
        }
    }

    /* renamed from: d */
    private void m24935d() {
        if (this.f38367a == null || this.f38368b == null) {
            return;
        }
        m24945a(C5383v8.f38067a, m24939a());
    }

    /* renamed from: h */
    private boolean m24937h(String str) {
        for (String str2 : this.f38372f) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    private boolean m24938i(String str) {
        return str.equalsIgnoreCase(C5383v8.f38077k);
    }

    /* renamed from: e */
    public void m24951e() {
        if (this.f38367a == null || this.f38368b == null) {
            return;
        }
        m24945a(C5383v8.f38068b, m24939a());
    }

    /* renamed from: f */
    public void m24953f(String str) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.put("adViewId", this.f38370d);
            m24945a(str, jsonObjectInit);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: g */
    public void m24954g(String str) {
        this.f38370d = str;
    }

    /* renamed from: a */
    public void m24940a(WebView webView) {
        this.f38369c = webView;
    }

    /* renamed from: b */
    public void m24948b() {
        this.f38367a = null;
        this.f38368b = null;
    }

    /* renamed from: c */
    public String m24949c() {
        return this.f38370d;
    }

    /* renamed from: a */
    public void m24941a(InterfaceC5421x8 interfaceC5421x8) {
        this.f38367a = interfaceC5421x8;
    }

    /* renamed from: c */
    public void m24950c(String str) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            String optString = jsonObjectInit.optString("method");
            if (!TextUtils.isEmpty(optString) && m24937h(optString)) {
                if (optString.equalsIgnoreCase("handleGetViewVisibility")) {
                    m24947a(jsonObjectInit, (String) null, (String) null);
                    return;
                }
                return;
            }
            m24945a(jsonObjectInit.optString(C5383v8.f38088v, C5383v8.f38069c), jsonObjectInit);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            Log.e(this.f38371e, "ISNAdViewLogic | receiveMessageFromExternal | Error while trying handle message: " + str);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m24933b(String str) {
        for (String str2 : this.f38373g) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private void m24936d(String str) {
        C5032h8.f35160a.m21895d(new b(AbstractC8323vk.m35203n("javascript:try{", str, "}catch(e){console.log(\"JS exception: \" + JSON.stringify(e));}"), str));
    }

    /* renamed from: a */
    public void m24945a(String str, JSONObject jSONObject) {
        InterfaceC5421x8 interfaceC5421x8 = this.f38367a;
        if (interfaceC5421x8 != null) {
            interfaceC5421x8.mo23768a(str, jSONObject);
        }
    }

    /* renamed from: e */
    public void m24952e(String str) throws JSONException {
        JSONObject m19817a = this.f38368b.m19817a();
        m19817a.put("adViewId", this.f38370d);
        m24945a(str, m19817a);
    }

    /* renamed from: a */
    public void m24943a(String str, String str2) {
        InterfaceC5421x8 interfaceC5421x8 = this.f38367a;
        if (interfaceC5421x8 != null) {
            interfaceC5421x8.mo23767a(str, str2, this.f38370d);
        }
    }

    /* renamed from: a */
    public void m24946a(String str, JSONObject jSONObject, String str2, String str3) {
        if (this.f38367a == null) {
            C3511M8.m19033a(C3319Be.f28176t, new C3421H8().m18526a(C3597R5.f29703y, "mDelegate is null").m18527a());
        } else {
            C5032h8.f35160a.m21895d(new a(str, str3, str2, jSONObject));
        }
    }

    /* renamed from: a */
    public void m24942a(String str, int i, boolean z) {
        this.f38368b.m19818a(str, i, z);
        if (m24938i(str)) {
            m24935d();
        }
    }

    /* renamed from: a */
    public JSONObject m24939a() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit2.put(C5383v8.f38085s, this.f38368b.m19817a());
            jsonObjectInit.put(C5383v8.f38082p, jsonObjectInit2);
            jsonObjectInit.put("adViewId", m24949c());
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* renamed from: a */
    public void m24947a(JSONObject jSONObject, String str, String str2) throws JSONException {
        m24944a(m24931a(jSONObject).toString(), str, str2);
    }

    /* renamed from: a */
    public void m24944a(String str, String str2, String str3) throws JSONException {
        if (this.f38369c == null) {
            String m35202m = AbstractC8323vk.m35202m("No external adUnit attached to ISNAdView while trying to send message: ", str);
            Log.e(this.f38371e, m35202m);
            this.f38367a.mo23767a(str3, m35202m, this.f38370d);
            return;
        }
        try {
            IronSourceNetworkBridge.jsonObjectInit(str);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            str = "\"" + str + "\"";
        }
        m24936d(m24930a(str));
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put("adViewId", this.f38370d);
        m24945a(str2, jsonObjectInit);
    }

    /* renamed from: a */
    private String m24930a(String str) {
        return String.format(C5383v8.f38087u, str);
    }

    /* renamed from: a */
    private JSONObject m24931a(JSONObject jSONObject) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("id", jSONObject.getString("id"));
            jsonObjectInit.put("data", this.f38368b.m19817a());
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            Log.e(this.f38371e, "Error while trying execute method buildVisibilityMessageForAdUnit | params: " + jSONObject);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }
}
