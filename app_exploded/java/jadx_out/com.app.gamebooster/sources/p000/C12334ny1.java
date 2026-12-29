package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: ny1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12334ny1 extends W80 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12334ny1(KU1 ku1, KU1 ku12) {
        super(ku1, ku12);
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
        InterfaceC13532vI0.f58956a.m4284b(ku1, ku12);
    }

    /* renamed from: B0 */
    public static final ArrayList m32880B0(C0095BR c0095br, AbstractC13206tI0 abstractC13206tI0) {
        List<Ig2> mo360l0 = abstractC13206tI0.mo360l0();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo360l0, 10));
        for (Ig2 ig2 : mo360l0) {
            AbstractC10379bz0.m10865q(ig2, "typeProjection");
            StringBuilder sb = new StringBuilder();
            AbstractC8207tz.m34801W0(Uv2.m7483R(ig2), sb, ", ", null, null, new C0029AR(c0095br, 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    /* renamed from: C0 */
    public static final String m32881C0(String str, String str2) {
        if (!AbstractC13814x12.m35632z0(str, '<')) {
            return str;
        }
        return AbstractC13814x12.m35620f1(str, '<') + '<' + str2 + '>' + AbstractC13814x12.m35618d1('>', str, str);
    }

    @Override // p000.W80
    /* renamed from: A0 */
    public final String mo7853A0(C0095BR c0095br, C0095BR c0095br2) {
        KU1 ku1 = this.f16748b;
        String m566X = c0095br.m566X(ku1);
        KU1 ku12 = this.f16749c;
        String m566X2 = c0095br.m566X(ku12);
        if (c0095br2.f1061a.m1888n()) {
            return "raw (" + m566X + ".." + m566X2 + ')';
        }
        if (ku12.mo360l0().isEmpty()) {
            return c0095br.m549F(m566X, m566X2, Uv2.m7473E(this));
        }
        ArrayList m32880B0 = m32880B0(c0095br, ku1);
        ArrayList m32880B02 = m32880B0(c0095br, ku12);
        String m34802X0 = AbstractC8207tz.m34802X0(m32880B0, ", ", null, null, C10.f1507A, 30);
        ArrayList m34782A1 = AbstractC8207tz.m34782A1(m32880B0, m32880B02);
        if (!m34782A1.isEmpty()) {
            Iterator it = m34782A1.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str = (String) pair.f51157a;
                String str2 = (String) pair.f51158b;
                if (!AbstractC10379bz0.m10859k(str, AbstractC13814x12.m35606R0(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        }
        m566X2 = m32881C0(m566X2, m34802X0);
        String m32881C0 = m32881C0(m566X, m34802X0);
        return AbstractC10379bz0.m10859k(m32881C0, m566X2) ? m32881C0 : c0095br.m549F(m32881C0, m566X2, Uv2.m7473E(this));
    }

    @Override // p000.AbstractC13206tI0
    /* renamed from: u0 */
    public final AbstractC13206tI0 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f16748b;
        AbstractC10379bz0.m10865q(ku1, "type");
        KU1 ku12 = this.f16749c;
        AbstractC10379bz0.m10865q(ku12, "type");
        return new C12334ny1(ku1, ku12);
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: w0 */
    public final AbstractC11967lk2 mo365w0(boolean z) {
        return new C12334ny1(this.f16748b.mo365w0(z), this.f16749c.mo365w0(z));
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: x0 */
    public final AbstractC11967lk2 mo366x0(C14182zI0 c14182zI0) {
        AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
        KU1 ku1 = this.f16748b;
        AbstractC10379bz0.m10865q(ku1, "type");
        KU1 ku12 = this.f16749c;
        AbstractC10379bz0.m10865q(ku12, "type");
        return new C12334ny1(ku1, ku12);
    }

    @Override // p000.W80, p000.AbstractC13206tI0
    /* renamed from: y */
    public final InterfaceC10139aZ0 mo367y() {
        InterfaceC8602zx mo1043c = mo362r0().mo1043c();
        InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
        if (interfaceC6464dx != null) {
            InterfaceC10139aZ0 mo4963x = interfaceC6464dx.mo4963x(new C12171my1());
            AbstractC10379bz0.m10864p(mo4963x, "getMemberScope(...)");
            return mo4963x;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo362r0().mo1043c()).toString());
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: y0 */
    public final AbstractC11967lk2 mo1476y0(C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        return new C12334ny1(this.f16748b.mo1476y0(c10651dg2), this.f16749c.mo1476y0(c10651dg2));
    }

    @Override // p000.W80
    /* renamed from: z0 */
    public final KU1 mo7854z0() {
        return this.f16748b;
    }
}
