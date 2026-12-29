package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* renamed from: ys0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC14110ys0 extends AbstractC13622vs0 implements NavigableSet, EX1 {

    /* renamed from: f */
    public static final /* synthetic */ int f61459f = 0;

    /* renamed from: d */
    public final transient Comparator f61460d;

    /* renamed from: e */
    public transient AbstractC14110ys0 f61461e;

    public AbstractC14110ys0(Comparator comparator) {
        this.f61460d = comparator;
    }

    /* renamed from: r */
    public static C12222nG1 m36222r(Comparator comparator) {
        return X61.f17411b.equals(comparator) ? C12222nG1.f53087h : new C12222nG1(C11081gG1.f45491e, comparator);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f61460d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        AbstractC14110ys0 abstractC14110ys0 = this.f61461e;
        if (abstractC14110ys0 == null) {
            C12222nG1 c12222nG1 = (C12222nG1) this;
            Comparator reverseOrder = Collections.reverseOrder(c12222nG1.f61460d);
            abstractC14110ys0 = c12222nG1.isEmpty() ? m36222r(reverseOrder) : new C12222nG1(c12222nG1.f53088g.mo32085x(), reverseOrder);
            this.f61461e = abstractC14110ys0;
            abstractC14110ys0.f61461e = this;
        }
        return abstractC14110ys0;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        C12222nG1 c12222nG1 = (C12222nG1) this;
        return c12222nG1.m32665t(0, c12222nG1.m32666u(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C12222nG1 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        Cg2.m1348t(this.f61460d.compare(obj, obj2) <= 0);
        C12222nG1 c12222nG1 = (C12222nG1) this;
        C12222nG1 m32665t = c12222nG1.m32665t(c12222nG1.m32667v(obj, z), c12222nG1.f53088g.size());
        return m32665t.m32665t(0, m32665t.m32666u(obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        C12222nG1 c12222nG1 = (C12222nG1) this;
        return c12222nG1.m32665t(c12222nG1.m32667v(obj, z), c12222nG1.f53088g.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        C12222nG1 c12222nG1 = (C12222nG1) this;
        return c12222nG1.m32665t(0, c12222nG1.m32666u(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        C12222nG1 c12222nG1 = (C12222nG1) this;
        return c12222nG1.m32665t(c12222nG1.m32667v(obj, true), c12222nG1.f53088g.size());
    }
}
