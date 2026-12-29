package p000;

import com.ironsource.C4933c7;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.C22;

/* renamed from: Jz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9190Jz0 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C9190Jz0 f7542i = new C9190Jz0();

    public C9190Jz0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C22 c22;
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        C22.C0135a c0135a = C22.Companion;
        String string = jSONObject.getString("type");
        AbstractC10379bz0.m10864p(string, "getString(...)");
        c0135a.getClass();
        C22[] values = C22.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                c22 = null;
                break;
            }
            C22 c222 = values[i];
            if (E12.m1726m0(c222.m998a(), string, true)) {
                c22 = c222;
                break;
            }
            i++;
        }
        if (c22 != null) {
            return new A22(jSONObject.getString("id"), c22, LV1.m4380f0("token", jSONObject), LV1.m4372a0("enabled", jSONObject), LV1.m4376c0("notification_types", jSONObject), LV1.m4380f0("sdk", jSONObject), LV1.m4380f0("device_model", jSONObject), LV1.m4380f0("device_os", jSONObject), LV1.m4372a0("rooted", jSONObject), LV1.m4376c0("net_type", jSONObject), LV1.m4380f0(C4933c7.f34692f1, jSONObject), LV1.m4380f0("app_version", jSONObject));
        }
        return null;
    }
}
