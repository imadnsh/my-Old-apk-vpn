package p000;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8405x1 extends C8075s1 implements SortedSet {

    /* renamed from: c */
    public final /* synthetic */ C10229b31 f60065c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8405x1(C10229b31 c10229b31, SortedMap sortedMap) {
        super(c10229b31, sortedMap);
        this.f60065c = c10229b31;
    }

    /* renamed from: a */
    public SortedMap mo34834a() {
        return (SortedMap) this.f56623a;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return mo34834a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return mo34834a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C8405x1(this.f60065c, mo34834a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return mo34834a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C8405x1(this.f60065c, mo34834a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C8405x1(this.f60065c, mo34834a().tailMap(obj));
    }
}
