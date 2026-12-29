package p000;

/* renamed from: GV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0432GV implements Comparable {

    /* renamed from: a */
    public final float f5027a;

    /* renamed from: a */
    public static int m2635a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    /* renamed from: b */
    public static final boolean m2636b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* renamed from: c */
    public static String m2637c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m2635a(this.f5027a, ((C0432GV) obj).f5027a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0432GV) {
            return Float.compare(this.f5027a, ((C0432GV) obj).f5027a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5027a);
    }

    public final String toString() {
        return m2637c(this.f5027a);
    }
}
