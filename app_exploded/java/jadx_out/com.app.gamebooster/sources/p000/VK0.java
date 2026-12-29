package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VK0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f16206a = 1;

    /* renamed from: b */
    public final C1320Ts f16207b;

    /* renamed from: c */
    public final YK0 f16208c;

    public VK0(C1320Ts c1320Ts, YK0 yk0) {
        this.f16207b = c1320Ts;
        this.f16208c = yk0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [YK0] */
    /* JADX WARN: Type inference failed for: r7v7, types: [YK0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Ye0, Yw, eA0] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [eA0] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        InterfaceC6464dx interfaceC6464dx;
        Class cls;
        ArrayList arrayList;
        C1320Ts c1320Ts;
        C12220nF1 c12220nF1;
        C1320Ts c1320Ts2;
        String str;
        String str2;
        List list;
        InterfaceC6464dx interfaceC6464dx2;
        boolean z;
        ?? r9;
        ?? r8;
        Object obj;
        C7473jU c7473jU;
        ArrayList arrayList2;
        ?? r7;
        boolean z2;
        Pair pair;
        List m35105d;
        switch (this.f16206a) {
            case 0:
                C1305Td c1305Td = W81.f16751c;
                YK0 yk0 = this.f16208c;
                C12220nF1 c12220nF12 = yk0.f18486o;
                C1320Ts c1320Ts3 = yk0.f51489b;
                InterfaceC6464dx interfaceC6464dx3 = yk0.f18485n;
                Constructor<?>[] declaredConstructors = c12220nF12.f53079a.getDeclaredConstructors();
                AbstractC10379bz0.m10864p(declaredConstructors, "getDeclaredConstructors(...)");
                boolean z3 = false;
                List<C12712qF1> m34901r0 = AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34898o0(new U70(AbstractC7626li.m32283b0(declaredConstructors), false, C11405iF1.f47012b), C11568jF1.f49893b));
                ArrayList arrayList3 = new ArrayList(m34901r0.size());
                for (C12712qF1 c12712qF1 : m34901r0) {
                    SK0 m8406M = Y51.m8406M(c1320Ts3, c12712qF1);
                    C13024sA0 c13024sA0 = (C13024sA0) c1320Ts3.f15038b;
                    C10739eA0 m29020Y0 = C10739eA0.m29020Y0(interfaceC6464dx3, m8406M, z3, c13024sA0.f56765j.m7278m(c12712qF1));
                    C1320Ts c1320Ts4 = new C1320Ts(c13024sA0, new CK0(c1320Ts3, m29020Y0, c12712qF1, interfaceC6464dx3.mo394i().size()), (Lazy) c1320Ts3.f15040d);
                    Constructor constructor = c12712qF1.f55410a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    AbstractC10379bz0.m10862n(genericParameterTypes);
                    if (genericParameterTypes.length == 0) {
                        m35105d = C12994s00.f56619a;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) AbstractC7626li.m32296o0(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            throw new IllegalStateException("Illegal generic signature: " + constructor);
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) AbstractC7626li.m32296o0(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        m35105d = c12712qF1.m35105d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    C0990Op m32198u = AbstractC11905lL0.m32198u(c1320Ts4, m29020Y0, m35105d);
                    List mo394i = interfaceC6464dx3.mo394i();
                    AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
                    List list2 = mo394i;
                    ArrayList typeParameters = c12712qF1.getTypeParameters();
                    ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(typeParameters, 10));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        YK0 yk02 = yk0;
                        Eg2 mo1153h = ((Gg2) c1320Ts4.f15039c).mo1153h((BF1) it.next());
                        AbstractC10379bz0.m10862n(mo1153h);
                        arrayList4.add(mo1153h);
                        yk0 = yk02;
                    }
                    m29020Y0.m8773W0((List) m32198u.f11156c, AbstractC12586pY0.m33268K(c12712qF1.m35106e()), AbstractC8207tz.m34810f1(arrayList4, list2));
                    m29020Y0.mo8663P0(false);
                    m29020Y0.mo8664Q0(m32198u.f11155b);
                    m29020Y0.m8665R0(interfaceC6464dx3.mo2810h());
                    ((C13024sA0) c1320Ts4.f15038b).f56762g.getClass();
                    arrayList3.add(m29020Y0);
                    yk0 = yk0;
                    z3 = false;
                }
                YK0 yk03 = yk0;
                boolean m32663g = c12220nF12.m32663g();
                Class cls2 = c12220nF12.f53079a;
                String str3 = "getVisibility(...)";
                C1320Ts c1320Ts5 = this.f16207b;
                if (m32663g) {
                    C10739eA0 m29020Y02 = C10739eA0.m29020Y0(interfaceC6464dx3, c1305Td, true, ((C13024sA0) c1320Ts3.f15038b).f56765j.m7278m(c12220nF12));
                    ArrayList m32662f = c12220nF12.m32662f();
                    ArrayList arrayList5 = new ArrayList(m32662f.size());
                    boolean z4 = false;
                    OA0 m33906O = AbstractC12937rh0.m33906O(Sg2.f14064b, false, null, 6);
                    Iterator it2 = m32662f.iterator();
                    String str4 = "PROTECTED_AND_PACKAGE";
                    int i = 0;
                    while (it2.hasNext()) {
                        C14177zF1 c14177zF1 = (C14177zF1) it2.next();
                        C10739eA0 c10739eA0 = m29020Y02;
                        ArrayList arrayList6 = arrayList5;
                        arrayList6.add(new Ml2(c10739eA0, null, i, c1305Td, c14177zF1.m35104c(), ((C7473jU) c1320Ts3.f15041e).m31538y(c14177zF1.m36300f(), m33906O), false, false, false, null, ((C13024sA0) c1320Ts3.f15038b).f56765j.m7278m(c14177zF1)));
                        arrayList5 = arrayList6;
                        arrayList3 = arrayList3;
                        m29020Y02 = c10739eA0;
                        str4 = str4;
                        str3 = str3;
                        cls2 = cls2;
                        i++;
                        c12220nF12 = c12220nF12;
                        c1320Ts3 = c1320Ts3;
                        m33906O = m33906O;
                        interfaceC6464dx3 = interfaceC6464dx3;
                        c1320Ts5 = c1320Ts5;
                        z4 = false;
                    }
                    interfaceC6464dx = interfaceC6464dx3;
                    cls = cls2;
                    C1320Ts c1320Ts6 = c1320Ts5;
                    c12220nF1 = c12220nF12;
                    c1320Ts2 = c1320Ts3;
                    boolean z5 = z4;
                    C10739eA0 c10739eA02 = m29020Y02;
                    arrayList = arrayList3;
                    str2 = str3;
                    str = str4;
                    ArrayList arrayList7 = arrayList5;
                    c10739eA02.mo8664Q0(z5);
                    C0621JR visibility = interfaceC6464dx.getVisibility();
                    AbstractC10379bz0.m10864p(visibility, str2);
                    if (visibility.equals(AbstractC11717kA0.f50672b)) {
                        visibility = AbstractC11717kA0.f50673c;
                        AbstractC10379bz0.m10864p(visibility, str);
                    }
                    c10739eA02.m8772V0(arrayList7, visibility);
                    c10739eA02.mo8663P0(z5);
                    c10739eA02.m8665R0(interfaceC6464dx.mo2810h());
                    String m9209x = AbstractC10075a61.m9209x(c10739eA02, 2);
                    if (!arrayList.isEmpty()) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC10379bz0.m10859k(AbstractC10075a61.m9209x((C1652Yw) it3.next(), 2), m9209x)) {
                                c1320Ts = c1320Ts6;
                            }
                        }
                    }
                    arrayList.add(c10739eA02);
                    c1320Ts = c1320Ts6;
                    ((C13024sA0) c1320Ts.f15038b).f56762g.getClass();
                } else {
                    interfaceC6464dx = interfaceC6464dx3;
                    cls = cls2;
                    arrayList = arrayList3;
                    c1320Ts = c1320Ts5;
                    c12220nF1 = c12220nF12;
                    c1320Ts2 = c1320Ts3;
                    str = "PROTECTED_AND_PACKAGE";
                    str2 = "getVisibility(...)";
                }
                InterfaceC6464dx interfaceC6464dx4 = interfaceC6464dx;
                ((C8086sC) ((C13024sA0) c1320Ts.f15038b).f56779x).m34139a(interfaceC6464dx4, arrayList, c1320Ts);
                C9701Tk1 c9701Tk1 = ((C13024sA0) c1320Ts.f15038b).f56773r;
                if (arrayList.isEmpty()) {
                    boolean isAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (isAnnotation) {
                        C1320Ts c1320Ts7 = c1320Ts2;
                        C13024sA0 c13024sA02 = (C13024sA0) c1320Ts7.f15038b;
                        C7473jU c7473jU2 = (C7473jU) c1320Ts7.f15041e;
                        C12220nF1 c12220nF13 = c12220nF1;
                        C10739eA0 m29020Y03 = C10739eA0.m29020Y0(interfaceC6464dx4, c1305Td, true, c13024sA02.f56765j.m7278m(c12220nF13));
                        if (isAnnotation) {
                            Collection m32660d = c12220nF13.m32660d();
                            r8 = new ArrayList(m32660d.size());
                            OA0 m33906O2 = AbstractC12937rh0.m33906O(Sg2.f14064b, true, null, 6);
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj2 : m32660d) {
                                if (AbstractC10379bz0.m10859k(((C13690wF1) obj2).m35104c(), KC0.f7770b)) {
                                    arrayList8.add(obj2);
                                } else {
                                    arrayList9.add(obj2);
                                }
                            }
                            arrayList8.size();
                            C13690wF1 c13690wF1 = (C13690wF1) AbstractC8207tz.m34797S0(arrayList8);
                            if (c13690wF1 != null) {
                                AF1 m35342f = c13690wF1.m35342f();
                                if (m35342f instanceof C11242hF1) {
                                    C11242hF1 c11242hF1 = (C11242hF1) m35342f;
                                    z2 = true;
                                    pair = new Pair(c7473jU2.m31537x(c11242hF1, m33906O2, true), c7473jU2.m31538y(c11242hF1.f46196b, m33906O2));
                                } else {
                                    z2 = true;
                                    pair = new Pair(c7473jU2.m31538y(m35342f, m33906O2), null);
                                }
                                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) pair.f51157a;
                                AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) pair.f51158b;
                                interfaceC6464dx2 = interfaceC6464dx4;
                                C10739eA0 c10739eA03 = m29020Y03;
                                arrayList2 = arrayList9;
                                z = z2;
                                c7473jU = c7473jU2;
                                ?? r72 = yk03;
                                r72.m8586v(r8, c10739eA03, 0, c13690wF1, abstractC13206tI0, abstractC13206tI02);
                                r7 = r72;
                                r9 = c10739eA03;
                            } else {
                                interfaceC6464dx2 = interfaceC6464dx4;
                                r9 = m29020Y03;
                                c7473jU = c7473jU2;
                                arrayList2 = arrayList9;
                                r7 = yk03;
                                z = true;
                            }
                            ?? r16 = c13690wF1 != null ? z : 0;
                            Iterator it4 = arrayList2.iterator();
                            int i2 = 0;
                            while (it4.hasNext()) {
                                C13690wF1 c13690wF12 = (C13690wF1) it4.next();
                                r7.m8586v(r8, r9, i2 + r16, c13690wF12, c7473jU.m31538y(c13690wF12.m35342f(), m33906O2), null);
                                i2++;
                            }
                        } else {
                            interfaceC6464dx2 = interfaceC6464dx4;
                            z = true;
                            r9 = m29020Y03;
                            r8 = Collections.EMPTY_LIST;
                        }
                        r9.mo8664Q0(false);
                        C0621JR visibility2 = interfaceC6464dx2.getVisibility();
                        AbstractC10379bz0.m10864p(visibility2, str2);
                        if (visibility2.equals(AbstractC11717kA0.f50672b)) {
                            visibility2 = AbstractC11717kA0.f50673c;
                            AbstractC10379bz0.m10864p(visibility2, str);
                        }
                        r9.m8772V0(r8, visibility2);
                        r9.mo8663P0(z);
                        r9.m8665R0(interfaceC6464dx2.mo2810h());
                        ((C13024sA0) c1320Ts7.f15038b).f56762g.getClass();
                        obj = r9;
                    } else {
                        obj = null;
                    }
                    list = Uv2.m7485T(obj);
                } else {
                    list = arrayList;
                }
                return AbstractC8207tz.m34825u1(c9701Tk1.m7094f(c1320Ts, list));
            default:
                C1320Ts c1320Ts8 = this.f16207b;
                return AbstractC8207tz.m34829y1(((C8086sC) ((C13024sA0) c1320Ts8.f15038b).f56779x).m34144f(this.f16208c.f18485n, c1320Ts8));
        }
    }

    public VK0(YK0 yk0, C1320Ts c1320Ts) {
        this.f16208c = yk0;
        this.f16207b = c1320Ts;
    }
}
