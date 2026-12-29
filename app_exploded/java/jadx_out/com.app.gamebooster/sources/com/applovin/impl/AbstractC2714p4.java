package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.p4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2714p4 {

    /* renamed from: a */
    private static final AtomicReference f25229a = new AtomicReference();

    /* renamed from: a */
    public static String m13697a() {
        return "iabtechlab-Applovin";
    }

    /* renamed from: b */
    public static URL m13699b() {
        try {
            return new URL("https://compliance.iabtechnologylab.com/compliance-js/omid-validation-verification-script-v1-APPLOVIN-01102024.js");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m13700c() {
        return "iabtechlab.com-omid";
    }

    /* renamed from: a */
    public static String m13698a(C2782l c2782l, Map map) {
        String str = (String) f25229a.get();
        if (StringUtils.isValidString(str)) {
            return str;
        }
        URL m13699b = m13699b();
        if (m13699b == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStream m14837a = c2782l.m14624I().m14837a(m13699b.toString(), (String) null, (List) null, false, map);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(m14837a));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    } finally {
                    }
                }
                bufferedReader.close();
                if (m14837a != null) {
                    m14837a.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            c2782l.m14635Q().m15052a("OpenMeasurementTestParameters", th);
            c2782l.m14617E().m14049a("OpenMeasurementTestParameters", "getTestValidationJavaScriptContent", th);
        }
        String sb2 = sb.toString();
        f25229a.set(sb2);
        return sb2;
    }
}
