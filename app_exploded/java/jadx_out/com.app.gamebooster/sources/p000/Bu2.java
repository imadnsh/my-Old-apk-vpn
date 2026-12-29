package p000;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Bu2 {

    /* renamed from: c */
    public static final Bu2 f1404c;

    /* renamed from: d */
    public static final Bu2 f1405d;

    /* renamed from: e */
    public static final C13141su2 f1406e;

    /* renamed from: f */
    public static final C13630vu2 f1407f;

    /* renamed from: g */
    public static final Bu2 f1408g;

    /* renamed from: h */
    public static final /* synthetic */ Bu2[] f1409h;

    /* renamed from: a */
    public final Eu2 f1410a;

    /* renamed from: b */
    public final int f1411b;

    /* JADX INFO: Fake field, exist only in values array */
    Bu2 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    Bu2 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    Bu2 EF2;

    static {
        Bu2 bu2 = new Bu2("DOUBLE", 0, Eu2.DOUBLE, 1);
        Bu2 bu22 = new Bu2("FLOAT", 1, Eu2.FLOAT, 5);
        Eu2 eu2 = Eu2.LONG;
        Bu2 bu23 = new Bu2("INT64", 2, eu2, 0);
        Bu2 bu24 = new Bu2("UINT64", 3, eu2, 0);
        Eu2 eu22 = Eu2.INT;
        Bu2 bu25 = new Bu2("INT32", 4, eu22, 0);
        f1404c = bu25;
        Bu2 bu26 = new Bu2("FIXED64", 5, eu2, 1);
        Bu2 bu27 = new Bu2("FIXED32", 6, eu22, 5);
        Bu2 bu28 = new Bu2("BOOL", 7, Eu2.BOOLEAN, 0);
        f1405d = bu28;
        C12652pu2 c12652pu2 = new C12652pu2("STRING", 8, Eu2.STRING, 2);
        Eu2 eu23 = Eu2.MESSAGE;
        C13141su2 c13141su2 = new C13141su2("GROUP", 9, eu23, 3);
        f1406e = c13141su2;
        C13630vu2 c13630vu2 = new C13630vu2("MESSAGE", 10, eu23, 2);
        f1407f = c13630vu2;
        C14118yu2 c14118yu2 = new C14118yu2("BYTES", 11, Eu2.BYTE_STRING, 2);
        Bu2 bu29 = new Bu2("UINT32", 12, eu22, 0);
        Bu2 bu210 = new Bu2("ENUM", 13, Eu2.ENUM, 0);
        f1408g = bu210;
        f1409h = new Bu2[]{bu2, bu22, bu23, bu24, bu25, bu26, bu27, bu28, c12652pu2, c13141su2, c13630vu2, c14118yu2, bu29, bu210, new Bu2("SFIXED32", 14, eu22, 5), new Bu2("SFIXED64", 15, eu2, 1), new Bu2("SINT32", 16, eu22, 0), new Bu2("SINT64", 17, eu2, 0)};
    }

    public Bu2(String str, int i, Eu2 eu2, int i2) {
        this.f1410a = eu2;
        this.f1411b = i2;
    }

    public static Bu2 valueOf(String str) {
        return (Bu2) Enum.valueOf(Bu2.class, str);
    }

    public static Bu2[] values() {
        return (Bu2[]) f1409h.clone();
    }

    /* renamed from: a */
    public boolean mo925a() {
        return !(this instanceof C12652pu2);
    }
}
