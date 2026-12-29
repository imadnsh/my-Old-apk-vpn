package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* renamed from: pT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7891pT extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int BATCH_FIELD_NUMBER = 1;
    private static final C7891pT DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER;
    private InterfaceC11844ky0 batch_ = AbstractC3086e.emptyProtobufList();

    static {
        C7891pT c7891pT = new C7891pT();
        DEFAULT_INSTANCE = c7891pT;
        AbstractC3086e.registerDefaultInstance(C7891pT.class, c7891pT);
    }

    /* renamed from: e */
    public static void m33227e(C7891pT c7891pT, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c7891pT.batch_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c7891pT.batch_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c7891pT.batch_);
    }

    /* renamed from: f */
    public static void m33228f(C7891pT c7891pT) {
        c7891pT.getClass();
        c7891pT.batch_ = AbstractC3086e.emptyProtobufList();
    }

    /* renamed from: h */
    public static C7891pT m33229h() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: i */
    public static C7811oT m33230i() {
        return (C7811oT) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"batch_", C7740nT.class});
            case 3:
                return new C7891pT();
            case 4:
                return new C7811oT(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C7891pT.class) {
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

    /* renamed from: g */
    public final List m33231g() {
        return this.batch_;
    }
}
