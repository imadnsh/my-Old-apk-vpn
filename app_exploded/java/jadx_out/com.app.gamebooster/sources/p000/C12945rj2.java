package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: rj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12945rj2 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C12945rj2 DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    public static final int MUTABLE_DATA_FIELD_NUMBER = 2;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 1;
    private int bitField0_;
    private L10 error_;
    private C11860l31 mutableData_;
    private C12782qj2 payload_;

    static {
        C12945rj2 c12945rj2 = new C12945rj2();
        DEFAULT_INSTANCE = c12945rj2;
        AbstractC3086e.registerDefaultInstance(C12945rj2.class, c12945rj2);
    }

    /* renamed from: e */
    public static void m33943e(C12945rj2 c12945rj2, L10 l10) {
        c12945rj2.getClass();
        c12945rj2.error_ = l10;
        c12945rj2.bitField0_ |= 4;
    }

    /* renamed from: l */
    public static C12455oj2 m33944l() {
        return (C12455oj2) DEFAULT_INSTANCE.createBuilder();
    }

    /* renamed from: m */
    public static C12945rj2 m33945m(byte[] bArr) {
        return (C12945rj2) AbstractC3086e.parseFrom(DEFAULT_INSTANCE, bArr);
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "payload_", "mutableData_", "error_"});
            case 3:
                return new C12945rj2();
            case 4:
                return new C12455oj2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12945rj2.class) {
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
    public final L10 m33946f() {
        L10 l10 = this.error_;
        return l10 == null ? L10.m4232f() : l10;
    }

    /* renamed from: g */
    public final C11860l31 m33947g() {
        C11860l31 c11860l31 = this.mutableData_;
        return c11860l31 == null ? C11860l31.m32126h() : c11860l31;
    }

    /* renamed from: h */
    public final C12782qj2 m33948h() {
        C12782qj2 c12782qj2 = this.payload_;
        return c12782qj2 == null ? C12782qj2.m33672i() : c12782qj2;
    }

    /* renamed from: i */
    public final boolean m33949i() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: j */
    public final boolean m33950j() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: k */
    public final boolean m33951k() {
        return (this.bitField0_ & 1) != 0;
    }
}
