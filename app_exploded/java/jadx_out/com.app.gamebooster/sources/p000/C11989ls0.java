package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: ls0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11989ls0 extends AbstractC12315ns0 {

    /* renamed from: c */
    public final transient int f51913c;

    /* renamed from: d */
    public final transient int f51914d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC12315ns0 f51915e;

    public C11989ls0(AbstractC12315ns0 abstractC12315ns0, int i, int i2) {
        this.f51915e = abstractC12315ns0;
        this.f51913c = i;
        this.f51914d = i2;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: d */
    public final Object[] mo29647d() {
        return this.f51915e.mo29647d();
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: f */
    public final int mo29648f() {
        return this.f51915e.mo29649j() + this.f51913c + this.f51914d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Cg2.m1351w(i, this.f51914d);
        return this.f51915e.get(i + this.f51913c);
    }

    @Override // p000.AbstractC12315ns0, p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: j */
    public final int mo29649j() {
        return this.f51915e.mo29649j() + this.f51913c;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return true;
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f51914d;
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    /* renamed from: z */
    public final AbstractC12315ns0 subList(int i, int i2) {
        Cg2.m1290C(i, i2, this.f51914d);
        int i3 = this.f51913c;
        return this.f51915e.subList(i + i3, i2 + i3);
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
