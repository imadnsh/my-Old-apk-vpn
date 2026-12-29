package p000;

import java.util.Collection;

/* renamed from: rM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12888rM0 implements FN1 {

    /* renamed from: a */
    public final /* synthetic */ int f56086a;

    /* renamed from: b */
    public final /* synthetic */ FN1 f56087b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC10608dO1 f56088c;

    public /* synthetic */ C12888rM0(FN1 fn1, InterfaceC10608dO1 interfaceC10608dO1, int i) {
        this.f56086a = i;
        this.f56088c = interfaceC10608dO1;
        this.f56087b = fn1;
    }

    @Override // p000.FN1
    /* renamed from: a */
    public final float mo1881a(float f) {
        switch (this.f56086a) {
        }
        return this.f56087b.mo1881a(f);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final int m33799b(int i) {
        Object obj;
        switch (this.f56086a) {
            case 0:
                C12398oM0 m35743h = ((C13866xM0) this.f56088c).m35743h();
                if (m35743h.f53941k.isEmpty()) {
                    return 0;
                }
                int m33800c = m33800c();
                if (i > m33802e() || m33800c > i) {
                    return ((i - m33800c()) * AbstractC11188gw2.m29903g0(m35743h)) - m33801d();
                }
                ?? r0 = m35743h.f53941k;
                int size = ((Collection) r0).size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        obj = r0.get(i2);
                        if (((C12562pM0) obj).f54745a != i) {
                            i2++;
                        }
                    } else {
                        obj = null;
                    }
                }
                C12562pM0 c12562pM0 = (C12562pM0) obj;
                if (c12562pM0 != null) {
                    return c12562pM0.f54756l;
                }
                return 0;
            default:
                AbstractC9917Xk1 abstractC9917Xk1 = (AbstractC9917Xk1) this.f56088c;
                return (int) (C10987fk0.m29589s(AbstractC14007yB2.m36039p(abstractC9917Xk1) + C10987fk0.m29576l0(((abstractC9917Xk1.m8260o() * (i - ((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h())) - (((C9217Kl1) abstractC9917Xk1.f17952d.f49899d).m4181h() * abstractC9917Xk1.m8260o())) + 0), abstractC9917Xk1.f17956h, abstractC9917Xk1.f17955g) - AbstractC14007yB2.m36039p(abstractC9917Xk1));
        }
    }

    /* renamed from: c */
    public final int m33800c() {
        switch (this.f56086a) {
            case 0:
                return ((C13866xM0) this.f56088c).f60304e.f61775b.m4510h();
            default:
                return ((AbstractC9917Xk1) this.f56088c).f17953e;
        }
    }

    /* renamed from: d */
    public final int m33801d() {
        switch (this.f56086a) {
            case 0:
                return ((C13866xM0) this.f56088c).f60304e.f61776c.m4510h();
            default:
                return ((AbstractC9917Xk1) this.f56088c).f17954f;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    /* renamed from: e */
    public final int m33802e() {
        switch (this.f56086a) {
            case 0:
                C12562pM0 c12562pM0 = (C12562pM0) AbstractC8207tz.m34806b1(((C13866xM0) this.f56088c).m35743h().f53941k);
                if (c12562pM0 != null) {
                    return c12562pM0.f54745a;
                }
                return 0;
            default:
                return ((C12747qX0) AbstractC8207tz.m34804Z0(((AbstractC9917Xk1) this.f56088c).m8257l().f8158a)).f55634a;
        }
    }

    /* renamed from: f */
    public final void m33803f(int i) {
        switch (this.f56086a) {
            case 0:
                ((C13866xM0) this.f56088c).m35745k(i);
                break;
            default:
                ((AbstractC9917Xk1) this.f56088c).m8264u(i, 0 / r1.m8260o(), true);
                break;
        }
    }
}
