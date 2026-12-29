package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Of0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9420Of0 extends AbstractC9744Uf0 {

    /* renamed from: a */
    public final K60 f11040a;

    public AbstractC9420Of0() {
        this.f11040a = new K60();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
    
        return false;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5306g() {
        /*
            r4 = this;
            K60 r0 = r4.f11040a
            oW1 r0 = r0.f7657a
            r1 = 0
            r2 = r1
        L6:
            java.util.List r3 = r0.f54038b
            int r3 = r3.size()
            if (r2 >= r3) goto L20
            java.util.List r3 = r0.f54038b
            java.lang.Object r3 = r3.get(r2)
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            boolean r3 = p000.K60.m3966e(r3)
            if (r3 != 0) goto L1d
            goto L3a
        L1d:
            int r2 = r2 + 1
            goto L6
        L20:
            java.lang.Iterable r0 = r0.m33010c()
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r2 = p000.K60.m3966e(r2)
            if (r2 != 0) goto L28
        L3a:
            return r1
        L3b:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9420Of0.m5306g():boolean");
    }

    /* renamed from: h */
    public final int m5307h() {
        C12419oW1 c12419oW1 = this.f11040a.f7657a;
        int i = 0;
        for (int i2 = 0; i2 < c12419oW1.f54038b.size(); i2++) {
            Map.Entry entry = (Map.Entry) c12419oW1.f54038b.get(i2);
            i += K60.m3965d((C9474Pf0) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : c12419oW1.m33010c()) {
            i += K60.m3965d((C9474Pf0) entry2.getKey(), entry2.getValue());
        }
        return i;
    }

    /* renamed from: i */
    public final Object m5308i(C9582Rf0 c9582Rf0) {
        m5312m(c9582Rf0);
        C9474Pf0 c9474Pf0 = c9582Rf0.f13275d;
        Object obj = this.f11040a.f7657a.get(c9474Pf0);
        if (obj == null) {
            return c9582Rf0.f13273b;
        }
        if (!c9474Pf0.f11741c) {
            return c9582Rf0.m6455a(obj);
        }
        if (c9474Pf0.f11740b.f1410a != Eu2.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(c9582Rf0.m6455a(it.next()));
        }
        return arrayList;
    }

    /* renamed from: j */
    public final boolean m5309j(C9582Rf0 c9582Rf0) {
        m5312m(c9582Rf0);
        C9474Pf0 c9474Pf0 = c9582Rf0.f13275d;
        K60 k60 = this.f11040a;
        k60.getClass();
        if (c9474Pf0.f11741c) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return k60.f7657a.get(c9474Pf0) != null;
    }

    /* renamed from: k */
    public final void m5310k() {
        this.f11040a.m3972f();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5311l(p000.C6534ez r10, p000.C1774aj r11, p000.X40 r12, int r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9420Of0.m5311l(ez, aj, X40, int):boolean");
    }

    /* renamed from: m */
    public final void m5312m(C9582Rf0 c9582Rf0) {
        if (c9582Rf0.f13272a != getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    public AbstractC9420Of0(AbstractC9366Nf0 abstractC9366Nf0) {
        abstractC9366Nf0.f10366b.m3972f();
        abstractC9366Nf0.f10367c = false;
        this.f11040a = abstractC9366Nf0.f10366b;
    }
}
