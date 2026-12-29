package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.EnumC10941fS0;

/* renamed from: Cl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8785Cl1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f2211i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8785Cl1(YE1 ye1) {
        super(1);
        this.f2211i = ye1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        EnumC10941fS0.C6565a c6565a = EnumC10941fS0.Companion;
        String m4380f0 = LV1.m4380f0("log_level", jSONObject);
        c6565a.getClass();
        this.f2211i.f18428a = new GG1(EnumC10941fS0.C6565a.m29428a(m4380f0), false, 2, null);
        return Ti2.f14964a;
    }
}
