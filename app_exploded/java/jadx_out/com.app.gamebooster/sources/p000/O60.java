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
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O60 {

    /* renamed from: b */
    public static final O60 f10647b;

    /* renamed from: c */
    public static final O60 f10648c;

    /* renamed from: d */
    public static final O60[] f10649d;

    /* renamed from: e */
    public static final /* synthetic */ O60[] f10650e;

    /* renamed from: a */
    public final int f10651a;

    /* JADX INFO: Fake field, exist only in values array */
    O60 EF0;

    static {
        NA0 na0 = NA0.DOUBLE;
        O60 o60 = new O60("DOUBLE", 0, 0, 1, na0);
        NA0 na02 = NA0.FLOAT;
        O60 o602 = new O60("FLOAT", 1, 1, 1, na02);
        NA0 na03 = NA0.LONG;
        O60 o603 = new O60("INT64", 2, 2, 1, na03);
        O60 o604 = new O60("UINT64", 3, 3, 1, na03);
        NA0 na04 = NA0.INT;
        O60 o605 = new O60("INT32", 4, 4, 1, na04);
        O60 o606 = new O60("FIXED64", 5, 5, 1, na03);
        O60 o607 = new O60("FIXED32", 6, 6, 1, na04);
        NA0 na05 = NA0.BOOLEAN;
        O60 o608 = new O60("BOOL", 7, 7, 1, na05);
        NA0 na06 = NA0.STRING;
        O60 o609 = new O60("STRING", 8, 8, 1, na06);
        NA0 na07 = NA0.MESSAGE;
        O60 o6010 = new O60("MESSAGE", 9, 9, 1, na07);
        NA0 na08 = NA0.BYTE_STRING;
        O60 o6011 = new O60("BYTES", 10, 10, 1, na08);
        O60 o6012 = new O60("UINT32", 11, 11, 1, na04);
        NA0 na09 = NA0.ENUM;
        O60 o6013 = new O60("ENUM", 12, 12, 1, na09);
        O60 o6014 = new O60("SFIXED32", 13, 13, 1, na04);
        O60 o6015 = new O60("SFIXED64", 14, 14, 1, na03);
        O60 o6016 = new O60("SINT32", 15, 15, 1, na04);
        O60 o6017 = new O60("SINT64", 16, 16, 1, na03);
        O60 o6018 = new O60("GROUP", 17, 17, 1, na07);
        O60 o6019 = new O60("DOUBLE_LIST", 18, 18, 2, na0);
        O60 o6020 = new O60("FLOAT_LIST", 19, 19, 2, na02);
        O60 o6021 = new O60("INT64_LIST", 20, 20, 2, na03);
        O60 o6022 = new O60("UINT64_LIST", 21, 21, 2, na03);
        O60 o6023 = new O60("INT32_LIST", 22, 22, 2, na04);
        O60 o6024 = new O60("FIXED64_LIST", 23, 23, 2, na03);
        O60 o6025 = new O60("FIXED32_LIST", 24, 24, 2, na04);
        O60 o6026 = new O60("BOOL_LIST", 25, 25, 2, na05);
        O60 o6027 = new O60("STRING_LIST", 26, 26, 2, na06);
        O60 o6028 = new O60("MESSAGE_LIST", 27, 27, 2, na07);
        O60 o6029 = new O60("BYTES_LIST", 28, 28, 2, na08);
        O60 o6030 = new O60("UINT32_LIST", 29, 29, 2, na04);
        O60 o6031 = new O60("ENUM_LIST", 30, 30, 2, na09);
        O60 o6032 = new O60("SFIXED32_LIST", 31, 31, 2, na04);
        O60 o6033 = new O60("SFIXED64_LIST", 32, 32, 2, na03);
        O60 o6034 = new O60("SINT32_LIST", 33, 33, 2, na04);
        O60 o6035 = new O60("SINT64_LIST", 34, 34, 2, na03);
        O60 o6036 = new O60("DOUBLE_LIST_PACKED", 35, 35, 3, na0);
        f10647b = o6036;
        O60 o6037 = new O60("FLOAT_LIST_PACKED", 36, 36, 3, na02);
        O60 o6038 = new O60("INT64_LIST_PACKED", 37, 37, 3, na03);
        O60 o6039 = new O60("UINT64_LIST_PACKED", 38, 38, 3, na03);
        O60 o6040 = new O60("INT32_LIST_PACKED", 39, 39, 3, na04);
        O60 o6041 = new O60("FIXED64_LIST_PACKED", 40, 40, 3, na03);
        O60 o6042 = new O60("FIXED32_LIST_PACKED", 41, 41, 3, na04);
        O60 o6043 = new O60("BOOL_LIST_PACKED", 42, 42, 3, na05);
        O60 o6044 = new O60("UINT32_LIST_PACKED", 43, 43, 3, na04);
        O60 o6045 = new O60("ENUM_LIST_PACKED", 44, 44, 3, na09);
        O60 o6046 = new O60("SFIXED32_LIST_PACKED", 45, 45, 3, na04);
        O60 o6047 = new O60("SFIXED64_LIST_PACKED", 46, 46, 3, na03);
        O60 o6048 = new O60("SINT32_LIST_PACKED", 47, 47, 3, na04);
        O60 o6049 = new O60("SINT64_LIST_PACKED", 48, 48, 3, na03);
        f10648c = o6049;
        f10650e = new O60[]{o60, o602, o603, o604, o605, o606, o607, o608, o609, o6010, o6011, o6012, o6013, o6014, o6015, o6016, o6017, o6018, o6019, o6020, o6021, o6022, o6023, o6024, o6025, o6026, o6027, o6028, o6029, o6030, o6031, o6032, o6033, o6034, o6035, o6036, o6037, o6038, o6039, o6040, o6041, o6042, o6043, o6044, o6045, o6046, o6047, o6048, o6049, new O60("GROUP_LIST", 49, 49, 2, na07), new O60("MAP", 50, 50, 4, NA0.VOID)};
        O60[] values = values();
        f10649d = new O60[values.length];
        for (O60 o6050 : values) {
            f10649d[o6050.f10651a] = o6050;
        }
    }

    public O60(String str, int i, int i2, int i3, NA0 na0) {
        this.f10651a = i2;
        int m4582A = AbstractC0804Lz.m4582A(i3);
        if (m4582A == 1) {
            na0.getClass();
        } else if (m4582A == 3) {
            na0.getClass();
        }
        if (i3 == 1) {
            na0.ordinal();
        }
    }

    public static O60 valueOf(String str) {
        return (O60) Enum.valueOf(O60.class, str);
    }

    public static O60[] values() {
        return (O60[]) f10650e.clone();
    }
}
