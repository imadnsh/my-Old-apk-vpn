package p000;

/* renamed from: s90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13021s90 extends SG0 {
    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        return Float.valueOf(m34136m(rg0, f));
    }

    /* renamed from: l */
    public final float m34135l() {
        return m34136m(this.f60587c.mo4559f(), m35838c());
    }

    /* renamed from: m */
    public final float m34136m(RG0 rg0, float f) {
        float f2;
        Object obj = rg0.f12990b;
        Object obj2 = rg0.f12990b;
        if (obj == null || rg0.f12991c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C9076Hw0 c9076Hw0 = this.f60589e;
        if (c9076Hw0 != null) {
            f2 = f;
            Float f3 = (Float) c9076Hw0.m3341G(rg0.f12995g, rg0.f12996h.floatValue(), (Float) obj2, (Float) rg0.f12991c, f2, m35839d(), this.f60588d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (rg0.f12997i == -3987645.8f) {
            rg0.f12997i = ((Float) obj2).floatValue();
        }
        float f4 = rg0.f12997i;
        if (rg0.f12998j == -3987645.8f) {
            rg0.f12998j = ((Float) rg0.f12991c).floatValue();
        }
        return AbstractC14135z01.m36263f(f4, rg0.f12998j, f2);
    }
}
