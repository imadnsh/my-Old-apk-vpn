package p000;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: gS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6629gS {

    /* renamed from: j */
    public static final /* synthetic */ InterfaceC12711qF0[] f45600j;

    /* renamed from: a */
    public final LinkedHashMap f45601a;

    /* renamed from: b */
    public final LinkedHashMap f45602b;

    /* renamed from: c */
    public final LinkedHashMap f45603c;

    /* renamed from: d */
    public final C13061sR0 f45604d;

    /* renamed from: e */
    public final C13061sR0 f45605e;

    /* renamed from: f */
    public final C13713wR0 f45606f;

    /* renamed from: g */
    public final C13550vR0 f45607g;

    /* renamed from: h */
    public final C13550vR0 f45608h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC6695hS f45609i;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(C6629gS.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
        JF1 jf1 = IF1.f6249a;
        f45600j = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(C6629gS.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, jf1)};
    }

    public C6629gS(AbstractC6695hS abstractC6695hS, List list, List list2, List list3) {
        AbstractC10379bz0.m10865q(list, "functionList");
        AbstractC10379bz0.m10865q(list2, "propertyList");
        AbstractC10379bz0.m10865q(list3, "typeAliasList");
        this.f45609i = abstractC6695hS;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C12352o41 m10801w = AbstractC10369bv2.m10801w((InterfaceC12681q41) abstractC6695hS.f46297b.f988b, ((C11833ku1) ((AbstractC0200D1) obj)).f51211f);
            Object obj2 = linkedHashMap.get(m10801w);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(m10801w, obj2);
            }
            ((List) obj2).add(obj);
        }
        this.f45601a = m29771c(linkedHashMap);
        AbstractC6695hS abstractC6695hS2 = this.f45609i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : list2) {
            C12352o41 m10801w2 = AbstractC10369bv2.m10801w((InterfaceC12681q41) abstractC6695hS2.f46297b.f988b, ((C13140su1) ((AbstractC0200D1) obj3)).f57339f);
            Object obj4 = linkedHashMap2.get(m10801w2);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap2.put(m10801w2, obj4);
            }
            ((List) obj4).add(obj3);
        }
        this.f45602b = m29771c(linkedHashMap2);
        ((TA1) ((C0834MR) this.f45609i.f46297b.f987a).f9336c).getClass();
        AbstractC6695hS abstractC6695hS3 = this.f45609i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj5 : list3) {
            C12352o41 m10801w3 = AbstractC10369bv2.m10801w((InterfaceC12681q41) abstractC6695hS3.f46297b.f988b, ((C8911Eu1) ((AbstractC0200D1) obj5)).f3801e);
            Object obj6 = linkedHashMap3.get(m10801w3);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap3.put(m10801w3, obj6);
            }
            ((List) obj6).add(obj5);
        }
        this.f45603c = m29771c(linkedHashMap3);
        this.f45604d = ((C14038yR0) ((C0834MR) this.f45609i.f46297b.f987a).f9334a).m36093b(new C6497eS(this, 0));
        this.f45605e = ((C14038yR0) ((C0834MR) this.f45609i.f46297b.f987a).f9334a).m36093b(new C6497eS(this, 1));
        this.f45606f = ((C14038yR0) ((C0834MR) this.f45609i.f46297b.f987a).f9334a).m36094c(new C6497eS(this, 2));
        AbstractC6695hS abstractC6695hS4 = this.f45609i;
        C14038yR0 c14038yR0 = (C14038yR0) ((C0834MR) abstractC6695hS4.f46297b.f987a).f9334a;
        C6564fS c6564fS = new C6564fS(this, abstractC6695hS4, 0);
        c14038yR0.getClass();
        this.f45607g = new C13550vR0(c14038yR0, c6564fS);
        AbstractC6695hS abstractC6695hS5 = this.f45609i;
        C14038yR0 c14038yR02 = (C14038yR0) ((C0834MR) abstractC6695hS5.f46297b.f987a).f9334a;
        C6564fS c6564fS2 = new C6564fS(this, abstractC6695hS5, 1);
        c14038yR02.getClass();
        this.f45608h = new C13550vR0(c14038yR02, c6564fS2);
    }

    /* renamed from: c */
    public static LinkedHashMap m29771c(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<AbstractC0200D1> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
            for (AbstractC0200D1 abstractC0200D1 : iterable) {
                int mo369a = abstractC0200D1.mo369a();
                int m9319j = C1774aj.m9319j(mo369a) + mo369a;
                if (m9319j > 4096) {
                    m9319j = 4096;
                }
                C1774aj m9322u = C1774aj.m9322u(byteArrayOutputStream, m9319j);
                m9322u.m9332J(mo369a);
                abstractC0200D1.mo372d(m9322u);
                m9322u.m9336m();
                arrayList.add(Ti2.f14964a);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }

    /* renamed from: a */
    public final Collection m29772a(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return !((Set) R81.m6211I(this.f45607g, f45600j[0])).contains(c12352o41) ? C12994s00.f56619a : (Collection) this.f45604d.invoke(c12352o41);
    }

    /* renamed from: b */
    public final Collection m29773b(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return !((Set) R81.m6211I(this.f45608h, f45600j[1])).contains(c12352o41) ? C12994s00.f56619a : (Collection) this.f45605e.invoke(c12352o41);
    }
}
