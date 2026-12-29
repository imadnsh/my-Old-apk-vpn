package p000;

/* renamed from: o7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7785o7 {

    /* renamed from: c */
    public static final C7785o7 f53753c = new C7785o7(0, 0);

    /* renamed from: d */
    public static final C7785o7 f53754d = new C7785o7(1, 0);

    /* renamed from: e */
    public static final C7785o7 f53755e = new C7785o7(2, 0);

    /* renamed from: f */
    public static final C7785o7 f53756f = new C7785o7(1, 1);

    /* renamed from: g */
    public static final C7785o7 f53757g = new C7785o7(1, 2);

    /* renamed from: a */
    public final int f53758a;

    /* renamed from: b */
    public final int f53759b;

    public C7785o7(int i, int i2) {
        this.f53758a = i;
        this.f53759b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7785o7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.glance.layout.Alignment");
        C7785o7 c7785o7 = (C7785o7) obj;
        return this.f53758a == c7785o7.f53758a && this.f53759b == c7785o7.f53759b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53759b) + (Integer.hashCode(this.f53758a) * 31);
    }

    public final String toString() {
        return "Alignment(horizontal=" + ((Object) C7514k7.m31848b(this.f53758a)) + ", vertical=" + ((Object) C7655m7.m32389b(this.f53759b)) + ')';
    }
}
