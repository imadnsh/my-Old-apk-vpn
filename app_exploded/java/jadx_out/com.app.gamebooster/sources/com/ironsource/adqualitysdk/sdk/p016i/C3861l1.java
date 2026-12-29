package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.l1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3861l1 extends C4063 {

    /* renamed from: ﭴ */
    public final String f30834;

    /* renamed from: ﭸ */
    public final String f30835;

    /* renamed from: ﮉ */
    public final String f30836;

    public C3861l1() {
    }

    public C3861l1(JSONObject jSONObject) {
        this.f30835 = jSONObject.optString(StringFog.decrypt("xCkiwvK7kJ/fLTPn1b+KueM+JfLypg==\n", "s0xAlJve59w=\n"));
        this.f30836 = jSONObject.optString(StringFog.decrypt("clHljDiXhiJ3duGWHg==\n", "BDiA+3v751E=\n"));
        this.f30834 = jSONObject.optString(StringFog.decrypt("xzozpa+9sxLSLBGypK+MAw==\n", "t1tBwMHJ5Xs=\n"));
        this.f31717 = jSONObject.optString(StringFog.decrypt("hm3oNHvmnyuPag==\n", "7B68WzKI9U4=\n"));
        this.f31715 = false;
        this.f31712 = !TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("xihZXCvq3JrPLw==\n", "rFsNM2KEtv8=\n"))) || jSONObject.optBoolean(StringFog.decrypt("+GAqczp842DoZAxINnvbfQ==\n", "jRNPJF8etQk=\n")) || jSONObject.optBoolean(StringFog.decrypt("H/8rqJ7eJRYY4yOauNAPGwT4\n", "aoxO//u8Zn4=\n"));
        this.f31711 = jSONObject.optBoolean(StringFog.decrypt("zQRmjZQN1P3dAEC2mArs4A==\n", "uHcD2vFvgpQ=\n"));
        this.f31710 = jSONObject.optBoolean(StringFog.decrypt("upxgQx6JTTGFnA==\n", "z+8FBmb9P1A=\n"));
        ArrayList arrayList = null;
        this.f31716 = TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("AGeYU/qTKBQN\n", "dRX0A4j2Tn0=\n"))) ? null : Arrays.asList(jSONObject.optString(StringFog.decrypt("Pg+agr7d+54z\n", "S3320sy4nfc=\n")).split(StringFog.decrypt("Jw==\n", "C6pwDFt1YQM=\n")));
        this.f31714 = jSONObject.optBoolean(StringFog.decrypt("Az8SiEY7BU4VPh6yUw==\n", "dkx3widNZD0=\n"), true);
        this.f31713 = false;
        this.f31709 = jSONObject.optBoolean(StringFog.decrypt("irQzJwLUe52urywnCsp0nZQ=\n", "58FfU2ukF/g=\n"));
        this.f31708 = jSONObject.optBoolean(StringFog.decrypt("c4+tu1xs4p1u\n", "GuLd9DI8je4=\n"));
        JSONArray optJSONArray = jSONObject.optJSONArray(StringFog.decrypt("/TtxKcDGb5rsPHss1g==\n", "i1IUXrOSANM=\n"));
        if (optJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                Object opt = optJSONArray.opt(i);
                if (opt != null) {
                    arrayList.add(opt);
                }
            }
        }
        if (arrayList != null) {
            this.f31707 = arrayList;
        }
    }
}
