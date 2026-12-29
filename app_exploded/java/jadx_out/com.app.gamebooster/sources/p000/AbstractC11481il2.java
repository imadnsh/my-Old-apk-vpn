package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: il2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11481il2 {

    /* renamed from: a */
    public static final C9576Rc0 f47301a = new C9576Rc0("kotlin.jvm.JvmStatic");

    /* renamed from: a */
    public static final WD0 m30372a(Object obj) {
        WD0 wd0 = obj instanceof WD0 ? (WD0) obj : null;
        if (wd0 != null) {
            return wd0;
        }
        C13524vE0 m30373b = m30373b(obj);
        return m30373b != null ? m30373b : m30374c(obj);
    }

    /* renamed from: b */
    public static final C13524vE0 m30373b(Object obj) {
        C13524vE0 c13524vE0 = obj instanceof C13524vE0 ? (C13524vE0) obj : null;
        if (c13524vE0 != null) {
            return c13524vE0;
        }
        AbstractC10156af0 abstractC10156af0 = obj instanceof AbstractC10156af0 ? (AbstractC10156af0) obj : null;
        SD0 compute = abstractC10156af0 != null ? abstractC10156af0.compute() : null;
        if (compute instanceof C13524vE0) {
            return (C13524vE0) compute;
        }
        return null;
    }

    /* renamed from: c */
    public static final AbstractC13852xF0 m30374c(Object obj) {
        AbstractC13852xF0 abstractC13852xF0 = obj instanceof AbstractC13852xF0 ? (AbstractC13852xF0) obj : null;
        if (abstractC13852xF0 != null) {
            return abstractC13852xF0;
        }
        AbstractC9071Ht1 abstractC9071Ht1 = obj instanceof AbstractC9071Ht1 ? (AbstractC9071Ht1) obj : null;
        SD0 compute = abstractC9071Ht1 != null ? abstractC9071Ht1.compute() : null;
        if (compute instanceof AbstractC13852xF0) {
            return (AbstractC13852xF0) compute;
        }
        return null;
    }

    /* renamed from: d */
    public static final List m30375d(InterfaceC8037rd interfaceC8037rd) {
        Annotation m30381j;
        AbstractC10379bz0.m10865q(interfaceC8037rd, "<this>");
        InterfaceC1368Ud<InterfaceC0569Id> annotations = interfaceC8037rd.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0569Id interfaceC0569Id : annotations) {
            IX1 source = interfaceC0569Id.getSource();
            if (source instanceof C10263bF1) {
                m30381j = ((C10263bF1) source).f21723a;
            } else if (source instanceof C13048sK1) {
                AbstractC12875rF1 abstractC12875rF1 = ((C13048sK1) source).f56912a;
                C10590dF1 c10590dF1 = abstractC12875rF1 instanceof C10590dF1 ? (C10590dF1) abstractC12875rF1 : null;
                m30381j = c10590dF1 != null ? c10590dF1.f43258a : null;
            } else {
                m30381j = m30381j(interfaceC0569Id);
            }
            if (m30381j != null) {
                arrayList.add(m30381j);
            }
        }
        return m30384m(arrayList);
    }

    /* renamed from: e */
    public static final Object m30376e(Type type) {
        AbstractC10379bz0.m10865q(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (cls.equals(Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (cls.equals(Character.TYPE)) {
            return (char) 0;
        }
        if (cls.equals(Byte.TYPE)) {
            return (byte) 0;
        }
        if (cls.equals(Short.TYPE)) {
            return (short) 0;
        }
        if (cls.equals(Integer.TYPE)) {
            return 0;
        }
        if (cls.equals(Float.TYPE)) {
            return Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (cls.equals(Long.TYPE)) {
            return 0L;
        }
        if (cls.equals(Double.TYPE)) {
            return Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        if (cls.equals(Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    /* renamed from: f */
    public static final InterfaceC7564kt m30377f(Class cls, AbstractC9420Of0 abstractC9420Of0, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, AbstractC1188Rn abstractC1188Rn, Function2 function2) {
        List list;
        AbstractC10379bz0.m10865q(cls, "moduleAnchor");
        AbstractC10379bz0.m10865q(abstractC9420Of0, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(abstractC1188Rn, "metadataVersion");
        C12885rK1 m33127a = AbstractC12509p11.m33127a(cls);
        if (abstractC9420Of0 instanceof C11833ku1) {
            list = ((C11833ku1) abstractC9420Of0).f51214i;
        } else {
            if (!(abstractC9420Of0 instanceof C13140su1)) {
                throw new IllegalStateException(("Unsupported message: " + abstractC9420Of0).toString());
            }
            list = ((C13140su1) abstractC9420Of0).f57342i;
        }
        List list2 = list;
        C0834MR c0834mr = m33127a.f56068a;
        InterfaceC12998s11 interfaceC12998s11 = (InterfaceC12998s11) c0834mr.f9335b;
        Bm2 bm2 = Bm2.f1291b;
        AbstractC10379bz0.m10862n(list2);
        return (InterfaceC7564kt) function2.invoke(new VY0(new BL0(c0834mr, interfaceC12681q41, interfaceC12998s11, qu1, bm2, abstractC1188Rn, null, null, list2)), abstractC9420Of0);
    }

    /* renamed from: g */
    public static final C11251hK0 m30378g(InterfaceC7564kt interfaceC7564kt) {
        AbstractC10379bz0.m10865q(interfaceC7564kt, "<this>");
        if (interfaceC7564kt.mo896E() == null) {
            return null;
        }
        InterfaceC7602lM mo521f = interfaceC7564kt.mo521f();
        AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC6464dx) mo521f).mo4961s0();
    }

    /* renamed from: h */
    public static final boolean m30379h(BF0 bf0) {
        AbstractC13206tI0 abstractC13206tI0 = bf0.f928a;
        return abstractC13206tI0 != null && AbstractC13960xw0.m35935h(abstractC13206tI0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: i */
    public static final Class m30380i(ClassLoader classLoader, C7576kx c7576kx, int i) {
        AbstractC10379bz0.m10865q(c7576kx, "kotlinClassId");
        String str = JA0.f6870a;
        C7576kx m3750f = JA0.m3750f(c7576kx.m32095a().f13237a);
        if (m3750f == null) {
            m3750f = c7576kx;
        }
        if (!m3750f.equals(c7576kx)) {
            classLoader = AbstractC10426cF1.m11014d(Ti2.class);
        }
        String str2 = m3750f.f51275a.f13237a.f14001a;
        String str3 = m3750f.f51276b.f13237a.f14001a;
        if (AbstractC10379bz0.m10859k(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(C5126m4.j.f36037d);
            }
            sb.append("L");
        }
        if (str2.length() > 0) {
            sb.append(str2.concat("."));
        }
        sb.append(E12.m1731r0(str3, FilenameUtils.EXTENSION_SEPARATOR, '$'));
        if (i > 0) {
            sb.append(";");
        }
        return AbstractC13032sC2.m34170X(sb.toString(), classLoader);
    }

    /* renamed from: j */
    public static final Annotation m30381j(InterfaceC0569Id interfaceC0569Id) {
        InterfaceC6464dx m3543d = AbstractC0557IR.m3543d(interfaceC0569Id);
        Class m30382k = m3543d != null ? m30382k(m3543d) : null;
        if (m30382k == null) {
            m30382k = null;
        }
        if (m30382k == null) {
            return null;
        }
        Set<Map.Entry> entrySet = interfaceC0569Id.mo2125a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            C12352o41 c12352o41 = (C12352o41) entry.getKey();
            AbstractC0682KD abstractC0682KD = (AbstractC0682KD) entry.getValue();
            ClassLoader classLoader = m30382k.getClassLoader();
            AbstractC10379bz0.m10864p(classLoader, "getClassLoader(...)");
            Object m30383l = m30383l(abstractC0682KD, classLoader);
            Pair pair = m30383l != null ? new Pair(c12352o41.m32911b(), m30383l) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map m29447t0 = AbstractC10949fW0.m29447t0(arrayList);
        Set keySet = m29447t0.keySet();
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(m30382k.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) AbstractC1676ZI.m8936o(m30382k, m29447t0, arrayList2);
    }

    /* renamed from: k */
    public static final Class m30382k(InterfaceC6464dx interfaceC6464dx) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "<this>");
        IX1 source = interfaceC6464dx.getSource();
        AbstractC10379bz0.m10864p(source, "getSource(...)");
        if (source instanceof C12390oI0) {
            return ((C12390oI0) source).f53900a.f3257a;
        }
        if (source instanceof C13048sK1) {
            AbstractC12875rF1 abstractC12875rF1 = ((C13048sK1) source).f56912a;
            AbstractC10379bz0.m10863o(abstractC12875rF1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((C12220nF1) abstractC12875rF1).f53079a;
        }
        C7576kx m3545f = AbstractC0557IR.m3545f(interfaceC6464dx);
        if (m3545f == null) {
            return null;
        }
        return m30380i(AbstractC10426cF1.m11014d(interfaceC6464dx.getClass()), m3545f, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static final Object m30383l(AbstractC0682KD abstractC0682KD, ClassLoader classLoader) {
        AbstractC13206tI0 abstractC13206tI0;
        Class m30380i;
        if (abstractC0682KD instanceof C1241Sd) {
            return m30381j((InterfaceC0569Id) ((C1241Sd) abstractC0682KD).f7786a);
        }
        int i = 0;
        if (abstractC0682KD instanceof C7552ki) {
            C7552ki c7552ki = (C7552ki) abstractC0682KD;
            C10327bh2 c10327bh2 = c7552ki instanceof C10327bh2 ? (C10327bh2) c7552ki : null;
            if (c10327bh2 != null && (abstractC13206tI0 = c10327bh2.f21943c) != null) {
                Object obj = c7552ki.f7786a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(m30383l((AbstractC0682KD) it.next(), classLoader));
                }
                C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
                InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
                EnumC9931Xr1 m30004s = mo1043c == null ? null : AbstractC11247hI0.m30004s(mo1043c);
                switch (m30004s == null ? -1 : AbstractC11318hl2.f46582a[m30004s.ordinal()]) {
                    case -1:
                        if (!AbstractC11247hI0.m30007z(abstractC13206tI0)) {
                            throw new IllegalStateException(("Not an array type: " + abstractC13206tI0).toString());
                        }
                        AbstractC13206tI0 mo3231b = ((Ig2) AbstractC8207tz.m34814j1(abstractC13206tI0.mo360l0())).mo3231b();
                        AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                        InterfaceC8602zx mo1043c2 = mo3231b.mo362r0().mo1043c();
                        InterfaceC6464dx interfaceC6464dx = mo1043c2 instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c2 : null;
                        if (interfaceC6464dx == null) {
                            throw new IllegalStateException(("Not a class type: " + mo3231b).toString());
                        }
                        if (AbstractC11247hI0.m29999H(mo3231b)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                                strArr[i] = obj2;
                                i++;
                            }
                            return strArr;
                        }
                        if (AbstractC11247hI0.m30003b(interfaceC6464dx, FZ1.f4329Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj3 = arrayList.get(i);
                                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                                clsArr[i] = obj3;
                                i++;
                            }
                            return clsArr;
                        }
                        C7576kx m3545f = AbstractC0557IR.m3545f(interfaceC6464dx);
                        if (m3545f != null && (m30380i = m30380i(classLoader, m3545f, 0)) != null) {
                            Object newInstance = Array.newInstance((Class<?>) m30380i, ((List) obj).size());
                            AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                            Object[] objArr = (Object[]) newInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj4 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            zArr[i] = ((Boolean) obj4).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj5 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type kotlin.Char");
                            cArr[i] = ((Character) obj5).charValue();
                            i++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj6 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj6, "null cannot be cast to non-null type kotlin.Byte");
                            bArr[i] = ((Byte) obj6).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj7 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj7, "null cannot be cast to non-null type kotlin.Short");
                            sArr[i] = ((Short) obj7).shortValue();
                            i++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj8 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj8, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i] = ((Integer) obj8).intValue();
                            i++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj9 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj9, "null cannot be cast to non-null type kotlin.Float");
                            fArr[i] = ((Float) obj9).floatValue();
                            i++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj10 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj10, "null cannot be cast to non-null type kotlin.Long");
                            jArr[i] = ((Long) obj10).longValue();
                            i++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj11 = arrayList.get(i);
                            AbstractC10379bz0.m10863o(obj11, "null cannot be cast to non-null type kotlin.Double");
                            dArr[i] = ((Double) obj11).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (abstractC0682KD instanceof B10) {
            Pair pair = (Pair) ((B10) abstractC0682KD).f7786a;
            C7576kx c7576kx = (C7576kx) pair.f51157a;
            C12352o41 c12352o412 = (C12352o41) pair.f51158b;
            Class m30380i2 = m30380i(classLoader, c7576kx, 0);
            if (m30380i2 != null) {
                return Enum.valueOf(m30380i2, c12352o412.m32911b());
            }
        } else {
            if (!(abstractC0682KD instanceof C11565jE0)) {
                if ((abstractC0682KD instanceof Y10) || (abstractC0682KD instanceof C13412uc1)) {
                    return null;
                }
                return abstractC0682KD.mo4091b();
            }
            AbstractC11402iE0 abstractC11402iE0 = (AbstractC11402iE0) ((C11565jE0) abstractC0682KD).f7786a;
            if (abstractC11402iE0 instanceof C11239hE0) {
                C7773nx c7773nx = ((C11239hE0) abstractC11402iE0).f46185a;
                return m30380i(classLoader, c7773nx.f53643a, c7773nx.f53644b);
            }
            if (!(abstractC11402iE0 instanceof C11076gE0)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC8602zx mo1043c3 = ((C11076gE0) abstractC11402iE0).f45451a.mo362r0().mo1043c();
            InterfaceC6464dx interfaceC6464dx2 = mo1043c3 instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c3 : null;
            if (interfaceC6464dx2 != null) {
                return m30382k(interfaceC6464dx2);
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final List m30384m(ArrayList arrayList) {
        List m7483R;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (AbstractC13019s81.m34065H(AbstractC13019s81.m34059B((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Annotation annotation = (Annotation) it2.next();
                        Class m34065H = AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation));
                        if (!m34065H.getSimpleName().equals("Container") || m34065H.getAnnotation(InterfaceC10267bH1.class) == null) {
                            m7483R = Uv2.m7483R(annotation);
                        } else {
                            Object invoke = m34065H.getDeclaredMethod("value", null).invoke(annotation, null);
                            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                            m7483R = AbstractC7626li.m32282a0((Annotation[]) invoke);
                        }
                        AbstractC8539yz.m36252x0(m7483R, arrayList2);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }
}
