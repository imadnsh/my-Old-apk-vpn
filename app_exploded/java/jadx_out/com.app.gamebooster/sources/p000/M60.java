package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M60 {

    /* renamed from: b */
    public static final M60 f9170b;

    /* renamed from: c */
    public static final M60 f9171c;

    /* renamed from: d */
    public static final M60[] f9172d;

    /* renamed from: e */
    public static final /* synthetic */ M60[] f9173e;

    /* renamed from: a */
    public final int f9174a;

    /* JADX INFO: Fake field, exist only in values array */
    M60 EF0;

    static {
        KA0 ka0 = KA0.DOUBLE;
        M60 m60 = new M60("DOUBLE", 0, 0, 1, ka0);
        KA0 ka02 = KA0.FLOAT;
        M60 m602 = new M60("FLOAT", 1, 1, 1, ka02);
        KA0 ka03 = KA0.LONG;
        M60 m603 = new M60("INT64", 2, 2, 1, ka03);
        M60 m604 = new M60("UINT64", 3, 3, 1, ka03);
        KA0 ka04 = KA0.INT;
        M60 m605 = new M60("INT32", 4, 4, 1, ka04);
        M60 m606 = new M60("FIXED64", 5, 5, 1, ka03);
        M60 m607 = new M60("FIXED32", 6, 6, 1, ka04);
        KA0 ka05 = KA0.BOOLEAN;
        M60 m608 = new M60("BOOL", 7, 7, 1, ka05);
        KA0 ka06 = KA0.STRING;
        M60 m609 = new M60("STRING", 8, 8, 1, ka06);
        KA0 ka07 = KA0.MESSAGE;
        M60 m6010 = new M60("MESSAGE", 9, 9, 1, ka07);
        KA0 ka08 = KA0.BYTE_STRING;
        M60 m6011 = new M60("BYTES", 10, 10, 1, ka08);
        M60 m6012 = new M60("UINT32", 11, 11, 1, ka04);
        KA0 ka09 = KA0.ENUM;
        M60 m6013 = new M60("ENUM", 12, 12, 1, ka09);
        M60 m6014 = new M60("SFIXED32", 13, 13, 1, ka04);
        M60 m6015 = new M60("SFIXED64", 14, 14, 1, ka03);
        M60 m6016 = new M60("SINT32", 15, 15, 1, ka04);
        M60 m6017 = new M60("SINT64", 16, 16, 1, ka03);
        M60 m6018 = new M60("GROUP", 17, 17, 1, ka07);
        M60 m6019 = new M60("DOUBLE_LIST", 18, 18, 2, ka0);
        M60 m6020 = new M60("FLOAT_LIST", 19, 19, 2, ka02);
        M60 m6021 = new M60("INT64_LIST", 20, 20, 2, ka03);
        M60 m6022 = new M60("UINT64_LIST", 21, 21, 2, ka03);
        M60 m6023 = new M60("INT32_LIST", 22, 22, 2, ka04);
        M60 m6024 = new M60("FIXED64_LIST", 23, 23, 2, ka03);
        M60 m6025 = new M60("FIXED32_LIST", 24, 24, 2, ka04);
        M60 m6026 = new M60("BOOL_LIST", 25, 25, 2, ka05);
        M60 m6027 = new M60("STRING_LIST", 26, 26, 2, ka06);
        M60 m6028 = new M60("MESSAGE_LIST", 27, 27, 2, ka07);
        M60 m6029 = new M60("BYTES_LIST", 28, 28, 2, ka08);
        M60 m6030 = new M60("UINT32_LIST", 29, 29, 2, ka04);
        M60 m6031 = new M60("ENUM_LIST", 30, 30, 2, ka09);
        M60 m6032 = new M60("SFIXED32_LIST", 31, 31, 2, ka04);
        M60 m6033 = new M60("SFIXED64_LIST", 32, 32, 2, ka03);
        M60 m6034 = new M60("SINT32_LIST", 33, 33, 2, ka04);
        M60 m6035 = new M60("SINT64_LIST", 34, 34, 2, ka03);
        M60 m6036 = new M60("DOUBLE_LIST_PACKED", 35, 35, 3, ka0);
        f9170b = m6036;
        M60 m6037 = new M60("FLOAT_LIST_PACKED", 36, 36, 3, ka02);
        M60 m6038 = new M60("INT64_LIST_PACKED", 37, 37, 3, ka03);
        M60 m6039 = new M60("UINT64_LIST_PACKED", 38, 38, 3, ka03);
        M60 m6040 = new M60("INT32_LIST_PACKED", 39, 39, 3, ka04);
        M60 m6041 = new M60("FIXED64_LIST_PACKED", 40, 40, 3, ka03);
        M60 m6042 = new M60("FIXED32_LIST_PACKED", 41, 41, 3, ka04);
        M60 m6043 = new M60("BOOL_LIST_PACKED", 42, 42, 3, ka05);
        M60 m6044 = new M60("UINT32_LIST_PACKED", 43, 43, 3, ka04);
        M60 m6045 = new M60("ENUM_LIST_PACKED", 44, 44, 3, ka09);
        M60 m6046 = new M60("SFIXED32_LIST_PACKED", 45, 45, 3, ka04);
        M60 m6047 = new M60("SFIXED64_LIST_PACKED", 46, 46, 3, ka03);
        M60 m6048 = new M60("SINT32_LIST_PACKED", 47, 47, 3, ka04);
        M60 m6049 = new M60("SINT64_LIST_PACKED", 48, 48, 3, ka03);
        f9171c = m6049;
        f9173e = new M60[]{m60, m602, m603, m604, m605, m606, m607, m608, m609, m6010, m6011, m6012, m6013, m6014, m6015, m6016, m6017, m6018, m6019, m6020, m6021, m6022, m6023, m6024, m6025, m6026, m6027, m6028, m6029, m6030, m6031, m6032, m6033, m6034, m6035, m6036, m6037, m6038, m6039, m6040, m6041, m6042, m6043, m6044, m6045, m6046, m6047, m6048, m6049, new M60("GROUP_LIST", 49, 49, 2, ka07), new M60("MAP", 50, 50, 4, KA0.VOID)};
        M60[] values = values();
        f9172d = new M60[values.length];
        for (M60 m6050 : values) {
            f9172d[m6050.f9174a] = m6050;
        }
    }

    public M60(String str, int i, int i2, int i3, KA0 ka0) {
        this.f9174a = i2;
        int m4582A = AbstractC0804Lz.m4582A(i3);
        if (m4582A == 1) {
            ka0.getClass();
        } else if (m4582A == 3) {
            ka0.getClass();
        }
        if (i3 == 1) {
            ka0.ordinal();
        }
    }

    public static M60 valueOf(String str) {
        return (M60) Enum.valueOf(M60.class, str);
    }

    public static M60[] values() {
        return (M60[]) f9173e.clone();
    }
}
