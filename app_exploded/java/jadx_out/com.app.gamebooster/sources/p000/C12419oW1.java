package p000;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: oW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12419oW1 extends AbstractMap {

    /* renamed from: f */
    public static final /* synthetic */ int f54036f = 0;

    /* renamed from: a */
    public final int f54037a;

    /* renamed from: b */
    public List f54038b = Collections.EMPTY_LIST;

    /* renamed from: c */
    public Map f54039c = Collections.EMPTY_MAP;

    /* renamed from: d */
    public boolean f54040d;

    /* renamed from: e */
    public volatile C1438Vh f54041e;

    public C12419oW1(int i) {
        this.f54037a = i;
    }

    /* renamed from: a */
    public final int m33008a(Comparable comparable) {
        int i;
        int size = this.f54038b.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo(((C13072sW1) this.f54038b.get(i2)).f57043a);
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
            int compareTo2 = comparable.compareTo(((C13072sW1) this.f54038b.get(i4)).f57043a);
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
    public final void m33009b() {
        if (this.f54040d) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: c */
    public final Iterable m33010c() {
        return this.f54039c.isEmpty() ? AbstractC10075a61.f19814f : this.f54039c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m33009b();
        if (!this.f54038b.isEmpty()) {
            this.f54038b.clear();
        }
        if (this.f54039c.isEmpty()) {
            return;
        }
        this.f54039c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m33008a(comparable) >= 0 || this.f54039c.containsKey(comparable);
    }

    /* renamed from: d */
    public final SortedMap m33011d() {
        m33009b();
        if (this.f54039c.isEmpty() && !(this.f54039c instanceof TreeMap)) {
            this.f54039c = new TreeMap();
        }
        return (SortedMap) this.f54039c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m33009b();
        int m33008a = m33008a(comparable);
        if (m33008a >= 0) {
            return ((C13072sW1) this.f54038b.get(m33008a)).setValue(obj);
        }
        m33009b();
        boolean isEmpty = this.f54038b.isEmpty();
        int i = this.f54037a;
        if (isEmpty && !(this.f54038b instanceof ArrayList)) {
            this.f54038b = new ArrayList(i);
        }
        int i2 = -(m33008a + 1);
        if (i2 >= i) {
            return m33011d().put(comparable, obj);
        }
        if (this.f54038b.size() == i) {
            C13072sW1 c13072sW1 = (C13072sW1) this.f54038b.remove(i - 1);
            m33011d().put(c13072sW1.f57043a, c13072sW1.f57044b);
        }
        this.f54038b.add(i2, new C13072sW1(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f54041e == null) {
            this.f54041e = new C1438Vh(this, 2);
        }
        return this.f54041e;
    }

    /* renamed from: f */
    public final Object m33013f(int i) {
        m33009b();
        Object obj = ((C13072sW1) this.f54038b.remove(i)).f57044b;
        if (!this.f54039c.isEmpty()) {
            Iterator it = m33011d().entrySet().iterator();
            List list = this.f54038b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C13072sW1(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int m33008a = m33008a(comparable);
        return m33008a >= 0 ? ((C13072sW1) this.f54038b.get(m33008a)).f57044b : this.f54039c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m33009b();
        Comparable comparable = (Comparable) obj;
        int m33008a = m33008a(comparable);
        if (m33008a >= 0) {
            return m33013f(m33008a);
        }
        if (this.f54039c.isEmpty()) {
            return null;
        }
        return this.f54039c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f54039c.size() + this.f54038b.size();
    }
}
