package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3862m extends AbstractC4639 {
    static {
        StringFog.decrypt("/JnmAGDruyTxheIDeOs=\n", "n+uDYRSO6VE=\n");
        StringFog.decrypt("/tU1SrVgJsPi9DN3vkwj\n", "jKBbBdstR6o=\n");
        StringFog.decrypt("AaxespuHi7gYrXmupoynvQ==\n", "ccMtxtTpxtk=\n");
        StringFog.decrypt("S5/h413OcVZClfbYd+Z8XlWk+uV8ynk=\n", "O/CSlxmrHTc=\n");
        StringFog.decrypt("S4Wpz3oJ8O9XlaT0ezjL6UuVpuQ=\n", "OfDHgBRKn4E=\n");
        StringFog.decrypt("Sgiv3Rp+9plUCbnKIX/HolIVucgx\n", "OmfcqVUQtfY=\n");
        StringFog.decrypt("oQZLWHpsHZ+oDFxjUEoekL8MW1hReyWWowxZSA==\n", "0Wk4LD4Jcf4=\n");
    }

    /* renamed from: ﾒ */
    public static AbstractRunnableC4637 m20524(C4740 c4740, C4431 c4431, ArrayList arrayList) {
        if (AbstractC4639.m20935(arrayList, 0, AbstractRunnableC4637.class)) {
            return (AbstractRunnableC4637) AbstractC4639.m20936(arrayList, 0, AbstractRunnableC4637.class);
        }
        return new C3859l(arrayList.size() > 2 ? AbstractC4639.m20937(arrayList, 2) : AbstractC4639.m20937(arrayList, 1), (C4671) AbstractC4639.m20936(arrayList, 0, C4671.class), c4431, c4740);
    }

    /* renamed from: ﾒ */
    public static long m20523(ArrayList arrayList) {
        int intValue;
        if (arrayList.size() > 1 && AbstractC4639.m20935(arrayList, 1, Integer.class)) {
            intValue = ((Integer) AbstractC4639.m20936(arrayList, 1, Integer.class)).intValue();
        } else {
            if (arrayList.size() <= 2) {
                return 0L;
            }
            intValue = ((Integer) AbstractC4639.m20936(arrayList, 2, Integer.class)).intValue();
        }
        return intValue;
    }
}
