package p000;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GM0 extends AbstractC0937O1 implements KM0, RandomAccess {

    /* renamed from: b */
    public final List f4910b;

    static {
        new GM0();
    }

    public GM0(ArrayList arrayList) {
        super(true);
        this.f4910b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m5106a();
        this.f4910b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f4910b.size(), collection);
    }

    @Override // p000.KM0
    /* renamed from: c */
    public final List mo2563c() {
        return Collections.unmodifiableList(this.f4910b);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m5106a();
        this.f4910b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // p000.KM0
    /* renamed from: e */
    public final KM0 mo2564e() {
        return this.f10598a ? new C13923xj2(this) : this;
    }

    @Override // p000.InterfaceC11844ky0
    /* renamed from: g */
    public final InterfaceC11844ky0 mo2565g(int i) {
        List list = this.f4910b;
        if (i < list.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new GM0(arrayList);
    }

    @Override // p000.KM0
    /* renamed from: g0 */
    public final void mo2566g0(AbstractC8264us abstractC8264us) {
        m5106a();
        this.f4910b.add(abstractC8264us);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.f4910b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof AbstractC8264us)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, AbstractC12333ny0.f53668a);
            if (Zk2.f19558a.m35827f(0, bArr, bArr.length)) {
                list.set(i, str);
            }
            return str;
        }
        AbstractC8264us abstractC8264us = (AbstractC8264us) obj;
        abstractC8264us.getClass();
        String m35002s = abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
        if (abstractC8264us.mo33969m()) {
            list.set(i, m35002s);
        }
        return m35002s;
    }

    @Override // p000.KM0
    /* renamed from: i */
    public final Object mo2567i(int i) {
        return this.f4910b.get(i);
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m5106a();
        Object remove = this.f4910b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof AbstractC8264us)) {
            return new String((byte[]) remove, AbstractC12333ny0.f53668a);
        }
        AbstractC8264us abstractC8264us = (AbstractC8264us) remove;
        abstractC8264us.getClass();
        return abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m5106a();
        Object obj2 = this.f4910b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof AbstractC8264us)) {
            return new String((byte[]) obj2, AbstractC12333ny0.f53668a);
        }
        AbstractC8264us abstractC8264us = (AbstractC8264us) obj2;
        abstractC8264us.getClass();
        return abstractC8264us.m35002s(AbstractC12333ny0.f53668a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4910b.size();
    }

    public GM0() {
        super(false);
        this.f4910b = Collections.EMPTY_LIST;
    }

    @Override // p000.AbstractC0937O1, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m5106a();
        if (collection instanceof KM0) {
            collection = ((KM0) collection).mo2563c();
        }
        boolean addAll = this.f4910b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public GM0(int i) {
        this(new ArrayList(i));
    }
}
