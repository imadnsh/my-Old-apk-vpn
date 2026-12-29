package p000;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: yj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14085yj2 extends AbstractList implements RandomAccess, LM0 {

    /* renamed from: a */
    public final HM0 f61348a;

    public C14085yj2(HM0 hm0) {
        this.f61348a = hm0;
    }

    @Override // p000.LM0
    /* renamed from: C */
    public final AbstractC8331vs mo3065C(int i) {
        return this.f61348a.mo3065C(i);
    }

    @Override // p000.LM0
    /* renamed from: D */
    public final void mo3066D(OP0 op0) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.LM0
    /* renamed from: c */
    public final List mo3067c() {
        return Collections.unmodifiableList(this.f61348a.f5669a);
    }

    @Override // p000.LM0
    /* renamed from: e */
    public final C14085yj2 mo3068e() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f61348a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C13760wj2 c13760wj2 = new C13760wj2(1);
        c13760wj2.f59911b = this.f61348a.iterator();
        return c13760wj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C13597vj2 c13597vj2 = new C13597vj2(1);
        c13597vj2.f59303b = this.f61348a.listIterator(i);
        return c13597vj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f61348a.size();
    }
}
