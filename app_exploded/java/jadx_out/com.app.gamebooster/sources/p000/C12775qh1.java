package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;

/* renamed from: qh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12775qh1 {

    /* renamed from: a */
    public JSONArray f55712a;

    /* renamed from: b */
    public JSONArray f55713b;

    /* JADX WARN: Multi-variable type inference failed */
    public C12775qh1() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final String toString() {
        return "OutcomeSourceBody{notificationIds=" + this.f55712a + ", inAppMessagesIds=" + this.f55713b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12775qh1(JSONArray jSONArray) {
        this(jSONArray, null, 2, 0 == true ? 1 : 0);
    }

    public C12775qh1(JSONArray jSONArray, JSONArray jSONArray2) {
        this.f55712a = jSONArray;
        this.f55713b = jSONArray2;
    }

    public /* synthetic */ C12775qh1(JSONArray jSONArray, JSONArray jSONArray2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new JSONArray() : jSONArray, (i & 2) != 0 ? new JSONArray() : jSONArray2);
    }
}
