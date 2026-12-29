package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ი */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4307 {

    /* renamed from: ﻏ */
    public final String f32466;

    /* renamed from: ﻐ */
    public final String f32467;

    /* renamed from: ﻛ */
    public final List f32468;

    /* renamed from: ｋ */
    public final JSONObject f32469;

    /* renamed from: ﾇ */
    public final ISAdQualityAdType f32470;

    /* renamed from: ﾒ */
    public final String f32471;

    static {
        StringFog.decrypt("r5YwbA==\n", "2+9ACbvY6Nk=\n");
        StringFog.decrypt("Lp5d9Iuf\n", "T/oJjfv6/RA=\n");
        StringFog.decrypt("0XyzlkhW\n", "oR3B9yUlnIs=\n");
        StringFog.decrypt("IrGTWnQvT0QmoQ==\n", "Q9LnMwJGOy0=\n");
        StringFog.decrypt("pAWi9MaWKva3Hg==\n", "0mzHg4D/RoI=\n");
        StringFog.decrypt("rFx3zbLuoc2cXGHvvvk=\n", "2zkVm9uL1r4=\n");
    }

    public C4307(JSONObject jSONObject) {
        this.f32470 = ISAdQualityAdType.UNKNOWN;
        this.f32471 = AbstractC4016.m20615(jSONObject.optString(StringFog.decrypt("wiLZ8g==\n", "tlupl7I/VDo=\n")));
        String m20615 = AbstractC4016.m20615(jSONObject.optString(StringFog.decrypt("X/h0i9zk\n", "Ppwg8qyBs5w=\n")));
        if (!TextUtils.isEmpty(m20615)) {
            this.f32470 = ISAdQualityAdType.fromInt(Integer.parseInt(m20615));
        }
        this.f32469 = jSONObject.optJSONObject(StringFog.decrypt("otc5XlWI\n", "0rZLPzj7LpY=\n"));
        String decrypt = StringFog.decrypt("hbvyBIR3MJiBqw==\n", "5NiGbfIeRPE=\n");
        List arrayList = new ArrayList();
        String str = AbstractC4666.f33714;
        JSONArray optJSONArray = jSONObject.optJSONArray(decrypt);
        this.f32468 = optJSONArray != null ? AbstractC4666.m20961(optJSONArray) : arrayList;
        this.f32467 = AbstractC4016.m20615(jSONObject.optString(StringFog.decrypt("VJbBWPWs+3ZHjQ==\n", "Iv+kL7PFlwI=\n")));
        this.f32466 = AbstractC4016.m20615(jSONObject.optString(StringFog.decrypt("+BAzg2813RrIECWhYyI=\n", "j3VR1QZQqmk=\n")));
    }
}
