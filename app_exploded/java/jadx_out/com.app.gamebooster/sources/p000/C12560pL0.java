package p000;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: pL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12560pL0 extends AbstractC6601g1 {

    /* renamed from: l */
    public final C1320Ts f54736l;

    /* renamed from: m */
    public final BF1 f54737m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C12560pL0(p000.C1320Ts r11, p000.BF1 r12, int r13, p000.InterfaceC7733nM r14) {
        /*
            r10 = this;
            java.lang.String r0 = "javaTypeParameter"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            java.lang.Object r0 = r11.f15038b
            sA0 r0 = (p000.C13024sA0) r0
            V02 r2 = r0.f56756a
            SK0 r4 = new SK0
            r1 = 0
            r4.<init>(r11, r12, r1)
            java.lang.reflect.TypeVariable r1 = r12.f932a
            java.lang.String r1 = r1.getName()
            o41 r5 = p000.C12352o41.m32908e(r1)
            Rl2 r6 = p000.Rl2.f13333c
            r7 = 0
            V81 r9 = r0.f56768m
            r1 = r10
            r8 = r13
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.f54736l = r11
            r1.f54737m = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12560pL0.<init>(Ts, BF1, int, nM):void");
    }

    @Override // p000.AbstractC7864p2
    /* renamed from: H0 */
    public final List mo33129H0(List list) {
        C9701Tk1 c9701Tk1;
        AbstractC13206tI0 abstractC13206tI0;
        AbstractC13206tI0 m7093e;
        C1320Ts c1320Ts = this.f54736l;
        C9701Tk1 c9701Tk12 = ((C13024sA0) c1320Ts.f15038b).f56773r;
        c9701Tk12.getClass();
        List<AbstractC13206tI0> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        for (AbstractC13206tI0 abstractC13206tI02 : list2) {
            OF1 of1 = OF1.f10753l;
            AbstractC10379bz0.m10865q(abstractC13206tI02, "<this>");
            if (Ug2.m7390c(abstractC13206tI02, of1, null)) {
                c9701Tk1 = c9701Tk12;
                abstractC13206tI0 = abstractC13206tI02;
            } else {
                c9701Tk1 = c9701Tk12;
                abstractC13206tI0 = abstractC13206tI02;
                m7093e = c9701Tk1.m7093e(new ZT1((InterfaceC8037rd) this, false, c1320Ts, EnumC0846Md.f9445f, false), abstractC13206tI0, C12994s00.f56619a, null, false);
                if (m7093e != null) {
                    arrayList.add(m7093e);
                    c9701Tk12 = c9701Tk1;
                }
            }
            m7093e = abstractC13206tI0;
            arrayList.add(m7093e);
            c9701Tk12 = c9701Tk1;
        }
        return arrayList;
    }

    @Override // p000.AbstractC7864p2
    /* renamed from: I0 */
    public final List mo2335I0() {
        Type[] bounds = this.f54737m.f932a.getBounds();
        AbstractC10379bz0.m10864p(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new C12549pF1(type));
        }
        C12549pF1 c12549pF1 = (C12549pF1) AbstractC8207tz.m34816l1(arrayList);
        RandomAccess randomAccess = arrayList;
        if (AbstractC10379bz0.m10859k(c12549pF1 != null ? c12549pF1.f54682a : null, Object.class)) {
            randomAccess = C12994s00.f56619a;
        }
        ArrayList arrayList2 = (Collection) randomAccess;
        boolean isEmpty = arrayList2.isEmpty();
        C1320Ts c1320Ts = this.f54736l;
        if (isEmpty) {
            return Uv2.m7483R(AbstractC11621je0.m31696y(((C13024sA0) c1320Ts.f15038b).f56770o.mo3720e().m30009e(), ((C13024sA0) c1320Ts.f15038b).f56770o.mo3720e().m30019p()));
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((C7473jU) c1320Ts.f15041e).m31538y((C12549pF1) it.next(), AbstractC12937rh0.m33906O(Sg2.f14064b, false, this, 3)));
        }
        return arrayList4;
    }
}
