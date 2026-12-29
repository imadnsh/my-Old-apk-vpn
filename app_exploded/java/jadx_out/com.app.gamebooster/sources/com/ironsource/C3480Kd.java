package com.ironsource;

import com.safedk.android.utils.C5668j;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Kd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3480Kd {

    /* renamed from: b */
    public static final a f28847b = new a(null);

    /* renamed from: c */
    public static final String f28848c = "placements";

    /* renamed from: d */
    public static final String f28849d = "placementName";

    /* renamed from: a */
    private final JSONArray f28850a;

    /* renamed from: com.ironsource.Kd$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3480Kd(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, C5668j.f41191c);
        this.f28850a = jSONObject.optJSONArray(f28848c);
    }

    /* renamed from: a */
    public final <T> Map<String, T> m18892a(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "valueExtractor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = this.f28850a;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                linkedHashMap.put(jSONObject.optString("placementName"), function1.invoke(jSONObject));
            }
        }
        return linkedHashMap;
    }
}
