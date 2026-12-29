package p000;

/* renamed from: jk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11641jk2 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public float f50311a;

    /* renamed from: b */
    public float f50312b;

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int mo937c = interfaceC9674Sy0.mo937c(i);
        int mo1649G = !Float.isNaN(this.f50312b) ? interfaceC9728Ty0.mo1649G(this.f50312b) : 0;
        return mo937c < mo1649G ? mo1649G : mo937c;
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int mo935N = interfaceC9674Sy0.mo935N(i);
        int mo1649G = !Float.isNaN(this.f50311a) ? interfaceC9728Ty0.mo1649G(this.f50311a) : 0;
        return mo935N < mo1649G ? mo1649G : mo935N;
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        int m33515j;
        int m33514i;
        if (Float.isNaN(this.f50311a) || C7945qE.m33515j(j) != 0) {
            m33515j = C7945qE.m33515j(j);
        } else {
            int mo1649G = interfaceC12584pX0.mo1649G(this.f50311a);
            m33515j = C7945qE.m33513h(j);
            if (mo1649G < 0) {
                mo1649G = 0;
            }
            if (mo1649G <= m33515j) {
                m33515j = mo1649G;
            }
        }
        int m33513h = C7945qE.m33513h(j);
        if (Float.isNaN(this.f50312b) || C7945qE.m33514i(j) != 0) {
            m33514i = C7945qE.m33514i(j);
        } else {
            int mo1649G2 = interfaceC12584pX0.mo1649G(this.f50312b);
            m33514i = C7945qE.m33512g(j);
            int i = mo1649G2 >= 0 ? mo1649G2 : 0;
            if (i <= m33514i) {
                m33514i = i;
            }
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34611a(m33515j, m33513h, m33514i, C7945qE.m33512g(j)));
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 9));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int mo932E = interfaceC9674Sy0.mo932E(i);
        int mo1649G = !Float.isNaN(this.f50312b) ? interfaceC9728Ty0.mo1649G(this.f50312b) : 0;
        return mo932E < mo1649G ? mo1649G : mo932E;
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int mo934L = interfaceC9674Sy0.mo934L(i);
        int mo1649G = !Float.isNaN(this.f50311a) ? interfaceC9728Ty0.mo1649G(this.f50311a) : 0;
        return mo934L < mo1649G ? mo1649G : mo934L;
    }
}
