package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3863m0 {

    /* renamed from: ﭖ */
    public final List f30837;

    /* renamed from: ﭴ */
    public final List f30838;

    /* renamed from: ﭸ */
    public final List f30839;

    /* renamed from: ﮉ */
    public final List f30840;

    /* renamed from: ﮌ */
    public final boolean f30841;

    /* renamed from: ﮐ */
    public final boolean f30842;

    /* renamed from: ﱟ */
    public final boolean f30843;

    /* renamed from: ﱡ */
    public final boolean f30844;

    /* renamed from: ﺙ */
    public final boolean f30845;

    /* renamed from: ﻏ */
    public final boolean f30846;

    /* renamed from: ﻐ */
    public final String f30847;

    /* renamed from: ﻛ */
    public final boolean f30848;

    /* renamed from: ｋ */
    public final String f30849;

    /* renamed from: ﾇ */
    public final String f30850;

    /* renamed from: ﾒ */
    public final String f30851;

    public C3863m0() {
        this.f30840 = new ArrayList();
        this.f30839 = new ArrayList();
        this.f30838 = new ArrayList();
        this.f30837 = new ArrayList();
    }

    public C3863m0(JSONObject jSONObject) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        this.f30840 = new ArrayList();
        this.f30839 = new ArrayList();
        this.f30838 = new ArrayList();
        this.f30837 = new ArrayList();
        this.f30851 = jSONObject.optString(StringFog.decrypt("ercQry63XSp6oDWIKq17\n", "G9NGxkvAHkY=\n"));
        this.f30850 = jSONObject.optString(StringFog.decrypt("unRk3HVtvOK4e1PSdQ==\n", "2xAytRAa7IM=\n"));
        this.f30849 = jSONObject.optString(StringFog.decrypt("+DWZu8yqdpzxMg==\n", "kkbN1IXEHPk=\n"));
        this.f30848 = jSONObject.optBoolean(StringFog.decrypt("opLsGmLCT+aylsohbsV3+w==\n", "1+GJTQegGY8=\n"));
        jSONObject.optBoolean(StringFog.decrypt("qX9ar/7w8SeuY1Kd2P7bKrJ4\n", "3Aw/+JuSsk8=\n"));
        this.f30847 = jSONObject.optString(StringFog.decrypt("luagn+/0WX2b\n", "45TMz52RPxQ=\n"));
        this.f30846 = jSONObject.optBoolean(StringFog.decrypt("l5+k/80z+GS/iA==\n", "/uzqnrlajgE=\n"));
        this.f30845 = jSONObject.optBoolean(StringFog.decrypt("ew/eL4NrkdR5IcAgo06R1GkT\n", "HWCsTOY49Lo=\n"));
        this.f30844 = jSONObject.optBoolean(StringFog.decrypt("opSthpQl9Fe1\n", "0PHO8+ZWnSE=\n"));
        this.f30843 = jSONObject.optBoolean(StringFog.decrypt("/rd0HmyImH/otngkeQ==\n", "i8QRVA3++Qw=\n"), true);
        this.f30842 = jSONObject.optBoolean(StringFog.decrypt("5pZf5ZLi32nZlg==\n", "k+U6oOqWrQg=\n"));
        this.f30841 = jSONObject.optBoolean(StringFog.decrypt("PASBSILBAAklE5lYqNw+PiUYukOV1xI7\n", "THbuK+eyc18=\n"), true);
        JSONArray optJSONArray = jSONObject.optJSONArray(StringFog.decrypt("k5+ON+Grrw==\n", "5fbrQKjP3N0=\n"));
        ArrayList arrayList4 = null;
        if (optJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                Object opt = optJSONArray.opt(i);
                if (opt != null) {
                    arrayList.add(opt);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f30840 = arrayList;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray(StringFog.decrypt("GOSrtpUDy3sc9Iuwqg3RfQvi\n", "eYff3+NqvxI=\n"));
        if (optJSONArray2 != null) {
            arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                Object opt2 = optJSONArray2.opt(i2);
                if (opt2 != null) {
                    arrayList2.add(opt2);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 != null) {
            this.f30839 = arrayList2;
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray(StringFog.decrypt("xiOqJz0vdGXXJKAiKw==\n", "sErPUE57Gyw=\n"));
        if (optJSONArray3 != null) {
            arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                Object opt3 = optJSONArray3.opt(i3);
                if (opt3 != null) {
                    arrayList3.add(opt3);
                }
            }
        } else {
            arrayList3 = null;
        }
        if (arrayList3 != null) {
            this.f30838 = arrayList3;
        }
        JSONArray optJSONArray4 = jSONObject.optJSONArray(StringFog.decrypt("Oj6RC02sAIc2GZUdTg==\n", "WVLweD7Jc9M=\n"));
        if (optJSONArray4 != null) {
            arrayList4 = new ArrayList();
            for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                Object opt4 = optJSONArray4.opt(i4);
                if (opt4 != null) {
                    arrayList4.add(opt4);
                }
            }
        }
        if (arrayList4 != null) {
            this.f30837 = arrayList4;
        }
    }
}
