package p000;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: zj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14247zj2 extends AbstractList implements JM0, RandomAccess {

    /* renamed from: a */
    public final IM0 f61981a;

    public C14247zj2(IM0 im0) {
        this.f61981a = im0;
    }

    @Override // p000.JM0
    /* renamed from: I */
    public final void mo3530I(C7985qs c7985qs) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.JM0
    /* renamed from: c */
    public final List mo3531c() {
        return Collections.unmodifiableList(this.f61981a.f6342b);
    }

    @Override // p000.JM0
    /* renamed from: e */
    public final JM0 mo3532e() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.f61981a.get(i);
    }

    @Override // p000.JM0
    /* renamed from: i */
    public final Object mo3534i(int i) {
        return this.f61981a.f6342b.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        C13760wj2 c13760wj2 = new C13760wj2(2);
        c13760wj2.f59911b = this.f61981a.iterator();
        return c13760wj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C13597vj2 c13597vj2 = new C13597vj2(2);
        c13597vj2.f59303b = this.f61981a.listIterator(i);
        return c13597vj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f61981a.size();
    }
}
