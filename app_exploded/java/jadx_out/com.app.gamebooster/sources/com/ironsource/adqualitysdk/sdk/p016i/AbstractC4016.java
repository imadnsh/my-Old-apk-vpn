package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC4016 {

    /* renamed from: ﾒ */
    public static final HashMap f31483 = new HashMap();

    /* renamed from: ﾒ */
    public static String m20615(String str) {
        HashMap hashMap = f31483;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        hashMap.put(str, str);
        return str;
    }
}
