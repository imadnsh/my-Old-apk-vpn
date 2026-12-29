package p000;

import com.onesignal.rnonesignalandroid.RNOneSignal;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: Lt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9286Lt0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f8997f;

    /* renamed from: g */
    public final /* synthetic */ C10198at0 f8998g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9286Lt0(C10198at0 c10198at0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8998g = c10198at0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9286Lt0 c9286Lt0 = new C9286Lt0(this.f8998g, interfaceC8489yF);
        c9286Lt0.f8997f = obj;
        return c9286Lt0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9286Lt0 c9286Lt0 = (C9286Lt0) create((InterfaceC9002Gm0) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9286Lt0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC9002Gm0 interfaceC9002Gm0 = (InterfaceC9002Gm0) this.f8997f;
        C10198at0 c10198at0 = this.f8998g;
        RNOneSignal rNOneSignal = RNOneSignal.this;
        try {
            rNOneSignal.emitOnInAppMessageClicked(C9727Tx1.m7182a(C9727Tx1.m7183b(c10198at0)));
        } catch (JSONException e) {
            rNOneSignal.logJSONException("onInAppMessageClicked", e);
        }
        return Ti2.f14964a;
    }
}
