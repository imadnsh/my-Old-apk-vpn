package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5266r2;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: lL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11905lL0 extends AbstractC10302bZ0 {

    /* renamed from: m */
    public static final /* synthetic */ InterfaceC12711qF0[] f51488m;

    /* renamed from: b */
    public final C1320Ts f51489b;

    /* renamed from: c */
    public final AbstractC11905lL0 f51490c;

    /* renamed from: d */
    public final C12735qR0 f51491d;

    /* renamed from: e */
    public final C13550vR0 f51492e;

    /* renamed from: f */
    public final C13061sR0 f51493f;

    /* renamed from: g */
    public final C13713wR0 f51494g;

    /* renamed from: h */
    public final C13061sR0 f51495h;

    /* renamed from: i */
    public final C13550vR0 f51496i;

    /* renamed from: j */
    public final C13550vR0 f51497j;

    /* renamed from: k */
    public final C13550vR0 f51498k;

    /* renamed from: l */
    public final C13061sR0 f51499l;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(AbstractC11905lL0.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        JF1 jf1 = IF1.f6249a;
        f51488m = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(AbstractC11905lL0.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, jf1), GD0.m2521c(AbstractC11905lL0.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, jf1)};
    }

    public AbstractC11905lL0(C1320Ts c1320Ts, YK0 yk0) {
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        this.f51489b = c1320Ts;
        this.f51490c = yk0;
        V02 v02 = ((C13024sA0) c1320Ts.f15038b).f56756a;
        C11253hL0 c11253hL0 = new C11253hL0(this, 0);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f51491d = new C12735qR0(c14038yR0, c11253hL0);
        C11253hL0 c11253hL02 = new C11253hL0(this, 1);
        C14038yR0 c14038yR02 = (C14038yR0) v02;
        c14038yR02.getClass();
        this.f51492e = new C13550vR0(c14038yR02, c11253hL02);
        this.f51493f = ((C14038yR0) v02).m36093b(new C11579jL0(this, 0));
        this.f51494g = ((C14038yR0) v02).m36094c(new C11579jL0(this, 1));
        this.f51495h = ((C14038yR0) v02).m36093b(new C11579jL0(this, 2));
        C11253hL0 c11253hL03 = new C11253hL0(this, 2);
        C14038yR0 c14038yR03 = (C14038yR0) v02;
        c14038yR03.getClass();
        this.f51496i = new C13550vR0(c14038yR03, c11253hL03);
        C11253hL0 c11253hL04 = new C11253hL0(this, 3);
        C14038yR0 c14038yR04 = (C14038yR0) v02;
        c14038yR04.getClass();
        this.f51497j = new C13550vR0(c14038yR04, c11253hL04);
        C11253hL0 c11253hL05 = new C11253hL0(this, 4);
        C14038yR0 c14038yR05 = (C14038yR0) v02;
        c14038yR05.getClass();
        this.f51498k = new C13550vR0(c14038yR05, c11253hL05);
        this.f51499l = ((C14038yR0) v02).m36093b(new C11579jL0(this, 3));
    }

    /* renamed from: l */
    public static AbstractC13206tI0 m32197l(C13690wF1 c13690wF1, C1320Ts c1320Ts) {
        AbstractC10379bz0.m10865q(c13690wF1, "method");
        Class<?> declaringClass = ((Method) c13690wF1.mo33517b()).getDeclaringClass();
        AbstractC10379bz0.m10864p(declaringClass, "getDeclaringClass(...)");
        return ((C7473jU) c1320Ts.f15041e).m31538y(c13690wF1.m35342f(), AbstractC12937rh0.m33906O(Sg2.f14064b, declaringClass.isAnnotation(), null, 6));
    }

    /* renamed from: u */
    public static C0990Op m32198u(C1320Ts c1320Ts, AbstractC9958Ye0 abstractC9958Ye0, List list) {
        Pair pair;
        AbstractC13206tI0 abstractC13206tI0;
        C12352o41 c12352o41;
        C12352o41 m32908e;
        C7473jU c7473jU = (C7473jU) c1320Ts.f15041e;
        C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
        InterfaceC12998s11 interfaceC12998s11 = c13024sA0.f56770o;
        C7755ni m34830z1 = AbstractC8207tz.m34830z1(list);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34830z1, 10));
        Iterator it = m34830z1.iterator();
        boolean z = false;
        while (true) {
            C0363FX c0363fx = (C0363FX) it;
            if (!c0363fx.f4295b.hasNext()) {
                return new C0990Op(AbstractC8207tz.m34825u1(arrayList), z, 3);
            }
            C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
            int i = c9018Gu0.f5343a;
            CF1 cf1 = (CF1) c9018Gu0.f5344b;
            SK0 m8406M = Y51.m8406M(c1320Ts, cf1);
            OA0 m33906O = AbstractC12937rh0.m33906O(Sg2.f14064b, false, null, 7);
            boolean z2 = cf1.f1755d;
            AF1 af1 = cf1.f1752a;
            if (z2) {
                C11242hF1 c11242hF1 = af1 instanceof C11242hF1 ? (C11242hF1) af1 : null;
                if (c11242hF1 == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + cf1);
                }
                AbstractC11967lk2 m31537x = c7473jU.m31537x(c11242hF1, m33906O, true);
                pair = new Pair(m31537x, interfaceC12998s11.mo3720e().m30010f(m31537x));
            } else {
                pair = new Pair(c7473jU.m31538y(af1, m33906O), null);
            }
            AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) pair.f51157a;
            AbstractC13206tI0 abstractC13206tI03 = (AbstractC13206tI0) pair.f51158b;
            if (AbstractC10379bz0.m10859k(abstractC9958Ye0.getName().m32911b(), "equals") && list.size() == 1 && interfaceC12998s11.mo3720e().m30019p().equals(abstractC13206tI02)) {
                m32908e = C12352o41.m32908e(C5266r2.f37146d);
            } else {
                String str = cf1.f1754c;
                C12352o41 m32907d = str != null ? C12352o41.m32907d(str) : null;
                if (m32907d == null) {
                    z = true;
                }
                if (m32907d == null) {
                    m32908e = C12352o41.m32908e("p" + i);
                } else {
                    abstractC13206tI0 = abstractC13206tI02;
                    c12352o41 = m32907d;
                    arrayList.add(new Ml2(abstractC9958Ye0, null, i, m8406M, c12352o41, abstractC13206tI0, false, false, false, abstractC13206tI03, c13024sA0.f56765j.m7278m(cf1)));
                }
            }
            abstractC13206tI0 = abstractC13206tI02;
            c12352o41 = m32908e;
            arrayList.add(new Ml2(abstractC9958Ye0, null, i, m8406M, c12352o41, abstractC13206tI0, false, false, false, abstractC13206tI03, c13024sA0.f56765j.m7278m(cf1)));
        }
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        return (Set) R81.m6211I(this.f51496i, f51488m[0]);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return !mo390g().contains(c12352o41) ? C12994s00.f56619a : (Collection) this.f51499l.invoke(c12352o41);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return !mo386a().contains(c12352o41) ? C12994s00.f56619a : (Collection) this.f51495h.invoke(c12352o41);
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return (Collection) this.f51491d.invoke();
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return (Set) R81.m6211I(this.f51498k, f51488m[2]);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        return (Set) R81.m6211I(this.f51497j, f51488m[1]);
    }

    /* renamed from: h */
    public abstract Set mo8575h(C8501yR c8501yR, Function1 function1);

    /* renamed from: i */
    public abstract Set mo8576i(C8501yR c8501yR, C10 c10);

    /* renamed from: j */
    public void mo8577j(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
    }

    /* renamed from: k */
    public abstract InterfaceC8096sM mo8578k();

    /* renamed from: m */
    public abstract void mo8579m(LinkedHashSet linkedHashSet, C12352o41 c12352o41);

    /* renamed from: n */
    public abstract void mo8580n(C12352o41 c12352o41, ArrayList arrayList);

    /* renamed from: o */
    public abstract Set mo8581o(C8501yR c8501yR);

    /* renamed from: p */
    public abstract C11251hK0 mo8582p();

    /* renamed from: q */
    public abstract InterfaceC7602lM mo8583q();

    /* renamed from: r */
    public boolean mo8584r(C12369oA0 c12369oA0) {
        return true;
    }

    /* renamed from: s */
    public abstract C11742kL0 mo8585s(C13690wF1 c13690wF1, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI0, List list);

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: t */
    public final C12369oA0 m32199t(C13690wF1 c13690wF1) {
        AbstractC10379bz0.m10865q(c13690wF1, "method");
        C1320Ts c1320Ts = this.f51489b;
        C12369oA0 m32948W0 = C12369oA0.m32948W0(mo8583q(), Y51.m8406M(c1320Ts, c13690wF1), c13690wF1.m35104c(), ((C13024sA0) c1320Ts.f15038b).f56765j.m7278m(c13690wF1), ((InterfaceC8096sM) this.f51492e.invoke()).mo10812e(c13690wF1.m35104c()) != null && ((ArrayList) c13690wF1.m35343g()).isEmpty());
        AbstractC10379bz0.m10865q(c1320Ts, "<this>");
        C1320Ts c1320Ts2 = new C1320Ts((C13024sA0) c1320Ts.f15038b, new CK0(c1320Ts, m32948W0, c13690wF1, 0), (Lazy) c1320Ts.f15040d);
        ArrayList typeParameters = c13690wF1.getTypeParameters();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            Eg2 mo1153h = ((Gg2) c1320Ts2.f15039c).mo1153h((BF1) it.next());
            AbstractC10379bz0.m10862n(mo1153h);
            arrayList.add(mo1153h);
        }
        C0990Op m32198u = m32198u(c1320Ts2, m32948W0, c13690wF1.m35343g());
        C11742kL0 mo8585s = mo8585s(c13690wF1, arrayList, m32197l(c13690wF1, c1320Ts2), (List) m32198u.f11156c);
        List list = mo8585s.f50776d;
        C11251hK0 mo8582p = mo8582p();
        ArrayList arrayList2 = mo8585s.f50775c;
        List list2 = mo8585s.f50774b;
        AbstractC13206tI0 abstractC13206tI0 = mo8585s.f50773a;
        Z81 z81 = N01.f9824a;
        boolean isAbstract = Modifier.isAbstract(((Method) c13690wF1.mo33517b()).getModifiers());
        boolean isFinal = Modifier.isFinal(((Method) c13690wF1.mo33517b()).getModifiers());
        z81.getClass();
        m32948W0.mo190V0(null, mo8582p, C12994s00.f56619a, arrayList2, list2, abstractC13206tI0, isAbstract ? N01.f9828e : !isFinal ? N01.f9827d : N01.f9825b, AbstractC12586pY0.m33268K(c13690wF1.m35106e()), C13157t00.f57499a);
        m32948W0.m32950X0(false, m32198u.f11155b);
        if (list.isEmpty()) {
            return m32948W0;
        }
        ((C13024sA0) c1320Ts2.f15038b).f56760e.getClass();
        throw new UnsupportedOperationException("Should not be called");
    }

    public String toString() {
        return "Lazy scope for " + mo8583q();
    }
}
