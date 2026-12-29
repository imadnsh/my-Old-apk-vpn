package p000;

import com.onesignal.rnonesignalandroid.RNOneSignal;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: wa1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13732wa1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ N91 f59792i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13732wa1(N91 n91) {
        super(1);
        this.f59792i = n91;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC14257zn0 interfaceC14257zn0 = (InterfaceC14257zn0) obj;
        AbstractC10379bz0.m10865q(interfaceC14257zn0, "it");
        N91 n91 = this.f59792i;
        RNOneSignal rNOneSignal = RNOneSignal.this;
        try {
            rNOneSignal.emitOnNotificationClicked(C9727Tx1.m7182a(C9727Tx1.m7188g(n91)));
        } catch (JSONException e) {
            rNOneSignal.logJSONException("onNotificationClicked", e);
        }
        return Ti2.f14964a;
    }
}
