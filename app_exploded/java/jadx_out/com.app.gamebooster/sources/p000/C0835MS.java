package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* renamed from: MS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0835MS extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C0835MS DEFAULT_INSTANCE;
    public static final int OPTIONS_FIELD_NUMBER = 1;
    private static volatile InterfaceC9865Wl1 PARSER;
    private InterfaceC11844ky0 options_ = AbstractC3086e.emptyProtobufList();

    static {
        C0835MS c0835ms = new C0835MS();
        DEFAULT_INSTANCE = c0835ms;
        AbstractC3086e.registerDefaultInstance(C0835MS.class, c0835ms);
    }

    /* renamed from: e */
    public static void m4730e(C0835MS c0835ms, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c0835ms.options_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c0835ms.options_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c0835ms.options_);
    }

    /* renamed from: g */
    public static C0768LS m4731g() {
        return (C0768LS) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC3086e
    public final Object dynamicMethod(EnumC9690Tf0 enumC9690Tf0, Object obj, Object obj2) {
        InterfaceC9865Wl1 interfaceC9865Wl1;
        switch (enumC9690Tf0.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"options_", C1030PS.class});
            case 3:
                return new C0835MS();
            case 4:
                return new C0768LS(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C0835MS.class) {
                    try {
                        interfaceC9865Wl1 = PARSER;
                        if (interfaceC9865Wl1 == null) {
                            interfaceC9865Wl1 = new C9258Lf0();
                            PARSER = interfaceC9865Wl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9865Wl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: f */
    public final List m4732f() {
        return this.options_;
    }
}
