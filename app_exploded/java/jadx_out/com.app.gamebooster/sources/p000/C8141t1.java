package p000;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8141t1 extends C8342w1 implements NavigableMap {

    /* renamed from: g */
    public final /* synthetic */ C10229b31 f57500g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8141t1(C10229b31 c10229b31, NavigableMap navigableMap) {
        super(c10229b31, navigableMap);
        this.f57500g = c10229b31;
    }

    @Override // p000.C8342w1
    /* renamed from: b */
    public final SortedSet mo34540b() {
        return new C8210u1(this.f57500g, mo34542d());
    }

    @Override // p000.C8342w1
    /* renamed from: c */
    public final SortedSet keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        Map.Entry ceilingEntry = mo34542d().ceilingEntry(obj);
        if (ceilingEntry == null) {
            return null;
        }
        return m33746a(ceilingEntry);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return mo34542d().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return new C8141t1(this.f57500g, mo34542d().descendingMap());
    }

    /* renamed from: e */
    public final C11174gs0 m34543e(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map.Entry entry = (Map.Entry) it.next();
        Collection m10540c = this.f57500g.m10540c();
        m10540c.addAll((Collection) entry.getValue());
        it.remove();
        return new C11174gs0(entry.getKey(), Collections.unmodifiableList((List) m10540c));
    }

    @Override // p000.C8342w1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final NavigableMap mo34542d() {
        return (NavigableMap) ((SortedMap) this.f55903c);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        Map.Entry firstEntry = mo34542d().firstEntry();
        if (firstEntry == null) {
            return null;
        }
        return m33746a(firstEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        Map.Entry floorEntry = mo34542d().floorEntry(obj);
        if (floorEntry == null) {
            return null;
        }
        return m33746a(floorEntry);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return mo34542d().floorKey(obj);
    }

    @Override // p000.C8342w1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        Map.Entry higherEntry = mo34542d().higherEntry(obj);
        if (higherEntry == null) {
            return null;
        }
        return m33746a(higherEntry);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return mo34542d().higherKey(obj);
    }

    @Override // p000.C8342w1, p000.C7998r1, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        Map.Entry lastEntry = mo34542d().lastEntry();
        if (lastEntry == null) {
            return null;
        }
        return m33746a(lastEntry);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        Map.Entry lowerEntry = mo34542d().lowerEntry(obj);
        if (lowerEntry == null) {
            return null;
        }
        return m33746a(lowerEntry);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return mo34542d().lowerKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return m34543e(((C7863p1) entrySet()).iterator());
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return m34543e(((C7863p1) ((C7998r1) descendingMap()).entrySet()).iterator());
    }

    @Override // p000.C8342w1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // p000.C8342w1, java.util.SortedMap, java.util.NavigableMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return new C8141t1(this.f57500g, mo34542d().headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new C8141t1(this.f57500g, mo34542d().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return new C8141t1(this.f57500g, mo34542d().tailMap(obj, z));
    }
}
