package p000;

import java.util.List;

/* renamed from: tI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13206tI0 implements InterfaceC8037rd, InterfaceC13858xI0 {

    /* renamed from: a */
    public int f57642a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC13206tI0)) {
            return false;
        }
        AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
        if (mo363t0() == abstractC13206tI0.mo363t0()) {
            return AbstractC11188gw2.m29888Y(C13557vU1.f59082a, mo6344v0(), abstractC13206tI0.mo6344v0());
        }
        return false;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return AbstractC1630Yd.m8644a(mo361o0());
    }

    public final int hashCode() {
        int hashCode;
        int i = this.f57642a;
        if (i != 0) {
            return i;
        }
        if (AbstractC12602pe0.m33328C(this)) {
            hashCode = super.hashCode();
        } else {
            hashCode = (mo363t0() ? 1 : 0) + ((mo360l0().hashCode() + (mo362r0().hashCode() * 31)) * 31);
        }
        this.f57642a = hashCode;
        return hashCode;
    }

    /* renamed from: l0 */
    public abstract List mo360l0();

    /* renamed from: o0 */
    public abstract C10651dg2 mo361o0();

    /* renamed from: r0 */
    public abstract InterfaceC11466ig2 mo362r0();

    /* renamed from: t0 */
    public abstract boolean mo363t0();

    /* renamed from: u0 */
    public abstract AbstractC13206tI0 mo364u0(C14182zI0 c14182zI0);

    /* renamed from: v0 */
    public abstract AbstractC11967lk2 mo6344v0();

    /* renamed from: y */
    public abstract InterfaceC10139aZ0 mo367y();
}
