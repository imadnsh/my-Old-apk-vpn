package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ⅈ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4662 {

    /* renamed from: ｋ */
    public final C4490 f33708;

    /* renamed from: ﾇ */
    public final Handler f33709;

    /* renamed from: ﾒ */
    public C4064 f33710;

    /* renamed from: ﻏ */
    public static final String f33705 = StringFog.decrypt("WyFjvpJQ1OR6MnQ=\n", "HlcG0OYDsYo=\n");

    /* renamed from: ﺙ */
    public static final String f33704 = StringFog.decrypt("606iAvG2ApnvSQ==\n", "ii3WXYHXd+o=\n");

    /* renamed from: ﱡ */
    public static final String f33703 = StringFog.decrypt("dqbW4Hrq/sZ6oMY=\n", "F8WivwiPjbM=\n");

    /* renamed from: ﱟ */
    public static final String f33702 = StringFog.decrypt("MQOwQyAs7fQkBaA=\n", "UGDEHENeiJU=\n");

    /* renamed from: ﮐ */
    public static final String f33701 = StringFog.decrypt("mUmcmcE0pNqMT4w=\n", "+CroxrJAxag=\n");

    /* renamed from: ﮌ */
    public static final String f33700 = StringFog.decrypt("jVMUrH6rXOacVQQ=\n", "7DBg8w3fM5Y=\n");

    /* renamed from: ﮉ */
    public static final String f33699 = StringFog.decrypt("0GiHrw3loSvDZIqVDQ==\n", "sQvz8GmA0l8=\n");

    /* renamed from: ﭸ */
    public static final String f33698 = StringFog.decrypt("zN8DrvJrllnJ4wSF4H6F\n", "rbx38YEK4Dw=\n");

    /* renamed from: ﻛ */
    public final HashSet f33707 = new HashSet();

    /* renamed from: ﻐ */
    public final HashSet f33706 = new HashSet();

    public C4662(Handler handler, C4490 c4490) {
        this.f33708 = c4490;
        this.f33709 = handler;
    }

    /* renamed from: ﾒ */
    public final void m20958(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z) {
        synchronized (this.f33706) {
            try {
                String str5 = str3 + StringFog.decrypt("vA==\n", "hg2NmUNvl3A=\n") + str2;
                if (!this.f33706.contains(str5) || z || AbstractC4622.m20895().mo20907()) {
                    this.f33706.add(str5);
                    if (Math.random() * 100.0d >= m20957()) {
                        AbstractC4050.m20619(f33705, StringFog.decrypt("RhxOQ0/I6RBsEh1UXuXoC3AaTwBLzOgXdlUQAErT6RclAR1QT8n+WXYdT0Vd0uIVZg==\n", "AnU9IC66jXk=\n"));
                        return;
                    }
                    this.f33708.getClass();
                    JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                    try {
                        jsonObjectInit.put(StringFog.decrypt("IVxcXEY=\n", "RC4oPSF+U6A=\n"), str);
                        jsonObjectInit.put(StringFog.decrypt("UCE2Mns=\n", "NVNbQRzDwEo=\n"), str2);
                        jsonObjectInit.put(StringFog.decrypt("U8vrqVe/\n", "NrmIxjPayEc=\n"), str3);
                        if (!TextUtils.isEmpty(str4)) {
                            jsonObjectInit.put(StringFog.decrypt("IueIAw4=\n", "R5X7d2V8gWk=\n"), str4);
                        }
                        if (jSONObject != null) {
                            AbstractC4666.m20965(jsonObjectInit, jSONObject, false);
                        }
                    } catch (JSONException e) {
                        String str6 = C4490.f33001;
                        AbstractC4050.m20627(str6, str6, StringFog.decrypt("lmL6JCjeFsy3eeYsepsF2rxiqCY/jQTJtHU=\n", "0xCIS1r+d6g=\n"), e, null, false);
                    }
                    String decrypt = StringFog.decrypt("bI9tQfnRq3A=\n", "GP8yJIujxAI=\n");
                    Iterator it = new HashSet(this.f33707).iterator();
                    while (it.hasNext()) {
                        JSONObject mo20714 = ((InterfaceC4379) it.next()).mo20714(decrypt, jsonObjectInit);
                        if (mo20714 != null) {
                            AbstractC4666.m20965(jsonObjectInit, mo20714, false);
                        }
                    }
                    this.f33708.m20858(StringFog.decrypt("nAbVi4oc0wM=\n", "6HaK7vhuvHE=\n"), jsonObjectInit);
                }
            } finally {
            }
        }
    }

    /* renamed from: ﾒ */
    public static double m20957() {
        JSONObject jSONObject;
        if (((C4623) AbstractC4622.m20895()).f33569) {
            return 100.0d;
        }
        C4623 c4623 = (C4623) AbstractC4622.m20895();
        synchronized (c4623) {
            jSONObject = c4623.f32993;
        }
        return jSONObject.optDouble(StringFog.decrypt("e46d\n", "D+vthMoPtak=\n"), 5.0d);
    }
}
