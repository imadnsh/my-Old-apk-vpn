package p000;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ua1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13406ua1 {

    /* renamed from: a */
    public final JSONArray f58535a;

    /* renamed from: b */
    public final JSONObject f58536b;

    public C13406ua1(JSONArray jSONArray, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONArray, "dataArray");
        AbstractC10379bz0.m10865q(jSONObject, "jsonData");
        this.f58535a = jSONArray;
        this.f58536b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13406ua1)) {
            return false;
        }
        C13406ua1 c13406ua1 = (C13406ua1) obj;
        return AbstractC10379bz0.m10859k(this.f58535a, c13406ua1.f58535a) && AbstractC10379bz0.m10859k(this.f58536b, c13406ua1.f58536b);
    }

    public final int hashCode() {
        return this.f58536b.hashCode() + (this.f58535a.hashCode() * 31);
    }

    public final String toString() {
        return "NotificationIntentExtras(dataArray=" + this.f58535a + ", jsonData=" + this.f58536b + ')';
    }
}
