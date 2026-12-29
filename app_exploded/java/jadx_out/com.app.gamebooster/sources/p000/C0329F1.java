package p000;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: F1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0329F1 extends AbstractCollection {

    /* renamed from: a */
    public final /* synthetic */ int f3912a;

    /* renamed from: b */
    public final Object f3913b;

    public /* synthetic */ C0329F1(int i, Serializable serializable) {
        this.f3912a = i;
        this.f3913b = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f3912a) {
            case 0:
                ((C10229b31) this.f3913b).m10539b();
                break;
            case 1:
                ((C0403GA) this.f3913b).clear();
                break;
            default:
                ((C7998r1) this.f3913b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f3912a) {
            case 0:
                Iterator it = ((C10229b31) this.f3913b).mo2475a().values().iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((C7998r1) this.f3913b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f3912a) {
            case 2:
                return ((C7998r1) this.f3913b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f3912a) {
            case 0:
                return new C7778o1((C10229b31) this.f3913b);
            case 1:
                C0403GA c0403ga = (C0403GA) this.f3913b;
                Map m2495b = c0403ga.m2495b();
                return m2495b != null ? m2495b.values().iterator() : new C0210DA(c0403ga, 2);
            default:
                return new C10786eW0(((C7998r1) this.f3913b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f3912a) {
            case 2:
                C7998r1 c7998r1 = (C7998r1) this.f3913b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : c7998r1.entrySet()) {
                        if (AbstractC0492HP.m3139w(obj, entry.getValue())) {
                            c7998r1.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f3912a) {
            case 2:
                C7998r1 c7998r1 = (C7998r1) this.f3913b;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c7998r1.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c7998r1.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f3912a) {
            case 2:
                C7998r1 c7998r1 = (C7998r1) this.f3913b;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : c7998r1.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return c7998r1.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f3912a) {
            case 0:
                return ((C10229b31) this.f3913b).f21641e;
            case 1:
                return ((C0403GA) this.f3913b).size();
            default:
                return ((C7998r1) this.f3913b).f55903c.size();
        }
    }

    public C0329F1(C7998r1 c7998r1) {
        this.f3912a = 2;
        this.f3913b = c7998r1;
    }
}
