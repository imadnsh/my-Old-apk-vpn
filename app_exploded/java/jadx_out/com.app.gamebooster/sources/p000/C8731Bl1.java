package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Bl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8731Bl1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f1275i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8731Bl1(YE1 ye1) {
        super(1);
        this.f1275i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        String m4380f0 = LV1.m4380f0("api_key", jSONObject);
        this.f1275i.f18428a = new C13335u50(LV1.m4380f0("project_id", jSONObject), LV1.m4380f0("app_id", jSONObject), m4380f0);
        return Ti2.f14964a;
    }
}
