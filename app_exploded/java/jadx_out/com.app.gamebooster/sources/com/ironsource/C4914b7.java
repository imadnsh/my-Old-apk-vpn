package com.ironsource;

import android.util.Base64;
import com.adjust.sdk.Constants;
import com.ironsource.mediationsdk.logger.IronLog;

/* renamed from: com.ironsource.b7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4914b7 {
    /* renamed from: a */
    public static String m21196a(String str) {
        try {
            return new String(Base64.decode(str, 0), Constants.ENCODING);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }

    /* renamed from: b */
    public static String m21197b(String str) {
        return Base64.encodeToString(str.getBytes(), 10);
    }
}
