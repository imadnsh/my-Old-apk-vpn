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
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Cu2 {

    /* renamed from: c */
    public static final C12815qu2 f2289c;

    /* renamed from: d */
    public static final C13304tu2 f2290d;

    /* renamed from: e */
    public static final C13793wu2 f2291e;

    /* renamed from: f */
    public static final /* synthetic */ Cu2[] f2292f;

    /* renamed from: a */
    public final Fu2 f2293a;

    /* renamed from: b */
    public final int f2294b;

    /* JADX INFO: Fake field, exist only in values array */
    Cu2 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    Cu2 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    Cu2 EF2;

    static {
        Cu2 cu2 = new Cu2("DOUBLE", 0, Fu2.DOUBLE, 1);
        Cu2 cu22 = new Cu2("FLOAT", 1, Fu2.FLOAT, 5);
        Fu2 fu2 = Fu2.LONG;
        Cu2 cu23 = new Cu2("INT64", 2, fu2, 0);
        Cu2 cu24 = new Cu2("UINT64", 3, fu2, 0);
        Fu2 fu22 = Fu2.INT;
        Cu2 cu25 = new Cu2("INT32", 4, fu22, 0);
        Cu2 cu26 = new Cu2("FIXED64", 5, fu2, 1);
        Cu2 cu27 = new Cu2("FIXED32", 6, fu22, 5);
        Cu2 cu28 = new Cu2("BOOL", 7, Fu2.BOOLEAN, 0);
        C12815qu2 c12815qu2 = new C12815qu2("STRING", 8, Fu2.STRING, 2);
        f2289c = c12815qu2;
        Fu2 fu23 = Fu2.MESSAGE;
        C13304tu2 c13304tu2 = new C13304tu2("GROUP", 9, fu23, 3);
        f2290d = c13304tu2;
        C13793wu2 c13793wu2 = new C13793wu2("MESSAGE", 10, fu23, 2);
        f2291e = c13793wu2;
        f2292f = new Cu2[]{cu2, cu22, cu23, cu24, cu25, cu26, cu27, cu28, c12815qu2, c13304tu2, c13793wu2, new C14280zu2("BYTES", 11, Fu2.BYTE_STRING, 2), new Cu2("UINT32", 12, fu22, 0), new Cu2("ENUM", 13, Fu2.ENUM, 0), new Cu2("SFIXED32", 14, fu22, 5), new Cu2("SFIXED64", 15, fu2, 1), new Cu2("SINT32", 16, fu22, 0), new Cu2("SINT64", 17, fu2, 0)};
    }

    public Cu2(String str, int i, Fu2 fu2, int i2) {
        this.f2293a = fu2;
        this.f2294b = i2;
    }

    public static Cu2 valueOf(String str) {
        return (Cu2) Enum.valueOf(Cu2.class, str);
    }

    public static Cu2[] values() {
        return (Cu2[]) f2292f.clone();
    }
}
