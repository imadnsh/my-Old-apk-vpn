package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Mz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9352Mz0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ Map f9808i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9352Mz0(Map<String, ? extends Object> map) {
        super(1);
        this.f9808i = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        LV1.m4362R(jSONObject, this.f9808i);
        return Ti2.f14964a;
    }
}
