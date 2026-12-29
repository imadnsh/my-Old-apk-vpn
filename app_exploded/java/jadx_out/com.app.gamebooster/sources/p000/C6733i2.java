package p000;

import android.os.Build;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import expo.modules.adapters.react.NativeModulesProxy;
import io.sentry.android.core.AbstractC6925S;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.apache.commons.p027io.IOUtils;

/* renamed from: i2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6733i2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f46781a;

    /* renamed from: b */
    public final Object f46782b;

    public /* synthetic */ C6733i2(Object obj, int i) {
        this.f46781a = i;
        this.f46782b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v21, types: [E31] */
    /* JADX WARN: Type inference failed for: r13v20, types: [E31] */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v76, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C1652Yw mo910c;
        C12994s00 c12994s00;
        Iterator it;
        Zf2 zf2;
        Zf2 zf22;
        Object obj;
        Collection collection;
        B10 b10;
        EnumC12880rI0 enumC12880rI0;
        C7552ki c7552ki;
        NativeModulesProxy nativeModulesProxy;
        Map<String, Object> constants;
        int i = this.f46781a;
        C12994s00 c12994s002 = C12994s00.f56619a;
        int i2 = 10;
        C13157t00 c13157t00 = C13157t00.f57499a;
        int i3 = 0;
        Object obj2 = this.f46782b;
        switch (i) {
            case 0:
                C7609lS c7609lS = (C7609lS) obj2;
                InterfaceC6464dx m32214H0 = c7609lS.m32214H0();
                if (m32214H0 == null) {
                    return c12994s002;
                }
                Collection mo4958d = m32214H0.mo4958d();
                AbstractC10379bz0.m10864p(mo4958d, "getConstructors(...)");
                ArrayList arrayList = new ArrayList();
                Iterator it2 = mo4958d.iterator();
                while (it2.hasNext()) {
                    C1652Yw c1652Yw = (C1652Yw) it2.next();
                    C9695Th1 c9695Th1 = Zf2.f19480H;
                    V02 v02 = c7609lS.f51566f;
                    AbstractC10379bz0.m10862n(c1652Yw);
                    c9695Th1.getClass();
                    C1305Td c1305Td = W81.f16751c;
                    AbstractC10379bz0.m10865q(v02, "storageManager");
                    Qg2 m6075d = c7609lS.m32214H0() == null ? r8 : Qg2.m6075d(c7609lS.m32215I0());
                    if (m6075d == null || (mo910c = c1652Yw.mo910c(m6075d)) == null) {
                        it = it2;
                        Zf2 zf23 = r8;
                        zf22 = zf23;
                        zf2 = zf23;
                    } else {
                        InterfaceC1368Ud annotations = c1652Yw.getAnnotations();
                        C1652Yw c1652Yw2 = c1652Yw;
                        int mo908b = c1652Yw2.mo908b();
                        AbstractC8432xM.m35737w(mo908b, "getKind(...)");
                        IX1 source = c7609lS.getSource();
                        ?? r23 = r8;
                        AbstractC10379bz0.m10864p(source, "getSource(...)");
                        Qg2 qg2 = m6075d;
                        Zf2 zf24 = new Zf2(v02, c7609lS, mo910c, null, annotations, mo908b, source);
                        List mo1413z = c1652Yw2.mo1413z();
                        if (mo1413z == null) {
                            AbstractC9958Ye0.m8658t0(28);
                            throw r23;
                        }
                        ArrayList m8657L0 = AbstractC9958Ye0.m8657L0(zf24, mo1413z, qg2, false, false, null);
                        if (m8657L0 == null) {
                            it = it2;
                            zf2 = r23;
                            zf22 = r23;
                        } else {
                            KU1 m7241N = U51.m7241N(AbstractC14007yB2.m36010N(mo910c.f18718h.mo6344v0()), c7609lS.mo2810h());
                            C11251hK0 c11251hK0 = c1652Yw2.f18721k;
                            C11251hK0 m33608A = c11251hK0 != null ? AbstractC12776qh2.m33608A(zf24, qg2.m6079g(c11251hK0.getType(), Rl2.f13333c), c1305Td) : r23;
                            InterfaceC6464dx m32214H02 = c7609lS.m32214H0();
                            if (m32214H02 != null) {
                                List mo912f0 = c1652Yw2.mo912f0();
                                AbstractC10379bz0.m10864p(mo912f0, "getContextReceiverParameters(...)");
                                List list = mo912f0;
                                ?? arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, i2));
                                int i4 = 0;
                                for (Object obj3 : list) {
                                    int i5 = i4 + 1;
                                    if (i4 < 0) {
                                        Uv2.m7523p0();
                                        throw r23;
                                    }
                                    C11251hK0 c11251hK02 = (C11251hK0) obj3;
                                    Iterator it3 = it2;
                                    AbstractC13206tI0 m6079g = qg2.m6079g(c11251hK02.getType(), Rl2.f13333c);
                                    DD1 m30037H0 = c11251hK02.m30037H0();
                                    AbstractC10379bz0.m10863o(m30037H0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                    C7522kF c7522kF = new C7522kF(m32214H02, m6079g, ((C7522kF) m30037H0).m31900F0());
                                    C10428cG1 c10428cG1 = AbstractC12844r41.f55930a;
                                    arrayList2.add(new C11251hK0(m32214H02, c7522kF, c1305Td, C12352o41.m32908e(AbstractC12844r41.f55931b + '_' + i4)));
                                    i4 = i5;
                                    it2 = it3;
                                }
                                c12994s00 = arrayList2;
                            } else {
                                c12994s00 = c12994s002;
                            }
                            it = it2;
                            Zf2 zf25 = zf24;
                            zf25.mo187M0(m33608A, null, c12994s00, c7609lS.mo394i(), m8657L0, m7241N, N01.f9825b, c7609lS.f51567g);
                            zf2 = zf25;
                            zf22 = r23;
                        }
                    }
                    if (zf2 != null) {
                        arrayList.add(zf2);
                    }
                    r8 = zf22;
                    it2 = it;
                    i2 = 10;
                }
                return arrayList;
            case 1:
                return new C7509k2(((AbstractC7582l2) obj2).mo6451f());
            case 2:
                StringBuilder sb = new StringBuilder("Scope for type parameter ");
                C7713n2 c7713n2 = (C7713n2) obj2;
                sb.append(((C12352o41) c7713n2.f52883b).m32911b());
                return H02.m2943r(sb.toString(), ((AbstractC7864p2) c7713n2.f52884c).getUpperBounds());
            case 3:
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    i3 += (value instanceof boolean[] ? Arrays.hashCode((boolean[]) value) : value instanceof char[] ? Arrays.hashCode((char[]) value) : value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value instanceof short[] ? Arrays.hashCode((short[]) value) : value instanceof int[] ? Arrays.hashCode((int[]) value) : value instanceof float[] ? Arrays.hashCode((float[]) value) : value instanceof long[] ? Arrays.hashCode((long[]) value) : value instanceof double[] ? Arrays.hashCode((double[]) value) : value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode()) ^ (str.hashCode() * 127);
                }
                return Integer.valueOf(i3);
            case 4:
                C8128sr c8128sr = (C8128sr) obj2;
                return c8128sr.f57271a.m30014j(c8128sr.f57272b).mo2810h();
            case 5:
                AbstractC13206tI0 mo3231b = ((Ig2) obj2).mo3231b();
                AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                return mo3231b;
            case 6:
                try {
                    obj = ((C0820MD) obj2).m32571b().f46450a.f3098a.get(InterfaceC0753LD.class);
                } catch (Exception unused) {
                    obj = null;
                }
                InterfaceC0753LD interfaceC0753LD = (InterfaceC0753LD) obj;
                if (interfaceC0753LD == null) {
                    return c13157t00;
                }
                C0949OD c0949od = (C0949OD) interfaceC0753LD;
                Pair pair = new Pair("sessionId", c0949od.f10728c);
                EnumC0883ND[] enumC0883NDArr = EnumC0883ND.f9981a;
                Pair pair2 = new Pair("executionEnvironment", "bare");
                Pair pair3 = new Pair("statusBarHeight", Integer.valueOf(c0949od.f10727b));
                String str2 = Build.MODEL;
                AbstractC10379bz0.m10864p(str2, "MODEL");
                Pair pair4 = new Pair("deviceName", str2);
                Pair pair5 = new Pair("systemFonts", Uv2.m7484S(Constants.NORMAL, "notoserif", C1848C.SANS_SERIF_NAME, "sans-serif-light", "sans-serif-thin", "sans-serif-condensed", "sans-serif-medium", C1848C.SERIF_NAME, "Roboto", "monospace"));
                String str3 = Build.VERSION.RELEASE;
                AbstractC10379bz0.m10864p(str3, "RELEASE");
                Pair pair6 = new Pair("systemVersion", str3);
                try {
                    InputStream open = c0949od.f10726a.getAssets().open("app.config");
                    try {
                        String iOUtils = IOUtils.toString(open, StandardCharsets.UTF_8);
                        AbstractC8978Ga2.m2713q(open, null);
                        r8 = iOUtils;
                    } finally {
                    }
                } catch (FileNotFoundException unused2) {
                } catch (Exception e) {
                    AbstractC6925S.m30752i(AbstractC1015PD.f11411a, "Error reading embedded app config", e);
                }
                return AbstractC10949fW0.m29439l0(pair, pair2, pair3, pair4, pair5, pair6, new Pair("manifest", r8), new Pair("platform", AbstractC11112gW0.m29787f0(new Pair("android", c13157t00))));
            case 7:
                C0291ER c0291er = ((C0095BR) obj2).f1061a;
                C0291ER c0291er2 = new C0291ER();
                C6732i1 m33297y = AbstractC12586pY0.m33297y(C0291ER.class.getDeclaredFields());
                while (m33297y.hasNext()) {
                    Field field = (Field) m33297y.next();
                    if ((field.getModifiers() & 8) == 0) {
                        field.setAccessible(true);
                        Object obj4 = field.get(c0291er);
                        AbstractC11619jd1 abstractC11619jd1 = obj4 instanceof AbstractC11619jd1 ? (AbstractC11619jd1) obj4 : null;
                        if (abstractC11619jd1 != null) {
                            String name = field.getName();
                            AbstractC10379bz0.m10864p(name, "getName(...)");
                            E12.m1735v0(name, "is", false);
                            XD0 mo3768b = IF1.f6249a.mo3768b(C0291ER.class);
                            field.getName();
                            String name2 = field.getName();
                            AbstractC10379bz0.m10864p(name2, "getName(...)");
                            if (name2.length() > 0) {
                                Character.toUpperCase(name2.charAt(0));
                                AbstractC10379bz0.m10864p(name2.substring(1), "substring(...)");
                            }
                            Object obj5 = AbstractC7854ot.NO_RECEIVER;
                            ((InterfaceC1387Uw) mo3768b).mo6978a();
                            field.set(c0291er2, new C8392wp(abstractC11619jd1.f50157a, c0291er2));
                        }
                    }
                }
                C0095BR c0095br = C0095BR.f1058c;
                c0291er2.mo586j(AbstractC11920lS1.m32220t0(c0291er2.mo579f(), Uv2.m7484S(FZ1.f4361p, FZ1.f4362q)));
                c0291er2.f3374a = true;
                return new C0095BR(c0291er2);
            case 8:
                HashSet hashSet = new HashSet();
                C1553XR c1553xr = (C1553XR) ((C1320Ts) obj2).f15041e;
                C1419VR c1419vr = c1553xr.f17661n;
                BL0 bl0 = c1553xr.f17659l;
                C9773Ut1 c9773Ut1 = c1553xr.f17652e;
                Iterator it4 = c1419vr.mo1042b().iterator();
                while (it4.hasNext()) {
                    for (InterfaceC7602lM interfaceC7602lM : AbstractC12937rh0.m33930x(((AbstractC13206tI0) it4.next()).mo367y(), null, 3)) {
                        if ((interfaceC7602lM instanceof AU1) || (interfaceC7602lM instanceof InterfaceC14276zt1)) {
                            hashSet.add(((InterfaceC7703mt) interfaceC7602lM).getName());
                        }
                    }
                }
                List list2 = c9773Ut1.f15816q;
                AbstractC10379bz0.m10864p(list2, "getFunctionList(...)");
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    hashSet.add(AbstractC10369bv2.m10801w((InterfaceC12681q41) bl0.f988b, ((C11833ku1) it5.next()).f51211f));
                }
                List list3 = c9773Ut1.f15817r;
                AbstractC10379bz0.m10864p(list3, "getPropertyList(...)");
                Iterator it6 = list3.iterator();
                while (it6.hasNext()) {
                    hashSet.add(AbstractC10369bv2.m10801w((InterfaceC12681q41) bl0.f988b, ((C13140su1) it6.next()).f57339f));
                }
                return AbstractC11920lS1.m32220t0(hashSet, hashSet);
            case 9:
                AbstractC6695hS abstractC6695hS = (AbstractC6695hS) obj2;
                Set mo7309n = abstractC6695hS.mo7309n();
                if (mo7309n == null) {
                    return null;
                }
                return AbstractC11920lS1.m32220t0(AbstractC11920lS1.m32220t0(abstractC6695hS.m30062m(), abstractC6695hS.f46298c.f45603c.keySet()), mo7309n);
            case 10:
                Set keySet = ((LinkedHashMap) ((C8596zr) obj2).f62061j.f15041e).keySet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj6 : keySet) {
                    C7576kx c7576kx = (C7576kx) obj6;
                    if (!c7576kx.m32100g() && !C7438ix.f49649c.contains(c7576kx)) {
                        arrayList3.add(obj6);
                    }
                }
                ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    arrayList4.add(((C7576kx) it7.next()).m32099f());
                }
                return arrayList4;
            case 11:
                C7676mS c7676mS = (C7676mS) obj2;
                BL0 bl02 = c7676mS.f52473l;
                return AbstractC8207tz.m34825u1(((InterfaceC0107Bd) ((C0834MR) bl02.f987a).f9338e).mo4453k(c7676mS.f52474m, (InterfaceC12681q41) bl02.f988b));
            case 12:
                C13812x10 c13812x10 = (C13812x10) obj2;
                HashSet hashSet2 = new HashSet();
                for (C12352o41 c12352o41 : (Set) c13812x10.f60069e.f60873i.invoke()) {
                    T81 t81 = T81.f14496f;
                    hashSet2.addAll(c13812x10.mo1497c(c12352o41, t81));
                    hashSet2.addAll(c13812x10.mo1496b(c12352o41, t81));
                }
                return hashSet2;
            case 13:
                return (List) obj2;
            case 14:
                AbstractC8936Fg0 abstractC8936Fg0 = (AbstractC8936Fg0) obj2;
                List mo2331h = abstractC8936Fg0.mo2331h();
                List list4 = mo2331h;
                ArrayList arrayList5 = new ArrayList(3);
                AbstractC0935O abstractC0935O = abstractC8936Fg0.f4452b;
                Collection mo1042b = abstractC0935O.mo2811o().mo1042b();
                AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
                ArrayList arrayList6 = new ArrayList();
                Iterator it8 = mo1042b.iterator();
                while (it8.hasNext()) {
                    AbstractC8539yz.m36252x0(AbstractC12937rh0.m33930x(((AbstractC13206tI0) it8.next()).mo367y(), null, 3), arrayList6);
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it9 = arrayList6.iterator();
                while (it9.hasNext()) {
                    Object next = it9.next();
                    if (next instanceof InterfaceC7703mt) {
                        arrayList7.add(next);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it10 = arrayList7.iterator();
                while (it10.hasNext()) {
                    Object next2 = it10.next();
                    C12352o41 name3 = ((InterfaceC7703mt) next2).getName();
                    Object obj7 = linkedHashMap.get(name3);
                    if (obj7 == null) {
                        obj7 = new ArrayList();
                        linkedHashMap.put(name3, obj7);
                    }
                    ((List) obj7).add(next2);
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    AbstractC10379bz0.m10864p(key, "component1(...)");
                    C12352o41 c12352o412 = (C12352o41) key;
                    List list5 = (List) entry2.getValue();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj8 : list5) {
                        Boolean valueOf = Boolean.valueOf(((InterfaceC7703mt) obj8) instanceof InterfaceC9850We0);
                        Object obj9 = linkedHashMap2.get(valueOf);
                        if (obj9 == null) {
                            obj9 = new ArrayList();
                            linkedHashMap2.put(valueOf, obj9);
                        }
                        ((List) obj9).add(obj8);
                    }
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        boolean booleanValue = ((Boolean) entry3.getKey()).booleanValue();
                        List list6 = (List) entry3.getValue();
                        C8673Aj1 c8673Aj1 = C8673Aj1.f475c;
                        List list7 = list6;
                        if (booleanValue) {
                            collection = new ArrayList();
                            for (Object obj10 : mo2331h) {
                                if (AbstractC10379bz0.m10859k(((AbstractC7670mM) ((InterfaceC9850We0) obj10)).getName(), c12352o412)) {
                                    collection.add(obj10);
                                }
                            }
                        } else {
                            collection = c12994s002;
                        }
                        c8673Aj1.m290h(c12352o412, list7, collection, abstractC0935O, new C8882Eg0(arrayList5, abstractC8936Fg0));
                    }
                }
                return AbstractC8207tz.m34810f1(AbstractC10369bv2.m10792n(arrayList5), list4);
            case 15:
                C9136Iz0 c9136Iz0 = (C9136Iz0) obj2;
                c9136Iz0.f6780c = new T41(Uv2.m7483R(new C9082Hz0(c9136Iz0)), 18);
                return Ti2.f14964a;
            case 16:
                Object obj11 = AbstractC10412cA0.f22300a;
                InterfaceC10000Yz0 interfaceC10000Yz0 = ((C13187tA0) obj2).f19743d;
                C13038sF1 c13038sF1 = interfaceC10000Yz0 instanceof C13038sF1 ? (C13038sF1) interfaceC10000Yz0 : null;
                if (c13038sF1 == null || (enumC12880rI0 = (EnumC12880rI0) AbstractC10412cA0.f22301b.get(C12352o41.m32908e(c13038sF1.f56833b.name()).m32911b())) == null) {
                    b10 = null;
                } else {
                    C9576Rc0 c9576Rc0 = FZ1.f4367v;
                    AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
                    b10 = new B10(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()), C12352o41.m32908e(enumC12880rI0.name()));
                }
                r8 = b10 != null ? AbstractC11112gW0.m29787f0(new Pair(AbstractC10086aA0.f19869c, b10)) : null;
                return r8 == null ? c13157t00 : r8;
            case 17:
                InterfaceC10000Yz0 interfaceC10000Yz02 = ((FA0) obj2).f19743d;
                if (interfaceC10000Yz02 instanceof C11079gF1) {
                    Object obj12 = AbstractC10412cA0.f22300a;
                    c7552ki = AbstractC10412cA0.m11003a(((C11079gF1) interfaceC10000Yz02).m29759a());
                } else if (interfaceC10000Yz02 instanceof C13038sF1) {
                    Object obj13 = AbstractC10412cA0.f22300a;
                    c7552ki = AbstractC10412cA0.m11003a(Uv2.m7483R(interfaceC10000Yz02));
                } else {
                    c7552ki = null;
                }
                r8 = c7552ki != null ? AbstractC11112gW0.m29787f0(new Pair(AbstractC10086aA0.f19868b, c7552ki)) : null;
                return r8 == null ? c13157t00 : r8;
            case 18:
                IC0 ic0 = (IC0) obj2;
                XO0 m7534x = Uv2.m7534x();
                m7534x.add(ic0.f6232a.f47029a);
                EnumC11409iH1 enumC11409iH1 = ic0.f6233b;
                if (enumC11409iH1 != null) {
                    m7534x.add("under-migration:".concat(enumC11409iH1.f47029a));
                }
                for (Map.Entry entry4 : ic0.f6234c.entrySet()) {
                    m7534x.add("@" + entry4.getKey() + ':' + ((EnumC11409iH1) entry4.getValue()).f47029a);
                }
                return (String[]) Uv2.m7518n(m7534x).toArray(new String[0]);
            case 19:
                QC0 qc0 = (QC0) obj2;
                NC0 nc0 = qc0.f12325f;
                if (nc0 == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                PC0 pc0 = (PC0) nc0.invoke();
                qc0.f12325f = null;
                return pc0;
            case 20:
                C12052mD0 c12052mD0 = (C12052mD0) obj2;
                C10111aL0 c10111aL0 = c12052mD0.f52205c;
                Collection values = ((Map) R81.m6211I(c10111aL0.f19964j, C10111aL0.f19961n[0])).values();
                ArrayList arrayList8 = new ArrayList();
                Iterator it11 = values.iterator();
                while (it11.hasNext()) {
                    C6760iS m10651a = ((C13024sA0) c12052mD0.f52204b.f15038b).f56759d.m10651a(c10111aL0, (EF1) it11.next());
                    if (m10651a != null) {
                        arrayList8.add(m10651a);
                    }
                }
                return (InterfaceC10139aZ0[]) AbstractC14007yB2.m36009M(arrayList8).toArray(new InterfaceC10139aZ0[0]);
            case 21:
                return AbstractC12509p11.m33127a(((AbstractC12872rE0) obj2).mo6978a());
            case 22:
                return new FE0((GE0) obj2);
            case 23:
                return new JE0((KE0) obj2);
            case 24:
                return new LE0((ME0) obj2);
            case 25:
                List upperBounds = ((DF0) obj2).f2538a.getUpperBounds();
                AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
                List list8 = upperBounds;
                ArrayList arrayList9 = new ArrayList(AbstractC8272uz.m35021t0(list8, 10));
                Iterator it12 = list8.iterator();
                while (it12.hasNext()) {
                    arrayList9.add(new BF0((AbstractC13206tI0) it12.next(), null));
                }
                return arrayList9;
            case 26:
                return AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a.plus(AbstractC1609YI.m8520b()).plus(new C0952OG(((C13650w11) obj2).f59470b.f55264a)));
            case 27:
                WeakReference weakReference = ((C11380i61) obj2).m32571b().f46457h;
                return (weakReference == null || (nativeModulesProxy = (NativeModulesProxy) weakReference.get()) == null || (constants = nativeModulesProxy.getConstants()) == null) ? c13157t00 : constants;
            case 28:
                InterfaceC13254te0 interfaceC13254te0 = ((C81) obj2).f1652b;
                if (interfaceC13254te0 != null) {
                    return (List) interfaceC13254te0.invoke();
                }
                return null;
            default:
                ArrayList arrayList10 = ((C9759Um1) obj2).f15715a;
                O31 o31 = new O31(arrayList10.size());
                int size = arrayList10.size();
                for (int i6 = 0; i6 < size; i6++) {
                    RF0 rf0 = (RF0) arrayList10.get(i6);
                    Object obj14 = rf0.f12967b;
                    int i7 = rf0.f12966a;
                    Object c12372oB0 = obj14 != null ? new C12372oB0(Integer.valueOf(i7), rf0.f12967b) : Integer.valueOf(i7);
                    int m5134f = o31.m5134f(c12372oB0);
                    boolean z = m5134f < 0;
                    Object obj15 = z ? null : o31.f10620c[m5134f];
                    if (obj15 != null) {
                        if (obj15 instanceof E31) {
                            ?? r12 = (E31) obj15;
                            r12.m1768a(rf0);
                            rf0 = r12;
                        } else {
                            Object[] objArr = AbstractC9793Vc1.f16371a;
                            ?? e31 = new E31(2);
                            e31.m1768a(obj15);
                            e31.m1768a(rf0);
                            rf0 = e31;
                        }
                    }
                    if (z) {
                        int i8 = ~m5134f;
                        o31.f10619b[i8] = c12372oB0;
                        o31.f10620c[i8] = rf0;
                    } else {
                        o31.f10620c[m5134f] = rf0;
                    }
                }
                return new Y21(o31);
        }
    }
}
