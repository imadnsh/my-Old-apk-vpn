package p000;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Vh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C1438Vh extends AbstractSet {

    /* renamed from: a */
    public final /* synthetic */ int f16438a;

    /* renamed from: b */
    public final /* synthetic */ Map f16439b;

    public /* synthetic */ C1438Vh(Map map, int i) {
        this.f16438a = i;
        this.f16439b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f16438a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C12254nW1) this.f16439b).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((C12419oW1) this.f16439b).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((C12583pW1) this.f16439b).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f16438a) {
            case 1:
                ((C12254nW1) this.f16439b).clear();
                break;
            case 2:
                ((C12419oW1) this.f16439b).clear();
                break;
            case 3:
                ((C12583pW1) this.f16439b).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f16438a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C12254nW1) this.f16439b).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((C12419oW1) this.f16439b).get(entry2.getKey());
                Object value2 = entry2.getValue();
                return obj3 == value2 || (obj3 != null && obj3.equals(value2));
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((C12583pW1) this.f16439b).get(entry3.getKey());
                Object value3 = entry3.getValue();
                return obj4 == value3 || (obj4 != null && obj4.equals(value3));
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f16438a) {
            case 0:
                return new C1636Yh((C1969bi) this.f16439b);
            case 1:
                return new C13398uW1((C12254nW1) this.f16439b, 0);
            case 2:
                return new C13398uW1((C12419oW1) this.f16439b, 1);
            default:
                return new C13398uW1((C12583pW1) this.f16439b, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f16438a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C12254nW1) this.f16439b).remove(entry.getKey());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((C12419oW1) this.f16439b).remove(entry2.getKey());
                return true;
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((C12583pW1) this.f16439b).remove(entry3.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f16438a) {
            case 0:
                return ((C1969bi) this.f16439b).f22544c;
            case 1:
                return ((C12254nW1) this.f16439b).size();
            case 2:
                return ((C12419oW1) this.f16439b).size();
            default:
                return ((C12583pW1) this.f16439b).size();
        }
    }
}
