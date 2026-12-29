package p000;

import com.google.android.gms.location.LocationListener;
import com.onesignal.common.AndroidUtils;
import kotlin.jvm.functions.Function1;

/* renamed from: bR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10286bR0 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C10286bR0 f21792i = new C10286bR0();

    public C10286bR0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        InterfaceC9978Yo0 interfaceC9978Yo0 = (InterfaceC9978Yo0) obj;
        AbstractC10379bz0.m10865q(interfaceC9978Yo0, "it");
        C6630gT c6630gT = (C6630gT) ((InterfaceC12297nm0) interfaceC9978Yo0.mo3855a(InterfaceC12297nm0.class));
        if (c6630gT.m29774a() == EnumC11971lm0.Android) {
            C12243nR0.f53210a.getClass();
            try {
                z = AndroidUtils.f38450a.opaqueHasClass(LocationListener.class);
            } catch (NoClassDefFoundError unused) {
                z = false;
            }
            if (z) {
                return new C9532Qh0((InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class), (InterfaceC13441um0) interfaceC9978Yo0.mo3855a(InterfaceC13441um0.class));
            }
        }
        if (c6630gT.m29774a() == EnumC11971lm0.Huawei) {
            C12243nR0.f53210a.getClass();
            if (C12243nR0.m32701a()) {
                return new C9430Ok0((InterfaceC9864Wl0) interfaceC9978Yo0.mo3855a(InterfaceC9864Wl0.class));
            }
        }
        return new C13086sc1();
    }
}
