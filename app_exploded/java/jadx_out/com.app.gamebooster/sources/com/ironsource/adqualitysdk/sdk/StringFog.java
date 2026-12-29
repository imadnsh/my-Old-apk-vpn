package com.ironsource.adqualitysdk.sdk;

import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4241;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4784;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class StringFog {

    /* renamed from: ﾒ */
    public static final ConcurrentHashMap f30518 = new ConcurrentHashMap();

    public static String decrypt(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = f30518;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(str);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap.putIfAbsent(str, concurrentHashMap2);
            if (concurrentHashMap3 != null) {
                concurrentHashMap2 = concurrentHashMap3;
            }
        }
        String str3 = (String) concurrentHashMap2.get(str2);
        if (str3 != null) {
            return str3;
        }
        String m21022 = AbstractC4784.m21022(AbstractC4241.m20708(str), AbstractC4241.m20708(str2));
        concurrentHashMap2.put(str2, m21022);
        return m21022;
    }
}
