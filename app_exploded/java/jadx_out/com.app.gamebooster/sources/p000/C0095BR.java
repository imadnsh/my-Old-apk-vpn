package p000;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: BR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0095BR implements InterfaceC0228DR {

    /* renamed from: c */
    public static final C0095BR f1058c;

    /* renamed from: d */
    public static final C0095BR f1059d;

    /* renamed from: e */
    public static final C0095BR f1060e;

    /* renamed from: a */
    public final C0291ER f1061a;

    /* renamed from: b */
    public final C13497v42 f1062b = AbstractC13019s81.m34078U(new C6733i2(this, 7));

    static {
        AbstractC10369bv2.m10777P(C0506Hd.f5900p);
        AbstractC10369bv2.m10777P(C0506Hd.f5902r);
        AbstractC10369bv2.m10777P(C0506Hd.f5903s);
        AbstractC10369bv2.m10777P(C0506Hd.f5904t);
        AbstractC10369bv2.m10777P(C0506Hd.f5905u);
        AbstractC10369bv2.m10777P(C0506Hd.f5906v);
        f1058c = AbstractC10369bv2.m10777P(C0506Hd.f5907w);
        AbstractC10369bv2.m10777P(C0506Hd.f5908x);
        f1059d = AbstractC10369bv2.m10777P(C0506Hd.f5909y);
        f1060e = AbstractC10369bv2.m10777P(C0506Hd.f5910z);
        AbstractC10369bv2.m10777P(C0506Hd.f5901q);
    }

    public C0095BR(C0291ER c0291er) {
        this.f1061a = c0291er;
    }

    /* renamed from: W */
    public static void m539W(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    /* renamed from: i0 */
    public static boolean m540i0(AbstractC13206tI0 abstractC13206tI0) {
        if (!AbstractC8978Ga2.m2682V(abstractC13206tI0)) {
            return false;
        }
        List mo360l0 = abstractC13206tI0.mo360l0();
        if ((mo360l0 instanceof Collection) && mo360l0.isEmpty()) {
            return true;
        }
        Iterator it = mo360l0.iterator();
        while (it.hasNext()) {
            if (((Ig2) it.next()).mo3232c()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public static final void m541n(C0095BR c0095br, InterfaceC14276zt1 interfaceC14276zt1, StringBuilder sb) {
        boolean m593r = c0095br.m593r();
        C0291ER c0291er = c0095br.f1061a;
        if (!m593r) {
            C8392wp c8392wp = c0291er.f3380g;
            InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
            if (!((Boolean) c8392wp.getValue(c0291er, interfaceC12711qF0Arr[5])).booleanValue()) {
                List mo912f0 = interfaceC14276zt1.mo912f0();
                AbstractC10379bz0.m10864p(mo912f0, "getContextReceiverParameters(...)");
                c0095br.m546C(mo912f0, sb);
                if (c0095br.m592q().contains(EnumC0161CR.f1877g)) {
                    c0095br.m599y(sb, interfaceC14276zt1, null);
                    C13990y60 mo911e0 = interfaceC14276zt1.mo911e0();
                    if (mo911e0 != null) {
                        c0095br.m599y(sb, mo911e0, EnumC1042Pd.f11710b);
                    }
                    C13990y60 mo900J = interfaceC14276zt1.mo900J();
                    if (mo900J != null) {
                        c0095br.m599y(sb, mo900J, EnumC1042Pd.f11718j);
                    }
                    if (((EnumC13626vt1) c0291er.f3357H.getValue(c0291er, interfaceC12711qF0Arr[32])) == EnumC13626vt1.f59383b) {
                        C8801Ct1 getter = interfaceC14276zt1.getGetter();
                        if (getter != null) {
                            c0095br.m599y(sb, getter, EnumC1042Pd.f11713e);
                        }
                        C9125It1 setter = interfaceC14276zt1.getSetter();
                        if (setter != null) {
                            c0095br.m599y(sb, setter, EnumC1042Pd.f11714f);
                            List mo1413z = setter.mo1413z();
                            AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                            Ml2 ml2 = (Ml2) AbstractC8207tz.m34814j1(mo1413z);
                            AbstractC10379bz0.m10862n(ml2);
                            c0095br.m599y(sb, ml2, EnumC1042Pd.f11717i);
                        }
                    }
                }
                C0621JR visibility = interfaceC14276zt1.getVisibility();
                AbstractC10379bz0.m10864p(visibility, "getVisibility(...)");
                c0095br.m582g0(visibility, sb);
                c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1884n) && interfaceC14276zt1.isConst(), "const");
                c0095br.m554K(interfaceC14276zt1, sb);
                c0095br.m556M(interfaceC14276zt1, sb);
                c0095br.m562S(interfaceC14276zt1, sb);
                c0095br.m557N(sb, c0095br.m592q().contains(EnumC0161CR.f1885o) && interfaceC14276zt1.mo914g0(), "lateinit");
                c0095br.m553J(interfaceC14276zt1, sb);
            }
            c0095br.m576d0(interfaceC14276zt1, sb, false);
            List typeParameters = interfaceC14276zt1.getTypeParameters();
            AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
            c0095br.m574c0(typeParameters, sb, true);
            c0095br.m564U(interfaceC14276zt1, sb);
        }
        c0095br.m559P(interfaceC14276zt1, sb, true);
        sb.append(": ");
        AbstractC13206tI0 type = interfaceC14276zt1.getType();
        AbstractC10379bz0.m10864p(type, "getType(...)");
        sb.append(c0095br.m566X(type));
        c0095br.m565V(interfaceC14276zt1, sb);
        c0095br.m551H(interfaceC14276zt1, sb);
        List typeParameters2 = interfaceC14276zt1.getTypeParameters();
        AbstractC10379bz0.m10864p(typeParameters2, "getTypeParameters(...)");
        c0095br.m584h0(typeParameters2, sb);
    }

    /* renamed from: v */
    public static N01 m542v(QY0 qy0) {
        if (qy0 instanceof InterfaceC6464dx) {
            return ((InterfaceC6464dx) qy0).mo4957b() == EnumC7707mx.f52834b ? N01.f9828e : N01.f9825b;
        }
        InterfaceC7602lM mo521f = qy0.mo521f();
        InterfaceC6464dx interfaceC6464dx = mo521f instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo521f : null;
        if (interfaceC6464dx != null && (qy0 instanceof InterfaceC7703mt)) {
            InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) qy0;
            Collection mo913g = interfaceC7703mt.mo913g();
            AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
            if (!mo913g.isEmpty() && interfaceC6464dx.mo916k() != N01.f9825b) {
                return N01.f9827d;
            }
            if (interfaceC6464dx.mo4957b() != EnumC7707mx.f52834b || AbstractC10379bz0.m10859k(interfaceC7703mt.getVisibility(), AbstractC0696KR.f7906a)) {
                return N01.f9825b;
            }
            N01 mo916k = interfaceC7703mt.mo916k();
            N01 n01 = N01.f9828e;
            return mo916k == n01 ? n01 : N01.f9827d;
        }
        return N01.f9825b;
    }

    /* renamed from: A */
    public final void m544A(InterfaceC0063Ax interfaceC0063Ax, StringBuilder sb) {
        List mo394i = interfaceC0063Ax.mo394i();
        AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
        List parameters = interfaceC0063Ax.mo2811o().getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        if (m596u() && interfaceC0063Ax.mo395r() && parameters.size() > mo394i.size()) {
            sb.append(" /*captured type parameters: ");
            m572b0(parameters.subList(mo394i.size(), parameters.size()), sb);
            sb.append("*/");
        }
    }

    /* renamed from: B */
    public final String m545B(AbstractC0682KD abstractC0682KD) {
        C0291ER c0291er = this.f1061a;
        Function1 function1 = (Function1) c0291er.f3395v.getValue(c0291er, C0291ER.f3349Y[20]);
        if (function1 != null) {
            return (String) function1.invoke(abstractC0682KD);
        }
        if (abstractC0682KD instanceof C7552ki) {
            Iterable iterable = (Iterable) ((C7552ki) abstractC0682KD).f7786a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String m545B = m545B((AbstractC0682KD) it.next());
                if (m545B != null) {
                    arrayList.add(m545B);
                }
            }
            return AbstractC8207tz.m34802X0(arrayList, ", ", "{", "}", null, 56);
        }
        if (abstractC0682KD instanceof C1241Sd) {
            return AbstractC13814x12.m35606R0(m598x((InterfaceC0569Id) ((C1241Sd) abstractC0682KD).f7786a, null), "@");
        }
        if (!(abstractC0682KD instanceof C11565jE0)) {
            return abstractC0682KD.toString();
        }
        AbstractC11402iE0 abstractC11402iE0 = (AbstractC11402iE0) ((C11565jE0) abstractC0682KD).f7786a;
        if (abstractC11402iE0 instanceof C11076gE0) {
            return ((C11076gE0) abstractC11402iE0).f45451a + "::class";
        }
        if (!(abstractC11402iE0 instanceof C11239hE0)) {
            throw new NoWhenBranchMatchedException();
        }
        C11239hE0 c11239hE0 = (C11239hE0) abstractC11402iE0;
        String str = c11239hE0.f46185a.f53643a.m32095a().f13237a.f14001a;
        int i = c11239hE0.f46185a.f53644b;
        for (int i2 = 0; i2 < i; i2++) {
            str = AbstractC9327Mm1.m4803j('>', "kotlin.Array<", str);
        }
        return AbstractC0804Lz.m4593j(str, "::class");
    }

    /* renamed from: C */
    public final void m546C(List list, StringBuilder sb) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            C11251hK0 c11251hK0 = (C11251hK0) it.next();
            m599y(sb, c11251hK0, EnumC1042Pd.f11715g);
            AbstractC13206tI0 type = c11251hK0.getType();
            AbstractC10379bz0.m10864p(type, "getType(...)");
            sb.append(m550G(type));
            if (i == Uv2.m7475H(list)) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    /* renamed from: D */
    public final void m547D(StringBuilder sb, KU1 ku1) {
        m599y(sb, ku1, null);
        if (AbstractC12602pe0.m33328C(ku1)) {
            boolean z = ku1 instanceof T10;
            C0291ER c0291er = this.f1061a;
            if (z && ((T10) ku1).f14318d.f16676b && ((Boolean) c0291er.f3371V.getValue(c0291er, C0291ER.f3349Y[47])).booleanValue()) {
                X10 x10 = X10.f17359a;
                if (z) {
                    boolean z2 = ((T10) ku1).f14318d.f16676b;
                }
                InterfaceC11466ig2 mo362r0 = ku1.mo362r0();
                AbstractC10379bz0.m10863o(mo362r0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb.append(m548E(((V10) mo362r0).f15952b[0]));
            } else {
                if (!z || ((Boolean) c0291er.f3373X.getValue(c0291er, C0291ER.f3349Y[49])).booleanValue()) {
                    sb.append(ku1.mo362r0().toString());
                } else {
                    sb.append(((T10) ku1).f14322h);
                }
                sb.append(m567Y(ku1.mo360l0()));
            }
        } else {
            InterfaceC11466ig2 mo362r02 = ku1.mo362r0();
            InterfaceC8602zx mo1043c = ku1.mo362r0().mo1043c();
            C7473jU m2698h = AbstractC8978Ga2.m2698h(ku1, mo1043c instanceof InterfaceC0063Ax ? (InterfaceC0063Ax) mo1043c : null, 0);
            if (m2698h == null) {
                sb.append(m568Z(mo362r02));
                sb.append(m567Y(ku1.mo360l0()));
            } else {
                m563T(sb, m2698h);
            }
        }
        if (ku1.mo363t0()) {
            sb.append("?");
        }
        if (ku1 instanceof C8568zQ) {
            sb.append(" & Any");
        }
    }

    /* renamed from: E */
    public final String m548E(String str) {
        int ordinal = m594s().ordinal();
        if (ordinal == 0) {
            return str;
        }
        if (ordinal == 1) {
            return AbstractC8323vk.m35203n("<font color=red><b>", str, "</b></font>");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: F */
    public final String m549F(String str, String str2, AbstractC11247hI0 abstractC11247hI0) {
        AbstractC10379bz0.m10865q(str, "lowerRendered");
        AbstractC10379bz0.m10865q(str2, "upperRendered");
        if (AbstractC12602pe0.m33352a0(str, str2)) {
            return E12.m1735v0(str2, "(", false) ? AbstractC8323vk.m35203n("(", str, ")!") : str.concat("!");
        }
        String m35621g1 = AbstractC13814x12.m35621g1(m591p().mo940a(abstractC11247hI0.m30014j(FZ1.f4315C), this), "Collection");
        String m33341P = AbstractC12602pe0.m33341P(str, m35621g1.concat("Mutable"), str2, m35621g1, m35621g1.concat("(Mutable)"));
        if (m33341P != null) {
            return m33341P;
        }
        String m33341P2 = AbstractC12602pe0.m33341P(str, m35621g1.concat("MutableMap.MutableEntry"), str2, m35621g1.concat("Map.Entry"), m35621g1.concat("(Mutable)Map.(Mutable)Entry"));
        if (m33341P2 != null) {
            return m33341P2;
        }
        String m35621g12 = AbstractC13814x12.m35621g1(m591p().mo940a(abstractC11247hI0.m30015k("Array"), this), "Array");
        String m33341P3 = AbstractC12602pe0.m33341P(str, m35621g12.concat(m590o("Array<")), str2, m35621g12.concat(m590o("Array<out ")), m35621g12.concat(m590o("Array<(out) ")));
        if (m33341P3 != null) {
            return m33341P3;
        }
        return "(" + str + ".." + str2 + ')';
    }

    /* renamed from: G */
    public final String m550G(AbstractC13206tI0 abstractC13206tI0) {
        String m566X = m566X(abstractC13206tI0);
        return ((!m540i0(abstractC13206tI0) || Ug2.m7392e(abstractC13206tI0)) && !(abstractC13206tI0 instanceof C8568zQ)) ? m566X : AbstractC9327Mm1.m4803j(')', "(", m566X);
    }

    /* renamed from: H */
    public final void m551H(Pl2 pl2, StringBuilder sb) {
        AbstractC0682KD mo909b0;
        String m545B;
        C0291ER c0291er = this.f1061a;
        if (!((Boolean) c0291er.f3394u.getValue(c0291er, C0291ER.f3349Y[19])).booleanValue() || (mo909b0 = pl2.mo909b0()) == null || (m545B = m545B(mo909b0)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(m590o(m545B));
    }

    /* renamed from: I */
    public final String m552I(String str) {
        int ordinal = m594s().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            C0291ER c0291er = this.f1061a;
            if (!((Boolean) c0291er.f3372W.getValue(c0291er, C0291ER.f3349Y[48])).booleanValue()) {
                return AbstractC8323vk.m35203n("<b>", str, "</b>");
            }
        }
        return str;
    }

    /* renamed from: J */
    public final void m553J(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        String str;
        if (m592q().contains(EnumC0161CR.f1879i) && m596u() && interfaceC7703mt.mo908b() != 1) {
            sb.append("/*");
            int mo908b = interfaceC7703mt.mo908b();
            if (mo908b == 1) {
                str = "DECLARATION";
            } else if (mo908b == 2) {
                str = "FAKE_OVERRIDE";
            } else if (mo908b == 3) {
                str = "DELEGATION";
            } else {
                if (mo908b != 4) {
                    throw null;
                }
                str = "SYNTHESIZED";
            }
            sb.append(AbstractC0492HP.m3116T(str));
            sb.append("*/ ");
        }
    }

    /* renamed from: K */
    public final void m554K(QY0 qy0, StringBuilder sb) {
        m557N(sb, qy0.isExternal(), "external");
        boolean z = false;
        m557N(sb, m592q().contains(EnumC0161CR.f1882l) && qy0.mo907Z(), "expect");
        if (m592q().contains(EnumC0161CR.f1883m) && qy0.mo906P()) {
            z = true;
        }
        m557N(sb, z, "actual");
    }

    /* renamed from: L */
    public final void m555L(N01 n01, StringBuilder sb, N01 n012) {
        C0291ER c0291er = this.f1061a;
        if (((Boolean) c0291er.f3389p.getValue(c0291er, C0291ER.f3349Y[14])).booleanValue() || n01 != n012) {
            m557N(sb, m592q().contains(EnumC0161CR.f1875e), AbstractC0492HP.m3116T(n01.name()));
        }
    }

    /* renamed from: M */
    public final void m556M(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        if (AbstractC0420GR.m2616r(interfaceC7703mt) && interfaceC7703mt.mo916k() == N01.f9825b) {
            return;
        }
        C0291ER c0291er = this.f1061a;
        if (((EnumC13922xj1) c0291er.f3351B.getValue(c0291er, C0291ER.f3349Y[26])) == EnumC13922xj1.f60553a && interfaceC7703mt.mo916k() == N01.f9827d && !interfaceC7703mt.mo913g().isEmpty()) {
            return;
        }
        N01 mo916k = interfaceC7703mt.mo916k();
        AbstractC10379bz0.m10864p(mo916k, "getModality(...)");
        m555L(mo916k, sb, m542v(interfaceC7703mt));
    }

    /* renamed from: N */
    public final void m557N(StringBuilder sb, boolean z, String str) {
        if (z) {
            sb.append(m552I(str));
            sb.append(" ");
        }
    }

    /* renamed from: O */
    public final String m558O(C12352o41 c12352o41, boolean z) {
        String m590o = m590o(AbstractC12602pe0.m33339N(c12352o41));
        C0291ER c0291er = this.f1061a;
        return (((Boolean) c0291er.f3372W.getValue(c0291er, C0291ER.f3349Y[48])).booleanValue() && m594s() == ZG1.f19130b && z) ? AbstractC8323vk.m35203n("<b>", m590o, "</b>") : m590o;
    }

    /* renamed from: P */
    public final void m559P(InterfaceC7602lM interfaceC7602lM, StringBuilder sb, boolean z) {
        C12352o41 name = interfaceC7602lM.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        sb.append(m558O(name, z));
    }

    /* renamed from: Q */
    public final void m560Q(StringBuilder sb, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        C7996r c7996r = mo6344v0 instanceof C7996r ? (C7996r) mo6344v0 : null;
        if (c7996r == null) {
            m561R(sb, abstractC13206tI0);
            return;
        }
        KU1 ku1 = c7996r.f55885c;
        KU1 ku12 = c7996r.f55884b;
        C0291ER c0291er = this.f1061a;
        C8392wp c8392wp = c0291er.f3367R;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
        if (((Boolean) c8392wp.getValue(c0291er, interfaceC12711qF0Arr[42])).booleanValue()) {
            m561R(sb, ku12);
            if (((Boolean) c0291er.f3368S.getValue(c0291er, interfaceC12711qF0Arr[43])).booleanValue()) {
                ZG1 m594s = m594s();
                XG1 xg1 = ZG1.f19130b;
                if (m594s == xg1) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                m561R(sb, ku1);
                sb.append(" */");
                if (m594s() == xg1) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        m561R(sb, ku1);
        if (((Boolean) c0291er.f3366Q.getValue(c0291er, interfaceC12711qF0Arr[41])).booleanValue()) {
            ZG1 m594s2 = m594s();
            XG1 xg12 = ZG1.f19130b;
            if (m594s2 == xg12) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            m561R(sb, ku12);
            sb.append(" */");
            if (m594s() == xg12) {
                sb.append("</i></font>");
            }
        }
    }

    /* renamed from: R */
    public final void m561R(StringBuilder sb, AbstractC13206tI0 abstractC13206tI0) {
        C12352o41 c12352o41;
        String m590o;
        C0291ER c0291er = this.f1061a;
        if ((abstractC13206tI0 instanceof RM0) && c0291er.m1888n()) {
            C13550vR0 c13550vR0 = ((RM0) abstractC13206tI0).f13059d;
            if (c13550vR0.f58442c == EnumC13876xR0.f60372a || c13550vR0.f58442c == EnumC13876xR0.f60373b) {
                sb.append("<Not computed yet>");
                return;
            }
        }
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            sb.append(((W80) mo6344v0).mo7853A0(this, this));
            return;
        }
        if (!(mo6344v0 instanceof KU1)) {
            throw new NoWhenBranchMatchedException();
        }
        KU1 ku1 = (KU1) mo6344v0;
        if (ku1.equals(Ug2.f15642b) || ku1.mo362r0() == Ug2.f15641a.f14316b) {
            sb.append("???");
            return;
        }
        InterfaceC11466ig2 mo362r0 = ku1.mo362r0();
        if ((mo362r0 instanceof V10) && ((V10) mo362r0).f15951a == W10.f16658j) {
            if (!((Boolean) c0291er.f3393t.getValue(c0291er, C0291ER.f3349Y[18])).booleanValue()) {
                sb.append("???");
                return;
            }
            InterfaceC11466ig2 mo362r02 = ku1.mo362r0();
            AbstractC10379bz0.m10863o(mo362r02, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(m548E(((V10) mo362r02).f15952b[0]));
            return;
        }
        if (AbstractC12602pe0.m33328C(ku1)) {
            m547D(sb, ku1);
            return;
        }
        if (!m540i0(ku1)) {
            m547D(sb, ku1);
            return;
        }
        int length = sb.length();
        ((C0095BR) this.f1062b.getValue()).m599y(sb, ku1, null);
        boolean z = sb.length() != length;
        AbstractC13206tI0 m2678Q = AbstractC8978Ga2.m2678Q(ku1);
        List m2674G = AbstractC8978Ga2.m2674G(ku1);
        boolean m2684Z = AbstractC8978Ga2.m2684Z(ku1);
        boolean mo363t0 = ku1.mo363t0();
        boolean z2 = mo363t0 || (z && m2678Q != null);
        if (z2) {
            if (m2684Z) {
                sb.insert(length, '(');
            } else {
                if (z) {
                    AbstractC10379bz0.m10830M(AbstractC13814x12.m35600L0(sb));
                    if (sb.charAt(AbstractC13814x12.m35593E0(sb) - 1) != ')') {
                        sb.insert(AbstractC13814x12.m35593E0(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        m557N(sb, m2684Z, "suspend");
        if (!m2674G.isEmpty()) {
            sb.append("context(");
            Iterator it = m2674G.subList(0, Uv2.m7475H(m2674G)).iterator();
            while (it.hasNext()) {
                m560Q(sb, (AbstractC13206tI0) it.next());
                sb.append(", ");
            }
            m560Q(sb, (AbstractC13206tI0) AbstractC8207tz.m34804Z0(m2674G));
            sb.append(") ");
        }
        if (m2678Q != null) {
            boolean z3 = (m540i0(m2678Q) && !m2678Q.mo363t0()) || AbstractC8978Ga2.m2684Z(m2678Q) || !m2678Q.getAnnotations().isEmpty() || (m2678Q instanceof C8568zQ);
            if (z3) {
                sb.append("(");
            }
            m560Q(sb, m2678Q);
            if (z3) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!AbstractC8978Ga2.m2682V(ku1) || ku1.getAnnotations().mo4982Q(FZ1.f4361p) == null || ku1.mo360l0().size() > 1) {
            int i = 0;
            for (Ig2 ig2 : AbstractC8978Ga2.m2680T(ku1)) {
                int i2 = i + 1;
                if (i > 0) {
                    sb.append(", ");
                }
                if (((Boolean) c0291er.f3370U.getValue(c0291er, C0291ER.f3349Y[45])).booleanValue()) {
                    AbstractC13206tI0 mo3231b = ig2.mo3231b();
                    AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                    c12352o41 = AbstractC8978Ga2.m2670C(mo3231b);
                } else {
                    c12352o41 = null;
                }
                if (c12352o41 != null) {
                    sb.append(m558O(c12352o41, false));
                    sb.append(": ");
                }
                AbstractC10379bz0.m10865q(ig2, "typeProjection");
                StringBuilder sb2 = new StringBuilder();
                AbstractC8207tz.m34801W0(Uv2.m7483R(ig2), sb2, ", ", null, null, new C0029AR(this, 0), 60);
                sb.append(sb2.toString());
                i = i2;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        int ordinal = m594s().ordinal();
        if (ordinal == 0) {
            m590o = m590o("->");
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            m590o = "&rarr;";
        }
        sb.append(m590o);
        sb.append(" ");
        AbstractC8978Ga2.m2682V(ku1);
        AbstractC13206tI0 mo3231b2 = ((Ig2) AbstractC8207tz.m34804Z0(ku1.mo360l0())).mo3231b();
        AbstractC10379bz0.m10864p(mo3231b2, "getType(...)");
        m560Q(sb, mo3231b2);
        if (z2) {
            sb.append(")");
        }
        if (mo363t0) {
            sb.append("?");
        }
    }

    /* renamed from: S */
    public final void m562S(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        if (m592q().contains(EnumC0161CR.f1876f) && !interfaceC7703mt.mo913g().isEmpty()) {
            C0291ER c0291er = this.f1061a;
            if (((EnumC13922xj1) c0291er.f3351B.getValue(c0291er, C0291ER.f3349Y[26])) != EnumC13922xj1.f60554b) {
                m557N(sb, true, "override");
                if (m596u()) {
                    sb.append("/*");
                    sb.append(interfaceC7703mt.mo913g().size());
                    sb.append("*/ ");
                }
            }
        }
    }

    /* renamed from: T */
    public final void m563T(StringBuilder sb, C7473jU c7473jU) {
        C7473jU c7473jU2 = (C7473jU) c7473jU.f50022d;
        InterfaceC0063Ax interfaceC0063Ax = (InterfaceC0063Ax) c7473jU.f50020b;
        if (c7473jU2 != null) {
            m563T(sb, c7473jU2);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            C12352o41 name = interfaceC0063Ax.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            sb.append(m558O(name, false));
        } else {
            InterfaceC11466ig2 mo2811o = interfaceC0063Ax.mo2811o();
            AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
            sb.append(m568Z(mo2811o));
        }
        sb.append(m567Y((List) c7473jU.f50021c));
    }

    /* renamed from: U */
    public final void m564U(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        C11251hK0 mo899I = interfaceC7703mt.mo899I();
        if (mo899I != null) {
            m599y(sb, mo899I, EnumC1042Pd.f11715g);
            AbstractC13206tI0 type = mo899I.getType();
            AbstractC10379bz0.m10864p(type, "getType(...)");
            sb.append(m550G(type));
            sb.append(".");
        }
    }

    /* renamed from: V */
    public final void m565V(InterfaceC7703mt interfaceC7703mt, StringBuilder sb) {
        C11251hK0 mo899I;
        C0291ER c0291er = this.f1061a;
        if (((Boolean) c0291er.f3355F.getValue(c0291er, C0291ER.f3349Y[30])).booleanValue() && (mo899I = interfaceC7703mt.mo899I()) != null) {
            sb.append(" on ");
            AbstractC13206tI0 type = mo899I.getType();
            AbstractC10379bz0.m10864p(type, "getType(...)");
            sb.append(m566X(type));
        }
    }

    /* renamed from: X */
    public final String m566X(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        StringBuilder sb = new StringBuilder();
        C0291ER c0291er = this.f1061a;
        m560Q(sb, (AbstractC13206tI0) ((Function1) c0291er.f3398y.getValue(c0291er, C0291ER.f3349Y[23])).invoke(abstractC13206tI0));
        return sb.toString();
    }

    /* renamed from: Y */
    public final String m567Y(List list) {
        AbstractC10379bz0.m10865q(list, "typeArguments");
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m590o("<"));
        AbstractC8207tz.m34801W0(list, sb, ", ", null, null, new C0029AR(this, 0), 60);
        sb.append(m590o(">"));
        return sb.toString();
    }

    /* renamed from: Z */
    public final String m568Z(InterfaceC11466ig2 interfaceC11466ig2) {
        AbstractC10379bz0.m10865q(interfaceC11466ig2, "typeConstructor");
        InterfaceC8602zx mo1043c = interfaceC11466ig2.mo1043c();
        if ((mo1043c instanceof Eg2) || (mo1043c instanceof InterfaceC6464dx) || (mo1043c instanceof InterfaceC10161ag2)) {
            AbstractC10379bz0.m10865q(mo1043c, "klass");
            return X10.m8104f(mo1043c) ? mo1043c.mo2811o().toString() : m591p().mo940a(mo1043c, this);
        }
        if (mo1043c == null) {
            return interfaceC11466ig2 instanceof C9080Hy0 ? ((C9080Hy0) interfaceC11466ig2).m3390g(C0506Hd.f5881A) : interfaceC11466ig2.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + mo1043c.getClass()).toString());
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: a */
    public final void mo569a() {
        this.f1061a.mo569a();
    }

    /* renamed from: a0 */
    public final void m570a0(Eg2 eg2, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(m590o("<"));
        }
        if (m596u()) {
            sb.append("/*");
            sb.append(eg2.getIndex());
            sb.append("*/ ");
        }
        m557N(sb, eg2.mo1943p(), "reified");
        String str = eg2.mo1944s().f13337a;
        boolean z2 = true;
        m557N(sb, str.length() > 0, str);
        m599y(sb, eg2, null);
        m559P(eg2, sb, z);
        int size = eg2.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) eg2.getUpperBounds().iterator().next();
            if (abstractC13206tI0 == null) {
                AbstractC11247hI0.m30002a(141);
                throw null;
            }
            if (!AbstractC11247hI0.m30006y(abstractC13206tI0) || !abstractC13206tI0.mo363t0()) {
                sb.append(" : ");
                sb.append(m566X(abstractC13206tI0));
            }
        } else if (z) {
            for (AbstractC13206tI0 abstractC13206tI02 : eg2.getUpperBounds()) {
                if (abstractC13206tI02 == null) {
                    AbstractC11247hI0.m30002a(141);
                    throw null;
                }
                if (!AbstractC11247hI0.m30006y(abstractC13206tI02) || !abstractC13206tI02.mo363t0()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(m566X(abstractC13206tI02));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(m590o(">"));
        }
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: b */
    public final void mo571b() {
        this.f1061a.mo571b();
    }

    /* renamed from: b0 */
    public final void m572b0(List list, StringBuilder sb) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m570a0((Eg2) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: c */
    public final void mo573c() {
        this.f1061a.mo573c();
    }

    /* renamed from: c0 */
    public final void m574c0(List list, StringBuilder sb, boolean z) {
        C0291ER c0291er = this.f1061a;
        if (((Boolean) c0291er.f3396w.getValue(c0291er, C0291ER.f3349Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb.append(m590o("<"));
        m572b0(list, sb);
        sb.append(m590o(">"));
        if (z) {
            sb.append(" ");
        }
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: d */
    public final void mo575d(InterfaceC0194Cx interfaceC0194Cx) {
        this.f1061a.mo575d(interfaceC0194Cx);
    }

    /* renamed from: d0 */
    public final void m576d0(Pl2 pl2, StringBuilder sb, boolean z) {
        if (z || !(pl2 instanceof Ml2)) {
            sb.append(m552I(pl2.mo897H() ? "var" : "val"));
            sb.append(" ");
        }
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: e */
    public final void mo577e() {
        this.f1061a.mo577e();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m578e0(p000.Ml2 r11, boolean r12, java.lang.StringBuilder r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0095BR.m578e0(Ml2, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: f */
    public final Set mo579f() {
        return this.f1061a.mo579f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        if (r9 == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m580f0(java.util.Collection r8, boolean r9, java.lang.StringBuilder r10) {
        /*
            r7 = this;
            ER r0 = r7.f1061a
            wp r1 = r0.f3354E
            qF0[] r2 = p000.C0291ER.f3349Y
            r3 = 29
            r2 = r2[r3]
            java.lang.Object r0 = r1.getValue(r0, r2)
            tl1 r0 = (p000.EnumC13276tl1) r0
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L27
            if (r0 == r2) goto L25
            r9 = 2
            if (r0 != r9) goto L1f
        L1d:
            r9 = r1
            goto L28
        L1f:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L25:
            if (r9 != 0) goto L1d
        L27:
            r9 = r2
        L28:
            int r0 = r8.size()
            zR r3 = r7.m595t()
            r3.getClass()
            java.lang.String r3 = "builder"
            p000.AbstractC10379bz0.m10865q(r10, r3)
            java.lang.String r3 = "("
            r10.append(r3)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r3 = r1
        L44:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L73
            int r4 = r3 + 1
            java.lang.Object r5 = r8.next()
            Ml2 r5 = (p000.Ml2) r5
            zR r6 = r7.m595t()
            r6.getClass()
            java.lang.String r6 = "parameter"
            p000.AbstractC10379bz0.m10865q(r5, r6)
            r7.m578e0(r5, r9, r10, r1)
            zR r5 = r7.m595t()
            r5.getClass()
            int r5 = r0 + (-1)
            if (r3 == r5) goto L71
            java.lang.String r3 = ", "
            r10.append(r3)
        L71:
            r3 = r4
            goto L44
        L73:
            zR r8 = r7.m595t()
            r8.getClass()
            java.lang.String r8 = ")"
            r10.append(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0095BR.m580f0(java.util.Collection, boolean, java.lang.StringBuilder):void");
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: g */
    public final void mo581g() {
        this.f1061a.mo581g();
    }

    /* renamed from: g0 */
    public final boolean m582g0(C0621JR c0621jr, StringBuilder sb) {
        if (!m592q().contains(EnumC0161CR.f1874d)) {
            return false;
        }
        C0291ER c0291er = this.f1061a;
        C8392wp c8392wp = c0291er.f3387n;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
        if (((Boolean) c8392wp.getValue(c0291er, interfaceC12711qF0Arr[12])).booleanValue()) {
            c0621jr = AbstractC0696KR.m4124f(c0621jr.f7134a.mo5122m());
        }
        if (!((Boolean) c0291er.f3388o.getValue(c0291er, interfaceC12711qF0Arr[13])).booleanValue() && AbstractC10379bz0.m10859k(c0621jr, AbstractC0696KR.f7915j)) {
            return false;
        }
        sb.append(m552I(c0621jr.f7134a.mo1646d()));
        sb.append(" ");
        return true;
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: h */
    public final void mo583h() {
        this.f1061a.mo583h();
    }

    /* renamed from: h0 */
    public final void m584h0(List list, StringBuilder sb) {
        C0291ER c0291er = this.f1061a;
        if (((Boolean) c0291er.f3396w.getValue(c0291er, C0291ER.f3349Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Eg2 eg2 = (Eg2) it.next();
            List upperBounds = eg2.getUpperBounds();
            AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
            for (AbstractC13206tI0 abstractC13206tI0 : AbstractC8207tz.m34792N0(upperBounds)) {
                StringBuilder sb2 = new StringBuilder();
                C12352o41 name = eg2.getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                sb2.append(m558O(name, false));
                sb2.append(" : ");
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                sb2.append(m566X(abstractC13206tI0));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(m552I("where"));
        sb.append(" ");
        AbstractC8207tz.m34801W0(arrayList, sb, ", ", null, null, null, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: i */
    public final void mo585i(Set set) {
        AbstractC10379bz0.m10865q(set, "<set-?>");
        this.f1061a.mo585i(set);
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: j */
    public final void mo586j(LinkedHashSet linkedHashSet) {
        this.f1061a.mo586j(linkedHashSet);
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: k */
    public final void mo587k(EnumC13276tl1 enumC13276tl1) {
        this.f1061a.mo587k(enumC13276tl1);
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: l */
    public final void mo588l() {
        this.f1061a.mo588l();
    }

    @Override // p000.InterfaceC0228DR
    /* renamed from: m */
    public final void mo589m() {
        YG1 yg1 = ZG1.f19129a;
        this.f1061a.mo589m();
    }

    /* renamed from: o */
    public final String m590o(String str) {
        return m594s().mo8177a(str);
    }

    /* renamed from: p */
    public final InterfaceC0194Cx m591p() {
        C0291ER c0291er = this.f1061a;
        return (InterfaceC0194Cx) c0291er.f3375b.getValue(c0291er, C0291ER.f3349Y[0]);
    }

    /* renamed from: q */
    public final Set m592q() {
        C0291ER c0291er = this.f1061a;
        return (Set) c0291er.f3378e.getValue(c0291er, C0291ER.f3349Y[3]);
    }

    /* renamed from: r */
    public final boolean m593r() {
        C0291ER c0291er = this.f1061a;
        return ((Boolean) c0291er.f3379f.getValue(c0291er, C0291ER.f3349Y[4])).booleanValue();
    }

    /* renamed from: s */
    public final ZG1 m594s() {
        C0291ER c0291er = this.f1061a;
        return (ZG1) c0291er.f3353D.getValue(c0291er, C0291ER.f3349Y[28]);
    }

    /* renamed from: t */
    public final C8569zR m595t() {
        C0291ER c0291er = this.f1061a;
        return (C8569zR) c0291er.f3352C.getValue(c0291er, C0291ER.f3349Y[27]);
    }

    /* renamed from: u */
    public final boolean m596u() {
        C0291ER c0291er = this.f1061a;
        return ((Boolean) c0291er.f3383j.getValue(c0291er, C0291ER.f3349Y[8])).booleanValue();
    }

    /* renamed from: w */
    public final String m597w(InterfaceC7602lM interfaceC7602lM) {
        InterfaceC7602lM mo521f;
        String str;
        AbstractC10379bz0.m10865q(interfaceC7602lM, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        interfaceC7602lM.mo520c0(new Q71(this), sb);
        C0291ER c0291er = this.f1061a;
        C8392wp c8392wp = c0291er.f3376c;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
        if (((Boolean) c8392wp.getValue(c0291er, interfaceC12711qF0Arr[1])).booleanValue() && !(interfaceC7602lM instanceof InterfaceC9753Uj1) && !(interfaceC7602lM instanceof InterfaceC10498ck1) && (mo521f = interfaceC7602lM.mo521f()) != null && !(mo521f instanceof InterfaceC12998s11)) {
            sb.append(" ");
            int ordinal = m594s().ordinal();
            if (ordinal == 0) {
                str = "defined in";
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(" ");
            C9630Sc0 m2605g = AbstractC0420GR.m2605g(mo521f);
            AbstractC10379bz0.m10864p(m2605g, "getFqName(...)");
            sb.append(m2605g.m6760c() ? "root package" : m590o(AbstractC12602pe0.m33340O(C9630Sc0.m6757e(m2605g))));
            if (((Boolean) c0291er.f3377d.getValue(c0291er, interfaceC12711qF0Arr[2])).booleanValue() && (mo521f instanceof InterfaceC9753Uj1) && (interfaceC7602lM instanceof InterfaceC7733nM)) {
                ((InterfaceC7733nM) interfaceC7602lM).getSource().getClass();
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public final String m598x(InterfaceC0569Id interfaceC0569Id, EnumC1042Pd enumC1042Pd) {
        C1652Yw mo4962v;
        List mo1413z;
        C0291ER c0291er = this.f1061a;
        C8392wp c8392wp = c0291er.f3363N;
        AbstractC10379bz0.m10865q(interfaceC0569Id, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (enumC1042Pd != null) {
            sb.append(enumC1042Pd.f11720a + ':');
        }
        AbstractC13206tI0 type = interfaceC0569Id.getType();
        sb.append(m566X(type));
        InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
        if (((EnumC0174Cd) c8392wp.getValue(c0291er, interfaceC12711qF0Arr[38])).f2095a) {
            Map mo2125a = interfaceC0569Id.mo2125a();
            C12994s00 c12994s00 = null;
            InterfaceC6464dx m3543d = ((Boolean) c0291er.f3358I.getValue(c0291er, interfaceC12711qF0Arr[33])).booleanValue() ? AbstractC0557IR.m3543d(interfaceC0569Id) : null;
            if (m3543d != null && (mo4962v = m3543d.mo4962v()) != null && (mo1413z = mo4962v.mo1413z()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : mo1413z) {
                    if (((Ml2) obj).m4780I0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Ml2) it.next()).getName());
                }
                c12994s00 = arrayList2;
            }
            if (c12994s00 == null) {
                c12994s00 = C12994s00.f56619a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : c12994s00) {
                if (!mo2125a.containsKey((C12352o41) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((C12352o41) it2.next()).m32911b() + " = ...");
            }
            Set<Map.Entry> entrySet = mo2125a.entrySet();
            ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(entrySet, 10));
            for (Map.Entry entry : entrySet) {
                C12352o41 c12352o41 = (C12352o41) entry.getKey();
                AbstractC0682KD abstractC0682KD = (AbstractC0682KD) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c12352o41.m32911b());
                sb2.append(" = ");
                sb2.append(!c12994s00.contains(c12352o41) ? m545B(abstractC0682KD) : "...");
                arrayList5.add(sb2.toString());
            }
            List m34818n1 = AbstractC8207tz.m34818n1(AbstractC8207tz.m34810f1(arrayList5, arrayList4));
            if (((EnumC0174Cd) c8392wp.getValue(c0291er, C0291ER.f3349Y[38])).f2096b || !m34818n1.isEmpty()) {
                AbstractC8207tz.m34801W0(m34818n1, sb, ", ", "(", ")", null, 112);
            }
        }
        if (m596u() && (AbstractC12602pe0.m33328C(type) || (type.mo362r0().mo1043c() instanceof C14162z91))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    /* renamed from: y */
    public final void m599y(StringBuilder sb, InterfaceC8037rd interfaceC8037rd, EnumC1042Pd enumC1042Pd) {
        if (m592q().contains(EnumC0161CR.f1877g)) {
            boolean z = interfaceC8037rd instanceof AbstractC13206tI0;
            C0291ER c0291er = this.f1061a;
            Set mo579f = z ? c0291er.mo579f() : (Set) c0291er.f3360K.getValue(c0291er, C0291ER.f3349Y[35]);
            Function1 function1 = (Function1) c0291er.f3362M.getValue(c0291er, C0291ER.f3349Y[37]);
            for (InterfaceC0569Id interfaceC0569Id : interfaceC8037rd.getAnnotations()) {
                if (!AbstractC8207tz.m34790L0(mo579f, interfaceC0569Id.mo3619b()) && !AbstractC10379bz0.m10859k(interfaceC0569Id.mo3619b(), FZ1.f4363r) && (function1 == null || ((Boolean) function1.invoke(interfaceC0569Id)).booleanValue())) {
                    sb.append(m598x(interfaceC0569Id, enumC1042Pd));
                    if (((Boolean) c0291er.f3359J.getValue(c0291er, C0291ER.f3349Y[34])).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }
}
