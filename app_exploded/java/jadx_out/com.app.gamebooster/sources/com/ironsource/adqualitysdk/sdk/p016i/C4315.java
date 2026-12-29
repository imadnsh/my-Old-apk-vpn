package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ꮀ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4315 {

    /* renamed from: ﱡ */
    public final HashMap f32491;

    /* renamed from: ﺙ */
    public final HashMap f32492;

    /* renamed from: ﻏ */
    public final ArrayList f32493;

    /* renamed from: ﻐ */
    public final ArrayList f32494;

    /* renamed from: ﻛ */
    public final boolean f32495;

    /* renamed from: ｋ */
    public final String f32496;

    /* renamed from: ﾇ */
    public final String f32497;

    /* renamed from: ﾒ */
    public final String f32498;

    static {
        StringFog.decrypt("emr8R72e4bp1bOFVsZc=\n", "NgOPM9jwhMg=\n");
        StringFog.decrypt("Ga7YxqM=\n", "atuoo9FYWEk=\n");
        StringFog.decrypt("EjzPI4yE8Hg=\n", "c168V/7lkww=\n");
        StringFog.decrypt("tVKVHzyQgA==\n", "2Df4fVni8wM=\n");
        StringFog.decrypt("cKfHKT8=\n", "A8KzXE+TrA0=\n");
        StringFog.decrypt("f3V2zZJt\n", "GgMTo+YeMqo=\n");
        StringFog.decrypt("rrvb3wYy1Q==\n", "w96vt2lWpqE=\n");
    }

    public C4315(String str, String str2, JSONObject jSONObject) {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap hashMap;
        this.f32498 = AbstractC4016.m20615(str2);
        this.f32497 = AbstractC4016.m20615(str);
        this.f32496 = AbstractC4016.m20615(jSONObject.optString(StringFog.decrypt("XaV/H7w=\n", "LtAPes4xLYg=\n")));
        this.f32495 = jSONObject.optBoolean(StringFog.decrypt("3HPVt0bonqc=\n", "vRGmwzSJ/dM=\n"));
        JSONArray optJSONArray = jSONObject.optJSONArray(StringFog.decrypt("7OM29PNMFQ==\n", "gYZblpY+ZhI=\n"));
        HashMap hashMap2 = null;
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
        this.f32494 = arrayList == null ? new ArrayList() : arrayList;
        JSONArray optJSONArray2 = jSONObject.optJSONArray(StringFog.decrypt("uss+Vso=\n", "ya5KI7ohqoU=\n"));
        if (optJSONArray2 != null) {
            arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                arrayList2.add(new C4307(optJSONArray2.optJSONObject(i2)));
            }
        } else {
            arrayList2 = null;
        }
        this.f32493 = arrayList2 == null ? new ArrayList() : arrayList2;
        JSONObject optJSONObject = jSONObject.optJSONObject(StringFog.decrypt("e6Uh7eAZ\n", "HtNEg5RqlgE=\n"));
        if (optJSONObject != null) {
            hashMap = new LinkedHashMap();
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, new C4762(optJSONObject.optJSONObject(next)));
            }
        } else {
            hashMap = null;
        }
        this.f32492 = hashMap == null ? new HashMap() : hashMap;
        C4671[] c4671Arr = {null};
        JSONObject optJSONObject2 = jSONObject.optJSONObject(StringFog.decrypt("5f6auO2x1g==\n", "iJvu0ILVpXc=\n"));
        if (optJSONObject2 != null) {
            hashMap2 = new LinkedHashMap();
            Iterator<String> keys2 = optJSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                C4671 c4671 = new C4671(this, next2, optJSONObject2.optJSONObject(next2), c4671Arr[0]);
                c4671Arr[0] = c4671;
                hashMap2.put(next2, c4671);
            }
        }
        this.f32491 = hashMap2 == null ? new HashMap() : hashMap2;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList(this.f32491.values());
        Collections.sort(arrayList, new C4321());
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((C4671) it.next()).toString());
            sb.append("\n\n");
        }
        return sb.toString();
    }
}
