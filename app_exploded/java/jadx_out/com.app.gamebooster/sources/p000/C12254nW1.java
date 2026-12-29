package p000;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: nW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12254nW1 extends AbstractMap {

    /* renamed from: g */
    public static final /* synthetic */ int f53277g = 0;

    /* renamed from: a */
    public final int f53278a;

    /* renamed from: b */
    public List f53279b = Collections.EMPTY_LIST;

    /* renamed from: c */
    public Map f53280c;

    /* renamed from: d */
    public boolean f53281d;

    /* renamed from: e */
    public volatile C1438Vh f53282e;

    /* renamed from: f */
    public Map f53283f;

    public C12254nW1(int i) {
        this.f53278a = i;
        Map map = Collections.EMPTY_MAP;
        this.f53280c = map;
        this.f53283f = map;
    }

    /* renamed from: a */
    public final int m32742a(Comparable comparable) {
        int i;
        int size = this.f53279b.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((C12909rW1) this.f53279b.get(i2)).f56188a);
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo(((C12909rW1) this.f53279b.get(i4)).f56188a);
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    /* renamed from: b */
    public final void m32743b() {
        if (this.f53281d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final Map.Entry m32744c(int i) {
        return (Map.Entry) this.f53279b.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m32743b();
        if (!this.f53279b.isEmpty()) {
            this.f53279b.clear();
        }
        if (this.f53280c.isEmpty()) {
            return;
        }
        this.f53280c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m32742a(comparable) >= 0 || this.f53280c.containsKey(comparable);
    }

    /* renamed from: d */
    public final Iterable m32745d() {
        return this.f53280c.isEmpty() ? AbstractC13019s81.f56726h : this.f53280c.entrySet();
    }

    /* renamed from: e */
    public final SortedMap m32746e() {
        m32743b();
        if (this.f53280c.isEmpty() && !(this.f53280c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f53280c = treeMap;
            this.f53283f = treeMap.descendingMap();
        }
        return (SortedMap) this.f53280c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f53282e == null) {
            this.f53282e = new C1438Vh(this, 1);
        }
        return this.f53282e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12254nW1)) {
            return super.equals(obj);
        }
        C12254nW1 c12254nW1 = (C12254nW1) obj;
        int size = size();
        if (size == c12254nW1.size()) {
            int size2 = this.f53279b.size();
            if (size2 != c12254nW1.f53279b.size()) {
                return ((AbstractSet) entrySet()).equals(c12254nW1.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (m32744c(i).equals(c12254nW1.m32744c(i))) {
                }
            }
            if (size2 != size) {
                return this.f53280c.equals(c12254nW1.f53280c);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m32743b();
        int m32742a = m32742a(comparable);
        if (m32742a >= 0) {
            return ((C12909rW1) this.f53279b.get(m32742a)).setValue(obj);
        }
        m32743b();
        boolean isEmpty = this.f53279b.isEmpty();
        int i = this.f53278a;
        if (isEmpty && !(this.f53279b instanceof ArrayList)) {
            this.f53279b = new ArrayList(i);
        }
        int i2 = -(m32742a + 1);
        if (i2 >= i) {
            return m32746e().put(comparable, obj);
        }
        if (this.f53279b.size() == i) {
            C12909rW1 c12909rW1 = (C12909rW1) this.f53279b.remove(i - 1);
            m32746e().put(c12909rW1.f56188a, c12909rW1.f56189b);
        }
        this.f53279b.add(i2, new C12909rW1(this, comparable, obj));
        return null;
    }

    /* renamed from: g */
    public final Object m32748g(int i) {
        m32743b();
        Object obj = ((C12909rW1) this.f53279b.remove(i)).f56189b;
        if (!this.f53280c.isEmpty()) {
            Iterator it = m32746e().entrySet().iterator();
            List list = this.f53279b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C12909rW1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int m32742a = m32742a(comparable);
        return m32742a >= 0 ? ((C12909rW1) this.f53279b.get(m32742a)).f56189b : this.f53280c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f53279b.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((C12909rW1) this.f53279b.get(i2)).hashCode();
        }
        return this.f53280c.size() > 0 ? this.f53280c.hashCode() + i : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m32743b();
        Comparable comparable = (Comparable) obj;
        int m32742a = m32742a(comparable);
        if (m32742a >= 0) {
            return m32748g(m32742a);
        }
        if (this.f53280c.isEmpty()) {
            return null;
        }
        return this.f53280c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f53280c.size() + this.f53279b.size();
    }
}
