package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ῐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4644 extends AbstractC4639 {
    static {
        StringFog.decrypt("CGbxBFnMBYQL\n", "bwOFSTy4bes=\n");
        StringFog.decrypt("wQgPsds/fnHCHg==\n", "pm17/L5LFh4=\n");
        StringFog.decrypt("NJccO4jGSfwjjRY+uMZi2yKMFT6Z0Q==\n", "V+V5WvyjBJk=\n");
    }

    /* renamed from: ﾇ */
    public static ArrayList m20946(ArrayList arrayList) {
        C4647 c4647 = (C4647) AbstractC4639.m20936(arrayList, 1, C4647.class);
        return arrayList.get(0) instanceof Class ? AbstractC4646.m20949((Class) AbstractC4639.m20936(arrayList, 0, Class.class), c4647) : AbstractC4646.m20949(AbstractC4639.m20936(arrayList, 0, Object.class).getClass(), c4647);
    }

    /* renamed from: ﾒ */
    public static Method m20948(ArrayList arrayList) {
        C4647 c4647 = (C4647) AbstractC4639.m20936(arrayList, 1, C4647.class);
        if (arrayList.get(0) instanceof Class) {
            ArrayList m20949 = AbstractC4646.m20949((Class) AbstractC4639.m20936(arrayList, 0, Class.class), c4647);
            if (m20949.isEmpty()) {
                return null;
            }
            return (Method) m20949.get(0);
        }
        ArrayList m209492 = AbstractC4646.m20949(AbstractC4639.m20936(arrayList, 0, Object.class).getClass(), c4647);
        if (m209492.isEmpty()) {
            return null;
        }
        return (Method) m209492.get(0);
    }

    /* renamed from: ﾒ */
    public static C4660 m20947() {
        return new C4660();
    }
}
