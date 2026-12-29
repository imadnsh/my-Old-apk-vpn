package p000;

/* renamed from: bz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1986bz {

    /* renamed from: a */
    public final float f22177a;

    /* renamed from: b */
    public final float f22178b;

    public C1986bz(float f, float f2) {
        this.f22177a = f;
        this.f22178b = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static boolean m10814d(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* renamed from: a */
    public final Comparable m10815a() {
        return Float.valueOf(this.f22178b);
    }

    /* renamed from: b */
    public final Comparable m10816b() {
        return Float.valueOf(this.f22177a);
    }

    /* renamed from: c */
    public final boolean m10817c() {
        return this.f22177a > this.f22178b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1986bz)) {
            return false;
        }
        if (m10817c() && ((C1986bz) obj).m10817c()) {
            return true;
        }
        C1986bz c1986bz = (C1986bz) obj;
        return this.f22177a == c1986bz.f22177a && this.f22178b == c1986bz.f22178b;
    }

    public final int hashCode() {
        if (m10817c()) {
            return -1;
        }
        return Float.hashCode(this.f22178b) + (Float.hashCode(this.f22177a) * 31);
    }

    public final String toString() {
        return this.f22177a + ".." + this.f22178b;
    }
}
