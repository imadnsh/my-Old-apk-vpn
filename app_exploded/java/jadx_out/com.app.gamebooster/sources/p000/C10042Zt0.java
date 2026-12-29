package p000;

import com.onesignal.rnonesignalandroid.RNOneSignal;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: Zt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10042Zt0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C9986Ys0 f19663i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10042Zt0(C9986Ys0 c9986Ys0) {
        super(1);
        this.f19663i = c9986Ys0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9056Hm0 interfaceC9056Hm0 = (InterfaceC9056Hm0) obj;
        AbstractC10379bz0.m10865q(interfaceC9056Hm0, "it");
        C10688dt0 c10688dt0 = new C10688dt0(this.f19663i);
        RNOneSignal rNOneSignal = RNOneSignal.this;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("message", C9727Tx1.m7184c(c10688dt0.f43685a));
            rNOneSignal.emitOnInAppMessageWillDisplay(C9727Tx1.m7182a(hashMap));
        } catch (JSONException e) {
            rNOneSignal.logJSONException("onInAppMessageWillDisplay", e);
        }
        return Ti2.f14964a;
    }
}
