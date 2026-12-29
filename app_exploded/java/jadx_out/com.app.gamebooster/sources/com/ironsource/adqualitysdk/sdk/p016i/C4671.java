package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ⅹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4671 {

    /* renamed from: ﻏ */
    public int f33731 = -1;

    /* renamed from: ﻐ */
    public final C4671 f33732;

    /* renamed from: ﻛ */
    public final C4494 f33733;

    /* renamed from: ｋ */
    public final String[] f33734;

    /* renamed from: ﾇ */
    public final C4315 f33735;

    /* renamed from: ﾒ */
    public final String f33736;

    static {
        StringFog.decrypt("Dhnx5Q==\n", "b2uWloh+asI=\n");
        StringFog.decrypt("iD27tg==\n", "6lLfz86xGMY=\n");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public C4671(C4315 c4315, String str, JSONObject jSONObject, C4671 c4671) {
        ArrayList arrayList;
        this.f33735 = c4315;
        this.f33736 = AbstractC4016.m20615(str);
        this.f33732 = c4671;
        JSONArray optJSONArray = jSONObject.optJSONArray(StringFog.decrypt("vaJFIg==\n", "3NAiUfCD/ug=\n"));
        if (optJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                String m20615 = AbstractC4016.m20615(optJSONArray.optString(i));
                if (m20615 != null) {
                    arrayList.add(m20615);
                }
            }
        } else {
            arrayList = null;
        }
        String[] strArr = new String[arrayList.size()];
        this.f33734 = strArr;
        arrayList.toArray(strArr);
        String str2 = c4315.f32497;
        String str3 = c4315.f32498;
        try {
            this.f33733 = AbstractC4504.m20867(str2, str, jSONObject.optString(StringFog.decrypt("SzFNVg==\n", "KV4pL5sB3QY=\n")));
        } catch (C4459 e) {
            new C4683(str2, str3, str, m20967(), StringFog.decrypt("QNmdDWwggFR32IYMeSCdUHHDgAY+Jw==\n", "BavvYh4A8DU=\n") + this.f33736 + StringFog.decrypt("upnwfeBjzun4mQ==\n", "nbmRCcAPp4c=\n") + (m20967() + e.f32876) + StringFog.decrypt("H+s=\n", "Jcur18uUvKU=\n") + e.getMessage(), e).m20744(str2);
        } catch (Throwable th) {
            String str4 = StringFog.decrypt("4QsdFqwse1/WCgYXuSxmW9ARAB3+Kw==\n", "pHlved4MCz4=\n") + this.f33736 + StringFog.decrypt("me0C\n", "vtciOQOpxnE=\n") + th.getMessage();
            AbstractC4455.m20810(str2, str4, th, new C4683(str2, str3, str, m20967(), str4));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("bcMoic7sLhEr\n", "C7ZG6rqFQX8=\n"));
        MA2.m4668q(this.f33736, "PA==\n", sb, "FPs3xCY2+mg=\n");
        MA2.m4668q(String.join(StringFog.decrypt("BBQ=\n", "KDSLPlazpyc=\n"), this.f33734), "fIA=\n", sb, "VaBzpNqtyqk=\n");
        C4494 c4494 = this.f33733;
        sb.append(c4494 != null ? c4494.toString() : StringFog.decrypt("7Ipk\n", "l6oZ65KsTFI=\n"));
        return sb.toString();
    }

    /* renamed from: ﾒ */
    public final C4574 m20968(C4431 c4431, C4431 c44312, C4740 c4740, List list) {
        HashMap hashMap;
        List asList = Arrays.asList(this.f33734);
        if (list.size() != asList.size()) {
            AbstractC4455.m20810(c4740.m21007(), this.f33736 + StringFog.decrypt("bhFaQQukDWwrBE9QAL8MKG4=\n", "Tnw/NWPLaUw=\n") + asList.size() + StringFog.decrypt("QHtdn0adP7IUaQ+aRoR6rgV5SpFFlT78\n", "YBov+DPwWtw=\n") + list.size(), null, null);
            hashMap = null;
        } else {
            HashMap hashMap2 = new HashMap();
            for (int i = 0; i < list.size(); i++) {
                hashMap2.put((String) asList.get(i), list.get(i));
            }
            hashMap = hashMap2;
        }
        C4431 c44313 = new C4431(hashMap, c44312, this, c4431, c44312 == null);
        C4494 c4494 = this.f33733;
        if (c4494 != null) {
            return c4494.m20663(c44313, c4740);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("twrqzLxgaRGEF/PKoCcgEpcM8MyqYCc=\n", "8niYo85AAH8=\n"));
        sb.append(this.f33736);
        new C4833(c4740, c44313, AbstractC4697.m20998("wVGlwX5BNYWCS+3NaBUzn4oHpc50USQ=\n", "5muFrBs1Xeo=\n", sb), null).m20744(c4740.m21007());
        return null;
    }

    /* renamed from: ﾒ */
    public final int m20967() {
        if (this.f33731 == -1) {
            C4671 c4671 = this.f33732;
            if (c4671 == null) {
                this.f33731 = 1;
            } else {
                int m20967 = c4671.m20967();
                C4494 c4494 = this.f33732.f33733;
                this.f33731 = m20967 + (c4494 != null ? c4494.mo20521() : 1) + 1;
            }
        }
        return this.f33731;
    }

    /* renamed from: ﾒ */
    public final C4574 m20969(C4431 c4431, C4740 c4740, List list) {
        return m20968(c4431, c4431.f32835, c4740, list);
    }
}
