package p000;

import java.util.List;

/* renamed from: Au */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0060Au extends KU1 implements InterfaceC0386Fu {

    /* renamed from: b */
    public final Ig2 f638b;

    /* renamed from: c */
    public final C0257Du f639c;

    /* renamed from: d */
    public final boolean f640d;

    /* renamed from: e */
    public final C10651dg2 f641e;

    public C0060Au(Ig2 ig2, C0257Du c0257Du, boolean z, C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(ig2, "typeProjection");
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        this.f638b = ig2;
        this.f639c = c0257Du;
        this.f640d = z;
        this.f641e = c10651dg2;
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new C0060Au(this.f638b, this.f639c, this.f640d, c10651dg2);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return C12994s00.f56619a;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        return this.f641e;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return this.f639c;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return this.f640d;
    }

    @Override // p000.KU1
    public final String toString() {
        StringBuilder sb = new StringBuilder("Captured(");
        sb.append(this.f638b);
        sb.append(')');
        sb.append(this.f640d ? "?" : "");
        return sb.toString();
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        return new C0060Au(this.f638b.mo3233d(c14182zI0), this.f639c, this.f640d, this.f641e);
    }

    @Override // p000.KU1, p000.AbstractC11967lk2
    /* renamed from: w0 */
    public final AbstractC11967lk2 mo365w0(boolean z) {
        if (z == this.f640d) {
            return this;
        }
        return new C0060Au(this.f638b, this.f639c, z, this.f641e);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        return new C0060Au(this.f638b.mo3233d(c14182zI0), this.f639c, this.f640d, this.f641e);
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        return X10.m8099a(R10.f12853b, true, new String[0]);
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        if (z == this.f640d) {
            return this;
        }
        return new C0060Au(this.f638b, this.f639c, z, this.f641e);
    }
}
