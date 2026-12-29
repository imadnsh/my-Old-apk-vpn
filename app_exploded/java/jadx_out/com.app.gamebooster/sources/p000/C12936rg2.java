package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: rg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12936rg2 {

    /* renamed from: a */
    public final BL0 f56317a;

    /* renamed from: b */
    public final C12936rg2 f56318b;

    /* renamed from: c */
    public final String f56319c;

    /* renamed from: d */
    public final String f56320d;

    /* renamed from: e */
    public final C13713wR0 f56321e;

    /* renamed from: f */
    public final C13713wR0 f56322f;

    /* renamed from: g */
    public final Object f56323g;

    public C12936rg2(BL0 bl0, C12936rg2 c12936rg2, List list, String str, String str2) {
        Map linkedHashMap;
        AbstractC10379bz0.m10865q(list, "typeParameterProtos");
        AbstractC10379bz0.m10865q(str, "debugName");
        this.f56317a = bl0;
        this.f56318b = c12936rg2;
        this.f56319c = str;
        this.f56320d = str2;
        C14038yR0 c14038yR0 = (C14038yR0) ((C0834MR) bl0.f987a).f9334a;
        this.f56321e = c14038yR0.m36094c(new C12610pg2(this, 0));
        this.f56322f = c14038yR0.m36094c(new C12610pg2(this, 1));
        if (list.isEmpty()) {
            linkedHashMap = C13157t00.f57499a;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                C9073Hu1 c9073Hu1 = (C9073Hu1) it.next();
                linkedHashMap.put(Integer.valueOf(c9073Hu1.f6071d), new C7676mS(this.f56317a, c9073Hu1, i));
                i++;
            }
        }
        this.f56323g = linkedHashMap;
    }

    /* renamed from: a */
    public static KU1 m33885a(KU1 ku1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC11247hI0 m7473E = Uv2.m7473E(ku1);
        InterfaceC1368Ud annotations = ku1.getAnnotations();
        AbstractC13206tI0 m2678Q = AbstractC8978Ga2.m2678Q(ku1);
        List m2674G = AbstractC8978Ga2.m2674G(ku1);
        List m34793O0 = AbstractC8207tz.m34793O0(1, AbstractC8978Ga2.m2680T(ku1));
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34793O0, 10));
        Iterator it = m34793O0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Ig2) it.next()).mo3231b());
        }
        return AbstractC8978Ga2.m2718u(m7473E, annotations, m2678Q, m2674G, arrayList, abstractC13206tI0, true).mo365w0(ku1.mo363t0());
    }

    /* renamed from: e */
    public static final ArrayList m33886e(C8803Cu1 c8803Cu1, C12936rg2 c12936rg2) {
        List list = c8803Cu1.f2273d;
        AbstractC10379bz0.m10864p(list, "getArgumentList(...)");
        List list2 = list;
        C8803Cu1 m33335J = AbstractC12602pe0.m33335J(c8803Cu1, (QU1) c12936rg2.f56317a.f990d);
        Iterable m33886e = m33335J != null ? m33886e(m33335J, c12936rg2) : null;
        if (m33886e == null) {
            m33886e = C12994s00.f56619a;
        }
        return AbstractC8207tz.m34810f1(m33886e, list2);
    }

    /* renamed from: f */
    public static C10651dg2 m33887f(List list, InterfaceC1368Ud interfaceC1368Ud, InterfaceC11466ig2 interfaceC11466ig2, InterfaceC7602lM interfaceC7602lM) {
        C10651dg2 m30025c;
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((C8100sQ) it.next()).getClass();
            if (interfaceC1368Ud.isEmpty()) {
                C10651dg2.f43522b.getClass();
                m30025c = C10651dg2.f43523c;
            } else {
                C11250hJ1 c11250hJ1 = C10651dg2.f43522b;
                List m7483R = Uv2.m7483R(new C1565Xd(interfaceC1368Ud));
                c11250hJ1.getClass();
                m30025c = C11250hJ1.m30025c(m7483R);
            }
            arrayList.add(m30025c);
        }
        ArrayList m35022u0 = AbstractC8272uz.m35022u0(arrayList);
        C10651dg2.f43522b.getClass();
        return C11250hJ1.m30025c(m35022u0);
    }

    /* renamed from: h */
    public static final InterfaceC6464dx m33888h(C12936rg2 c12936rg2, C8803Cu1 c8803Cu1, int i) {
        BL0 bl0 = c12936rg2.f56317a;
        C7576kx m10799u = AbstractC10369bv2.m10799u((InterfaceC12681q41) bl0.f988b, i);
        Pd2 m34898o0 = AbstractC13386uQ1.m34898o0(AbstractC13386uQ1.m34896m0(c8803Cu1, new C12610pg2(c12936rg2, 2)), OF1.f10758q);
        ArrayList arrayList = new ArrayList();
        Iterator it = m34898o0.iterator();
        while (true) {
            Od2 od2 = (Od2) it;
            if (!od2.hasNext()) {
                break;
            }
            arrayList.add(od2.next());
        }
        int m34890g0 = AbstractC13386uQ1.m34890g0(AbstractC13386uQ1.m34896m0(m10799u, C12773qg2.f55709b));
        while (arrayList.size() < m34890g0) {
            arrayList.add(0);
        }
        return ((C1320Ts) ((C0834MR) bl0.f987a).f9345l).m7121W(m10799u, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    public final List m33889b() {
        return AbstractC8207tz.m34825u1(this.f56323g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    public final Eg2 m33890c(int i) {
        Eg2 eg2 = (Eg2) this.f56323g.get(Integer.valueOf(i));
        if (eg2 != null) {
            return eg2;
        }
        C12936rg2 c12936rg2 = this.f56318b;
        if (c12936rg2 != null) {
            return c12936rg2.m33890c(i);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x034f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.KU1 m33891d(p000.C8803Cu1 r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12936rg2.m33891d(Cu1, boolean):KU1");
    }

    /* renamed from: g */
    public final AbstractC13206tI0 m33892g(C8803Cu1 c8803Cu1) {
        AbstractC10379bz0.m10865q(c8803Cu1, "proto");
        if ((c8803Cu1.f2272c & 2) != 2) {
            return m33891d(c8803Cu1, true);
        }
        BL0 bl0 = this.f56317a;
        String string = ((InterfaceC12681q41) bl0.f988b).getString(c8803Cu1.f2275f);
        KU1 m33891d = m33891d(c8803Cu1, true);
        C8803Cu1 m33385x = AbstractC12602pe0.m33385x(c8803Cu1, (QU1) bl0.f990d);
        AbstractC10379bz0.m10862n(m33385x);
        return ((X80) ((C0834MR) bl0.f987a).f9343j).mo8133s(c8803Cu1, string, m33891d, m33891d(m33385x, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f56319c);
        C12936rg2 c12936rg2 = this.f56318b;
        if (c12936rg2 == null) {
            str = "";
        } else {
            str = ". Child of " + c12936rg2.f56319c;
        }
        sb.append(str);
        return sb.toString();
    }
}
