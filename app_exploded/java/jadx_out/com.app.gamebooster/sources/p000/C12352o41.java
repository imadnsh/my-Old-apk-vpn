package p000;

/* renamed from: o41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12352o41 implements Comparable {

    /* renamed from: a */
    public final String f53731a;

    /* renamed from: b */
    public final boolean f53732b;

    public C12352o41(String str, boolean z) {
        if (str == null) {
            m32906a(0);
            throw null;
        }
        this.f53731a = str;
        this.f53732b = z;
    }

    /* renamed from: a */
    public static /* synthetic */ void m32906a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 4) ? 2 : 3];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i == 1) {
            objArr[1] = "asString";
        } else if (i == 2) {
            objArr[1] = "getIdentifier";
        } else if (i == 3 || i == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: d */
    public static C12352o41 m32907d(String str) {
        if (str != null) {
            return str.startsWith("<") ? m32910g(str) : m32908e(str);
        }
        m32906a(9);
        throw null;
    }

    /* renamed from: e */
    public static C12352o41 m32908e(String str) {
        if (str != null) {
            return new C12352o41(str, false);
        }
        m32906a(5);
        throw null;
    }

    /* renamed from: f */
    public static boolean m32909f(String str) {
        if (str == null) {
            m32906a(6);
            throw null;
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '.' || charAt == '/' || charAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static C12352o41 m32910g(String str) {
        if (str == null) {
            m32906a(8);
            throw null;
        }
        if (str.startsWith("<")) {
            return new C12352o41(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': ".concat(str));
    }

    /* renamed from: b */
    public final String m32911b() {
        String str = this.f53731a;
        if (str != null) {
            return str;
        }
        m32906a(1);
        throw null;
    }

    /* renamed from: c */
    public final String m32912c() {
        if (this.f53732b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String m32911b = m32911b();
        if (m32911b != null) {
            return m32911b;
        }
        m32906a(2);
        throw null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f53731a.compareTo(((C12352o41) obj).f53731a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12352o41)) {
            return false;
        }
        C12352o41 c12352o41 = (C12352o41) obj;
        return this.f53732b == c12352o41.f53732b && this.f53731a.equals(c12352o41.f53731a);
    }

    public final int hashCode() {
        return (this.f53731a.hashCode() * 31) + (this.f53732b ? 1 : 0);
    }

    public final String toString() {
        return this.f53731a;
    }
}
