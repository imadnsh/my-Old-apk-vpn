package p000;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: z91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14162z91 extends AbstractC6529ex {

    /* renamed from: g */
    public final boolean f61695g;

    /* renamed from: h */
    public final ArrayList f61696h;

    /* renamed from: i */
    public final C8136sx f61697i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14162z91(C14038yR0 c14038yR0, InterfaceC7927px interfaceC7927px, C12352o41 c12352o41, boolean z, int i) {
        super(c14038yR0, interfaceC7927px, c12352o41, IX1.f6443j9);
        AbstractC10379bz0.m10865q(interfaceC7927px, "container");
        this.f61695g = z;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            int nextInt = it.nextInt();
            arrayList.add(Fg2.m2333K0(this, Rl2.f13333c, C12352o41.m32908e(RequestConfiguration.MAX_AD_CONTENT_RATING_T + nextInt), nextInt, c14038yR0));
        }
        this.f61696h = arrayList;
        this.f61697i = new C8136sx(this, AbstractC8978Ga2.m2714r(this), AbstractC13019s81.m34095f0(AbstractC0557IR.m3549j(this).mo3720e().m30009e()), c14038yR0);
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        return ZY0.f19402b;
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
        return EnumC7707mx.f52833a;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final Collection mo4958d() {
        return C13972y00.f60869a;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return W81.f16751c;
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
        return this.f61696h;
    }

    @Override // p000.AbstractC6529ex, p000.QY0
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
        return N01.f9825b;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return false;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        return this.f61697i;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: p0 */
    public final boolean mo4960p0() {
        return false;
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: r */
    public final boolean mo395r() {
        return this.f61695g;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final C1652Yw mo4962v() {
        return null;
    }
}
