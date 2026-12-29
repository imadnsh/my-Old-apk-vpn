package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: aS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10126aS1 extends AbstractC0531I1 implements Serializable {

    /* renamed from: b */
    public static final C10126aS1 f20062b;

    /* renamed from: a */
    public final GV0 f20063a;

    static {
        GV0 gv0 = GV0.f5028n;
        f20062b = new C10126aS1(GV0.f5028n);
    }

    public C10126aS1(GV0 gv0) {
        AbstractC10379bz0.m10865q(gv0, "backing");
        this.f20063a = gv0;
    }

    @Override // p000.AbstractC0531I1
    /* renamed from: a */
    public final int mo3213a() {
        return this.f20063a.f5037i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f20063a.m2638a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        this.f20063a.m2640c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20063a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20063a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f20063a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        GV0 gv0 = this.f20063a;
        gv0.getClass();
        return new DV0(gv0, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        GV0 gv0 = this.f20063a;
        gv0.m2640c();
        int m2645i = gv0.m2645i(obj);
        if (m2645i < 0) {
            return false;
        }
        gv0.m2649n(m2645i);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        this.f20063a.m2640c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        this.f20063a.m2640c();
        return super.retainAll(collection);
    }

    public C10126aS1() {
        this(new GV0());
    }
}
