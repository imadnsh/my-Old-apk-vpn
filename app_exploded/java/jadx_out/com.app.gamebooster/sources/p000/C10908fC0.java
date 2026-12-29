package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

@GQ1(with = C11397iC0.class)
/* renamed from: fC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10908fC0 extends OB0 implements Map<String, OB0>, InterfaceC13687wE0 {
    public static final C10745eC0 Companion = new C10745eC0();

    /* renamed from: a */
    public final Map f44791a;

    public C10908fC0(Map map) {
        AbstractC10379bz0.m10865q(map, "content");
        this.f44791a = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 compute(String str, BiFunction<? super String, ? super OB0, ? extends OB0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 computeIfAbsent(String str, Function<? super String, ? extends OB0> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 computeIfPresent(String str, BiFunction<? super String, ? super OB0, ? extends OB0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        return this.f44791a.containsKey(str);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof OB0)) {
            return false;
        }
        OB0 ob0 = (OB0) obj;
        AbstractC10379bz0.m10865q(ob0, "value");
        return this.f44791a.containsValue(ob0);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, OB0>> entrySet() {
        return this.f44791a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC10379bz0.m10859k(this.f44791a, obj);
    }

    @Override // java.util.Map
    public final OB0 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        return (OB0) this.f44791a.get(str);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f44791a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f44791a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f44791a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 merge(String str, OB0 ob0, BiFunction<? super OB0, ? super OB0, ? extends OB0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 put(String str, OB0 ob0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends OB0> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 putIfAbsent(String str, OB0 ob0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final OB0 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ OB0 replace(String str, OB0 ob0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super OB0, ? extends OB0> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f44791a.size();
    }

    public final String toString() {
        return AbstractC8207tz.m34802X0(this.f44791a.entrySet(), ",", "{", "}", new SB0(1), 24);
    }

    @Override // java.util.Map
    public final Collection<OB0> values() {
        return this.f44791a.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, OB0 ob0, OB0 ob02) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
