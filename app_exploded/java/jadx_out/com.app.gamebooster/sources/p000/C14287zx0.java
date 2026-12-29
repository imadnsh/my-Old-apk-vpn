package p000;

/* renamed from: zx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C14287zx0 implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final int f62137a;

    /* renamed from: b */
    public final int f62138b;

    /* renamed from: c */
    public final int f62139c;

    public C14287zx0(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f62137a = i;
        this.f62138b = AbstractC1609YI.m8533o(i, i2, i3);
        this.f62139c = i3;
    }

    @Override // java.lang.Iterable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C8700Ax0 iterator() {
        return new C8700Ax0(this.f62137a, this.f62138b, this.f62139c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C14287zx0)) {
            return false;
        }
        if (isEmpty() && ((C14287zx0) obj).isEmpty()) {
            return true;
        }
        C14287zx0 c14287zx0 = (C14287zx0) obj;
        return this.f62137a == c14287zx0.f62137a && this.f62138b == c14287zx0.f62138b && this.f62139c == c14287zx0.f62139c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f62137a * 31) + this.f62138b) * 31) + this.f62139c;
    }

    public boolean isEmpty() {
        int i = this.f62139c;
        int i2 = this.f62138b;
        int i3 = this.f62137a;
        return i > 0 ? i3 > i2 : i3 < i2;
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f62138b;
        int i2 = this.f62137a;
        int i3 = this.f62139c;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
