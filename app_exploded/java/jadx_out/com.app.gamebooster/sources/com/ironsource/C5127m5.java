package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: com.ironsource.m5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5127m5 {

    /* renamed from: a */
    private static final String f36076a = "m5";

    /* renamed from: a */
    public static JSONObject m22391a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.m24169i(f36076a, "add AID");
                jsonObjectInit.put("deviceIds[AID]", SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.m24169i(f36076a, "add LAT");
                jsonObjectInit.put(C5126m4.j.f36018M, Boolean.parseBoolean(limitAdTracking));
            }
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    /* renamed from: b */
    public static JSONObject m22396b(Context context) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        m22393a(jsonObjectInit);
        m22402d(context, jsonObjectInit);
        m22401c(jsonObjectInit);
        m22397b(context, jsonObjectInit);
        m22405g(context, jsonObjectInit);
        m22403e(context, jsonObjectInit);
        m22398b(jsonObjectInit);
        m22404f(context, jsonObjectInit);
        m22400c(context, jsonObjectInit);
        m22392a(context, jsonObjectInit);
        m22406h(context, jsonObjectInit);
        return jsonObjectInit;
    }

    /* renamed from: c */
    private static void m22401c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36073y), SDKUtils.encodeString(String.valueOf(C4957dc.m21521o0().mo20255a().mo19143h())));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: d */
    private static void m22402d(Context context, JSONObject jSONObject) {
        try {
            String m22084b = C5066j4.m22084b(context);
            String m22087d = C5066j4.m22087d(context);
            if (!TextUtils.isEmpty(m22087d)) {
                jSONObject.put(SDKUtils.encodeString("rawConnectionType"), SDKUtils.encodeString(m22087d));
            }
            if (!TextUtils.isEmpty(m22084b) && !m22084b.equals("none")) {
                jSONObject.put(SDKUtils.encodeString("connectionType"), SDKUtils.encodeString(m22084b));
            }
            jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36070v), C5066j4.m22088e(context));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: e */
    private static void m22403e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36021P), C5193n5.m23105b(context).m23107a(context));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: f */
    private static void m22404f(Context context, JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            if (m22395a(C5126m4.j.f36052k0)) {
                jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36052k0), mo20255a.mo19114D(context));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: g */
    private static void m22405g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C4933c7.f34719o1), C4957dc.m21521o0().mo20255a().mo19120J(context));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: h */
    private static void m22406h(Context context, JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            if (m22395a(C5126m4.j.f36058n0)) {
                jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36058n0), mo20255a.mo19146i(context));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: c */
    private static void m22400c(Context context, JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            if (m22395a(C5126m4.j.f36054l0)) {
                jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36054l0), mo20255a.mo19115E(context));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: b */
    private static void m22397b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36030Y), C4957dc.m21521o0().mo20255a().mo19151l(context));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private static void m22394a(JSONObject jSONObject, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            jSONObject.put(str, SDKUtils.encodeString(str2));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: c */
    public static JSONObject m22399c(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        C5193n5 m23105b = C5193n5.m23105b(context);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            String m23111d = m23105b.m23111d();
            if (m23111d != null) {
                jsonObjectInit.put(SDKUtils.encodeString("deviceOEM"), SDKUtils.encodeString(m23111d));
            }
            String m23110c = m23105b.m23110c();
            if (m23110c != null) {
                jsonObjectInit.put(SDKUtils.encodeString("deviceModel"), SDKUtils.encodeString(m23110c));
            }
            String m23112e = m23105b.m23112e();
            if (m23112e != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36055m), SDKUtils.encodeString(m23112e));
            }
            String m23113f = m23105b.m23113f();
            if (m23113f != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36057n), m23113f.replaceAll("[^0-9/.]", ""));
            }
            String m23113f2 = m23105b.m23113f();
            if (m23113f2 != null) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36059o), SDKUtils.encodeString(m23113f2));
            }
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36061p), String.valueOf(m23105b.m23108a()));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36063q), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (m23105b.m23109b() != null && m23105b.m23109b().length() > 0) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36065r), SDKUtils.encodeString(m23105b.m23109b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36072x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            if (m22395a(C5126m4.j.f36050j0)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36050j0), SDKUtils.encodeString(String.valueOf(mo20255a.mo19164r(context))));
            }
            String m19839g = C3647U1.m19839g(context);
            if (!TextUtils.isEmpty(m19839g)) {
                jsonObjectInit.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(m19839g));
            }
            String valueOf = String.valueOf(mo20255a.mo19163r());
            if (!TextUtils.isEmpty(valueOf)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36016K), SDKUtils.encodeString(valueOf));
            }
            String valueOf2 = String.valueOf(mo20255a.mo19160p());
            if (!TextUtils.isEmpty(valueOf2)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36020O), SDKUtils.encodeString(valueOf2));
            }
            jsonObjectInit.put("mcc", C5047i4.m21993b(context));
            jsonObjectInit.put("mnc", C5047i4.m21994c(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36024S), C5047i4.m21997f(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36023R), SDKUtils.encodeString(C5047i4.m21998g(context)));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36027V), C3647U1.m19838f(context));
            jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36029X), C3647U1.m19835d(context));
            jsonObjectInit.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(C3647U1.m19831b(context)));
            String m19837e = C3647U1.m19837e(context);
            if (!TextUtils.isEmpty(m19837e)) {
                jsonObjectInit.put(SDKUtils.encodeString(C5126m4.j.f36036c0), SDKUtils.encodeString(m19837e));
            }
            jsonObjectInit.put(C5126m4.j.f36038d0, SDKUtils.encodeString(String.valueOf(mo20255a.mo19124a())));
            jsonObjectInit.put(C5126m4.j.f36040e0, SDKUtils.encodeString(String.valueOf(mo20255a.mo19153m())));
            String mo19118H = mo20255a.mo19118H(context);
            if (!TextUtils.isEmpty(mo19118H)) {
                jsonObjectInit.put("icc", mo19118H);
            }
            String mo19135d = mo20255a.mo19135d();
            if (!TextUtils.isEmpty(mo19135d)) {
                jsonObjectInit.put("tz", SDKUtils.encodeString(mo19135d));
            }
            jsonObjectInit.put("uxt", IronSourceStorageUtils.isUxt());
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    /* renamed from: a */
    private static boolean m22395a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }

    /* renamed from: a */
    private static void m22393a(JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            m22394a(jSONObject, C5126m4.j.f36013H, String.valueOf(mo20255a.mo19149k()));
            m22394a(jSONObject, C5126m4.j.f36014I, String.valueOf(mo20255a.mo19132c()));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: b */
    private static void m22398b(JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            if (m22395a(C5126m4.j.f36048i0)) {
                jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36048i0), mo20255a.mo19148j());
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private static void m22392a(Context context, JSONObject jSONObject) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        try {
            if (m22395a(C5126m4.j.f36056m0)) {
                jSONObject.put(SDKUtils.encodeString(C5126m4.j.f36056m0), mo20255a.mo19140f(context));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}
