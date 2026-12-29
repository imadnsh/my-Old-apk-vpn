package p000;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: Al1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8677Al1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ YE1 f493i;

    /* renamed from: j */
    public final /* synthetic */ C9109Il1 f494j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8677Al1(YE1 ye1, C9109Il1 c9109Il1) {
        super(1);
        this.f493i = ye1;
        this.f494j = c9109Il1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        AbstractC10379bz0.m10865q(jSONObject, "it");
        this.f494j.getClass();
        YE1 ye1 = new YE1();
        YE1 ye12 = new YE1();
        YE1 ye13 = new YE1();
        YE1 ye14 = new YE1();
        YE1 ye15 = new YE1();
        YE1 ye16 = new YE1();
        YE1 ye17 = new YE1();
        LV1.m4406t(jSONObject, DevicePublicKeyStringDef.DIRECT, new C8839Dl1(ye15));
        LV1.m4406t(jSONObject, DevicePublicKeyStringDef.INDIRECT, new C9001Gl1(ye16, ye1, ye12, ye13, ye14));
        LV1.m4406t(jSONObject, "unattributed", new C9055Hl1(ye17));
        this.f493i.f18428a = new C12490ov0((Integer) ye1.f18428a, (Integer) ye12.f18428a, (Integer) ye13.f18428a, (Integer) ye14.f18428a, (Boolean) ye15.f18428a, (Boolean) ye16.f18428a, (Boolean) ye17.f18428a);
        return Ti2.f14964a;
    }
}
