package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: qt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12810qt0 {

    /* renamed from: a */
    public final JSONObject f55834a;

    /* renamed from: b */
    public final JSONArray f55835b;

    /* renamed from: qt0$a */
    public static final class C7987a {
        public /* synthetic */ C7987a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7987a() {
        }
    }

    static {
        new C7987a(null);
    }

    public C12810qt0(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "json");
        this.f55834a = jSONObject.has("adds") ? jSONObject.getJSONObject("adds") : null;
        this.f55835b = jSONObject.has("removes") ? jSONObject.getJSONArray("removes") : null;
    }

    public final String toString() {
        return "OSInAppMessageTag{adds=" + this.f55834a + ", removes=" + this.f55835b + '}';
    }
}
