package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭖ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4742 extends C4063 {

    /* renamed from: ףּ */
    public final boolean f34080;

    /* renamed from: ﭖ */
    public final boolean f34081;

    /* renamed from: ﭴ */
    public final int f34082;

    /* renamed from: ﭸ */
    public final String f34083;

    /* renamed from: ﮉ */
    public final String f34084;

    public C4742(JSONObject jSONObject) {
        this.f34080 = false;
        this.f34084 = jSONObject.optString(StringFog.decrypt("8KB7QTIs5THlvXRDKyA=\n", "kcQ6IkZFk1g=\n"));
        this.f34083 = jSONObject.optString(StringFog.decrypt("j43j0D+5DjeUifL1GL0UEaia5OA/pA==\n", "+OiBhlbceXQ=\n"));
        this.f34082 = jSONObject.optInt(StringFog.decrypt("ql96cLIhg3a5\n", "3ToYJttE9D8=\n"), -1);
        this.f34081 = jSONObject.optBoolean(StringFog.decrypt("y8FrKrWo6UfHz2M9uL3zQ8s=\n", "rrkKScHpijM=\n"));
        this.f34080 = jSONObject.optBoolean(StringFog.decrypt("hGp+rzuIERaEamGfFIs5EYlocw==\n", "5QkK7FrkfXQ=\n"));
        this.f31717 = jSONObject.optString(StringFog.decrypt("pgGuYg7A+XuvBg==\n", "zHL6DUeukx4=\n"));
        ArrayList arrayList = null;
        this.f31716 = TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("muhZAZygXSaX\n", "75o1Ue7FO08=\n"))) ? null : Arrays.asList(jSONObject.optString(StringFog.decrypt("eXW89zDuPkd0\n", "DAfQp0KLWC4=\n")).split(StringFog.decrypt("0w==\n", "/yHQ1nIKMFA=\n")));
        this.f31715 = jSONObject.optBoolean(StringFog.decrypt("7q5/kXrhyxT+qlKnbOs=\n", "m90axh+DnX0=\n"));
        boolean z = true;
        this.f31714 = jSONObject.optBoolean(StringFog.decrypt("eTWcDMq8LEtvNJA23w==\n", "DEb5RqvKTTg=\n"), true);
        if (TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("rck5rZsQwZ2kzg==\n", "x7ptwtJ+q/g=\n"))) && !jSONObject.optBoolean(StringFog.decrypt("nAy+PBQVb7KMCJgHGBJXrw==\n", "6X/ba3F3Ods=\n")) && !jSONObject.optBoolean(StringFog.decrypt("ULnQI/R+o4RXpdgR0nCJiUu+\n", "Jcq1dJEc4Ow=\n"))) {
            z = false;
        }
        this.f31712 = z;
        this.f31711 = jSONObject.optBoolean(StringFog.decrypt("vc+zMHvROnCty5ULd9YCbQ==\n", "yLzWZx6zbBk=\n"));
        this.f31710 = jSONObject.optBoolean(StringFog.decrypt("Bb7ABLYP7zo6vg==\n", "cM2lQc57nVs=\n"));
        this.f31713 = jSONObject.optBoolean(StringFog.decrypt("jHbjOl0a9FaJaeMgTRTWVpxy9Q==\n", "+QWGdyh2gD8=\n"));
        this.f31709 = jSONObject.optBoolean(StringFog.decrypt("HGtY5zk0MrA4cEfnMSo9sAI=\n", "cR40k1BEXtU=\n"));
        this.f31708 = jSONObject.optBoolean(StringFog.decrypt("AM36JkF9RrId\n", "aaCKaS8tKcE=\n"));
        JSONArray optJSONArray = jSONObject.optJSONArray(StringFog.decrypt("E/NJvcfW/M4C9EO40Q==\n", "ZZosyrSCk4c=\n"));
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
