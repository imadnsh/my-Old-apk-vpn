package p000;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: xj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13923xj2 extends AbstractList implements KM0, RandomAccess {

    /* renamed from: a */
    public final GM0 f60556a;

    public C13923xj2(GM0 gm0) {
        this.f60556a = gm0;
    }

    @Override // p000.KM0
    /* renamed from: c */
    public final List mo2563c() {
        return Collections.unmodifiableList(this.f60556a.f4910b);
    }

    @Override // p000.KM0
    /* renamed from: e */
    public final KM0 mo2564e() {
        return this;
    }

    @Override // p000.KM0
    /* renamed from: g0 */
    public final void mo2566g0(AbstractC8264us abstractC8264us) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f60556a.get(i);
    }

    @Override // p000.KM0
    /* renamed from: i */
    public final Object mo2567i(int i) {
        return this.f60556a.f4910b.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C13760wj2 c13760wj2 = new C13760wj2(0);
        c13760wj2.f59911b = this.f60556a.iterator();
        return c13760wj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C13597vj2 c13597vj2 = new C13597vj2(0);
        c13597vj2.f59303b = this.f60556a.listIterator(i);
        return c13597vj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f60556a.f4910b.size();
    }
}
