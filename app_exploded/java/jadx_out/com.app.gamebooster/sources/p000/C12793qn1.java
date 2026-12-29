package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: qn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12793qn1 extends AbstractMap implements Map, BE0 {

    /* renamed from: a */
    public C10381bz2 f55771a = new C10381bz2(28);

    /* renamed from: b */
    public He2 f55772b;

    /* renamed from: c */
    public Object f55773c;

    /* renamed from: d */
    public int f55774d;

    /* renamed from: e */
    public int f55775e;

    /* renamed from: f */
    public C12956rn1 f55776f;

    public C12793qn1(C12956rn1 c12956rn1) {
        this.f55772b = c12956rn1.f58001a;
        this.f55775e = c12956rn1.f58002b;
        this.f55776f = c12956rn1;
    }

    /* renamed from: a */
    public final C12956rn1 m33683a() {
        He2 he2 = this.f55772b;
        C12956rn1 c12956rn1 = this.f55776f;
        if (he2 != c12956rn1.f58001a) {
            this.f55771a = new C10381bz2(28);
            c12956rn1 = new C12956rn1(this.f55772b, this.f55775e);
        }
        this.f55776f = c12956rn1;
        return c12956rn1;
    }

    /* renamed from: b */
    public final boolean m33684b(Object obj) {
        return this.f55772b.m3251d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* renamed from: c */
    public final Object m33685c(Object obj) {
        return this.f55772b.m3254g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f55772b = He2.f5921e;
        m33687e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC10695dv1) {
            return m33684b((AbstractC10695dv1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof El2) {
            return super.containsValue((El2) obj);
        }
        return false;
    }

    /* renamed from: d */
    public final Object m33686d(Object obj) {
        this.f55773c = null;
        He2 m3260n = this.f55772b.m3260n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (m3260n == null) {
            m3260n = He2.f5921e;
        }
        this.f55772b = m3260n;
        return this.f55773c;
    }

    /* renamed from: e */
    public final void m33687e(int i) {
        this.f55775e = i;
        this.f55774d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C13771wn1(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC10695dv1) {
            return (El2) m33685c((AbstractC10695dv1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC10695dv1) ? obj2 : (El2) super.getOrDefault((AbstractC10695dv1) obj, (El2) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C13771wn1(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f55773c = null;
        this.f55772b = this.f55772b.m3258l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f55773c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [tn1] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C12956rn1 c12956rn1 = null;
        C12956rn1 c12956rn12 = map instanceof C13282tn1 ? (C13282tn1) map : null;
        if (c12956rn12 == null) {
            C12793qn1 c12793qn1 = map instanceof C12793qn1 ? (C12793qn1) map : null;
            if (c12793qn1 != null) {
                c12956rn1 = c12793qn1.m33683a();
            }
        } else {
            c12956rn1 = c12956rn12;
        }
        if (c12956rn1 == null) {
            super.putAll(map);
            return;
        }
        C1952bR c1952bR = new C1952bR();
        c1952bR.f21791a = 0;
        int i = this.f55775e;
        He2 he2 = this.f55772b;
        He2 he22 = c12956rn1.f58001a;
        AbstractC10379bz0.m10863o(he22, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f55772b = he2.m3259m(he22, 0, c1952bR, this);
        int i2 = (c12956rn1.f58002b + i) - c1952bR.f21791a;
        if (i != i2) {
            m33687e(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.f55775e;
        He2 m3261o = this.f55772b.m3261o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (m3261o == null) {
            m3261o = He2.f5921e;
        }
        this.f55772b = m3261o;
        return i != this.f55775e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f55775e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new IV0(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC10695dv1) {
            return (El2) m33686d((AbstractC10695dv1) obj);
        }
        return null;
    }
}
