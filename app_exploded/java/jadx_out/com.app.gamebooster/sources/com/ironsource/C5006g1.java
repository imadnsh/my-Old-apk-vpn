package com.ironsource;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.C1082QD;
import p000.C13157t00;
import p000.InterfaceC12571pQ1;

/* renamed from: com.ironsource.g1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5006g1 {

    /* renamed from: b */
    public static final a f35081b = new a(null);

    /* renamed from: c */
    public static final String f35082c = "adUnits";

    /* renamed from: a */
    private final JSONObject f35083a;

    /* renamed from: com.ironsource.g1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5006g1(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "configurations");
        this.f35083a = jSONObject.optJSONObject(f35082c);
    }

    /* renamed from: a */
    public final <T> Map<String, T> m21765a(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "valueExtractor");
        JSONObject jSONObject = this.f35083a;
        if (jSONObject == null) {
            return C13157t00.f57499a;
        }
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        InterfaceC12571pQ1 m34889f0 = AbstractC13386uQ1.m34889f0(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((C1082QD) m34889f0).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            JSONObject jSONObject2 = jSONObject.getJSONObject((String) next);
            AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
            linkedHashMap.put(next, function1.invoke(jSONObject2));
        }
        return linkedHashMap;
    }
}
