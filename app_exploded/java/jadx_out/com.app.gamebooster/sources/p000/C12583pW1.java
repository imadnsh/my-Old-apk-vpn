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

/* renamed from: pW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12583pW1 extends AbstractMap {

    /* renamed from: f */
    public static final /* synthetic */ int f54859f = 0;

    /* renamed from: a */
    public List f54860a;

    /* renamed from: b */
    public Map f54861b;

    /* renamed from: c */
    public boolean f54862c;

    /* renamed from: d */
    public volatile C1438Vh f54863d;

    /* renamed from: e */
    public Map f54864e;

    /* renamed from: f */
    public static C12583pW1 m33248f() {
        C12583pW1 c12583pW1 = new C12583pW1();
        c12583pW1.f54860a = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        c12583pW1.f54861b = map;
        c12583pW1.f54864e = map;
        return c12583pW1;
    }

    /* renamed from: a */
    public final int m33249a(Comparable comparable) {
        int i;
        int size = this.f54860a.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((C13235tW1) this.f54860a.get(i2)).f57793a);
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
            int compareTo2 = comparable.compareTo(((C13235tW1) this.f54860a.get(i4)).f57793a);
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
    public final void m33250b() {
        if (this.f54862c) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final Map.Entry m33251c(int i) {
        return (Map.Entry) this.f54860a.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m33250b();
        if (!this.f54860a.isEmpty()) {
            this.f54860a.clear();
        }
        if (this.f54861b.isEmpty()) {
            return;
        }
        this.f54861b.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m33249a(comparable) >= 0 || this.f54861b.containsKey(comparable);
    }

    /* renamed from: d */
    public final Set m33252d() {
        return this.f54861b.isEmpty() ? Collections.EMPTY_SET : this.f54861b.entrySet();
    }

    /* renamed from: e */
    public final SortedMap m33253e() {
        m33250b();
        if (this.f54861b.isEmpty() && !(this.f54861b instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f54861b = treeMap;
            this.f54864e = treeMap.descendingMap();
        }
        return (SortedMap) this.f54861b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f54863d == null) {
            this.f54863d = new C1438Vh(this, 3);
        }
        return this.f54863d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12583pW1)) {
            return super.equals(obj);
        }
        C12583pW1 c12583pW1 = (C12583pW1) obj;
        int size = size();
        if (size == c12583pW1.size()) {
            int size2 = this.f54860a.size();
            if (size2 != c12583pW1.f54860a.size()) {
                return ((AbstractSet) entrySet()).equals(c12583pW1.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (m33251c(i).equals(c12583pW1.m33251c(i))) {
                }
            }
            if (size2 != size) {
                return this.f54861b.equals(c12583pW1.f54861b);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m33250b();
        int m33249a = m33249a(comparable);
        if (m33249a >= 0) {
            return ((C13235tW1) this.f54860a.get(m33249a)).setValue(obj);
        }
        m33250b();
        if (this.f54860a.isEmpty() && !(this.f54860a instanceof ArrayList)) {
            this.f54860a = new ArrayList(16);
        }
        int i = -(m33249a + 1);
        if (i >= 16) {
            return m33253e().put(comparable, obj);
        }
        if (this.f54860a.size() == 16) {
            C13235tW1 c13235tW1 = (C13235tW1) this.f54860a.remove(15);
            m33253e().put(c13235tW1.f57793a, c13235tW1.f57794b);
        }
        this.f54860a.add(i, new C13235tW1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int m33249a = m33249a(comparable);
        return m33249a >= 0 ? ((C13235tW1) this.f54860a.get(m33249a)).f57794b : this.f54861b.get(comparable);
    }

    /* renamed from: h */
    public final Object m33255h(int i) {
        m33250b();
        Object obj = ((C13235tW1) this.f54860a.remove(i)).f57794b;
        if (!this.f54861b.isEmpty()) {
            Iterator it = m33253e().entrySet().iterator();
            List list = this.f54860a;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C13235tW1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f54860a.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((C13235tW1) this.f54860a.get(i2)).hashCode();
        }
        return this.f54861b.size() > 0 ? this.f54861b.hashCode() + i : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m33250b();
        Comparable comparable = (Comparable) obj;
        int m33249a = m33249a(comparable);
        if (m33249a >= 0) {
            return m33255h(m33249a);
        }
        if (this.f54861b.isEmpty()) {
            return null;
        }
        return this.f54861b.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f54861b.size() + this.f54860a.size();
    }
}
