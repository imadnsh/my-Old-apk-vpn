package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SK0 implements InterfaceC1368Ud {

    /* renamed from: a */
    public final C1320Ts f13813a;

    /* renamed from: b */
    public final InterfaceC10249bA0 f13814b;

    /* renamed from: c */
    public final boolean f13815c;

    /* renamed from: d */
    public final C13713wR0 f13816d;

    public SK0(C1320Ts c1320Ts, InterfaceC10249bA0 interfaceC10249bA0, boolean z) {
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        AbstractC10379bz0.m10865q(interfaceC10249bA0, "annotationOwner");
        this.f13813a = c1320Ts;
        this.f13814b = interfaceC10249bA0;
        this.f13815c = z;
        this.f13816d = ((C14038yR0) ((C13024sA0) c1320Ts.f15038b).f56756a).m36094c(new C0463H(this, 17));
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: M */
    public final boolean mo4981M(C9576Rc0 c9576Rc0) {
        return AbstractC6490eM.m29050T(this, c9576Rc0);
    }

    @Override // p000.InterfaceC1368Ud
    /* renamed from: Q */
    public final InterfaceC0569Id mo4982Q(C9576Rc0 c9576Rc0) {
        InterfaceC0569Id interfaceC0569Id;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        InterfaceC10249bA0 interfaceC10249bA0 = this.f13814b;
        C10590dF1 mo132a = interfaceC10249bA0.mo132a(c9576Rc0);
        if (mo132a != null && (interfaceC0569Id = (InterfaceC0569Id) this.f13816d.invoke(mo132a)) != null) {
            return interfaceC0569Id;
        }
        C12352o41 c12352o41 = AbstractC10086aA0.f19867a;
        return AbstractC10086aA0.m9230a(c9576Rc0, interfaceC10249bA0, this.f13813a);
    }

    @Override // p000.InterfaceC1368Ud
    public final boolean isEmpty() {
        return this.f13814b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC10249bA0 interfaceC10249bA0 = this.f13814b;
        Pd2 m34898o0 = AbstractC13386uQ1.m34898o0(AbstractC8207tz.m34787I0(interfaceC10249bA0.getAnnotations()), this.f13816d);
        C12352o41 c12352o41 = AbstractC10086aA0.f19867a;
        return new C0840MX(new U70(AbstractC13386uQ1.m34894k0(AbstractC7626li.m32283b0(new InterfaceC12571pQ1[]{m34898o0, new C7826oi(AbstractC10086aA0.m9230a(FZ1.f4358m, interfaceC10249bA0, this.f13813a), 5)})), false, new NL1(18)));
    }
}
