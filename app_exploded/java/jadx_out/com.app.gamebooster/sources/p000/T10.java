package p000;

import java.util.Arrays;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T10 extends KU1 {

    /* renamed from: b */
    public final InterfaceC11466ig2 f14316b;

    /* renamed from: c */
    public final Q10 f14317c;

    /* renamed from: d */
    public final W10 f14318d;

    /* renamed from: e */
    public final List f14319e;

    /* renamed from: f */
    public final boolean f14320f;

    /* renamed from: g */
    public final String[] f14321g;

    /* renamed from: h */
    public final String f14322h;

    public T10(InterfaceC11466ig2 interfaceC11466ig2, Q10 q10, W10 w10, List list, boolean z, String... strArr) {
        AbstractC10379bz0.m10865q(w10, "kind");
        AbstractC10379bz0.m10865q(list, "arguments");
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        this.f14316b = interfaceC11466ig2;
        this.f14317c = q10;
        this.f14318d = w10;
        this.f14319e = list;
        this.f14320f = z;
        this.f14321g = strArr;
        String str = w10.f16675a;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f14322h = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // p000.KU1
    /* renamed from: A0 */
    public final KU1 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return this;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: l0 */
    public final List mo360l0() {
        return this.f14319e;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: o0 */
    public final C10651dg2 mo361o0() {
        C10651dg2.f43522b.getClass();
        return C10651dg2.f43523c;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: r0 */
    public final InterfaceC11466ig2 mo362r0() {
        return this.f14316b;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        return this.f14320f;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        return this;
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        return this;
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        return this.f14317c;
    }

    @Override // p000.KU1, p000.AbstractC11967lk2
    /* renamed from: y0 */
    public final AbstractC11967lk2 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return this;
    }

    @Override // p000.KU1
    /* renamed from: z0 */
    public final KU1 mo365w0(boolean z) {
        String[] strArr = this.f14321g;
        return new T10(this.f14316b, this.f14317c, this.f14318d, this.f14319e, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
