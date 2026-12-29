package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5605c;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

/* renamed from: com.ironsource.fg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5002fg {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41167f);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public final void m21752a(Context context, String str, JSONObject jSONObject, String str2, String str3, Boolean bool, boolean z) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(jSONObject, "initResponse");
        AbstractC10379bz0.m10865q(str2, "sdkVersion");
        AbstractC10379bz0.m10865q(str3, "testSuiteControllerUrl");
        C5204ng c5204ng = C5204ng.f36792a;
        m21751a(context, m21749a(str, str2, c5204ng.m23184c(context), c5204ng.m23170a(context), c5204ng.m23181b(context), bool, jSONObject, z, c5204ng.m23182b(), c5204ng.m23185c(), m21750a()));
        Intent intent = new Intent(context, (Class<?>) TestSuiteActivity.class);
        intent.setFlags(805306368);
        intent.putExtra("controllerUrl", str3);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    /* renamed from: b */
    public final String m21753b(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return m21748a(context).getString("dataString", "");
    }

    /* renamed from: a */
    private final JSONObject m21750a() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (Map.Entry<String, List<String>> entry : C5204ng.f36792a.m23186d().entrySet()) {
            jsonObjectInit.putOpt(entry.getKey(), new JSONArray((Collection) entry.getValue()));
        }
        return jsonObjectInit;
    }

    /* renamed from: a */
    private final String m21749a(String str, String str2, String str3, String str4, String str5, Boolean bool, JSONObject jSONObject, boolean z, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        String jSONObject5 = new JSONObject(AbstractC10949fW0.m29437j0(new Pair(C5199nb.f36730o, C5126m4.f35738d), new Pair("appKey", str), new Pair("sdkVersion", str2), new Pair("bundleId", str3), new Pair("appName", str4), new Pair("appVersion", str5), new Pair("initResponse", jSONObject), new Pair("isRvManual", Boolean.valueOf(z)), new Pair("generalProperties", jSONObject2), new Pair("adaptersVersion", jSONObject3), new Pair(C5605c.f39624d, jSONObject4), new Pair("gdprConsent", bool))).toString();
        AbstractC10379bz0.m10864p(jSONObject5, "toString(...)");
        return jSONObject5;
    }

    /* renamed from: a */
    private final SharedPreferences m21748a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.unity3d.ad-mediation.testSuite", 0);
        AbstractC10379bz0.m10864p(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /* renamed from: a */
    private final void m21751a(Context context, String str) {
        SharedPreferences.Editor edit = m21748a(context).edit();
        AbstractC10379bz0.m10864p(edit, "edit(...)");
        edit.putString("dataString", str);
        edit.apply();
    }
}
