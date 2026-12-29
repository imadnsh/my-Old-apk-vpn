package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: nL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12231nL0 extends AbstractC12396oL0 {

    /* renamed from: p */
    public static final /* synthetic */ int f53129p = 0;

    /* renamed from: n */
    public final C12220nF1 f53130n;

    /* renamed from: o */
    public final UK0 f53131o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12231nL0(C1320Ts c1320Ts, C12220nF1 c12220nF1, UK0 uk0) {
        super(c1320Ts, null);
        AbstractC10379bz0.m10865q(c12220nF1, "jClass");
        this.f53130n = c12220nF1;
        this.f53131o = uk0;
    }

    /* renamed from: v */
    public static InterfaceC14276zt1 m32676v(InterfaceC14276zt1 interfaceC14276zt1) {
        if (interfaceC14276zt1.mo908b() != 2) {
            return interfaceC14276zt1;
        }
        Collection mo913g = interfaceC14276zt1.mo913g();
        AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
        Collection<InterfaceC14276zt1> collection = mo913g;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection, 10));
        for (InterfaceC14276zt1 interfaceC14276zt12 : collection) {
            AbstractC10379bz0.m10862n(interfaceC14276zt12);
            arrayList.add(m32676v(interfaceC14276zt12));
        }
        return (InterfaceC14276zt1) AbstractC8207tz.m34814j1(AbstractC8207tz.m34791M0(arrayList));
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return null;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: h */
    public final Set mo8575h(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: i */
    public final Set mo8576i(C8501yR c8501yR, C10 c10) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        Set m34828x1 = AbstractC8207tz.m34828x1(((InterfaceC8096sM) this.f51492e.invoke()).mo10808a());
        UK0 uk0 = this.f53131o;
        C12231nL0 m10825H = AbstractC10379bz0.m10825H(uk0);
        Set mo386a = m10825H != null ? m10825H.mo386a() : null;
        if (mo386a == null) {
            mo386a = C13972y00.f60869a;
        }
        m34828x1.addAll(mo386a);
        if (this.f53130n.f53079a.isEnum()) {
            m34828x1.addAll(Uv2.m7484S(GZ1.f5073c, GZ1.f5071a));
        }
        C1320Ts c1320Ts = this.f51489b;
        m34828x1.addAll(((C8086sC) ((C13024sA0) c1320Ts.f15038b).f56779x).m34145g(uk0, c1320Ts));
        return m34828x1;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: j */
    public final void mo8577j(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        C1320Ts c1320Ts = this.f51489b;
        ((C8086sC) ((C13024sA0) c1320Ts.f15038b).f56779x).m34142d(this.f53131o, c12352o41, arrayList, c1320Ts);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: k */
    public final InterfaceC8096sM mo8578k() {
        return new C1985bx(this.f53130n, C10.f1527q);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: m */
    public final void mo8579m(LinkedHashSet linkedHashSet, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        UK0 uk0 = this.f53131o;
        C12231nL0 m10825H = AbstractC10379bz0.m10825H(uk0);
        Collection m34829y1 = m10825H == null ? C13972y00.f60869a : AbstractC8207tz.m34829y1(m10825H.mo1497c(c12352o41, T81.f14495e));
        C13024sA0 c13024sA0 = (C13024sA0) this.f51489b.f15038b;
        linkedHashSet.addAll(Uv2.m7507h0(c12352o41, m34829y1, linkedHashSet, this.f53131o, c13024sA0.f56761f, ((L81) c13024sA0.f56776u).f8450d));
        if (this.f53130n.f53079a.isEnum()) {
            if (c12352o41.equals(GZ1.f5073c)) {
                linkedHashSet.add(AbstractC12776qh2.m33667y(uk0));
            } else if (c12352o41.equals(GZ1.f5071a)) {
                linkedHashSet.add(AbstractC12776qh2.m33668z(uk0));
            }
        }
    }

    @Override // p000.AbstractC12396oL0, p000.AbstractC11905lL0
    /* renamed from: n */
    public final void mo8580n(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0463H c0463h = new C0463H(c12352o41, 19);
        UK0 uk0 = this.f53131o;
        AbstractC10216az0.m10513i(Uv2.m7483R(uk0), C10381bz2.f22195g, new C12068mL0(uk0, linkedHashSet, c0463h));
        boolean isEmpty = arrayList.isEmpty();
        C1320Ts c1320Ts = this.f51489b;
        if (isEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                InterfaceC14276zt1 m32676v = m32676v((InterfaceC14276zt1) obj);
                Object obj2 = linkedHashMap.get(m32676v);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(m32676v, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
                AbstractC8539yz.m36252x0(Uv2.m7507h0(c12352o41, collection, arrayList, this.f53131o, c13024sA0.f56761f, ((L81) c13024sA0.f56776u).f8450d), arrayList2);
            }
            arrayList.addAll(arrayList2);
        } else {
            C13024sA0 c13024sA02 = (C13024sA0) c1320Ts.f15038b;
            arrayList.addAll(Uv2.m7507h0(c12352o41, linkedHashSet, arrayList, this.f53131o, c13024sA02.f56761f, ((L81) c13024sA02.f56776u).f8450d));
        }
        if (this.f53130n.f53079a.isEnum() && c12352o41.equals(GZ1.f5072b)) {
            AbstractC10369bv2.m10786h(arrayList, AbstractC12776qh2.m33666x(uk0));
        }
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: o */
    public final Set mo8581o(C8501yR c8501yR) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        Set m34828x1 = AbstractC8207tz.m34828x1(((InterfaceC8096sM) this.f51492e.invoke()).mo10811d());
        C10 c10 = C10.f1528r;
        UK0 uk0 = this.f53131o;
        AbstractC10216az0.m10513i(Uv2.m7483R(uk0), C10381bz2.f22195g, new C12068mL0(uk0, m34828x1, c10));
        if (this.f53130n.f53079a.isEnum()) {
            m34828x1.add(GZ1.f5072b);
        }
        return m34828x1;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: q */
    public final InterfaceC7602lM mo8583q() {
        return this.f53131o;
    }
}
