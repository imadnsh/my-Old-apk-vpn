package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: UR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1356UR extends AbstractC6695hS {

    /* renamed from: g */
    public final C14182zI0 f15441g;

    /* renamed from: h */
    public final C13550vR0 f15442h;

    /* renamed from: i */
    public final C13550vR0 f15443i;

    /* renamed from: j */
    public final /* synthetic */ C1553XR f15444j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1356UR(p000.C1553XR r8, p000.C14182zI0 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            r7.f15444j = r8
            BL0 r2 = r8.f17659l
            Ut1 r0 = r8.f17652e
            java.util.List r3 = r0.f15816q
            java.lang.String r1 = "getFunctionList(...)"
            p000.AbstractC10379bz0.m10864p(r3, r1)
            java.util.List r4 = r0.f15817r
            java.lang.String r1 = "getPropertyList(...)"
            p000.AbstractC10379bz0.m10864p(r4, r1)
            java.util.List r5 = r0.f15818s
            java.lang.String r1 = "getTypeAliasList(...)"
            p000.AbstractC10379bz0.m10864p(r5, r1)
            java.util.List r0 = r0.f15810k
            java.lang.String r1 = "getNestedClassNameList(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            BL0 r8 = r8.f17659l
            java.lang.Object r8 = r8.f988b
            q41 r8 = (p000.InterfaceC12681q41) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r6 = 10
            int r6 = p000.AbstractC8272uz.m35021t0(r0, r6)
            r1.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L3e:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L56
            java.lang.Object r6 = r0.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            o41 r6 = p000.AbstractC10369bv2.m10801w(r8, r6)
            r1.add(r6)
            goto L3e
        L56:
            RR r6 = new RR
            r8 = 0
            r6.<init>(r8, r1)
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r8 = r2.f987a
            MR r8 = (p000.C0834MR) r8
            r1.f15441g = r9
            java.lang.Object r9 = r8.f9334a
            yR0 r9 = (p000.C14038yR0) r9
            SR r0 = new SR
            r2 = 0
            r0.<init>(r7, r2)
            r9.getClass()
            vR0 r2 = new vR0
            r2.<init>(r9, r0)
            r1.f15442h = r2
            java.lang.Object r8 = r8.f9334a
            yR0 r8 = (p000.C14038yR0) r8
            SR r9 = new SR
            r0 = 1
            r9.<init>(r7, r0)
            r8.getClass()
            vR0 r0 = new vR0
            r0.<init>(r8, r9)
            r1.f15443i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1356UR.<init>(XR, zI0):void");
    }

    @Override // p000.AbstractC6695hS, p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m7313s(c12352o41, t81);
        return super.mo1496b(c12352o41, t81);
    }

    @Override // p000.AbstractC6695hS, p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m7313s(c12352o41, interfaceC10945fU0);
        return super.mo1497c(c12352o41, interfaceC10945fU0);
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return (Collection) this.f15442h.invoke();
    }

    @Override // p000.AbstractC6695hS, p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        InterfaceC6464dx interfaceC6464dx;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        m7313s(c12352o41, interfaceC10945fU0);
        C1320Ts c1320Ts = this.f15444j.f17663p;
        return (c1320Ts == null || (interfaceC6464dx = (InterfaceC6464dx) ((C13713wR0) c1320Ts.f15039c).invoke(c12352o41)) == null) ? super.mo388e(c12352o41, interfaceC10945fU0) : interfaceC6464dx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v3, types: [s00] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // p000.AbstractC6695hS
    /* renamed from: h */
    public final void mo7305h(ArrayList arrayList, Function1 function1) {
        ?? r1;
        C1320Ts c1320Ts = this.f15444j.f17663p;
        if (c1320Ts != null) {
            Set<C12352o41> keySet = ((LinkedHashMap) c1320Ts.f15038b).keySet();
            r1 = new ArrayList();
            for (C12352o41 c12352o41 : keySet) {
                AbstractC10379bz0.m10865q(c12352o41, "name");
                InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) ((C13713wR0) c1320Ts.f15039c).invoke(c12352o41);
                if (interfaceC6464dx != null) {
                    r1.add(interfaceC6464dx);
                }
            }
        } else {
            r1 = 0;
        }
        if (r1 == 0) {
            r1 = C12994s00.f56619a;
        }
        arrayList.addAll(r1);
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: j */
    public final void mo7306j(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f15443i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC13206tI0) it.next()).mo367y().mo1497c(c12352o41, T81.f14493c));
        }
        BL0 bl0 = this.f46297b;
        arrayList.addAll(((InterfaceC7654m6) ((C0834MR) bl0.f987a).f9347n).mo6969i(c12352o41, this.f15444j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((L81) ((K81) ((C0834MR) bl0.f987a).f9350q)).f8450d.m290h(c12352o41, arrayList2, arrayList3, this.f15444j, new C1292TR(arrayList, 0));
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: k */
    public final void mo7307k(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.f15443i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((AbstractC13206tI0) it.next()).mo367y().mo1496b(c12352o41, T81.f14493c));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((L81) ((K81) ((C0834MR) this.f46297b.f987a).f9350q)).f8450d.m290h(c12352o41, arrayList2, arrayList3, this.f15444j, new C1292TR(arrayList, 0));
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: l */
    public final C7576kx mo7308l(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return this.f15444j.f17655h.m32097d(c12352o41);
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: n */
    public final Set mo7309n() {
        List mo1042b = this.f15444j.f17661n.mo1042b();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            Set mo389f = ((AbstractC13206tI0) it.next()).mo367y().mo389f();
            if (mo389f == null) {
                return null;
            }
            AbstractC8539yz.m36252x0(mo389f, linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: o */
    public final Set mo7310o() {
        C1553XR c1553xr = this.f15444j;
        List mo1042b = c1553xr.f17661n.mo1042b();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((AbstractC13206tI0) it.next()).mo367y().mo386a(), linkedHashSet);
        }
        linkedHashSet.addAll(((InterfaceC7654m6) ((C0834MR) this.f46297b.f987a).f9347n).mo6967f(c1553xr));
        return linkedHashSet;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: p */
    public final Set mo7311p() {
        List mo1042b = this.f15444j.f17661n.mo1042b();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = mo1042b.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((AbstractC13206tI0) it.next()).mo367y().mo390g(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: r */
    public final boolean mo7312r(C7535kS c7535kS) {
        return ((InterfaceC12633po1) ((C0834MR) this.f46297b.f987a).f9348o).mo6968h(this.f15444j, c7535kS);
    }

    /* renamed from: s */
    public final void m7313s(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        AbstractC10379bz0.m10865q((C14046yV0) ((C0834MR) this.f46297b.f987a).f9342i, "<this>");
        AbstractC10379bz0.m10865q(this.f15444j, "scopeOwner");
    }
}
