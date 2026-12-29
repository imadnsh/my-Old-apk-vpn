package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function1;

/* renamed from: nc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12268nc1 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C12268nc1 f53346i = new C12268nc1();

    public C12268nc1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9978Yo0 interfaceC9978Yo0 = (InterfaceC9978Yo0) obj;
        AbstractC10379bz0.m10865q(interfaceC9978Yo0, "it");
        C11059g80.f45388f.getClass();
        try {
            C11059g80.f45389g = FirebaseAnalytics.class;
            return new C11059g80((InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class), (C7875pD) interfaceC9978Yo0.mo3855a(C7875pD.class), (InterfaceC11817kp0) interfaceC9978Yo0.mo3855a(InterfaceC11817kp0.class));
        } catch (ClassNotFoundException unused) {
            return new Q81();
        }
    }
}
