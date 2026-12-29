package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Gl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9001Gl1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f5223i;

    /* renamed from: j */
    public final /* synthetic */ YE1 f5224j;

    /* renamed from: k */
    public final /* synthetic */ YE1 f5225k;

    /* renamed from: l */
    public final /* synthetic */ YE1 f5226l;

    /* renamed from: m */
    public final /* synthetic */ YE1 f5227m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9001Gl1(YE1 ye1, YE1 ye12, YE1 ye13, YE1 ye14, YE1 ye15) {
        super(1);
        this.f5223i = ye1;
        this.f5224j = ye12;
        this.f5225k = ye13;
        this.f5226l = ye14;
        this.f5227m = ye15;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "indirectJSON");
        this.f5223i.f18428a = LV1.m4372a0("enabled", jSONObject);
        LV1.m4406t(jSONObject, "notification_attribution", new C8893El1(this.f5224j, this.f5225k));
        LV1.m4406t(jSONObject, "in_app_message_attribution", new C8947Fl1(this.f5226l, this.f5227m));
        return Ti2.f14964a;
    }
}
