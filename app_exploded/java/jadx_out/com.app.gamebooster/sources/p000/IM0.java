package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IM0 extends AbstractC0871N1 implements JM0, RandomAccess {

    /* renamed from: b */
    public final ArrayList f6342b;

    static {
        new IM0(10).f9832a = false;
    }

    public IM0(int i) {
        this(new ArrayList(i));
    }

    @Override // p000.JM0
    /* renamed from: I */
    public final void mo3530I(C7985qs c7985qs) {
        m4878a();
        this.f6342b.add(c7985qs);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m4878a();
        this.f6342b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f6342b.size(), collection);
    }

    @Override // p000.JM0
    /* renamed from: c */
    public final List mo3531c() {
        return Collections.unmodifiableList(this.f6342b);
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m4878a();
        this.f6342b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // p000.JM0
    /* renamed from: e */
    public final JM0 mo3532e() {
        return this.f9832a ? new C14247zj2(this) : this;
    }

    @Override // p000.InterfaceC11681jy0
    /* renamed from: g */
    public final InterfaceC11681jy0 mo3533g(int i) {
        ArrayList arrayList = this.f6342b;
        if (i < arrayList.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new IM0(arrayList2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.f6342b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof C7985qs)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, AbstractC12170my0.f52843a);
            if (Yk2.f18805a.mo7096M(0, bArr, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        }
        C7985qs c7985qs = (C7985qs) obj;
        c7985qs.getClass();
        String str2 = c7985qs.size() == 0 ? "" : new String(c7985qs.f55826b, c7985qs.mo32334f(), c7985qs.size(), AbstractC12170my0.f52843a);
        int mo32334f = c7985qs.mo32334f();
        if (Yk2.f18805a.mo7096M(mo32334f, c7985qs.f55826b, c7985qs.size() + mo32334f) == 0) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // p000.JM0
    /* renamed from: i */
    public final Object mo3534i(int i) {
        return this.f6342b.get(i);
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m4878a();
        Object remove = this.f6342b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof C7985qs)) {
            return new String((byte[]) remove, AbstractC12170my0.f52843a);
        }
        C7985qs c7985qs = (C7985qs) remove;
        c7985qs.getClass();
        return c7985qs.size() == 0 ? "" : new String(c7985qs.f55826b, c7985qs.mo32334f(), c7985qs.size(), AbstractC12170my0.f52843a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m4878a();
        Object obj2 = this.f6342b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof C7985qs)) {
            return new String((byte[]) obj2, AbstractC12170my0.f52843a);
        }
        C7985qs c7985qs = (C7985qs) obj2;
        c7985qs.getClass();
        return c7985qs.size() == 0 ? "" : new String(c7985qs.f55826b, c7985qs.mo32334f(), c7985qs.size(), AbstractC12170my0.f52843a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6342b.size();
    }

    public IM0(ArrayList arrayList) {
        this.f6342b = arrayList;
    }

    @Override // p000.AbstractC0871N1, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m4878a();
        if (collection instanceof JM0) {
            collection = ((JM0) collection).mo3531c();
        }
        boolean addAll = this.f6342b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
