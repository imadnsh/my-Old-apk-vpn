package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Hl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9055Hl1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f5972i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9055Hl1(YE1 ye1) {
        super(1);
        this.f5972i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        this.f5972i.f18428a = LV1.m4372a0("enabled", jSONObject);
        return Ti2.f14964a;
    }
}
