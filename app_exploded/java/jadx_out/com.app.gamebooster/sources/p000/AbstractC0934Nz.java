package p000;

/* renamed from: Nz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC0934Nz {

    /* renamed from: a */
    public final String f10559a;

    /* renamed from: b */
    public final long f10560b;

    /* renamed from: c */
    public final int f10561c;

    public AbstractC0934Nz(String str, long j, int i) {
        this.f10559a = str;
        this.f10560b = j;
        this.f10561c = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i < -1 || i > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* renamed from: a */
    public abstract float mo1485a(int i);

    /* renamed from: b */
    public abstract float mo1486b(int i);

    /* renamed from: c */
    public boolean mo5078c() {
        return false;
    }

    /* renamed from: d */
    public abstract long mo1487d(float f, float f2, float f3);

    /* renamed from: e */
    public abstract float mo1488e(float f, float f2, float f3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC0934Nz abstractC0934Nz = (AbstractC0934Nz) obj;
        if (this.f10561c == abstractC0934Nz.f10561c && AbstractC10379bz0.m10859k(this.f10559a, abstractC0934Nz.f10559a)) {
            return AbstractC0462Gz.m2841a(this.f10560b, abstractC0934Nz.f10560b);
        }
        return false;
    }

    /* renamed from: f */
    public abstract long mo1489f(float f, float f2, float f3, float f4, AbstractC0934Nz abstractC0934Nz);

    public int hashCode() {
        int hashCode = this.f10559a.hashCode() * 31;
        int i = AbstractC0462Gz.f5402e;
        return AbstractC9327Mm1.m4799f(hashCode, 31, this.f10560b) + this.f10561c;
    }

    public final String toString() {
        return this.f10559a + " (id=" + this.f10561c + ", model=" + ((Object) AbstractC0462Gz.m2842b(this.f10560b)) + ')';
    }
}
