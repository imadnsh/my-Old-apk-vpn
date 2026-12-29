package p000;

import com.google.protobuf.AbstractC3086e;
import java.util.List;

/* renamed from: qd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12764qd2 extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int APP_STORE_FIELD_NUMBER = 3;
    public static final int CUSTOM_STORE_FIELD_NUMBER = 4;
    private static final C12764qd2 DEFAULT_INSTANCE;
    public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
    public static final int GOOGLE_PLAY_BILLING_LIBRARY_VERSION_FIELD_NUMBER = 8;
    public static final int ORIGIN_FIELD_NUMBER = 6;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int RECEIPT_FIELD_NUMBER = 9;
    public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
    public static final int STORE_KIT_VERSION_FIELD_NUMBER = 7;
    public static final int TRANSACTION_DATA_FIELD_NUMBER = 5;
    private int appStore_;
    private int bitField0_;
    private C0102BY dynamicDeviceInfo_;
    private int origin_;
    private A02 staticDeviceInfo_;
    private int storeKitVersion_;
    private String customStore_ = "";
    private InterfaceC11844ky0 transactionData_ = AbstractC3086e.emptyProtobufList();
    private String googlePlayBillingLibraryVersion_ = "";
    private AbstractC8264us receipt_ = AbstractC8264us.f58684b;

    static {
        C12764qd2 c12764qd2 = new C12764qd2();
        DEFAULT_INSTANCE = c12764qd2;
        AbstractC3086e.registerDefaultInstance(C12764qd2.class, c12764qd2);
    }

    /* renamed from: e */
    public static void m33555e(C12764qd2 c12764qd2, A02 a02) {
        c12764qd2.getClass();
        c12764qd2.staticDeviceInfo_ = a02;
        c12764qd2.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m33556f(C12764qd2 c12764qd2, C0102BY c0102by) {
        c12764qd2.getClass();
        c12764qd2.dynamicDeviceInfo_ = c0102by;
        c12764qd2.bitField0_ |= 2;
    }

    /* renamed from: g */
    public static void m33557g(C12764qd2 c12764qd2) {
        c12764qd2.getClass();
        c12764qd2.appStore_ = EnumC12109md2.STORE_TYPE_GOOGLE_PLAY.getNumber();
    }

    /* renamed from: h */
    public static void m33558h(C12764qd2 c12764qd2, Iterable iterable) {
        InterfaceC11844ky0 interfaceC11844ky0 = c12764qd2.transactionData_;
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            c12764qd2.transactionData_ = AbstractC3086e.mutableCopy(interfaceC11844ky0);
        }
        AbstractC0265E1.addAll(iterable, (List) c12764qd2.transactionData_);
    }

    /* renamed from: i */
    public static void m33559i(C12764qd2 c12764qd2, EnumC12927rd2 enumC12927rd2) {
        c12764qd2.getClass();
        c12764qd2.origin_ = enumC12927rd2.getNumber();
    }

    /* renamed from: j */
    public static void m33560j(C12764qd2 c12764qd2, String str) {
        c12764qd2.getClass();
        c12764qd2.googlePlayBillingLibraryVersion_ = str;
    }

    /* renamed from: l */
    public static C12601pd2 m33561l() {
        return (C12601pd2) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004Ȉ\u0005\u001b\u0006\f\u0007\f\bȈ\tည\u0002", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "appStore_", "customStore_", "transactionData_", C12437od2.class, "origin_", "storeKitVersion_", "googlePlayBillingLibraryVersion_", "receipt_"});
            case 3:
                return new C12764qd2();
            case 4:
                return new C12601pd2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12764qd2.class) {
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

    /* renamed from: k */
    public final List m33562k() {
        return this.transactionData_;
    }
}
