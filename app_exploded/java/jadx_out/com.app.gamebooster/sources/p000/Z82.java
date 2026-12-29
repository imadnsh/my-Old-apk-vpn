package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z82 {

    /* renamed from: a */
    public final C8380wd f19049a;

    /* renamed from: b */
    public final F92 f19050b;

    /* renamed from: c */
    public final List f19051c;

    /* renamed from: d */
    public final int f19052d;

    /* renamed from: e */
    public final boolean f19053e;

    /* renamed from: f */
    public final int f19054f;

    /* renamed from: g */
    public final InterfaceC2015cR f19055g;

    /* renamed from: h */
    public final EnumC10270bJ0 f19056h;

    /* renamed from: i */
    public final InterfaceC9033Hb0 f19057i;

    /* renamed from: j */
    public final long f19058j;

    public Z82(C8380wd c8380wd, F92 f92, List list, int i, boolean z, int i2, InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0, InterfaceC9033Hb0 interfaceC9033Hb0, long j) {
        this.f19049a = c8380wd;
        this.f19050b = f92;
        this.f19051c = list;
        this.f19052d = i;
        this.f19053e = z;
        this.f19054f = i2;
        this.f19055g = interfaceC2015cR;
        this.f19056h = enumC10270bJ0;
        this.f19057i = interfaceC9033Hb0;
        this.f19058j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z82)) {
            return false;
        }
        Z82 z82 = (Z82) obj;
        return AbstractC10379bz0.m10859k(this.f19049a, z82.f19049a) && AbstractC10379bz0.m10859k(this.f19050b, z82.f19050b) && AbstractC10379bz0.m10859k(this.f19051c, z82.f19051c) && this.f19052d == z82.f19052d && this.f19053e == z82.f19053e && this.f19054f == z82.f19054f && AbstractC10379bz0.m10859k(this.f19055g, z82.f19055g) && this.f19056h == z82.f19056h && AbstractC10379bz0.m10859k(this.f19057i, z82.f19057i) && C7945qE.m33507b(this.f19058j, z82.f19058j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f19058j) + ((this.f19057i.hashCode() + ((this.f19056h.hashCode() + ((this.f19055g.hashCode() + GD0.m2519a(this.f19054f, AbstractC13186t92.m34587e((AbstractC13186t92.m34586d(AbstractC9327Mm1.m4800g(this.f19049a.hashCode() * 31, 31, this.f19050b), 31, this.f19051c) + this.f19052d) * 31, 31, this.f19053e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f19049a) + ", style=" + this.f19050b + ", placeholders=" + this.f19051c + ", maxLines=" + this.f19052d + ", softWrap=" + this.f19053e + ", overflow=" + ((Object) AbstractC12776qh2.m33659s0(this.f19054f)) + ", density=" + this.f19055g + ", layoutDirection=" + this.f19056h + ", fontFamilyResolver=" + this.f19057i + ", constraints=" + ((Object) C7945qE.m33516k(this.f19058j)) + ')';
    }
}
