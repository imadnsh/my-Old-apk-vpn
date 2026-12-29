package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: wc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8379wc implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final C1175Rc f59813a;

    /* renamed from: b */
    public boolean f59814b;

    public C8379wc(C1175Rc c1175Rc) {
        this.f59813a = c1175Rc;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int mo937c = ((InterfaceC9674Sy0) list.get(0)).mo937c(i);
        int m7475H = Uv2.m7475H(list);
        int i2 = 1;
        if (1 <= m7475H) {
            while (true) {
                int mo937c2 = ((InterfaceC9674Sy0) list.get(i2)).mo937c(i);
                if (mo937c2 > mo937c) {
                    mo937c = mo937c2;
                }
                if (i2 == m7475H) {
                    break;
                }
                i2++;
            }
        }
        return mo937c;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int mo935N = ((InterfaceC9674Sy0) list.get(0)).mo935N(i);
        int m7475H = Uv2.m7475H(list);
        int i2 = 1;
        if (1 <= m7475H) {
            while (true) {
                int mo935N2 = ((InterfaceC9674Sy0) list.get(i2)).mo935N(i);
                if (mo935N2 > mo935N) {
                    mo935N = mo935N2;
                }
                if (i2 == m7475H) {
                    break;
                }
                i2++;
            }
        }
        return mo935N;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) list.get(i3)).mo936P(j);
            i = Math.max(i, mo936P.f44409a);
            i2 = Math.max(i2, mo936P.f44410b);
            arrayList.add(mo936P);
        }
        boolean mo1144z = interfaceC12584pX0.mo1144z();
        C1175Rc c1175Rc = this.f59813a;
        if (mo1144z) {
            this.f59814b = true;
            c1175Rc.f13235a.setValue(new C9024Gx0((4294967295L & i2) | (i << 32)));
        } else if (!this.f59814b) {
            c1175Rc.f13235a.setValue(new C9024Gx0((4294967295L & i2) | (i << 32)));
        }
        return interfaceC12584pX0.mo3059R(i, i2, C13157t00.f57499a, new C6675h9(2, arrayList));
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int mo932E = ((InterfaceC9674Sy0) list.get(0)).mo932E(i);
        int m7475H = Uv2.m7475H(list);
        int i2 = 1;
        if (1 <= m7475H) {
            while (true) {
                int mo932E2 = ((InterfaceC9674Sy0) list.get(i2)).mo932E(i);
                if (mo932E2 > mo932E) {
                    mo932E = mo932E2;
                }
                if (i2 == m7475H) {
                    break;
                }
                i2++;
            }
        }
        return mo932E;
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        if (list.isEmpty()) {
            return 0;
        }
        int mo934L = ((InterfaceC9674Sy0) list.get(0)).mo934L(i);
        int m7475H = Uv2.m7475H(list);
        int i2 = 1;
        if (1 <= m7475H) {
            while (true) {
                int mo934L2 = ((InterfaceC9674Sy0) list.get(i2)).mo934L(i);
                if (mo934L2 > mo934L) {
                    mo934L = mo934L2;
                }
                if (i2 == m7475H) {
                    break;
                }
                i2++;
            }
        }
        return mo934L;
    }
}
