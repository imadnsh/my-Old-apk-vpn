package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* renamed from: ht0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C11340ht0 {

    /* renamed from: a */
    public final String f46642a;

    /* renamed from: ht0$a */
    public static final class C6723a {
        public /* synthetic */ C6723a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6723a() {
        }
    }

    static {
        new C6723a(null);
    }

    public C11340ht0(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
        this.f46642a = jSONObject.optString("pageId", null);
        jSONObject.optString("pageIndex", null);
    }
}
