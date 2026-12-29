package p000;

import com.google.protobuf.AbstractC3086e;

/* renamed from: sT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8103sT extends AbstractC3086e implements InterfaceC10220b01 {
    public static final int CUSTOM_TAG_TYPE_FIELD_NUMBER = 2;
    private static final C8103sT DEFAULT_INSTANCE;
    public static final int INT_VALUE_FIELD_NUMBER = 4;
    private static volatile InterfaceC9865Wl1 PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int TAG_TYPE_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 5;
    private static final InterfaceC11192gy0 tagType_converter_ = new TA1(19);
    private int bitField0_;
    private int tagTypeMemoizedSerializedSize;
    private int type_;
    private Object value_;
    private int valueCase_ = 0;
    private InterfaceC11029fy0 tagType_ = AbstractC3086e.emptyIntList();
    private String customTagType_ = "";

    static {
        C8103sT c8103sT = new C8103sT();
        DEFAULT_INSTANCE = c8103sT;
        AbstractC3086e.registerDefaultInstance(C8103sT.class, c8103sT);
    }

    /* renamed from: e */
    public static void m34234e(C8103sT c8103sT, String str) {
        c8103sT.getClass();
        c8103sT.valueCase_ = 3;
        c8103sT.value_ = str;
    }

    /* renamed from: f */
    public static void m34235f(C8103sT c8103sT, int i) {
        c8103sT.valueCase_ = 4;
        c8103sT.value_ = Integer.valueOf(i);
    }

    /* renamed from: g */
    public static void m34236g(C8103sT c8103sT, EnumC8173tT enumC8173tT) {
        c8103sT.getClass();
        c8103sT.type_ = enumC8173tT.getNumber();
    }

    /* renamed from: h */
    public static void m34237h(C8103sT c8103sT, String str) {
        c8103sT.getClass();
        str.getClass();
        c8103sT.bitField0_ |= 1;
        c8103sT.customTagType_ = str;
    }

    /* renamed from: i */
    public static C8026rT m34238i() {
        return (C8026rT) DEFAULT_INSTANCE.createBuilder();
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
                return AbstractC3086e.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001,\u0002ለ\u0000\u0003Ȼ\u0000\u00047\u0000\u0005\f", new Object[]{"value_", "valueCase_", "bitField0_", "tagType_", "customTagType_", "type_"});
            case 3:
                return new C8103sT();
            case 4:
                return new C8026rT(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9865Wl1 interfaceC9865Wl12 = PARSER;
                if (interfaceC9865Wl12 != null) {
                    return interfaceC9865Wl12;
                }
                synchronized (C8103sT.class) {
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
