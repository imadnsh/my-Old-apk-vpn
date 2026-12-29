package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺓ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4802 extends AbstractC4639 {
    static {
        StringFog.decrypt("dxzGSyyMjQR2\n", "BHmoL2n+/2s=\n");
    }

    /* renamed from: ﾒ */
    public static void m21030(C4740 c4740, ArrayList arrayList) {
        boolean booleanValue;
        JSONObject jSONObject;
        String str = (String) AbstractC4639.m20936(arrayList, 0, String.class);
        String str2 = c4740.m21007() + StringFog.decrypt("MA==\n", "CpC9ibpNQG4=\n") + Integer.toHexString(str.hashCode());
        Throwable th = (Throwable) AbstractC4639.m20936(arrayList, 1, Throwable.class);
        try {
            if (arrayList.size() <= 2) {
                AbstractC4831.m21034(c4740.m21007(), str, str2, th, null, null, true, false, false);
                return;
            }
            if (AbstractC4639.m20935(arrayList, 2, JSONObject.class)) {
                JSONObject jSONObject2 = (JSONObject) AbstractC4639.m20936(arrayList, 2, JSONObject.class);
                if (arrayList.size() > 3 && AbstractC4639.m20935(arrayList, 3, Boolean.class)) {
                    r1 = ((Boolean) AbstractC4639.m20936(arrayList, 3, Boolean.class)).booleanValue();
                }
                jSONObject = jSONObject2;
                booleanValue = r1;
            } else {
                booleanValue = AbstractC4639.m20935(arrayList, 2, Boolean.class) ? ((Boolean) AbstractC4639.m20936(arrayList, 2, Boolean.class)).booleanValue() : false;
                jSONObject = null;
            }
            AbstractC4831.m21034(c4740.m21007(), str, str2, th, null, jSONObject, true, false, booleanValue);
        } catch (Throwable unused) {
        }
    }
}
