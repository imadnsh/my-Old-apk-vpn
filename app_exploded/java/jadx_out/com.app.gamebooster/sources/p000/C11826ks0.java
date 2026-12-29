package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: ks0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11826ks0 extends AbstractC12315ns0 {

    /* renamed from: c */
    public final transient AbstractC12315ns0 f51194c;

    public C11826ks0(AbstractC12315ns0 abstractC12315ns0) {
        this.f51194c = abstractC12315ns0;
    }

    @Override // p000.AbstractC12315ns0, p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f51194c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC12315ns0 abstractC12315ns0 = this.f51194c;
        Cg2.m1351w(i, abstractC12315ns0.size());
        return abstractC12315ns0.get((abstractC12315ns0.size() - 1) - i);
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.f51194c.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // p000.AbstractC12315ns0, p000.AbstractC11011fs0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return this.f51194c.mo29650k();
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.f51194c.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f51194c.size();
    }

    @Override // p000.AbstractC12315ns0
    /* renamed from: x */
    public final AbstractC12315ns0 mo32085x() {
        return this.f51194c;
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    /* renamed from: z */
    public final AbstractC12315ns0 subList(int i, int i2) {
        AbstractC12315ns0 abstractC12315ns0 = this.f51194c;
        Cg2.m1290C(i, i2, abstractC12315ns0.size());
        return abstractC12315ns0.subList(abstractC12315ns0.size() - i2, abstractC12315ns0.size() - i).mo32085x();
    }

    @Override // p000.AbstractC12315ns0, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
