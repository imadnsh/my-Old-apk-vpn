package com.ironsource.sdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Environment;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.adapty.internal.utils.HashingHelper;
import com.adjust.sdk.Constants;
import com.ironsource.C3327C4;
import com.ironsource.C3337Ce;
import com.ironsource.C3385F8;
import com.ironsource.C3565P8;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.C5341t4;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.ControllerActivity;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.ironsourceads.internal.services.InlineStoreActivity;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SDKUtils {

    /* renamed from: a */
    private static final String f37782a = "SDKUtils";

    /* renamed from: b */
    private static String f37783b = null;

    /* renamed from: c */
    private static String f37784c = null;

    /* renamed from: d */
    private static String f37785d = null;

    /* renamed from: e */
    private static String f37786e = null;

    /* renamed from: f */
    private static int f37787f = 0;

    /* renamed from: g */
    private static String f37788g = null;

    /* renamed from: h */
    private static Map<String, String> f37789h = null;

    /* renamed from: i */
    private static String f37790i = "";

    /* renamed from: j */
    private static final AtomicInteger f37791j = new AtomicInteger(1);

    /* renamed from: com.ironsource.sdk.utils.SDKUtils$a */
    public class DialogInterfaceOnClickListenerC5331a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: a */
    private static int m24175a() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = f37791j;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    public static int convertDpToPx(int i) {
        return (int) TypedValue.applyDimension(0, i, Resources.getSystem().getDisplayMetrics());
    }

    public static int convertPxToDp(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    public static boolean copyFileFromBundleToStorage(Context context, C3565P8 c3565p8) {
        int i;
        byte[] m24237a = C5341t4.m24237a(context, c3565p8.getName());
        if (m24237a == null || m24237a.length == 0) {
            return false;
        }
        try {
            i = IronSourceStorageUtils.saveFile(m24237a, c3565p8.getPath());
        } catch (Exception e) {
            IronLog.INTERNAL.error("exception: " + e.getMessage());
            i = 0;
        }
        if (i != 0) {
            return true;
        }
        IronLog.INTERNAL.verbose("failed to read bytes for " + c3565p8.getName());
        return false;
    }

    public static String decodeString(String str) {
        try {
            return URLDecoder.decode(str, Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            C3327C4.m17884d().m17887a(e);
            Logger.m24165d(f37782a, "Failed decoding string " + e.getMessage());
            return "";
        }
    }

    public static int dpToPx(long j) {
        return (int) ((j * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static String encodeString(String str) {
        try {
            return URLEncoder.encode(str, Constants.ENCODING).replace("+", "%20");
        } catch (UnsupportedEncodingException e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] encrypt(java.lang.String r3) {
        /*
            r0 = 0
            java.lang.String r1 = "SHA-1"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.io.UnsupportedEncodingException -> L18 java.security.NoSuchAlgorithmException -> L1b
            r1.reset()     // Catch: java.io.UnsupportedEncodingException -> L14 java.security.NoSuchAlgorithmException -> L16
            java.lang.String r2 = "UTF-8"
            byte[] r3 = r3.getBytes(r2)     // Catch: java.io.UnsupportedEncodingException -> L14 java.security.NoSuchAlgorithmException -> L16
            r1.update(r3)     // Catch: java.io.UnsupportedEncodingException -> L14 java.security.NoSuchAlgorithmException -> L16
            goto L3f
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            goto L2f
        L18:
            r3 = move-exception
            r1 = r0
            goto L1e
        L1b:
            r3 = move-exception
            r1 = r0
            goto L2f
        L1e:
            com.ironsource.C4 r2 = com.ironsource.C3327C4.m17884d()
            r2.m17887a(r3)
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r3 = r3.toString()
            r2.error(r3)
            goto L3f
        L2f:
            com.ironsource.C4 r2 = com.ironsource.C3327C4.m17884d()
            r2.m17887a(r3)
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r3 = r3.toString()
            r2.error(r3)
        L3f:
            if (r1 == 0) goto L46
            byte[] r3 = r1.digest()
            return r3
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.utils.SDKUtils.encrypt(java.lang.String):byte[]");
    }

    public static String fetchDemandSourceId(C3337Ce c3337Ce) {
        return fetchDemandSourceId(c3337Ce.m17939a());
    }

    public static String flatMapToJsonAsString(Map<String, String> map) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                try {
                    jsonObjectInit.putOpt(next.getKey(), encodeString(next.getValue()));
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    Logger.m24169i(f37782a, "flatMapToJsonAsStringfailed " + e.toString());
                }
                it.remove();
            }
        }
        return jsonObjectInit.toString();
    }

    public static int generateViewId() {
        return View.generateViewId();
    }

    public static int getActivityUIFlags(boolean z) {
        return z ? 5894 : 1798;
    }

    public static String getAdvertiserId() {
        return f37783b;
    }

    public static String getControllerConfig() {
        return f37788g;
    }

    public static JSONObject getControllerConfigAsJSONObject() {
        try {
            return IronSourceNetworkBridge.jsonObjectInit(getControllerConfig());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    public static String getControllerUrl() {
        return !TextUtils.isEmpty(f37786e) ? f37786e : !TextUtils.isEmpty(f37785d) ? f37785d : "";
    }

    public static int getDebugMode() {
        return f37787f;
    }

    public static String getFileName(String str) {
        try {
            return URLEncoder.encode(str.split(File.separator)[r1.length - 1].split("\\?")[0], Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return null;
        }
    }

    public static Map<String, String> getInitSDKParams() {
        return f37789h;
    }

    public static String getLimitAdTracking() {
        return f37784c;
    }

    public static String getMD5(String str) {
        try {
            String bigInteger = new BigInteger(1, MessageDigest.getInstance(HashingHelper.MD5).digest(str.getBytes())).toString(16);
            while (bigInteger.length() < 32) {
                bigInteger = "0" + bigInteger;
            }
            return bigInteger;
        } catch (NoSuchAlgorithmException e) {
            C3327C4.m17884d().m17887a(e);
            throw new RuntimeException(e);
        }
    }

    public static int getMinOSVersionSupport() {
        return getControllerConfigAsJSONObject().optInt(C5126m4.d.f35820b);
    }

    public static JSONObject getNetworkConfiguration() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            return getControllerConfigAsJSONObject().getJSONObject(C5126m4.a.f35761b);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    public static JSONObject getNetworkFeatureConfiguration() {
        JSONObject optJSONObject;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            optJSONObject = getNetworkConfiguration().optJSONObject(C5126m4.a.f35781v);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return optJSONObject != null ? optJSONObject : jsonObjectInit;
    }

    public static JSONObject getOrientation(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(C5126m4.i.f35979n, translateOrientation(mo20255a.mo19111A(context)));
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    public static C3385F8.e getProductType(String str) {
        C3385F8.e eVar = C3385F8.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C3385F8.e eVar2 = C3385F8.e.Interstitial;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        return null;
    }

    public static String getSDKVersion() {
        return "9.8.0";
    }

    public static String getTesterParameters() {
        return f37790i;
    }

    public static String getValueFromJsonObject(String str, String str2) {
        try {
            return IronSourceNetworkBridge.jsonObjectInit(str).getString(str2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    public static boolean isApplicationVisible(Context context) {
        String packageName = context.getPackageName();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equalsIgnoreCase(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static boolean isExternalStorageAvailable() {
        try {
            String externalStorageState = Environment.getExternalStorageState();
            if ("mounted".equals(externalStorageState)) {
                return true;
            }
            return "mounted_ro".equals(externalStorageState);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return false;
        }
    }

    public static boolean isIronSourceActivity(Activity activity) {
        return (activity instanceof ControllerActivity) || (activity instanceof OpenUrlActivity) || (activity instanceof InlineStoreActivity);
    }

    public static void loadGoogleAdvertiserInfo(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        String mo19119I = mo20255a.mo19119I(context);
        String mo19134c = mo20255a.mo19134c(context);
        if (!TextUtils.isEmpty(mo19119I)) {
            f37783b = mo19119I;
        }
        if (TextUtils.isEmpty(mo19134c)) {
            return;
        }
        f37784c = mo19134c;
    }

    public static Map<String, String> mergeHashMaps(Map<String, String>[] mapArr) {
        HashMap hashMap = new HashMap();
        if (mapArr != null) {
            for (Map<String, String> map : mapArr) {
                if (map != null) {
                    hashMap.putAll(map);
                }
            }
        }
        return hashMap;
    }

    public static JSONObject mergeJSONObjects(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
        }
        if (jSONObject2 != null) {
            jSONArray = jSONObject2.names();
        }
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                jsonObjectInit.putOpt(string, jSONObject2.opt(string));
            }
        }
        return jsonObjectInit;
    }

    public static int pxToDp(long j) {
        return (int) ((j / Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static String requireNonEmptyOrNull(String str, String str2) {
        if (str != null) {
            return str;
        }
        throw new NullPointerException(str2);
    }

    public static <T> T requireNonNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static void setControllerConfig(String str) {
        f37788g = str;
        C4957dc.m21509f0().mo20158A().mo18116a(getControllerConfigAsJSONObject());
    }

    public static void setControllerUrl(String str) {
        f37785d = str;
    }

    public static void setCustomControllerUrl(String str) {
        f37786e = str;
    }

    public static void setDebugMode(int i) {
        f37787f = i;
    }

    public static void setInitSDKParams(Map<String, String> map) {
        f37789h = map;
    }

    public static void setTesterParameters(String str) {
        f37790i = str;
    }

    public static void showNoInternetDialog(Context context) {
        new AlertDialog.Builder(context).setMessage("No Internet Connection").setPositiveButton("Ok", new DialogInterfaceOnClickListenerC5331a()).show();
    }

    public static String translateDeviceOrientation(int i) {
        return i != 1 ? i != 2 ? "none" : C5126m4.i.f35922F : C5126m4.i.f35924G;
    }

    public static String translateOrientation(int i) {
        return i != 1 ? i != 2 ? "none" : C5126m4.i.f35922F : C5126m4.i.f35924G;
    }

    public static String translateRequestedOrientation(int i) {
        if (i == 0) {
            return C5126m4.i.f35922F;
        }
        if (i == 1) {
            return C5126m4.i.f35924G;
        }
        if (i == 11) {
            return C5126m4.i.f35922F;
        }
        if (i == 12) {
            return C5126m4.i.f35924G;
        }
        switch (i) {
            case 6:
            case 8:
                return C5126m4.i.f35922F;
            case 7:
            case 9:
                return C5126m4.i.f35924G;
            default:
                return "none";
        }
    }

    public static void updateControllerConfig(String str, JSONObject jSONObject) {
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(f37788g);
            jsonObjectInit.put(str, jSONObject);
            f37788g = jsonObjectInit.toString();
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            Logger.m24169i(f37782a, "Unable to update controllerConfigs: " + e.toString());
        }
    }

    public static String fetchDemandSourceId(JSONObject jSONObject) {
        String optString = jSONObject.optString("demandSourceId");
        return !TextUtils.isEmpty(optString) ? optString : jSONObject.optString("demandSourceName");
    }
}
