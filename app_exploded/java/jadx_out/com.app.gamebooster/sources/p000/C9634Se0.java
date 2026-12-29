package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: Se0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9634Se0 extends AbstractC0935O {

    /* renamed from: l */
    public static final C7576kx f14035l = new C7576kx(GZ1.f5082l, C12352o41.m32908e("Function"));

    /* renamed from: m */
    public static final C7576kx f14036m = new C7576kx(GZ1.f5079i, C12352o41.m32908e("KFunction"));

    /* renamed from: e */
    public final C14038yR0 f14037e;

    /* renamed from: f */
    public final InterfaceC9753Uj1 f14038f;

    /* renamed from: g */
    public final AbstractC11135gf0 f14039g;

    /* renamed from: h */
    public final int f14040h;

    /* renamed from: i */
    public final C9580Re0 f14041i;

    /* renamed from: j */
    public final C9742Ue0 f14042j;

    /* renamed from: k */
    public final List f14043k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9634Se0(C14038yR0 c14038yR0, C8596zr c8596zr, AbstractC11135gf0 abstractC11135gf0, int i) {
        super(c14038yR0, abstractC11135gf0.m29805a(i));
        AbstractC10379bz0.m10865q(c8596zr, "containingDeclaration");
        this.f14037e = c14038yR0;
        this.f14038f = c8596zr;
        this.f14039g = abstractC11135gf0;
        this.f14040h = i;
        this.f14041i = new C9580Re0(this);
        this.f14042j = new C9742Ue0(c14038yR0, this);
        ArrayList arrayList = new ArrayList();
        C8754Bx0 c8754Bx0 = new C8754Bx0(1, i, 1);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(c8754Bx0, 10));
        C8700Ax0 it = c8754Bx0.iterator();
        while (it.f700c) {
            int nextInt = it.nextInt();
            arrayList.add(Fg2.m2333K0(this, Rl2.f13334d, C12352o41.m32908e("P" + nextInt), arrayList.size(), this.f14037e));
            arrayList2.add(Ti2.f14964a);
        }
        arrayList.add(Fg2.m2333K0(this, Rl2.f13335e, C12352o41.m32908e("R"), arrayList.size(), this.f14037e));
        this.f14043k = AbstractC8207tz.m34825u1(arrayList);
        C10381bz2 c10381bz2 = EnumC9688Te0.f14879a;
        AbstractC11135gf0 abstractC11135gf02 = this.f14039g;
        c10381bz2.getClass();
        AbstractC10379bz0.m10865q(abstractC11135gf02, "functionTypeKind");
        if (abstractC11135gf02.equals(C10482cf0.f22695c) || abstractC11135gf02.equals(C10972ff0.f45096c) || abstractC11135gf02.equals(C10646df0.f43514c)) {
            return;
        }
        abstractC11135gf02.equals(C10809ef0.f44283c);
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        return this.f14042j;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: N */
    public final Al2 mo4950N() {
        return null;
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: S */
    public final boolean mo4953S() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: V */
    public final boolean mo4954V() {
        return false;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: a0 */
    public final /* bridge */ /* synthetic */ InterfaceC10139aZ0 mo4956a0() {
        return ZY0.f19402b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: b */
    public final EnumC7707mx mo4957b() {
        return EnumC7707mx.f52834b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ Collection mo4958d() {
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        return this.f14038f;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return W81.f16751c;
    }

    @Override // p000.InterfaceC7733nM
    public final IX1 getSource() {
        return IX1.f6443j9;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        AbstractC10379bz0.m10864p(c0621jr, "PUBLIC");
        return c0621jr;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        return this.f14043k;
    }

    @Override // p000.QY0
    public final boolean isExternal() {
        return false;
    }

    @Override // p000.InterfaceC6464dx
    public final boolean isInline() {
        return false;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        return N01.f9828e;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return false;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        return this.f14041i;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: p0 */
    public final boolean mo4960p0() {
        return false;
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: r */
    public final boolean mo395r() {
        return false;
    }

    public final String toString() {
        String m32911b = getName().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return m32911b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final /* bridge */ /* synthetic */ C1652Yw mo4962v() {
        return null;
    }
}
