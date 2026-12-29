package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: AO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0026AO extends Y51 implements Map {

    /* renamed from: k */
    public final Map f209k;

    public C0026AO(Map map) {
        super(14);
        this.f209k = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f209k.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f209k.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((C11431iS1) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return AbstractC10075a61.m9138G(this.f209k.entrySet(), new C8566zO(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && AbstractC14007yB2.m36041r(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f209k.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC10075a61.m9155S(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f209k;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return AbstractC10075a61.m9138G(this.f209k.keySet(), new C8566zO(1));
    }

    @Override // p000.Y51
    /* renamed from: o */
    public final Object mo170o() {
        return this.f209k;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f209k.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f209k.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f209k.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f209k;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f209k.values();
    }
}
