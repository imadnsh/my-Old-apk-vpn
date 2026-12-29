package p000;

/* renamed from: gC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11071gC0 extends PB0 {

    /* renamed from: a */
    public final RO0 f45433a = new RO0(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C11071gC0) && ((C11071gC0) obj).f45433a.equals(this.f45433a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f45433a.hashCode();
    }

    /* renamed from: o */
    public final void m29749o(String str, PB0 pb0) {
        if (pb0 == null) {
            pb0 = C10418cC0.f22312a;
        }
        this.f45433a.put(str, pb0);
    }

    /* renamed from: q */
    public final void m29750q(Number number, String str) {
        m29749o(str, new C11886lC0(number));
    }

    /* renamed from: r */
    public final void m29751r(String str, Boolean bool) {
        m29749o(str, new C11886lC0(bool));
    }

    /* renamed from: s */
    public final void m29752s(String str, String str2) {
        m29749o(str, str2 == null ? C10418cC0.f22312a : new C11886lC0(str2));
    }

    /* renamed from: t */
    public final PB0 m29753t(String str) {
        return (PB0) this.f45433a.get(str);
    }

    /* renamed from: u */
    public final C14167zB0 m29754u(String str) {
        return (C14167zB0) this.f45433a.get(str);
    }

    /* renamed from: v */
    public final C11071gC0 m29755v(String str) {
        return (C11071gC0) this.f45433a.get(str);
    }

    /* renamed from: w */
    public final C11886lC0 m29756w(String str) {
        return (C11886lC0) this.f45433a.get(str);
    }

    /* renamed from: x */
    public final PB0 m29757x(String str) {
        return (PB0) this.f45433a.remove(str);
    }
}
