package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.C8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3331C8 implements InterfaceC5063j1 {

    /* renamed from: b */
    private static final String f28212b = "C8";

    /* renamed from: c */
    private static C3331C8 f28213c;

    /* renamed from: a */
    private final Map<String, InterfaceC3708X8> f28214a = AbstractC8432xM.m35727m();

    /* renamed from: com.ironsource.C8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3313B8 f28215a;

        /* renamed from: b */
        final /* synthetic */ Context f28216b;

        /* renamed from: c */
        final /* synthetic */ String f28217c;

        public a(C3313B8 c3313b8, Context context, String str) {
            this.f28215a = c3313b8;
            this.f28216b = context;
            this.f28217c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3331C8.this.f28214a.put(this.f28217c, new C5402w8(this.f28215a, this.f28216b));
        }
    }

    /* renamed from: b */
    private C5364u8 m17901b(JSONObject jSONObject) {
        C5364u8 c5364u8 = new C5364u8();
        try {
            return m17899a(jSONObject);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return c5364u8;
        }
    }

    /* renamed from: d */
    private boolean m17902d(JSONObject jSONObject) {
        return jSONObject.optBoolean(C5126m4.i.f35996v0);
    }

    /* renamed from: c */
    public String m17907c(JSONObject jSONObject) throws JSONException {
        return (jSONObject == null || !jSONObject.has("adViewId")) ? (jSONObject == null || !jSONObject.has("params")) ? "" : IronSourceNetworkBridge.jsonObjectInit(jSONObject.getString("params")).getString("adViewId") : jSONObject.getString("adViewId");
    }

    /* renamed from: a */
    public static synchronized C3331C8 m17898a() {
        C3331C8 c3331c8;
        synchronized (C3331C8.class) {
            try {
                if (f28213c == null) {
                    f28213c = new C3331C8();
                }
                c3331c8 = f28213c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3331c8;
    }

    /* renamed from: d */
    public void m17909d(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = IronSourceNetworkBridge.jsonObjectInit(jSONObject.getString("params")).getString("adViewId");
        if (string.isEmpty()) {
            Logger.m24169i(f28212b, "sendMessageToAd fail - adViewId is empty");
            throw new Exception("adViewId is empty");
        }
        if (!this.f28214a.containsKey(string)) {
            Logger.m24169i(f28212b, "sendMessageToAd fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        InterfaceC3708X8 interfaceC3708X8 = this.f28214a.get(string);
        if (interfaceC3708X8 != null) {
            interfaceC3708X8.mo17825c(jSONObject, str, str2);
        }
    }

    /* renamed from: a */
    private C5364u8 m17899a(JSONObject jSONObject) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.getString(C5126m4.i.f35945R));
            String obj = jsonObjectInit.get("height").toString();
            String obj2 = jsonObjectInit.get("width").toString();
            return new C5364u8(Integer.parseInt(obj2), Integer.parseInt(obj), jsonObjectInit.get("label").toString());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return new C5364u8();
        }
    }

    /* renamed from: b */
    public void m17906b(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f28214a.containsKey(string)) {
                InterfaceC3708X8 interfaceC3708X8 = this.f28214a.get(string);
                String string2 = jSONObject.getString(C5126m4.i.f36002y0);
                if (interfaceC3708X8 != null) {
                    interfaceC3708X8.mo17819a(string2, str, str2);
                    return;
                }
                return;
            }
            Logger.m24169i(f28212b, "performWebViewAction fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.m24169i(f28212b, "performWebViewAction fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    /* renamed from: c */
    public void m17908c(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f28214a.containsKey(string)) {
                InterfaceC3708X8 interfaceC3708X8 = this.f28214a.get(string);
                this.f28214a.remove(string);
                if (interfaceC3708X8 != null) {
                    interfaceC3708X8.mo17818a(str, str2);
                    return;
                }
                return;
            }
            Logger.m24169i(f28212b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.m24169i(f28212b, "removeAdView fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    /* renamed from: a */
    public void m17904a(InterfaceC5421x8 interfaceC5421x8, JSONObject jSONObject, Context context, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            C5364u8 m17901b = m17901b(jSONObject);
            if (!this.f28214a.containsKey(string)) {
                C3313B8 c3313b8 = new C3313B8(interfaceC5421x8, context, string, m17901b);
                c3313b8.m17826e(IronSourceStorageUtils.getNetworkStorageDir(context));
                c3313b8.mo17823b(jSONObject, str, str2);
                if (m17902d(jSONObject)) {
                    C5032h8.f35160a.m21895d(new a(c3313b8, context, string));
                    return;
                } else {
                    this.f28214a.put(string, c3313b8);
                    return;
                }
            }
            Logger.m24169i(f28212b, "sendMessageToAd fail - collection already contain adViewId");
            throw new Exception("collection already contain adViewId");
        }
        Logger.m24169i(f28212b, "loadWithUrl fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }

    @Override // com.ironsource.InterfaceC5063j1
    /* renamed from: a */
    public InterfaceC3708X8 mo17903a(String str) {
        if (str.isEmpty() || !this.f28214a.containsKey(str)) {
            return null;
        }
        return this.f28214a.get(str);
    }

    /* renamed from: a */
    public void m17905a(JSONObject jSONObject, String str, String str2) throws Exception {
        String string = jSONObject.getString("adViewId");
        if (!string.isEmpty()) {
            if (this.f28214a.containsKey(string)) {
                InterfaceC3708X8 interfaceC3708X8 = this.f28214a.get(string);
                if (interfaceC3708X8 != null) {
                    interfaceC3708X8.mo17820a(jSONObject, str, str2);
                    return;
                }
                return;
            }
            Logger.m24169i(f28212b, "removeAdView fail - collection does not contain adViewId");
            throw new Exception("collection does not contain adViewId");
        }
        Logger.m24169i(f28212b, "removeAdView fail - adViewId is empty");
        throw new Exception("adViewId is empty");
    }
}
