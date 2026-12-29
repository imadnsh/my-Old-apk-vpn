package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﻤ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC4831 {

    /* renamed from: ﾒ */
    public static WeakReference f34334;

    /* renamed from: ﾒ */
    public static void m21035(String str, String str2, Throwable th, boolean z) {
        try {
            m21036(str, str2, th, z, false, false);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾒ */
    public static void m21036(String str, String str2, Throwable th, boolean z, boolean z2, boolean z3) {
        try {
            if (z) {
                AbstractC4050.m20629(str, str2, z3);
                if (th != null) {
                    AbstractC4050.m20627(str, str, StringFog.decrypt("Y9UFEVAumqc=\n", "J7BxcDlC6Z0=\n"), th, null, z3);
                }
            } else {
                AbstractC4050.m20627(str, str, str2, th, null, z3);
            }
            m21034(str, str2, StringFog.decrypt("PKieneG7cWAD4A==\n", "aNr//oTZEAM=\n") + str, th, null, null, false, z2, z3);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾒ */
    public static void m21034(String str, String str2, String str3, Throwable th, AbstractC4345 abstractC4345, JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        String str4;
        String stackTraceString;
        if (z) {
            try {
                String str5 = str3 + StringFog.decrypt("WA==\n", "Ylt8TdxrO5U=\n") + str;
                AbstractC4050.m20627(str, str, str2 + StringFog.decrypt("YjFX1xpRJA==\n", "Qhk0uH40BL0=\n") + str5 + StringFog.decrypt("7A==\n", "xZ9TzQ1u7Rs=\n"), th, abstractC4345, z3);
                str4 = str5;
            } catch (Throwable unused) {
                return;
            }
        } else {
            str4 = str3;
        }
        C4662 c4662 = (C4662) f34334.get();
        if (c4662 != null) {
            if (abstractC4345 != null) {
                stackTraceString = abstractC4345.toString();
            } else if (th instanceof AbstractC4345) {
                stackTraceString = th.toString();
            } else {
                stackTraceString = Log.getStackTraceString(th);
            }
            c4662.m20958(str, str2, str4, stackTraceString, jSONObject, z2);
        }
    }

    /* renamed from: ﾒ */
    public static void m21033(String str, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            String str5 = str3 + StringFog.decrypt("yA==\n", "8jM9Q5QJ+cI=\n") + str;
            AbstractC4050.m20629(str, StringFog.decrypt("CS9PocKKPOw4NR0=\n", "TF09zrCqS4U=\n") + str5 + StringFog.decrypt("iXeNEwj/J9Tdd4wJQw==\n", "qR7jZ22YVbU=\n"), false);
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(str4 != null ? IOUtils.LINE_SEPARATOR_UNIX.concat(str4) : "");
            AbstractC4050.m20629(str, sb.toString(), false);
            C4662 c4662 = (C4662) f34334.get();
            if (c4662 != null) {
                c4662.m20958(str, str2, str5, str4, null, false);
            }
        } catch (Throwable unused) {
        }
    }
}
