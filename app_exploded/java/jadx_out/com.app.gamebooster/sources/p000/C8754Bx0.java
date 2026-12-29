package p000;

/* renamed from: Bx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8754Bx0 extends C14287zx0 {

    /* renamed from: d */
    public static final C8754Bx0 f1443d = new C8754Bx0(1, 0, 1);

    @Override // p000.C14287zx0
    public final boolean equals(Object obj) {
        if (!(obj instanceof C8754Bx0)) {
            return false;
        }
        if (isEmpty() && ((C8754Bx0) obj).isEmpty()) {
            return true;
        }
        C8754Bx0 c8754Bx0 = (C8754Bx0) obj;
        return this.f62137a == c8754Bx0.f62137a && this.f62138b == c8754Bx0.f62138b;
    }

    /* renamed from: h */
    public final boolean m941h(int i) {
        return this.f62137a <= i && i <= this.f62138b;
    }

    @Override // p000.C14287zx0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f62137a * 31) + this.f62138b;
    }

    @Override // p000.C14287zx0
    public final boolean isEmpty() {
        return this.f62137a > this.f62138b;
    }

    @Override // p000.C14287zx0
    public final String toString() {
        return this.f62137a + ".." + this.f62138b;
    }
}
