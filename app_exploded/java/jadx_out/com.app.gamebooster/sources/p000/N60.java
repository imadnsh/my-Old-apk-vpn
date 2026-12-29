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
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N60 {

    /* renamed from: b */
    public static final N60 f9902b;

    /* renamed from: c */
    public static final N60 f9903c;

    /* renamed from: d */
    public static final N60[] f9904d;

    /* renamed from: e */
    public static final /* synthetic */ N60[] f9905e;

    /* renamed from: a */
    public final int f9906a;

    /* JADX INFO: Fake field, exist only in values array */
    N60 EF0;

    static {
        LA0 la0 = LA0.DOUBLE;
        N60 n60 = new N60("DOUBLE", 0, 0, 1, la0);
        LA0 la02 = LA0.FLOAT;
        N60 n602 = new N60("FLOAT", 1, 1, 1, la02);
        LA0 la03 = LA0.LONG;
        N60 n603 = new N60("INT64", 2, 2, 1, la03);
        N60 n604 = new N60("UINT64", 3, 3, 1, la03);
        LA0 la04 = LA0.INT;
        N60 n605 = new N60("INT32", 4, 4, 1, la04);
        N60 n606 = new N60("FIXED64", 5, 5, 1, la03);
        N60 n607 = new N60("FIXED32", 6, 6, 1, la04);
        LA0 la05 = LA0.BOOLEAN;
        N60 n608 = new N60("BOOL", 7, 7, 1, la05);
        LA0 la06 = LA0.STRING;
        N60 n609 = new N60("STRING", 8, 8, 1, la06);
        LA0 la07 = LA0.MESSAGE;
        N60 n6010 = new N60("MESSAGE", 9, 9, 1, la07);
        LA0 la08 = LA0.BYTE_STRING;
        N60 n6011 = new N60("BYTES", 10, 10, 1, la08);
        N60 n6012 = new N60("UINT32", 11, 11, 1, la04);
        LA0 la09 = LA0.ENUM;
        N60 n6013 = new N60("ENUM", 12, 12, 1, la09);
        N60 n6014 = new N60("SFIXED32", 13, 13, 1, la04);
        N60 n6015 = new N60("SFIXED64", 14, 14, 1, la03);
        N60 n6016 = new N60("SINT32", 15, 15, 1, la04);
        N60 n6017 = new N60("SINT64", 16, 16, 1, la03);
        N60 n6018 = new N60("GROUP", 17, 17, 1, la07);
        N60 n6019 = new N60("DOUBLE_LIST", 18, 18, 2, la0);
        N60 n6020 = new N60("FLOAT_LIST", 19, 19, 2, la02);
        N60 n6021 = new N60("INT64_LIST", 20, 20, 2, la03);
        N60 n6022 = new N60("UINT64_LIST", 21, 21, 2, la03);
        N60 n6023 = new N60("INT32_LIST", 22, 22, 2, la04);
        N60 n6024 = new N60("FIXED64_LIST", 23, 23, 2, la03);
        N60 n6025 = new N60("FIXED32_LIST", 24, 24, 2, la04);
        N60 n6026 = new N60("BOOL_LIST", 25, 25, 2, la05);
        N60 n6027 = new N60("STRING_LIST", 26, 26, 2, la06);
        N60 n6028 = new N60("MESSAGE_LIST", 27, 27, 2, la07);
        N60 n6029 = new N60("BYTES_LIST", 28, 28, 2, la08);
        N60 n6030 = new N60("UINT32_LIST", 29, 29, 2, la04);
        N60 n6031 = new N60("ENUM_LIST", 30, 30, 2, la09);
        N60 n6032 = new N60("SFIXED32_LIST", 31, 31, 2, la04);
        N60 n6033 = new N60("SFIXED64_LIST", 32, 32, 2, la03);
        N60 n6034 = new N60("SINT32_LIST", 33, 33, 2, la04);
        N60 n6035 = new N60("SINT64_LIST", 34, 34, 2, la03);
        N60 n6036 = new N60("DOUBLE_LIST_PACKED", 35, 35, 3, la0);
        f9902b = n6036;
        N60 n6037 = new N60("FLOAT_LIST_PACKED", 36, 36, 3, la02);
        N60 n6038 = new N60("INT64_LIST_PACKED", 37, 37, 3, la03);
        N60 n6039 = new N60("UINT64_LIST_PACKED", 38, 38, 3, la03);
        N60 n6040 = new N60("INT32_LIST_PACKED", 39, 39, 3, la04);
        N60 n6041 = new N60("FIXED64_LIST_PACKED", 40, 40, 3, la03);
        N60 n6042 = new N60("FIXED32_LIST_PACKED", 41, 41, 3, la04);
        N60 n6043 = new N60("BOOL_LIST_PACKED", 42, 42, 3, la05);
        N60 n6044 = new N60("UINT32_LIST_PACKED", 43, 43, 3, la04);
        N60 n6045 = new N60("ENUM_LIST_PACKED", 44, 44, 3, la09);
        N60 n6046 = new N60("SFIXED32_LIST_PACKED", 45, 45, 3, la04);
        N60 n6047 = new N60("SFIXED64_LIST_PACKED", 46, 46, 3, la03);
        N60 n6048 = new N60("SINT32_LIST_PACKED", 47, 47, 3, la04);
        N60 n6049 = new N60("SINT64_LIST_PACKED", 48, 48, 3, la03);
        f9903c = n6049;
        f9905e = new N60[]{n60, n602, n603, n604, n605, n606, n607, n608, n609, n6010, n6011, n6012, n6013, n6014, n6015, n6016, n6017, n6018, n6019, n6020, n6021, n6022, n6023, n6024, n6025, n6026, n6027, n6028, n6029, n6030, n6031, n6032, n6033, n6034, n6035, n6036, n6037, n6038, n6039, n6040, n6041, n6042, n6043, n6044, n6045, n6046, n6047, n6048, n6049, new N60("GROUP_LIST", 49, 49, 2, la07), new N60("MAP", 50, 50, 4, LA0.VOID)};
        N60[] values = values();
        f9904d = new N60[values.length];
        for (N60 n6050 : values) {
            f9904d[n6050.f9906a] = n6050;
        }
    }

    public N60(String str, int i, int i2, int i3, LA0 la0) {
        this.f9906a = i2;
        int m4582A = AbstractC0804Lz.m4582A(i3);
        if (m4582A == 1) {
            la0.getClass();
        } else if (m4582A == 3) {
            la0.getClass();
        }
        if (i3 == 1) {
            la0.ordinal();
        }
    }

    public static N60 valueOf(String str) {
        return (N60) Enum.valueOf(N60.class, str);
    }

    public static N60[] values() {
        return (N60[]) f9905e.clone();
    }
}
