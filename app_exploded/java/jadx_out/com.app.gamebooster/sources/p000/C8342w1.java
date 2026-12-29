package p000;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: w1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8342w1 extends C7998r1 implements SortedMap {

    /* renamed from: e */
    public SortedSet f59465e;

    /* renamed from: f */
    public final /* synthetic */ C10229b31 f59466f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8342w1(C10229b31 c10229b31, SortedMap sortedMap) {
        super(c10229b31, sortedMap);
        this.f59466f = c10229b31;
    }

    /* renamed from: b */
    public SortedSet mo34540b() {
        return new C8405x1(this.f59466f, mo34542d());
    }

    @Override // p000.C7998r1, java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f59465e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet mo34540b = mo34540b();
        this.f59465e = mo34540b;
        return mo34540b;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return mo34542d().comparator();
    }

    /* renamed from: d */
    public SortedMap mo34542d() {
        return (SortedMap) this.f55903c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return mo34542d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C8342w1(this.f59466f, mo34542d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return mo34542d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C8342w1(this.f59466f, mo34542d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C8342w1(this.f59466f, mo34542d().tailMap(obj));
    }
}
