package p000;

import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.jvm.functions.Function1;

/* renamed from: oc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12433oc1 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C12433oc1 f54100i = new C12433oc1();

    public C12433oc1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9978Yo0 interfaceC9978Yo0 = (InterfaceC9978Yo0) obj;
        AbstractC10379bz0.m10865q(interfaceC9978Yo0, "it");
        InterfaceC12297nm0 interfaceC12297nm0 = (InterfaceC12297nm0) interfaceC9978Yo0.mo3855a(InterfaceC12297nm0.class);
        C6630gT c6630gT = (C6630gT) interfaceC12297nm0;
        if (c6630gT.m29774a() == EnumC11971lm0.Fire) {
            return new C12654pv1((InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class));
        }
        if (c6630gT.m29774a() != EnumC11971lm0.Android) {
            return new C13632vv1(interfaceC12297nm0, (InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class));
        }
        try {
            String str = FirebaseMessaging.INSTANCE_ID_SCOPE;
            return new C13469uv1((C7875pD) interfaceC9978Yo0.mo3855a(C7875pD.class), (InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class), (C10491ci0) interfaceC9978Yo0.mo3855a(C10491ci0.class), interfaceC12297nm0);
        } catch (ClassNotFoundException unused) {
            return new C14282zv1();
        }
    }
}
