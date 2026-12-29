package p000;

import com.applovin.sdk.AppLovinEventParameters;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Kz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9244Kz0 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C9244Kz0 f8353i = new C9244Kz0();

    public C9244Kz0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C11836kv1 c11836kv1 = (C11836kv1) obj;
        AbstractC10379bz0.m10865q(c11836kv1, "it");
        return new JSONObject().put(AppLovinEventParameters.PRODUCT_IDENTIFIER, c11836kv1.f51244a).put("iso", c11836kv1.f51245b).put("amount", c11836kv1.f51246c.toString());
    }
}
