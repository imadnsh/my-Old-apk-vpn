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
public class Au2 {

    /* renamed from: c */
    public static final C12489ou2 f652c;

    /* renamed from: d */
    public static final C12978ru2 f653d;

    /* renamed from: e */
    public static final C13467uu2 f654e;

    /* renamed from: f */
    public static final C13956xu2 f655f;

    /* renamed from: g */
    public static final Au2 f656g;

    /* renamed from: h */
    public static final /* synthetic */ Au2[] f657h;

    /* renamed from: a */
    public final Du2 f658a;

    /* renamed from: b */
    public final int f659b;

    /* JADX INFO: Fake field, exist only in values array */
    Au2 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    Au2 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    Au2 EF2;

    static {
        Au2 au2 = new Au2("DOUBLE", 0, Du2.DOUBLE, 1);
        Au2 au22 = new Au2("FLOAT", 1, Du2.FLOAT, 5);
        Du2 du2 = Du2.LONG;
        Au2 au23 = new Au2("INT64", 2, du2, 0);
        Au2 au24 = new Au2("UINT64", 3, du2, 0);
        Du2 du22 = Du2.INT;
        Au2 au25 = new Au2("INT32", 4, du22, 0);
        Au2 au26 = new Au2("FIXED64", 5, du2, 1);
        Au2 au27 = new Au2("FIXED32", 6, du22, 5);
        Au2 au28 = new Au2("BOOL", 7, Du2.BOOLEAN, 0);
        C12489ou2 c12489ou2 = new C12489ou2("STRING", 8, Du2.STRING, 2);
        f652c = c12489ou2;
        Du2 du23 = Du2.MESSAGE;
        C12978ru2 c12978ru2 = new C12978ru2("GROUP", 9, du23, 3);
        f653d = c12978ru2;
        C13467uu2 c13467uu2 = new C13467uu2("MESSAGE", 10, du23, 2);
        f654e = c13467uu2;
        C13956xu2 c13956xu2 = new C13956xu2("BYTES", 11, Du2.BYTE_STRING, 2);
        f655f = c13956xu2;
        Au2 au29 = new Au2("UINT32", 12, du22, 0);
        f656g = au29;
        f657h = new Au2[]{au2, au22, au23, au24, au25, au26, au27, au28, c12489ou2, c12978ru2, c13467uu2, c13956xu2, au29, new Au2("ENUM", 13, Du2.ENUM, 0), new Au2("SFIXED32", 14, du22, 5), new Au2("SFIXED64", 15, du2, 1), new Au2("SINT32", 16, du22, 0), new Au2("SINT64", 17, du2, 0)};
    }

    public Au2(String str, int i, Du2 du2, int i2) {
        this.f658a = du2;
        this.f659b = i2;
    }

    public static Au2 valueOf(String str) {
        return (Au2) Enum.valueOf(Au2.class, str);
    }

    public static Au2[] values() {
        return (Au2[]) f657h.clone();
    }
}
