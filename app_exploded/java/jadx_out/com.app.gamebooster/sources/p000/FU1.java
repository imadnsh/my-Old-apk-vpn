package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class FU1 extends AbstractC10386c11 {

    /* renamed from: f */
    public final InterfaceC13254te0 f4278f;

    public /* synthetic */ FU1(InterfaceC13254te0 interfaceC13254te0, String str, InterfaceC8790Co0 interfaceC8790Co0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC13254te0, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : interfaceC8790Co0);
    }

    @Override // p000.InterfaceC12137mn0
    /* renamed from: j */
    public final Q01 mo2292j(JSONObject jSONObject) {
        Q01 q01 = (Q01) this.f4278f.invoke();
        if (jSONObject != null) {
            q01.m5840t(jSONObject);
        }
        return q01;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FU1(InterfaceC13254te0 interfaceC13254te0, String str, InterfaceC8790Co0 interfaceC8790Co0) {
        super(str, interfaceC8790Co0);
        AbstractC10379bz0.m10865q(interfaceC13254te0, "_create");
        this.f4278f = interfaceC13254te0;
        m10932g();
    }
}
