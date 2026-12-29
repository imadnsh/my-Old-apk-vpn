package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* renamed from: bW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10296bW0 implements Map, InterfaceC13687wE0 {

    /* renamed from: a */
    public final O31 f21831a;

    /* renamed from: b */
    public C12834r10 f21832b;

    /* renamed from: c */
    public C12834r10 f21833c;

    /* renamed from: d */
    public C10064a22 f21834d;

    public C10296bW0(O31 o31) {
        AbstractC10379bz0.m10865q(o31, "parent");
        this.f21831a = o31;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f21831a.m5131c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f21831a.m5132d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C12834r10 c12834r10 = this.f21832b;
        if (c12834r10 != null) {
            return c12834r10;
        }
        C12834r10 c12834r102 = new C12834r10(this.f21831a, 0);
        this.f21832b = c12834r102;
        return c12834r102;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10296bW0.class != obj.getClass()) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f21831a, ((C10296bW0) obj).f21831a);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f21831a.m5135g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f21831a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f21831a.m5137i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        C12834r10 c12834r10 = this.f21833c;
        if (c12834r10 != null) {
            return c12834r10;
        }
        C12834r10 c12834r102 = new C12834r10(this.f21831a, 1);
        this.f21833c = c12834r102;
        return c12834r102;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f21831a.f10622e;
    }

    public final String toString() {
        return this.f21831a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C10064a22 c10064a22 = this.f21834d;
        if (c10064a22 != null) {
            return c10064a22;
        }
        C10064a22 c10064a222 = new C10064a22(this.f21831a);
        this.f21834d = c10064a222;
        return c10064a222;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
