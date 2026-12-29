package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ϝ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4074 {

    /* renamed from: ﾒ */
    public static final Set f31731;

    static {
        StringFog.decrypt("o8+GoYDnoYmdyZuRiw==\n", "wqv3/umJyP0=\n");
        StringFog.decrypt("hnrIRDY4AJyAcsNZNj8KhJZ1\n", "8xusN2lLZe8=\n");
        StringFog.decrypt("/d8eDya1PRTm3S8JOrkWO/fXHgY9tw==\n", "lLhwYFTQYmQ=\n");
        f31731 = Collections.unmodifiableSet(new HashSet(Arrays.asList(StringFog.decrypt("yo0STz3KZEb0iw9/Ng==\n", "q+ljEFSkDTI=\n"), StringFog.decrypt("mBhZysFekPueEFLXwVma44gX\n", "7Xk9uZ4t9Yg=\n"))));
    }

    /* renamed from: ﾒ */
    public static boolean m20646(AbstractMap abstractMap, String str) {
        if (abstractMap.containsKey(str)) {
            return false;
        }
        int size = abstractMap.size();
        Iterator it = f31731.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (abstractMap.containsKey((String) it.next())) {
                i++;
            }
        }
        return size >= i + 5;
    }
}
