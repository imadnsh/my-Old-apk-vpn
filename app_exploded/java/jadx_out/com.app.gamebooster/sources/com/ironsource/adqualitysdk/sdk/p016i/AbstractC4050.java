package com.ironsource.adqualitysdk.sdk.p016i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Λ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4050 {
    static {
        StringFog.decrypt("rwBTNj8OJSCFFxwZCDAlM4obSCE=\n", "5nI8WGxhUFI=\n");
    }

    /* renamed from: ﻛ */
    public static void m20618(String str, String str2) {
        m20627(str, str, str2, null, null, false);
    }

    /* renamed from: ｋ */
    public static void m20619(String str, String str2) {
        m20626(str, str, str2, null, false);
    }

    /* renamed from: ﾇ */
    public static boolean m20622() {
        boolean z;
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            z = m21078.f34410;
        }
        return z;
    }

    /* renamed from: ﾒ */
    public static ISAdQualityLogLevel m20623() {
        ISAdQualityLogLevel iSAdQualityLogLevel;
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            iSAdQualityLogLevel = m21078.f34409;
        }
        return iSAdQualityLogLevel;
    }

    /* renamed from: ﾇ */
    public static void m20620(String str, String str2) {
        m20627(str, str, str2, null, null, true);
    }

    /* renamed from: ﾒ */
    public static void m20629(String str, String str2, boolean z) {
        m20627(str, str, str2, null, null, z);
    }

    /* renamed from: ﾇ */
    public static void m20621(String str, String str2, String str3, boolean z) {
        if (m20622()) {
            Log.v(m20624(str), str3);
        } else if (z && m20623().shouldPrintLog(ISAdQualityLogLevel.VERBOSE)) {
            Log.v(m20624(str2), str3);
        }
    }

    /* renamed from: ﾒ */
    public static void m20627(String str, String str2, String str3, Throwable th, AbstractC4345 abstractC4345, boolean z) {
        if (m20622()) {
            String m20624 = m20624(str);
            if (abstractC4345 != null) {
                str3 = str3 + IOUtils.LINE_SEPARATOR_UNIX + abstractC4345;
            }
            Log.e(m20624, str3, th);
            return;
        }
        if (z && m20623().shouldPrintLog(ISAdQualityLogLevel.ERROR)) {
            String m206242 = m20624(str2);
            if (abstractC4345 != null) {
                str3 = str3 + IOUtils.LINE_SEPARATOR_UNIX + abstractC4345;
            }
            Log.e(m206242, str3, th);
        }
    }

    /* renamed from: ﾒ */
    public static void m20628(String str, String str2, String str3, boolean z) {
        if (m20622()) {
            Log.i(m20624(str), str3);
        } else if (z && m20623().shouldPrintLog(ISAdQualityLogLevel.INFO)) {
            Log.i(m20624(str2), str3);
        }
    }

    /* renamed from: ﾒ */
    public static void m20625(String str, String str2) {
        m20626(str, str, str2, null, true);
    }

    /* renamed from: ﾒ */
    public static void m20626(String str, String str2, String str3, Object obj, boolean z) {
        if (obj != null) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str3, IOUtils.LINE_SEPARATOR_UNIX);
            m4816w.append(obj.toString());
            str3 = m4816w.toString();
        }
        if (m20622()) {
            Log.d(m20624(str), str3);
        } else if (z && m20623().shouldPrintLog(ISAdQualityLogLevel.DEBUG)) {
            Log.d(m20624(str2), str3);
        }
    }

    /* renamed from: ﾒ */
    public static String m20624(String str) {
        return MA2.m4662k("Cep2y9tparAj/Tnk7FdqoyzxbdyyJg==\n", "QJgZpYgGH8I=\n", str);
    }
}
