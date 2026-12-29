package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: s1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C8075s1 extends AbstractC11757kS1 {

    /* renamed from: a */
    public final Map f56623a;

    /* renamed from: b */
    public final /* synthetic */ C10229b31 f56624b;

    public C8075s1(C10229b31 c10229b31, Map map) {
        this.f56624b = c10229b31;
        map.getClass();
        this.f56623a = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C7932q1 c7932q1 = (C7932q1) it;
            if (!c7932q1.hasNext()) {
                return;
            }
            c7932q1.next();
            c7932q1.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f56623a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f56623a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f56623a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f56623a.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f56623a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C7932q1(this, this.f56623a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i;
        Collection collection = (Collection) this.f56623a.remove(obj);
        if (collection != null) {
            i = collection.size();
            collection.clear();
            this.f56624b.f21641e -= i;
        } else {
            i = 0;
        }
        return i > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f56623a.size();
    }
}
