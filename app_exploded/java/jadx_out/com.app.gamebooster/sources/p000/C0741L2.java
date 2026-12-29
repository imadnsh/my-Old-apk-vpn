package p000;

/* renamed from: L2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0741L2 extends AbstractC0595J2 {

    /* renamed from: d */
    public static C0741L2 f8377d;

    /* renamed from: e */
    public static final IH1 f8378e = IH1.f6271b;

    /* renamed from: f */
    public static final IH1 f8379f = IH1.f6270a;

    /* renamed from: c */
    public C10738e92 f8380c;

    @Override // p000.AbstractC0595J2
    /* renamed from: e */
    public final int[] mo3727e(int i) {
        int i2;
        if (m3731i().length() <= 0 || i >= m3731i().length()) {
            return null;
        }
        IH1 ih1 = f8378e;
        if (i < 0) {
            C10738e92 c10738e92 = this.f8380c;
            if (c10738e92 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            i2 = c10738e92.f43866b.m6609d(0);
        } else {
            C10738e92 c10738e922 = this.f8380c;
            if (c10738e922 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            int m6609d = c10738e922.f43866b.m6609d(i);
            i2 = m4237m(m6609d, ih1) == i ? m6609d : m6609d + 1;
        }
        C10738e92 c10738e923 = this.f8380c;
        if (c10738e923 == null) {
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        if (i2 >= c10738e923.f43866b.f13602f) {
            return null;
        }
        return m3730h(m4237m(i2, ih1), m4237m(i2, f8379f) + 1);
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: k */
    public final int[] mo3733k(int i) {
        int i2;
        if (m3731i().length() <= 0 || i <= 0) {
            return null;
        }
        int length = m3731i().length();
        IH1 ih1 = f8379f;
        if (i > length) {
            C10738e92 c10738e92 = this.f8380c;
            if (c10738e92 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            i2 = c10738e92.f43866b.m6609d(m3731i().length());
        } else {
            C10738e92 c10738e922 = this.f8380c;
            if (c10738e922 == null) {
                AbstractC10379bz0.m10851d0("layoutResult");
                throw null;
            }
            int m6609d = c10738e922.f43866b.m6609d(i);
            i2 = m4237m(m6609d, ih1) + 1 == i ? m6609d : m6609d - 1;
        }
        if (i2 < 0) {
            return null;
        }
        return m3730h(m4237m(i2, f8378e), m4237m(i2, ih1) + 1);
    }

    /* renamed from: m */
    public final int m4237m(int i, IH1 ih1) {
        C10738e92 c10738e92 = this.f8380c;
        if (c10738e92 == null) {
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        int m29016g = c10738e92.m29016g(i);
        C10738e92 c10738e922 = this.f8380c;
        if (c10738e922 == null) {
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        if (ih1 != c10738e922.m29017h(m29016g)) {
            C10738e92 c10738e923 = this.f8380c;
            if (c10738e923 != null) {
                return c10738e923.m29016g(i);
            }
            AbstractC10379bz0.m10851d0("layoutResult");
            throw null;
        }
        if (this.f8380c != null) {
            return r6.f43866b.m6608c(i, false) - 1;
        }
        AbstractC10379bz0.m10851d0("layoutResult");
        throw null;
    }
}
