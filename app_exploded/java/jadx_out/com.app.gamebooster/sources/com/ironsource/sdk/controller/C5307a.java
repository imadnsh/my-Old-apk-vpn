package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3331C8;
import com.ironsource.C3337Ce;
import com.ironsource.C3716Xg;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.InterfaceC5373uh;
import com.ironsource.InterfaceC5421x8;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5307a implements InterfaceC5421x8 {

    /* renamed from: d */
    private static final String f37355d = "loadWithUrl";

    /* renamed from: e */
    private static final String f37356e = "sendMessage";

    /* renamed from: f */
    public static final String f37357f = "removeAdView";

    /* renamed from: g */
    public static final String f37358g = "webviewAction";

    /* renamed from: h */
    public static final String f37359h = "handleGetViewVisibility";

    /* renamed from: i */
    private static final String f37360i = "functionName";

    /* renamed from: j */
    private static final String f37361j = "functionParams";

    /* renamed from: k */
    private static final String f37362k = "success";

    /* renamed from: l */
    private static final String f37363l = "fail";

    /* renamed from: m */
    public static final String f37364m = "errMsg";

    /* renamed from: n */
    private static final String f37365n = "%s | unsupported AdViews API";

    /* renamed from: a */
    private InterfaceC5373uh f37366a;

    /* renamed from: b */
    private C3331C8 f37367b = C3331C8.m17898a();

    /* renamed from: c */
    private Context f37368c;

    /* renamed from: com.ironsource.sdk.controller.a$a */
    public static class a {

        /* renamed from: a */
        String f37369a;

        /* renamed from: b */
        JSONObject f37370b;

        /* renamed from: c */
        String f37371c;

        /* renamed from: d */
        String f37372d;

        public /* synthetic */ a(int i) {
            this();
        }

        private a() {
        }
    }

    public C5307a(Context context) {
        this.f37368c = context;
    }

    /* renamed from: a */
    public void m23765a(InterfaceC5373uh interfaceC5373uh) {
        this.f37366a = interfaceC5373uh;
    }

    @Override // com.ironsource.InterfaceC5421x8
    /* renamed from: a */
    public void mo23768a(String str, JSONObject jSONObject) {
        if (this.f37366a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f37366a.mo24105a(str, jSONObject);
    }

    @Override // com.ironsource.InterfaceC5421x8
    /* renamed from: a */
    public void mo23767a(String str, String str2, String str3) {
        mo23768a(str, C3716Xg.m20222a(str2, str3));
    }

    /* renamed from: a */
    public void m23766a(String str, InterfaceC3405Ga interfaceC3405Ga) throws Exception {
        C5307a c5307a;
        char c;
        a m23764a = m23764a(str);
        C3337Ce c3337Ce = new C3337Ce();
        try {
            String str2 = m23764a.f37369a;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (str2.equals(f37357f)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 691453791:
                    if (str2.equals("sendMessage")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 842351363:
                    if (str2.equals("loadWithUrl")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1182065477:
                    if (str2.equals("handleGetViewVisibility")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1491535759:
                    if (str2.equals(f37358g)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                c5307a = this;
                try {
                    this.f37367b.m17904a(c5307a, m23764a.f37370b, this.f37368c, m23764a.f37371c, m23764a.f37372d);
                    return;
                } catch (Exception e) {
                    e = e;
                    C3327C4.m17884d().m17887a(e);
                    c3337Ce.m17943b("errMsg", e.getMessage());
                    String m17907c = c5307a.f37367b.m17907c(m23764a.f37370b);
                    if (!TextUtils.isEmpty(m17907c)) {
                        c3337Ce.m17943b("adViewId", m17907c);
                    }
                    interfaceC3405Ga.mo18430a(false, m23764a.f37372d, c3337Ce);
                    return;
                }
            }
            if (c == 1) {
                this.f37367b.m17909d(m23764a.f37370b, m23764a.f37371c, m23764a.f37372d);
                return;
            }
            if (c == 2) {
                this.f37367b.m17908c(m23764a.f37370b, m23764a.f37371c, m23764a.f37372d);
                return;
            }
            if (c == 3) {
                this.f37367b.m17905a(m23764a.f37370b, m23764a.f37371c, m23764a.f37372d);
                return;
            }
            if (c == 4) {
                this.f37367b.m17906b(m23764a.f37370b, m23764a.f37371c, m23764a.f37372d);
                return;
            }
            throw new IllegalArgumentException(m23764a.f37369a + " | unsupported AdViews API");
        } catch (Exception e2) {
            e = e2;
            c5307a = this;
        }
    }

    /* renamed from: a */
    private a m23764a(String str) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        a aVar = new a(0);
        aVar.f37369a = jsonObjectInit.optString("functionName");
        aVar.f37370b = jsonObjectInit.optJSONObject("functionParams");
        aVar.f37371c = jsonObjectInit.optString("success");
        aVar.f37372d = jsonObjectInit.optString("fail");
        return aVar;
    }
}
