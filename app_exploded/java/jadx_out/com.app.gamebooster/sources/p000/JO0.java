package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JO0 extends LO0 {

    /* renamed from: a */
    public final String f7086a;

    /* renamed from: b */
    public final C11879l92 f7087b;

    /* renamed from: c */
    public final MO0 f7088c;

    public JO0(String str, C11879l92 c11879l92, MO0 mo0) {
        this.f7086a = str;
        this.f7087b = c11879l92;
        this.f7088c = mo0;
    }

    @Override // p000.LO0
    /* renamed from: a */
    public final MO0 mo3794a() {
        return this.f7088c;
    }

    @Override // p000.LO0
    /* renamed from: b */
    public final C11879l92 mo3795b() {
        return this.f7087b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JO0)) {
            return false;
        }
        JO0 jo0 = (JO0) obj;
        return AbstractC10379bz0.m10859k(this.f7086a, jo0.f7086a) && AbstractC10379bz0.m10859k(this.f7087b, jo0.f7087b) && AbstractC10379bz0.m10859k(this.f7088c, jo0.f7088c);
    }

    public final int hashCode() {
        int hashCode = this.f7086a.hashCode() * 31;
        C11879l92 c11879l92 = this.f7087b;
        int hashCode2 = (hashCode + (c11879l92 != null ? c11879l92.hashCode() : 0)) * 31;
        MO0 mo0 = this.f7088c;
        return hashCode2 + (mo0 != null ? mo0.hashCode() : 0);
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f7086a, ')');
    }
}
