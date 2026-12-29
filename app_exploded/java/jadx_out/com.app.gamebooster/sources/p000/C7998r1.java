package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: r1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7998r1 extends AbstractMap {

    /* renamed from: a */
    public transient C7863p1 f55901a;

    /* renamed from: b */
    public transient C0329F1 f55902b;

    /* renamed from: c */
    public final transient Map f55903c;

    /* renamed from: d */
    public final /* synthetic */ C10229b31 f55904d;

    public C7998r1(C10229b31 c10229b31, Map map) {
        this.f55904d = c10229b31;
        this.f55903c = map;
    }

    /* renamed from: a */
    public final C11174gs0 m33746a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z = list instanceof RandomAccess;
        C10229b31 c10229b31 = this.f55904d;
        return new C11174gs0(key, z ? new C8275v1(c10229b31, key, list, null) : new C8542z1(c10229b31, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        C10229b31 c10229b31 = this.f55904d;
        if (this.f55903c == c10229b31.f21640d) {
            c10229b31.m10539b();
            return;
        }
        C7932q1 c7932q1 = new C7932q1(this);
        while (c7932q1.hasNext()) {
            c7932q1.next();
            c7932q1.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f55903c;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C7863p1 c7863p1 = this.f55901a;
        if (c7863p1 != null) {
            return c7863p1;
        }
        C7863p1 c7863p12 = new C7863p1(this);
        this.f55901a = c7863p12;
        return c7863p12;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f55903c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f55903c;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        C10229b31 c10229b31 = this.f55904d;
        return z ? new C8275v1(c10229b31, obj, list, null) : new C8542z1(c10229b31, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f55903c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        C10229b31 c10229b31 = this.f55904d;
        Set set = c10229b31.f4728a;
        if (set != null) {
            return set;
        }
        Map map = c10229b31.f21640d;
        Set c8210u1 = map instanceof NavigableMap ? new C8210u1(c10229b31, (NavigableMap) map) : map instanceof SortedMap ? new C8405x1(c10229b31, (SortedMap) map) : new C8075s1(c10229b31, map);
        c10229b31.f4728a = c8210u1;
        return c8210u1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f55903c.remove(obj);
        if (collection == null) {
            return null;
        }
        C10229b31 c10229b31 = this.f55904d;
        Collection m10540c = c10229b31.m10540c();
        m10540c.addAll(collection);
        c10229b31.f21641e -= collection.size();
        collection.clear();
        return m10540c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f55903c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f55903c.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0329F1 c0329f1 = this.f55902b;
        if (c0329f1 != null) {
            return c0329f1;
        }
        C0329F1 c0329f12 = new C0329F1(this);
        this.f55902b = c0329f12;
        return c0329f12;
    }
}
