package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LX1 implements InterfaceC0477HC, Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final C11113gW1 f8743a;

    /* renamed from: b */
    public final int f8744b;

    /* renamed from: c */
    public final C12551pG1 f8745c;

    public LX1(C11113gW1 c11113gW1, int i, AbstractC9372Ni0 abstractC9372Ni0, C12551pG1 c12551pG1) {
        this.f8743a = c11113gW1;
        this.f8744b = i;
        this.f8745c = c12551pG1;
        abstractC9372Ni0.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LX1)) {
            return false;
        }
        LX1 lx1 = (LX1) obj;
        return lx1.f8744b == this.f8744b && lx1.f8743a.equals(this.f8743a) && lx1.f8745c.equals(this.f8745c);
    }

    public final int hashCode() {
        return this.f8745c.hashCode() + ((this.f8743a.hashCode() + (this.f8744b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new KX1(this.f8743a, this.f8744b, null, this.f8745c);
    }
}
