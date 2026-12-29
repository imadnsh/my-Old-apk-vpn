package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ⅴ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4670 extends AbstractC4639 {
    static {
        StringFog.decrypt("U0Oe\n", "PiLuyVUD4+k=\n");
        StringFog.decrypt("ycGL40FTOw==\n", "r675piAwUyo=\n");
        StringFog.decrypt("02DKSopZ\n", "tQmmPu8rEcs=\n");
    }

    /* renamed from: ﾒ */
    public static ArrayList m20966(C4740 c4740, ArrayList arrayList) {
        List list = (List) AbstractC4639.m20936(arrayList, 0, List.class);
        C4671 c4671 = (C4671) AbstractC4639.m20936(arrayList, 1, C4671.class);
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            if (AbstractC4639.m20935(arrayList, 2, C4740.class)) {
                c4740 = (C4740) AbstractC4639.m20936(arrayList, 2, C4740.class);
                if (arrayList.size() > 3) {
                    arrayList2 = AbstractC4639.m20937(arrayList, 3);
                }
            } else {
                arrayList2 = AbstractC4639.m20937(arrayList, 2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList2.add(0, list.get(i));
            C4431 c4431 = c4740.f34078;
            c4671.getClass();
            arrayList3.add(c4671.m20968(c4431, c4431.f32835, c4740, arrayList2).f33461);
            arrayList2.remove(0);
        }
        return arrayList3;
    }
}
