package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ἵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4631 {
    /* renamed from: ﾒ */
    public static String m20924(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            if (!z) {
                sb.append(StringFog.decrypt("t9M=\n", "m/NdpebgMCk=\n"));
            }
            if (obj instanceof String) {
                sb.append(StringFog.decrypt("jA==\n", "ro/wrOpOyXk=\n"));
                sb.append(obj);
                sb.append(StringFog.decrypt("/w==\n", "3ZxNMNzhDAQ=\n"));
            } else {
                sb.append(obj);
            }
            i++;
            z = false;
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass();
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    /* renamed from: ﾇ */
    public final C4574 m20925(C4431 c4431, C4740 c4740) {
        C4574 mo20495 = mo20495(c4431, c4740);
        if (mo20495 != null) {
            Object obj = mo20495.f33461;
            if (obj instanceof AbstractC4631) {
                return ((AbstractC4631) obj).m20925(c4431, c4740);
            }
        }
        return mo20495;
    }

    /* renamed from: ﾒ */
    public abstract C4574 mo20495(C4431 c4431, C4740 c4740);
}
