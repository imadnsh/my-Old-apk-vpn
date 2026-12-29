package p000;

import com.ironsource.C3597R5;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import org.apache.commons.p027io.FileUtils;

/* renamed from: rs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12970rs0 implements Map, Serializable {

    /* renamed from: a */
    public transient C11407iG1 f56495a;

    /* renamed from: b */
    public transient C11570jG1 f56496b;

    /* renamed from: c */
    public transient C11733kG1 f56497c;

    /* renamed from: a */
    public static C12807qs0 m33975a() {
        return new C12807qs0(4);
    }

    /* renamed from: b */
    public static AbstractC12970rs0 m33976b(Map map) {
        if ((map instanceof AbstractC12970rs0) && !(map instanceof SortedMap)) {
            AbstractC12970rs0 abstractC12970rs0 = (AbstractC12970rs0) map;
            abstractC12970rs0.getClass();
            return abstractC12970rs0;
        }
        Set entrySet = map.entrySet();
        C12807qs0 c12807qs0 = new C12807qs0(entrySet instanceof Collection ? entrySet.size() : 4);
        c12807qs0.m33706c(entrySet);
        return c12807qs0.m33704a(true);
    }

    @Override // java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AbstractC13622vs0 entrySet() {
        C11407iG1 c11407iG1 = this.f56495a;
        if (c11407iG1 != null) {
            return c11407iG1;
        }
        C11896lG1 c11896lG1 = (C11896lG1) this;
        C11407iG1 c11407iG12 = new C11407iG1(c11896lG1, c11896lG1.f51450e, c11896lG1.f51451f);
        this.f56495a = c11407iG12;
        return c11407iG12;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final AbstractC13622vs0 keySet() {
        C11570jG1 c11570jG1 = this.f56496b;
        if (c11570jG1 != null) {
            return c11570jG1;
        }
        C11896lG1 c11896lG1 = (C11896lG1) this;
        C11570jG1 c11570jG12 = new C11570jG1(c11896lG1, new C11733kG1(c11896lG1.f51450e, 0, c11896lG1.f51451f));
        this.f56496b = c11570jG12;
        return c11570jG12;
    }

    @Override // java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC11011fs0 values() {
        C11733kG1 c11733kG1 = this.f56497c;
        if (c11733kG1 != null) {
            return c11733kG1;
        }
        C11896lG1 c11896lG1 = (C11896lG1) this;
        C11733kG1 c11733kG12 = new C11733kG1(c11896lG1.f51450e, 1, c11896lG1.f51451f);
        this.f56497c = c11733kG12;
        return c11733kG12;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC14007yB2.m36041r(obj, this);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC10075a61.m9155S(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C11896lG1) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i = ((C11896lG1) this).f51451f;
        Cg2.m1353y(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(i * 8, FileUtils.ONE_GB));
        sb.append('{');
        AbstractC13434uj2 it = ((C11407iG1) entrySet()).iterator();
        boolean z = true;
        while (true) {
            C11663js0 c11663js0 = (C11663js0) it;
            if (!c11663js0.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) c11663js0.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append(C3597R5.f29677U);
            sb.append(entry.getValue());
            z = false;
        }
    }
}
