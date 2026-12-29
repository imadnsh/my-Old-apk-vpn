package p000;

import java.util.UUID;

/* renamed from: ex0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10863ex0 implements InterfaceC9434Om0 {

    /* renamed from: a */
    public final InterfaceC8790Co0 f44490a;

    /* renamed from: b */
    public final C13497v42 f44491b;

    /* renamed from: ex0$a */
    public static final class C6530a extends EI0 implements InterfaceC13254te0 {
        public C6530a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            String m32327c;
            C10863ex0 c10863ex0 = C10863ex0.this;
            m32327c = ((C11987lr1) c10863ex0.f44490a).m32327c("OneSignal", "PREFS_OS_INSTALL_ID", null);
            if (m32327c != null) {
                return UUID.fromString(m32327c);
            }
            UUID randomUUID = UUID.randomUUID();
            ((C11987lr1) c10863ex0.f44490a).m32329e(randomUUID.toString(), "OneSignal", "PREFS_OS_INSTALL_ID");
            return randomUUID;
        }
    }

    public C10863ex0(InterfaceC8790Co0 interfaceC8790Co0) {
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_prefs");
        this.f44490a = interfaceC8790Co0;
        this.f44491b = AbstractC13019s81.m34078U(new C6530a());
    }
}
