package p000;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: u1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8210u1 extends C8405x1 implements NavigableSet {

    /* renamed from: d */
    public final /* synthetic */ C10229b31 f58150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8210u1(C10229b31 c10229b31, NavigableMap navigableMap) {
        super(c10229b31, navigableMap);
        this.f58150d = c10229b31;
    }

    @Override // p000.C8405x1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final NavigableMap mo34834a() {
        return (NavigableMap) ((SortedMap) this.f56623a);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return mo34834a().ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((C8075s1) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new C8210u1(this.f58150d, mo34834a().descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return mo34834a().floorKey(obj);
    }

    @Override // p000.C8405x1, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return mo34834a().higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return mo34834a().lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        C7932q1 c7932q1 = (C7932q1) iterator();
        if (!c7932q1.hasNext()) {
            return null;
        }
        Object next = c7932q1.next();
        c7932q1.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        Iterator descendingIterator = descendingIterator();
        if (!descendingIterator.hasNext()) {
            return null;
        }
        Object next = descendingIterator.next();
        descendingIterator.remove();
        return next;
    }

    @Override // p000.C8405x1, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // p000.C8405x1, java.util.SortedSet, java.util.NavigableSet
    public final SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new C8210u1(this.f58150d, mo34834a().headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new C8210u1(this.f58150d, mo34834a().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new C8210u1(this.f58150d, mo34834a().tailMap(obj, z));
    }
}
