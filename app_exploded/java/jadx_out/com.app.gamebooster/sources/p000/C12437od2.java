package p000;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;

/* renamed from: od2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12437od2 extends AbstractC3086e implements InterfaceC10220b01 {
    private static final C12437od2 DEFAULT_INSTANCE;
    public static final int EVENT_ID_FIELD_NUMBER = 3;
    public static final int JWS_REPRESENTATION_FIELD_NUMBER = 9;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int PRODUCT_FIELD_NUMBER = 5;
    public static final int PRODUCT_ID_FIELD_NUMBER = 2;
    public static final int RECEIPT_FIELD_NUMBER = 7;
    public static final int SIGNATURE_FIELD_NUMBER = 10;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    public static final int TRANSACTION_FIELD_NUMBER = 6;
    public static final int TRANSACTION_ID_FIELD_NUMBER = 4;
    public static final int TRANSACTION_STATE_FIELD_NUMBER = 8;
    private int bitField0_;
    private C3091j timestamp_;
    private int transactionState_;
    private String productId_ = "";
    private AbstractC8264us eventId_ = AbstractC8264us.f58684b;
    private String transactionId_ = "";
    private String product_ = "";
    private String transaction_ = "";
    private String receipt_ = "";
    private String jwsRepresentation_ = "";
    private String signature_ = "";

    static {
        C12437od2 c12437od2 = new C12437od2();
        DEFAULT_INSTANCE = c12437od2;
        AbstractC3086e.registerDefaultInstance(C12437od2.class, c12437od2);
    }

    /* renamed from: e */
    public static void m33019e(C12437od2 c12437od2, C3091j c3091j) {
        c12437od2.getClass();
        c12437od2.timestamp_ = c3091j;
        c12437od2.bitField0_ |= 1;
    }

    /* renamed from: f */
    public static void m33020f(C12437od2 c12437od2, String str) {
        c12437od2.getClass();
        c12437od2.product_ = str;
    }

    /* renamed from: g */
    public static void m33021g(C12437od2 c12437od2, String str) {
        c12437od2.getClass();
        c12437od2.transaction_ = str;
    }

    /* renamed from: h */
    public static void m33022h(C12437od2 c12437od2, EnumC13090sd2 enumC13090sd2) {
        c12437od2.getClass();
        c12437od2.transactionState_ = enumC13090sd2.getNumber();
    }

    /* renamed from: i */
    public static void m33023i(C12437od2 c12437od2, String str) {
        c12437od2.getClass();
        c12437od2.bitField0_ |= 8;
        c12437od2.signature_ = str;
    }

    /* renamed from: j */
    public static void m33024j(C12437od2 c12437od2, String str) {
        c12437od2.getClass();
        c12437od2.productId_ = str;
    }

    /* renamed from: k */
    public static void m33025k(C12437od2 c12437od2, AbstractC8264us abstractC8264us) {
        c12437od2.getClass();
        c12437od2.eventId_ = abstractC8264us;
    }

    /* renamed from: l */
    public static void m33026l(C12437od2 c12437od2, String str) {
        c12437od2.getClass();
        c12437od2.transactionId_ = str;
    }

    /* renamed from: m */
    public static C12272nd2 m33027m() {
        return (C12272nd2) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007ለ\u0001\b\f\tለ\u0002\nለ\u0003", new Object[]{"bitField0_", "timestamp_", "productId_", "eventId_", "transactionId_", "product_", "transaction_", "receipt_", "transactionState_", "jwsRepresentation_", "signature_"});
            case 3:
                return new C12437od2();
            case 4:
                return new C12272nd2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C12437od2.class) {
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
}
