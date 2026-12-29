package p000;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: EA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0274EA extends AbstractSet {

    /* renamed from: a */
    public final /* synthetic */ int f3169a;

    /* renamed from: b */
    public final /* synthetic */ C0403GA f3170b;

    public /* synthetic */ C0274EA(C0403GA c0403ga, int i) {
        this.f3169a = i;
        this.f3170b = c0403ga;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f3169a) {
            case 0:
                this.f3170b.clear();
                break;
            default:
                this.f3170b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f3169a) {
            case 0:
                C0403GA c0403ga = this.f3170b;
                Map m2495b = c0403ga.m2495b();
                if (m2495b != null) {
                    return m2495b.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int m2497d = c0403ga.m2497d(entry.getKey());
                    if (m2497d != -1 && AbstractC0492HP.m3139w(c0403ga.m2503j()[m2497d], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f3170b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f3169a) {
            case 0:
                C0403GA c0403ga = this.f3170b;
                Map m2495b = c0403ga.m2495b();
                return m2495b != null ? m2495b.entrySet().iterator() : new C0210DA(c0403ga, 1);
            default:
                C0403GA c0403ga2 = this.f3170b;
                Map m2495b2 = c0403ga2.m2495b();
                return m2495b2 != null ? m2495b2.keySet().iterator() : new C0210DA(c0403ga2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f3169a) {
            case 0:
                C0403GA c0403ga = this.f3170b;
                Map m2495b = c0403ga.m2495b();
                if (m2495b != null) {
                    return m2495b.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c0403ga.m2499f()) {
                        int m2496c = c0403ga.m2496c();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c0403ga.f4803a;
                        Objects.requireNonNull(obj2);
                        int m29071k0 = AbstractC6490eM.m29071k0(key, value, m2496c, obj2, c0403ga.m2501h(), c0403ga.m2502i(), c0403ga.m2503j());
                        if (m29071k0 != -1) {
                            c0403ga.m2498e(m29071k0, m2496c);
                            c0403ga.f4808f--;
                            c0403ga.f4807e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C0403GA c0403ga2 = this.f3170b;
                Map m2495b2 = c0403ga2.m2495b();
                return m2495b2 != null ? m2495b2.keySet().remove(obj) : c0403ga2.m2500g(obj) != C0403GA.f4802j;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f3169a) {
        }
        return this.f3170b.size();
    }
}
