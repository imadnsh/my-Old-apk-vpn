package p000;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Xs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9932Xs0 {

    /* renamed from: a */
    public final InterfaceC11817kp0 f18042a;

    /* renamed from: b */
    public final C12811qt1 f18043b;

    /* renamed from: Xs0$a */
    public static final class C1581a {
        public /* synthetic */ C1581a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1581a() {
        }
    }

    static {
        new C1581a(null);
    }

    public C9932Xs0(InterfaceC11817kp0 interfaceC11817kp0, C12811qt1 c12811qt1) {
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        this.f18042a = interfaceC11817kp0;
        this.f18043b = c12811qt1;
    }

    /* renamed from: a */
    public final C10525ct0 m8280a(JSONObject jSONObject) {
        try {
            C10525ct0 c10525ct0 = new C10525ct0(jSONObject);
            String str = c10525ct0.f42868a;
            if (str == null) {
                PS0.m5636c("displayMessage:OnSuccess: No HTML retrieved from loadMessageContent", null);
                return null;
            }
            c10525ct0.f42868a = m8281b(str);
            return c10525ct0;
        } catch (JSONException e) {
            PS0.m5635b("Error attempting to hydrate InAppMessageContent: " + jSONObject, e);
            return null;
        }
    }

    /* renamed from: b */
    public final String m8281b(String str) {
        YV0 tags = ((C12648pt1) this.f18043b.m32482a()).getTags();
        AbstractC10379bz0.m10863o(tags, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        String jSONObject = new JSONObject(tags).toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return str.concat(String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", Arrays.copyOf(new Object[]{jSONObject}, 1)));
    }
}
