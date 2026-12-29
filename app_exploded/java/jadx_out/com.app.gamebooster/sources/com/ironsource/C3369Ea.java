package com.ironsource;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.Ea */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3369Ea {
    /* renamed from: a */
    public static Map<String, Object> m18213a(Object[][] objArr) {
        HashMap hashMap = new HashMap();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    hashMap.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
        }
        return hashMap;
    }
}
