package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Fl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8947Fl1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f4506i;

    /* renamed from: j */
    public final /* synthetic */ YE1 f4507j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8947Fl1(YE1 ye1, YE1 ye12) {
        super(1);
        this.f4506i = ye1;
        this.f4507j = ye12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        this.f4506i.f18428a = LV1.m4376c0("minutes_since_displayed", jSONObject);
        this.f4507j.f18428a = LV1.m4376c0("limit", jSONObject);
        return Ti2.f14964a;
    }
}
