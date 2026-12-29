package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: nj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12290nj2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int DATA_LIBRARY_COMMON_ATTRIBUTES_FIELD_NUMBER = 3;
    private static final C12290nj2 DEFAULT_INSTANCE;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 2;
    public static final int SHARED_DATA_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC8264us dataLibraryCommonAttributes_ = AbstractC8264us.f58684b;
    private C11801kj2 payload_;
    private C12127mj2 sharedData_;

    static {
        C12290nj2 c12290nj2 = new C12290nj2();
        DEFAULT_INSTANCE = c12290nj2;
        AbstractC3086e.registerDefaultInstance(C12290nj2.class, c12290nj2);
    }

    /* renamed from: e */
    public static void m32800e(C12290nj2 c12290nj2, C12127mj2 c12127mj2) {
        c12290nj2.getClass();
        c12290nj2.sharedData_ = c12127mj2;
        c12290nj2.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m32801f(C12290nj2 c12290nj2, C11801kj2 c11801kj2) {
        c12290nj2.getClass();
        c11801kj2.getClass();
        c12290nj2.payload_ = c11801kj2;
        c12290nj2.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static void m32802g(C12290nj2 c12290nj2, AbstractC8264us abstractC8264us) {
        c12290nj2.getClass();
        c12290nj2.bitField0_ |= 4;
        c12290nj2.dataLibraryCommonAttributes_ = abstractC8264us;
    }

    /* renamed from: j */
    public static C11475ij2 m32803j() {
        return (C11475ij2) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: k */
    public static C12290nj2 m32804k(AbstractC8264us abstractC8264us) {
        return (C12290nj2) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, abstractC8264us);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ည\u0002", new Object[]{"bitField0_", "sharedData_", "payload_", "dataLibraryCommonAttributes_"});
            case 3:
                return new C12290nj2();
            case 4:
                return new C11475ij2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12290nj2.class) {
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

    /* renamed from: h */
    public final C11801kj2 m32805h() {
        C11801kj2 c11801kj2 = this.payload_;
        return c11801kj2 == null ? C11801kj2.m32031q() : c11801kj2;
    }

    /* renamed from: i */
    public final C12127mj2 m32806i() {
        C12127mj2 c12127mj2 = this.sharedData_;
        return c12127mj2 == null ? C12127mj2.m32522l() : c12127mj2;
    }
}
