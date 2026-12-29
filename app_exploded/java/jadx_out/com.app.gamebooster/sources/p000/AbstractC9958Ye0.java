package p000;

import com.safedk.android.utils.C5668j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: Ye0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC9958Ye0 extends AbstractC7800oM implements InterfaceC9850We0 {

    /* renamed from: A */
    public final InterfaceC9850We0 f18712A;

    /* renamed from: B */
    public final int f18713B;

    /* renamed from: C */
    public InterfaceC9850We0 f18714C;

    /* renamed from: D */
    public Map f18715D;

    /* renamed from: f */
    public List f18716f;

    /* renamed from: g */
    public List f18717g;

    /* renamed from: h */
    public AbstractC13206tI0 f18718h;

    /* renamed from: i */
    public List f18719i;

    /* renamed from: j */
    public C11251hK0 f18720j;

    /* renamed from: k */
    public C11251hK0 f18721k;

    /* renamed from: l */
    public N01 f18722l;

    /* renamed from: m */
    public C0621JR f18723m;

    /* renamed from: n */
    public boolean f18724n;

    /* renamed from: o */
    public boolean f18725o;

    /* renamed from: p */
    public boolean f18726p;

    /* renamed from: q */
    public boolean f18727q;

    /* renamed from: r */
    public boolean f18728r;

    /* renamed from: s */
    public boolean f18729s;

    /* renamed from: t */
    public boolean f18730t;

    /* renamed from: u */
    public boolean f18731u;

    /* renamed from: v */
    public boolean f18732v;

    /* renamed from: w */
    public boolean f18733w;

    /* renamed from: x */
    public boolean f18734x;

    /* renamed from: y */
    public Collection f18735y;

    /* renamed from: z */
    public volatile C7713n2 f18736z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9958Ye0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        super(interfaceC7602lM, interfaceC1368Ud, c12352o41, ix1);
        if (interfaceC7602lM == null) {
            m8658t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m8658t0(1);
            throw null;
        }
        if (c12352o41 == null) {
            m8658t0(2);
            throw null;
        }
        if (i == 0) {
            m8658t0(3);
            throw null;
        }
        if (ix1 == null) {
            m8658t0(4);
            throw null;
        }
        this.f18723m = AbstractC0696KR.f7914i;
        this.f18724n = false;
        this.f18725o = false;
        this.f18726p = false;
        this.f18727q = false;
        this.f18728r = false;
        this.f18729s = false;
        this.f18730t = false;
        this.f18731u = false;
        this.f18732v = false;
        this.f18733w = true;
        this.f18734x = false;
        this.f18735y = null;
        this.f18736z = null;
        this.f18714C = null;
        this.f18715D = null;
        this.f18712A = interfaceC9850We0 == null ? this : interfaceC9850We0;
        this.f18713B = i;
    }

    /* renamed from: L0 */
    public static ArrayList m8657L0(InterfaceC9850We0 interfaceC9850We0, List list, Qg2 qg2, boolean z, boolean z2, boolean[] zArr) {
        if (list == null) {
            m8658t0(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ml2 ml2 = (Ml2) it.next();
            Ml2 ml22 = ml2;
            AbstractC13206tI0 type = ml22.getType();
            Rl2 rl2 = Rl2.f13334d;
            AbstractC13206tI0 m6080i = qg2.m6080i(type, rl2);
            AbstractC13206tI0 abstractC13206tI0 = ml2.f9619k;
            AbstractC13206tI0 m6080i2 = abstractC13206tI0 == null ? null : qg2.m6080i(abstractC13206tI0, rl2);
            if (m6080i == null) {
                return null;
            }
            if ((m6080i != ml22.getType() || abstractC13206tI0 != m6080i2) && zArr != null) {
                zArr[0] = true;
            }
            C6733i2 c6733i2 = ml2 instanceof Ll2 ? new C6733i2((List) ((Ll2) ml2).f8925m.getValue(), 13) : null;
            Ml2 ml23 = z ? null : ml2;
            int i = ml2.f9615g;
            InterfaceC1368Ud annotations = ml2.getAnnotations();
            C12352o41 name = ml2.getName();
            boolean m4780I0 = ml2.m4780I0();
            boolean z3 = ml2.f9617i;
            boolean z4 = ml2.f9618j;
            IX1 source = z2 ? ml2.getSource() : IX1.f6443j9;
            AbstractC10379bz0.m10865q(annotations, "annotations");
            AbstractC10379bz0.m10865q(name, "name");
            AbstractC10379bz0.m10865q(source, "source");
            arrayList.add(c6733i2 == null ? new Ml2(interfaceC9850We0, ml23, i, annotations, name, m6080i, m4780I0, z3, z4, m6080i2, source) : new Ll2(interfaceC9850We0, ml23, i, annotations, name, m6080i, m4780I0, z3, z4, m6080i2, source, c6733i2));
        }
        return arrayList;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m8658t0(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i2 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = C5668j.f41191c;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(format);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: E */
    public final C11251hK0 mo896E() {
        return this.f18721k;
    }

    /* renamed from: H0 */
    public final InterfaceC9850We0 m8659H0(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr) {
        InterfaceC9850We0 build = mo192m0().mo7706t(interfaceC7602lM).mo7703p(n01).mo7701k(c0621jr).mo7698d(2).mo7702l().build();
        if (build != null) {
            return build;
        }
        m8658t0(26);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: I */
    public final C11251hK0 mo899I() {
        return this.f18720j;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public AU1 mo895C(InterfaceC7602lM interfaceC7602lM, N01 n01, C0621JR c0621jr) {
        return (AU1) m8659H0(interfaceC7602lM, n01, c0621jr);
    }

    /* renamed from: J0 */
    public abstract AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* renamed from: K0 */
    public AbstractC9958Ye0 mo8660K0(C9904Xe0 c9904Xe0) {
        ?? r13;
        C11251hK0 c11251hK0;
        ?? r16;
        C11251hK0 c11251hK02;
        AbstractC13206tI0 m6080i;
        boolean[] zArr = new boolean[1];
        InterfaceC1368Ud m3134r = c9904Xe0.f17823s != null ? AbstractC0492HP.m3134r(getAnnotations(), c9904Xe0.f17823s) : getAnnotations();
        InterfaceC7602lM interfaceC7602lM = c9904Xe0.f17806b;
        InterfaceC9850We0 interfaceC9850We0 = c9904Xe0.f17809e;
        int i = c9904Xe0.f17810f;
        C12352o41 c12352o41 = c9904Xe0.f17816l;
        IX1 source = c9904Xe0.f17819o ? ((AbstractC7800oM) (interfaceC9850We0 != null ? interfaceC9850We0 : mo191a())).getSource() : IX1.f6443j9;
        if (source == null) {
            m8658t0(27);
            throw null;
        }
        AbstractC9958Ye0 mo186J0 = mo186J0(i, m3134r, interfaceC7602lM, interfaceC9850We0, c12352o41, source);
        List list = c9904Xe0.f17822r;
        if (list == null) {
            list = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!list.isEmpty());
        ArrayList arrayList = new ArrayList(list.size());
        Qg2 m29895c0 = AbstractC11188gw2.m29895c0(list, c9904Xe0.f17805a, mo186J0, arrayList, zArr);
        if (m29895c0 != null) {
            ArrayList arrayList2 = new ArrayList();
            if (!c9904Xe0.f17812h.isEmpty()) {
                int i2 = 0;
                for (C11251hK0 c11251hK03 : c9904Xe0.f17812h) {
                    AbstractC13206tI0 m6080i2 = m29895c0.m6080i(c11251hK03.getType(), Rl2.f13334d);
                    if (m6080i2 == null) {
                        break;
                    }
                    int i3 = i2 + 1;
                    arrayList2.add(AbstractC12776qh2.m33662u(mo186J0, m6080i2, ((C7522kF) c11251hK03.m30037H0()).m31900F0(), c11251hK03.getAnnotations(), i2));
                    zArr[0] = zArr[0] | (m6080i2 != c11251hK03.getType());
                    i2 = i3;
                }
            }
            C11251hK0 c11251hK04 = c9904Xe0.f17813i;
            if (c11251hK04 != null) {
                AbstractC13206tI0 m6080i3 = m29895c0.m6080i(c11251hK04.getType(), Rl2.f13334d);
                if (m6080i3 != null) {
                    c9904Xe0.f17813i.m30037H0();
                    C11251hK0 c11251hK05 = new C11251hK0(mo186J0, new Q40(mo186J0, m6080i3), c9904Xe0.f17813i.getAnnotations());
                    zArr[0] = (m6080i3 != c9904Xe0.f17813i.getType()) | zArr[0];
                    r13 = 0;
                    c11251hK0 = c11251hK05;
                }
            } else {
                r13 = 0;
                c11251hK0 = null;
            }
            C11251hK0 c11251hK06 = c9904Xe0.f17814j;
            if (c11251hK06 != null) {
                C11251hK0 mo910c = c11251hK06.mo910c(m29895c0);
                if (mo910c != null) {
                    zArr[r13] = zArr[r13] | (mo910c != c9904Xe0.f17814j ? true : r13);
                    r16 = r13;
                    c11251hK02 = mo910c;
                }
            } else {
                r16 = r13;
                c11251hK02 = null;
            }
            ArrayList m8657L0 = m8657L0(mo186J0, c9904Xe0.f17811g, m29895c0, c9904Xe0.f17820p, c9904Xe0.f17819o, zArr);
            if (m8657L0 != null && (m6080i = m29895c0.m6080i(c9904Xe0.f17815k, Rl2.f13335e)) != null) {
                boolean z = zArr[r16] | (m6080i != c9904Xe0.f17815k ? true : r16);
                zArr[r16] = z;
                if (!z && c9904Xe0.f17827w) {
                    return this;
                }
                mo186J0.mo187M0(c11251hK0, c11251hK02, arrayList2, arrayList, m8657L0, m6080i, c9904Xe0.f17807c, c9904Xe0.f17808d);
                mo186J0.f18724n = this.f18724n;
                mo186J0.f18725o = this.f18725o;
                mo186J0.f18726p = this.f18726p;
                mo186J0.f18727q = this.f18727q;
                mo186J0.f18728r = this.f18728r;
                mo186J0.f18732v = this.f18732v;
                mo186J0.f18729s = this.f18729s;
                mo186J0.mo8663P0(this.f18733w);
                mo186J0.f18730t = c9904Xe0.f17821q;
                mo186J0.f18731u = c9904Xe0.f17824t;
                Boolean bool = c9904Xe0.f17826v;
                mo186J0.mo8664Q0(bool != null ? bool.booleanValue() : this.f18734x);
                if (!c9904Xe0.f17825u.isEmpty() || this.f18715D != null) {
                    LinkedHashMap linkedHashMap = c9904Xe0.f17825u;
                    Map map = this.f18715D;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            if (!linkedHashMap.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    if (linkedHashMap.size() == 1) {
                        mo186J0.f18715D = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                    } else {
                        mo186J0.f18715D = linkedHashMap;
                    }
                }
                if (c9904Xe0.f17818n || this.f18714C != null) {
                    InterfaceC9850We0 interfaceC9850We02 = this.f18714C;
                    if (interfaceC9850We02 == null) {
                        interfaceC9850We02 = this;
                    }
                    mo186J0.f18714C = interfaceC9850We02.mo910c(m29895c0);
                }
                if (c9904Xe0.f17817m && !mo191a().mo913g().isEmpty()) {
                    if (c9904Xe0.f17805a.mo2027e()) {
                        C7713n2 c7713n2 = this.f18736z;
                        if (c7713n2 != null) {
                            mo186J0.f18736z = c7713n2;
                            return mo186J0;
                        }
                        mo186J0.mo915j0(mo913g());
                        return mo186J0;
                    }
                    mo186J0.f18736z = new C7713n2(this, m29895c0, 5);
                }
                return mo186J0;
            }
        }
        return null;
    }

    /* renamed from: M0 */
    public void mo187M0(C11251hK0 c11251hK0, C11251hK0 c11251hK02, List list, List list2, List list3, AbstractC13206tI0 abstractC13206tI0, N01 n01, C0621JR c0621jr) {
        if (list == null) {
            m8658t0(5);
            throw null;
        }
        if (list2 == null) {
            m8658t0(6);
            throw null;
        }
        if (list3 == null) {
            m8658t0(7);
            throw null;
        }
        if (c0621jr == null) {
            m8658t0(8);
            throw null;
        }
        this.f18716f = AbstractC8207tz.m34825u1(list2);
        this.f18717g = AbstractC8207tz.m34825u1(list3);
        this.f18718h = abstractC13206tI0;
        this.f18722l = n01;
        this.f18723m = c0621jr;
        this.f18720j = c11251hK0;
        this.f18721k = c11251hK02;
        this.f18719i = list;
        for (int i = 0; i < list2.size(); i++) {
            Eg2 eg2 = (Eg2) list2.get(i);
            if (eg2.getIndex() != i) {
                throw new IllegalStateException(eg2 + " index is " + eg2.getIndex() + " but position is " + i);
            }
        }
        for (int i2 = 0; i2 < list3.size(); i2++) {
            Ml2 ml2 = (Ml2) list3.get(i2);
            if (ml2.f9615g != i2) {
                throw new IllegalStateException(ml2 + "index is " + ml2.f9615g + " but position is " + i2);
            }
        }
    }

    /* renamed from: N0 */
    public final C9904Xe0 m8661N0(Qg2 qg2) {
        if (qg2 != null) {
            return new C9904Xe0(this, qg2.m6078f(), mo521f(), mo916k(), getVisibility(), mo908b(), mo1413z(), mo912f0(), this.f18720j, getReturnType());
        }
        m8658t0(24);
        throw null;
    }

    /* renamed from: O0 */
    public final void m8662O0(C1752aS c1752aS, Object obj) {
        if (this.f18715D == null) {
            this.f18715D = new LinkedHashMap();
        }
        this.f18715D.put(c1752aS, obj);
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    /* renamed from: P0 */
    public void mo8663P0(boolean z) {
        this.f18733w = z;
    }

    /* renamed from: Q0 */
    public void mo8664Q0(boolean z) {
        this.f18734x = z;
    }

    /* renamed from: R0 */
    public final void m8665R0(KU1 ku1) {
        if (ku1 != null) {
            this.f18718h = ku1;
        } else {
            m8658t0(11);
            throw null;
        }
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: X */
    public boolean mo4879X() {
        return this.f18734x;
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return this.f18729s;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public InterfaceC9850We0 mo191a() {
        InterfaceC9850We0 interfaceC9850We0 = this.f18712A;
        InterfaceC9850We0 mo191a = interfaceC9850We0 == this ? this : interfaceC9850We0.mo191a();
        if (mo191a != null) {
            return mo191a;
        }
        m8658t0(20);
        throw null;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: b */
    public final int mo908b() {
        int i = this.f18713B;
        if (i != 0) {
            return i;
        }
        m8658t0(21);
        throw null;
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5904r(this, obj);
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: d0 */
    public final InterfaceC9850We0 mo7976d0() {
        return this.f18714C;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: f0 */
    public final List mo912f0() {
        List list = this.f18719i;
        if (list != null) {
            return list;
        }
        m8658t0(13);
        throw null;
    }

    @Override // p000.InterfaceC7703mt
    /* renamed from: g */
    public Collection mo913g() {
        C7713n2 c7713n2 = this.f18736z;
        if (c7713n2 != null) {
            this.f18735y = (Collection) c7713n2.invoke();
            this.f18736z = null;
        }
        Collection collection = this.f18735y;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        m8658t0(14);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    public AbstractC13206tI0 getReturnType() {
        return this.f18718h;
    }

    @Override // p000.InterfaceC7564kt
    public final List getTypeParameters() {
        List list = this.f18716f;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p000.InterfaceC7953qM, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = this.f18723m;
        if (c0621jr != null) {
            return c0621jr;
        }
        m8658t0(16);
        throw null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: i0 */
    public final boolean mo7977i0() {
        return this.f18730t;
    }

    public boolean isExternal() {
        return this.f18726p;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isInfix() {
        if (this.f18725o) {
            return true;
        }
        Iterator it = mo191a().mo913g().iterator();
        while (it.hasNext()) {
            if (((InterfaceC9850We0) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f18727q;
    }

    @Override // p000.InterfaceC9850We0
    public final boolean isOperator() {
        if (this.f18724n) {
            return true;
        }
        Iterator it = mo191a().mo913g().iterator();
        while (it.hasNext()) {
            if (((InterfaceC9850We0) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f18732v;
    }

    /* renamed from: j0 */
    public void mo915j0(Collection collection) {
        if (collection == null) {
            m8658t0(17);
            throw null;
        }
        this.f18735y = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC9850We0) it.next()).mo7978k0()) {
                this.f18731u = true;
                return;
            }
        }
    }

    @Override // p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        N01 n01 = this.f18722l;
        if (n01 != null) {
            return n01;
        }
        m8658t0(15);
        throw null;
    }

    @Override // p000.InterfaceC9850We0
    /* renamed from: k0 */
    public final boolean mo7978k0() {
        return this.f18731u;
    }

    /* renamed from: m0 */
    public InterfaceC9796Ve0 mo192m0() {
        return m8661N0(Qg2.f12593b);
    }

    /* renamed from: n */
    public Object mo918n(C1752aS c1752aS) {
        Map map = this.f18715D;
        if (map == null) {
            return null;
        }
        return map.get(c1752aS);
    }

    /* renamed from: u */
    public boolean mo5627u() {
        return this.f18728r;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: z */
    public final List mo1413z() {
        List list = this.f18717g;
        if (list != null) {
            return list;
        }
        m8658t0(19);
        throw null;
    }

    @Override // p000.M22
    /* renamed from: c */
    public InterfaceC9850We0 mo910c(Qg2 qg2) {
        if (qg2 == null) {
            m8658t0(22);
            throw null;
        }
        if (qg2.f12594a.mo2027e()) {
            return this;
        }
        C9904Xe0 m8661N0 = m8661N0(qg2);
        m8661N0.f17809e = mo191a();
        m8661N0.f17819o = true;
        m8661N0.f17827w = true;
        return m8661N0.f17828x.mo8660K0(m8661N0);
    }
}
