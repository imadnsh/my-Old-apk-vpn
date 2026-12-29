package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ῑ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC4639 {
    /* renamed from: ﾇ */
    public static boolean m20935(List list, int i, Class cls) {
        Object obj = list.get(i);
        return obj == null || cls.isAssignableFrom(obj.getClass());
    }

    /* renamed from: ﾒ */
    public static Object m20936(List list, int i, Class cls) {
        Object obj = list.get(i);
        if (obj == null || cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        throw new ClassCastException(StringFog.decrypt("seAo/pv7rdyT8jKw\n", "8oFGkPSPjb8=\n") + obj.getClass().getName() + StringFog.decrypt("MHh/9w==\n", "EAwQ15fEZlI=\n") + cls.getName());
    }

    /* renamed from: ﾒ */
    public static List m20937(List list, int i) {
        return (list.size() <= i || !m20935(list, i, List.class)) ? new ArrayList() : (List) m20936(list, i, List.class);
    }
}
