package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HV0 extends AbstractC0531I1 {

    /* renamed from: a */
    public final /* synthetic */ int f5809a;

    /* renamed from: b */
    public final GV0 f5810b;

    public /* synthetic */ HV0(GV0 gv0, int i) {
        this.f5809a = i;
        this.f5810b = gv0;
    }

    @Override // p000.AbstractC0531I1
    /* renamed from: a */
    public final int mo3213a() {
        switch (this.f5809a) {
        }
        return this.f5810b.f5037i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f5809a) {
            case 0:
                AbstractC10379bz0.m10865q((Map.Entry) obj, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.f5809a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                AbstractC10379bz0.m10865q(collection, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f5809a) {
            case 0:
                this.f5810b.clear();
                break;
            default:
                this.f5810b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f5809a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "element");
                return this.f5810b.m2643f(entry);
            default:
                return this.f5810b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.f5809a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                return this.f5810b.m2642e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f5809a) {
        }
        return this.f5810b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f5809a) {
            case 0:
                GV0 gv0 = this.f5810b;
                gv0.getClass();
                return new DV0(gv0, 0);
            default:
                GV0 gv02 = this.f5810b;
                gv02.getClass();
                return new DV0(gv02, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f5809a) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    AbstractC10379bz0.m10865q(entry, "element");
                    GV0 gv0 = this.f5810b;
                    gv0.getClass();
                    gv0.m2640c();
                    int m2645i = gv0.m2645i(entry.getKey());
                    if (m2645i >= 0) {
                        Object[] objArr = gv0.f5030b;
                        AbstractC10379bz0.m10862n(objArr);
                        if (AbstractC10379bz0.m10859k(objArr[m2645i], entry.getValue())) {
                            gv0.m2649n(m2645i);
                            break;
                        }
                    }
                }
                break;
            default:
                GV0 gv02 = this.f5810b;
                gv02.m2640c();
                int m2645i2 = gv02.m2645i(obj);
                if (m2645i2 >= 0) {
                    gv02.m2649n(m2645i2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.f5809a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f5810b.m2640c();
                break;
            default:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f5810b.m2640c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.f5809a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f5810b.m2640c();
                break;
            default:
                AbstractC10379bz0.m10865q(collection, "elements");
                this.f5810b.m2640c();
                break;
        }
        return super.retainAll(collection);
    }
}
