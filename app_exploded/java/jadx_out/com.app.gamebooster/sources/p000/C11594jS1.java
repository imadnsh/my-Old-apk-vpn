package p000;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* renamed from: jS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11594jS1 extends C11431iS1 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f47120a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f47120a.iterator();
        it.getClass();
        InterfaceC9551Qq1 interfaceC9551Qq1 = this.f47121b;
        interfaceC9551Qq1.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC9551Qq1.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new C11594jS1(((SortedSet) this.f47120a).headSet(obj), this.f47121b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f47120a;
        while (true) {
            Object last = sortedSet.last();
            if (this.f47121b.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new C11594jS1(((SortedSet) this.f47120a).subSet(obj, obj2), this.f47121b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new C11594jS1(((SortedSet) this.f47120a).tailSet(obj), this.f47121b);
    }
}
