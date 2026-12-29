package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: iS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6760iS extends AbstractC6695hS {

    /* renamed from: g */
    public final InterfaceC9753Uj1 f47112g;

    /* renamed from: h */
    public final String f47113h;

    /* renamed from: i */
    public final C9576Rc0 f47114i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6760iS(p000.InterfaceC9753Uj1 r9, p000.C12488ou1 r10, p000.InterfaceC12681q41 r11, p000.AbstractC1188Rn r12, p000.C11889lD0 r13, p000.C0834MR r14, java.lang.String r15, p000.InterfaceC13254te0 r16) {
        /*
            r8 = this;
            r7 = r15
            java.lang.String r0 = "proto"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            java.lang.String r0 = "nameResolver"
            p000.AbstractC10379bz0.m10865q(r11, r0)
            java.lang.String r0 = "metadataVersion"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            java.lang.String r0 = "components"
            p000.AbstractC10379bz0.m10865q(r14, r0)
            java.lang.String r0 = "debugName"
            p000.AbstractC10379bz0.m10865q(r15, r0)
            QU1 r3 = new QU1
            Iu1 r0 = r10.f54395g
            java.lang.String r4 = "getTypeTable(...)"
            p000.AbstractC10379bz0.m10864p(r0, r4)
            r3.<init>(r0)
            Bm2 r0 = p000.Bm2.f1291b
            Pu1 r0 = r10.f54396h
            java.lang.String r4 = "getVersionRequirementTable(...)"
            p000.AbstractC10379bz0.m10864p(r0, r4)
            Bm2 r4 = p000.AbstractC8978Ga2.m2717t(r0)
            r1 = r9
            r2 = r11
            r5 = r12
            r6 = r13
            r0 = r14
            BL0 r0 = r0.m4727h(r1, r2, r3, r4, r5, r6)
            java.util.List r2 = r10.f54392d
            java.lang.String r1 = "getFunctionList(...)"
            p000.AbstractC10379bz0.m10864p(r2, r1)
            java.util.List r3 = r10.f54393e
            java.lang.String r1 = "getPropertyList(...)"
            p000.AbstractC10379bz0.m10864p(r3, r1)
            java.util.List r4 = r10.f54394f
            java.lang.String r1 = "getTypeAliasList(...)"
            p000.AbstractC10379bz0.m10864p(r4, r1)
            r5 = r16
            r1 = r0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f47112g = r9
            r8.f47113h = r7
            r1 = r9
            Vj1 r1 = (p000.AbstractC9807Vj1) r1
            Rc0 r1 = r1.f16453f
            r8.f47114i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6760iS.<init>(Uj1, ou1, q41, Rn, lD0, MR, java.lang.String, te0):void");
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        T81 t81 = T81.f14491a;
        Collection m30061i = m30061i(c8501yR, function1);
        Iterable iterable = (Iterable) ((C0834MR) this.f46297b.f987a).f9344k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((InterfaceC6596fx) it.next()).mo4680b(this.f47114i), arrayList);
        }
        return AbstractC8207tz.m34810f1(arrayList, m30061i);
    }

    @Override // p000.AbstractC6695hS, p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        C10987fk0.m29568h0((C14046yV0) ((C0834MR) this.f46297b.f987a).f9342i, interfaceC10945fU0, this.f47112g, c12352o41);
        return super.mo388e(c12352o41, interfaceC10945fU0);
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: h */
    public final void mo7305h(ArrayList arrayList, Function1 function1) {
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: l */
    public final C7576kx mo7308l(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return new C7576kx(this.f47114i, c12352o41);
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: n */
    public final Set mo7309n() {
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: o */
    public final Set mo7310o() {
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: p */
    public final Set mo7311p() {
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC6695hS
    /* renamed from: q */
    public final boolean mo30063q(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        if (super.mo30063q(c12352o41)) {
            return true;
        }
        Iterable iterable = (Iterable) ((C0834MR) this.f46297b.f987a).f9344k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((InterfaceC6596fx) it.next()).mo4681c(this.f47114i, c12352o41)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f47113h;
    }
}
