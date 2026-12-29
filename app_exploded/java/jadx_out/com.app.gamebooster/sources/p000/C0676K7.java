package p000;

import com.ironsource.C4940ce;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: K7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0676K7 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f7663a;

    /* renamed from: b */
    public final /* synthetic */ JSONObject f7664b;

    public /* synthetic */ C0676K7(JSONObject jSONObject, int i) {
        this.f7663a = i;
        this.f7664b = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair m21327a;
        switch (this.f7663a) {
            case 0:
                String str = (String) obj;
                Object opt = this.f7664b.opt(str);
                if (opt != null) {
                    return new Pair(str, opt);
                }
                return null;
            case 1:
                String str2 = (String) obj;
                String optString = this.f7664b.optString(str2);
                AbstractC10379bz0.m10862n(optString);
                if (optString.length() == 0) {
                    return null;
                }
                return new Pair(str2, optString);
            default:
                m21327a = C4940ce.m21327a(this.f7664b, (String) obj);
                return m21327a;
        }
    }
}
