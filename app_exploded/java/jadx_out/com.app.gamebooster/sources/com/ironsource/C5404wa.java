package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.wa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5404wa {

    /* renamed from: b */
    private static final String f38161b = "wa";

    /* renamed from: c */
    private static final String f38162c = "supersonic_shared_preferen";

    /* renamed from: d */
    private static final String f38163d = "version";

    /* renamed from: e */
    private static final String f38164e = "back_button_state";

    /* renamed from: f */
    private static final String f38165f = "search_keys";

    /* renamed from: g */
    private static final String f38166g = "^\\d+_\\d+$";

    /* renamed from: h */
    private static C5404wa f38167h;

    /* renamed from: a */
    private SharedPreferences f38168a;

    private C5404wa(Context context) {
        this.f38168a = context.getSharedPreferences("supersonic_shared_preferen", 0);
    }

    /* renamed from: a */
    public static synchronized C5404wa m24575a(Context context) {
        C5404wa c5404wa;
        synchronized (C5404wa.class) {
            try {
                if (f38167h == null) {
                    f38167h = new C5404wa(context);
                }
                c5404wa = f38167h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5404wa;
    }

    /* renamed from: e */
    public static synchronized C5404wa m24577e() {
        C5404wa c5404wa;
        synchronized (C5404wa.class) {
            c5404wa = f38167h;
        }
        return c5404wa;
    }

    /* renamed from: b */
    public C3385F8.a m24582b() {
        int parseInt = Integer.parseInt(this.f38168a.getString(f38164e, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION));
        return parseInt == 0 ? C3385F8.a.None : parseInt == 1 ? C3385F8.a.Device : parseInt == 2 ? C3385F8.a.Controller : C3385F8.a.Controller;
    }

    /* renamed from: c */
    public void m24584c(String str) {
        SharedPreferences.Editor edit = this.f38168a.edit();
        edit.putString(f38164e, str);
        edit.apply();
    }

    /* renamed from: d */
    public List<String> m24585d() {
        String string = this.f38168a.getString(f38165f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            C3337Ce c3337Ce = new C3337Ce(string);
            if (c3337Ce.m17941a(C5126m4.i.f35948U)) {
                try {
                    arrayList.addAll(c3337Ce.m17938a((JSONArray) c3337Ce.m17942b(C5126m4.i.f35948U)));
                    return arrayList;
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public void m24587e(String str) {
        SharedPreferences.Editor edit = this.f38168a.edit();
        edit.putString(f38165f, str);
        edit.apply();
    }

    /* renamed from: a */
    public void m24580a(String str, String str2) {
        SharedPreferences.Editor edit = this.f38168a.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* renamed from: c */
    public String m24583c() {
        return this.f38168a.getString("version", C5266r2.f37148f);
    }

    /* renamed from: a */
    public String m24578a(String str) {
        String string = this.f38168a.getString(str, null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    /* renamed from: b */
    private boolean m24576b(String str) {
        return str.matches(f38166g);
    }

    /* renamed from: a */
    public boolean m24581a(String str, String str2, String str3) {
        String string = this.f38168a.getString("ssaUserData", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(string);
            if (jsonObjectInit.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject = jsonObjectInit.getJSONObject(str2);
            if (jSONObject.isNull(str3)) {
                return false;
            }
            jSONObject.getJSONObject(str3).put("timestamp", str);
            SharedPreferences.Editor edit = this.f38168a.edit();
            edit.putString("ssaUserData", jsonObjectInit.toString());
            edit.apply();
            return true;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }

    /* renamed from: d */
    public void m24586d(String str) {
        if (m24583c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor edit = this.f38168a.edit();
        edit.putString("version", str);
        edit.apply();
    }

    /* renamed from: a */
    public ArrayList<String> m24579a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f38168a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor edit = this.f38168a.edit();
        for (String str : strArr) {
            if (m24576b(str)) {
                arrayList.add(str);
                edit.remove(str);
            }
        }
        edit.apply();
        return arrayList;
    }
}
