package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐧ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4333 extends AbstractC4639 {
    static {
        StringFog.decrypt("93HGWopNMbLuecRIkUc=\n", "gRS0KeMiX/E=\n");
        StringFog.decrypt("LTkC31L25pw4NRj5TQ==\n", "Slx2nj6ateg=\n");
        StringFog.decrypt("yaX03/PGjP3JpfjT/t698Muz\n", "rsCAnp+q3pg=\n");
        StringFog.decrypt("ya+Imdfl5Xv8r5u6xtr3e82i\n", "rsr8376Xlg8=\n");
        StringFog.decrypt("aNPEYFbGTXJs0PFfTMVreVLU8VNR0Q==\n", "AaCDOj+2Dh0=\n");
        StringFog.decrypt("0+oiWG4Kr3PE/AZtagqOYsXmL1A=\n", "t49BNwN63RY=\n");
    }

    /* renamed from: ﻏ */
    public static int m20730(ArrayList arrayList) {
        return AbstractC4334.m20739((String) AbstractC4639.m20936(arrayList, 0, String.class), (String) AbstractC4639.m20936(arrayList, 1, String.class));
    }

    /* renamed from: ﻐ */
    public static boolean m20731(ArrayList arrayList) {
        return AbstractC4334.m20738((String) AbstractC4639.m20936(arrayList, 0, String.class));
    }

    /* renamed from: ﻛ */
    public static String m20732(ArrayList arrayList) {
        String str = (String) AbstractC4639.m20936(arrayList, 0, String.class);
        boolean booleanValue = arrayList.size() > 2 ? ((Boolean) AbstractC4639.m20936(arrayList, 2, Boolean.class)).booleanValue() : true;
        if (arrayList.get(1) instanceof String) {
            return AbstractC4334.m20741(str, (String) AbstractC4639.m20936(arrayList, 1, String.class), booleanValue);
        }
        JSONArray jSONArray = new JSONArray((Collection) AbstractC4639.m20936(arrayList, 1, List.class));
        for (int i = 0; i < jSONArray.length(); i++) {
            String m20741 = AbstractC4334.m20741(str, jSONArray.optString(i), booleanValue);
            if (m20741 != null) {
                return m20741;
            }
        }
        return null;
    }

    /* renamed from: ｋ */
    public static ArrayList m20733(ArrayList arrayList) {
        Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
        List list = (List) AbstractC4639.m20936(arrayList, 1, List.class);
        int intValue = ((Integer) AbstractC4639.m20936(arrayList, 2, Integer.class)).intValue();
        C4220 c4220 = C4432.m20778().f32839;
        c4220.getClass();
        C4268 c4268 = new C4268();
        C4299 c4299 = new C4299();
        C4324 c4324 = c4299.f32455;
        c4324.f32510 = -1;
        c4324.f32509 = -1;
        c4324.f32508 = -1;
        c4324.f32512 = -1;
        c4299.f32454 = c4268;
        c4299.f32453 = null;
        c4324.f32516 = list;
        c4324.f32515 = intValue;
        c4324.f32518 = C4268.class;
        c4324.f32517 = null;
        C4291 c4291 = new C4291(c4299);
        c4291.f32436 = true;
        c4220.m20704(m20936, c4291, 0, (C4401) null);
        return new ArrayList(c4291.f32435);
    }

    /* renamed from: ﾇ */
    public static ArrayList m20734(ArrayList arrayList) {
        String str = (String) AbstractC4639.m20936(arrayList, 0, String.class);
        if (arrayList.get(1) instanceof String) {
            return AbstractC4334.m20737(str, (String) AbstractC4639.m20936(arrayList, 1, String.class), false);
        }
        JSONArray jSONArray = new JSONArray((Collection) AbstractC4639.m20936(arrayList, 1, List.class));
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList2.addAll(AbstractC4334.m20737(str, jSONArray.optString(i), false));
        }
        return arrayList2;
    }

    /* renamed from: ﾒ */
    public static String m20735(ArrayList arrayList) {
        return AbstractC4334.m20740((String) AbstractC4639.m20936(arrayList, 0, String.class));
    }
}
