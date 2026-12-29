package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: hS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6695hS extends AbstractC10302bZ0 {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC12711qF0[] f46296f;

    /* renamed from: b */
    public final BL0 f46297b;

    /* renamed from: c */
    public final C6629gS f46298c;

    /* renamed from: d */
    public final C13550vR0 f46299d;

    /* renamed from: e */
    public final C13387uR0 f46300e;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(AbstractC6695hS.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        JF1 jf1 = IF1.f6249a;
        f46296f = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(AbstractC6695hS.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, jf1)};
    }

    public AbstractC6695hS(BL0 bl0, List list, List list2, List list3, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(bl0, "c");
        AbstractC10379bz0.m10865q(list, "functionList");
        AbstractC10379bz0.m10865q(list2, "propertyList");
        AbstractC10379bz0.m10865q(list3, "typeAliasList");
        this.f46297b = bl0;
        C0834MR c0834mr = (C0834MR) bl0.f987a;
        ((TA1) c0834mr.f9336c).getClass();
        this.f46298c = new C6629gS(this, list, list2, list3);
        C14038yR0 c14038yR0 = (C14038yR0) c0834mr.f9334a;
        C6433dS c6433dS = new C6433dS(interfaceC13254te0, 0);
        c14038yR0.getClass();
        this.f46299d = new C13550vR0(c14038yR0, c6433dS);
        C6733i2 c6733i2 = new C6733i2(this, 9);
        c14038yR0.getClass();
        this.f46300e = new C13387uR0(c14038yR0, c6733i2);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        return (Set) R81.m6211I(this.f46298c.f45607g, C6629gS.f45600j[0]);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return this.f46298c.m29773b(c12352o41, t81);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return this.f46298c.m29772a(c12352o41, interfaceC10945fU0);
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        if (mo30063q(c12352o41)) {
            return ((C0834MR) this.f46297b.f987a).m4728i(mo7308l(c12352o41));
        }
        C6629gS c6629gS = this.f46298c;
        if (!c6629gS.f45603c.keySet().contains(c12352o41)) {
            return null;
        }
        c6629gS.getClass();
        return (InterfaceC10161ag2) c6629gS.f45606f.invoke(c12352o41);
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        InterfaceC12711qF0 interfaceC12711qF0 = f46296f[1];
        C13387uR0 c13387uR0 = this.f46300e;
        AbstractC10379bz0.m10865q(c13387uR0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "p");
        return (Set) c13387uR0.invoke();
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        return (Set) R81.m6211I(this.f46298c.f45608h, C6629gS.f45600j[1]);
    }

    /* renamed from: h */
    public abstract void mo7305h(ArrayList arrayList, Function1 function1);

    /* renamed from: i */
    public final Collection m30061i(C8501yR c8501yR, Function1 function1) {
        T81 t81 = T81.f14494d;
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        ArrayList arrayList = new ArrayList(0);
        if (c8501yR.m36090a(C8501yR.f61123f)) {
            mo7305h(arrayList, function1);
        }
        C6629gS c6629gS = this.f46298c;
        c6629gS.getClass();
        C12101mb0 c12101mb0 = C12101mb0.f52591d;
        if (c8501yR.m36090a(C8501yR.f61127j)) {
            Set<C12352o41> set = (Set) R81.m6211I(c6629gS.f45608h, C6629gS.f45600j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (C12352o41 c12352o41 : set) {
                if (((Boolean) function1.invoke(c12352o41)).booleanValue()) {
                    arrayList2.addAll(c6629gS.m29773b(c12352o41, t81));
                }
            }
            AbstractC8471xz.m35964w0(arrayList2, c12101mb0);
            arrayList.addAll(arrayList2);
        }
        if (c8501yR.m36090a(C8501yR.f61126i)) {
            Set<C12352o41> set2 = (Set) R81.m6211I(c6629gS.f45607g, C6629gS.f45600j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (C12352o41 c12352o412 : set2) {
                if (((Boolean) function1.invoke(c12352o412)).booleanValue()) {
                    arrayList3.addAll(c6629gS.m29772a(c12352o412, t81));
                }
            }
            AbstractC8471xz.m35964w0(arrayList3, c12101mb0);
            arrayList.addAll(arrayList3);
        }
        if (c8501yR.m36090a(C8501yR.f61129l)) {
            for (C12352o41 c12352o413 : m30062m()) {
                if (((Boolean) function1.invoke(c12352o413)).booleanValue()) {
                    AbstractC10369bv2.m10786h(arrayList, ((C0834MR) this.f46297b.f987a).m4728i(mo7308l(c12352o413)));
                }
            }
        }
        if (c8501yR.m36090a(C8501yR.f61124g)) {
            for (Object obj : c6629gS.f45603c.keySet()) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    c6629gS.getClass();
                    AbstractC10379bz0.m10865q(obj, "name");
                    AbstractC10369bv2.m10786h(arrayList, (InterfaceC10161ag2) c6629gS.f45606f.invoke(obj));
                }
            }
        }
        return AbstractC10369bv2.m10792n(arrayList);
    }

    /* renamed from: j */
    public void mo7306j(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
    }

    /* renamed from: k */
    public void mo7307k(C12352o41 c12352o41, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
    }

    /* renamed from: l */
    public abstract C7576kx mo7308l(C12352o41 c12352o41);

    /* renamed from: m */
    public final Set m30062m() {
        return (Set) R81.m6211I(this.f46299d, f46296f[0]);
    }

    /* renamed from: n */
    public abstract Set mo7309n();

    /* renamed from: o */
    public abstract Set mo7310o();

    /* renamed from: p */
    public abstract Set mo7311p();

    /* renamed from: q */
    public boolean mo30063q(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return m30062m().contains(c12352o41);
    }

    /* renamed from: r */
    public boolean mo7312r(C7535kS c7535kS) {
        return true;
    }
}
