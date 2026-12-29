package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Ml2 extends Ql2 implements InterfaceC13113sl1, Pl2 {

    /* renamed from: g */
    public final int f9615g;

    /* renamed from: h */
    public final boolean f9616h;

    /* renamed from: i */
    public final boolean f9617i;

    /* renamed from: j */
    public final boolean f9618j;

    /* renamed from: k */
    public final AbstractC13206tI0 f9619k;

    /* renamed from: l */
    public final Ml2 f9620l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ml2(InterfaceC7564kt interfaceC7564kt, Ml2 ml2, int i, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, AbstractC13206tI0 abstractC13206tI0, boolean z, boolean z2, boolean z3, AbstractC13206tI0 abstractC13206tI02, IX1 ix1) {
        super(interfaceC7564kt, interfaceC1368Ud, c12352o41, abstractC13206tI0, ix1);
        AbstractC10379bz0.m10865q(interfaceC7564kt, "containingDeclaration");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "annotations");
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(abstractC13206tI0, "outType");
        AbstractC10379bz0.m10865q(ix1, "source");
        this.f9615g = i;
        this.f9616h = z;
        this.f9617i = z2;
        this.f9618j = z3;
        this.f9619k = abstractC13206tI02;
        this.f9620l = ml2 == null ? this : ml2;
    }

    @Override // p000.Pl2
    /* renamed from: H */
    public final boolean mo897H() {
        return false;
    }

    /* renamed from: H0 */
    public Ml2 mo4512H0(C10012Ze0 c10012Ze0, C12352o41 c12352o41, int i) {
        InterfaceC1368Ud annotations = getAnnotations();
        AbstractC10379bz0.m10864p(annotations, "<get-annotations>(...)");
        AbstractC13206tI0 type = getType();
        AbstractC10379bz0.m10864p(type, "getType(...)");
        return new Ml2(c10012Ze0, null, i, annotations, c12352o41, type, m4780I0(), this.f9617i, this.f9618j, this.f9619k, IX1.f6443j9);
    }

    /* renamed from: I0 */
    public final boolean m4780I0() {
        return this.f9616h && ((InterfaceC7703mt) mo521f()).mo908b() != 2;
    }

    @Override // p000.AbstractC7800oM, p000.InterfaceC7602lM
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC7564kt mo521f() {
        InterfaceC7602lM mo521f = super.mo521f();
        AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC7564kt) mo521f;
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public final Ml2 mo191a() {
        Ml2 ml2 = this.f9620l;
        return ml2 == this ? this : ml2.mo191a();
    }

    @Override // p000.Pl2
    /* renamed from: b0 */
    public final /* bridge */ /* synthetic */ AbstractC0682KD mo909b0() {
        return null;
    }

    @Override // p000.M22
    /* renamed from: c */
    public final InterfaceC7733nM mo910c(Qg2 qg2) {
        AbstractC10379bz0.m10865q(qg2, "substitutor");
        if (qg2.f12594a.mo2027e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return interfaceC7884pM.mo5896f(this, obj);
    }

    @Override // p000.InterfaceC7564kt, p000.InterfaceC7703mt
    /* renamed from: g */
    public final Collection mo913g() {
        Collection mo913g = mo521f().mo913g();
        AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
        Collection collection = mo913g;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Ml2) ((InterfaceC7564kt) it.next()).mo1413z().get(this.f9615g));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC7953qM, p000.QY0
    public final C0621JR getVisibility() {
        C0621JR c0621jr = AbstractC0696KR.f7911f;
        AbstractC10379bz0.m10864p(c0621jr, "LOCAL");
        return c0621jr;
    }
}
