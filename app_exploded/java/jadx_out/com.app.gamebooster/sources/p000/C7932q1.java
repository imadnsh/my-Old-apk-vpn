package p000;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7932q1 implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ int f55250a = 0;

    /* renamed from: b */
    public final Iterator f55251b;

    /* renamed from: c */
    public Object f55252c;

    /* renamed from: d */
    public final /* synthetic */ Object f55253d;

    public C7932q1(C8542z1 c8542z1) {
        this.f55253d = c8542z1;
        Collection collection = c8542z1.f61592b;
        this.f55252c = collection;
        this.f55251b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: a */
    public void m33466a() {
        C8542z1 c8542z1 = (C8542z1) this.f55253d;
        c8542z1.m36266b();
        if (c8542z1.f61592b != ((Collection) this.f55252c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f55250a) {
            case 0:
                break;
            case 1:
                break;
            default:
                m33466a();
                break;
        }
        return this.f55251b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f55250a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f55251b.next();
                this.f55252c = (Collection) entry.getValue();
                return ((C7998r1) this.f55253d).m33746a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f55251b.next();
                this.f55252c = entry2;
                return entry2.getKey();
            default:
                m33466a();
                return this.f55251b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f55250a) {
            case 0:
                Cg2.m1291D(((Collection) this.f55252c) != null, "no calls to next() since the last call to remove()");
                this.f55251b.remove();
                ((C7998r1) this.f55253d).f55904d.f21641e -= ((Collection) this.f55252c).size();
                ((Collection) this.f55252c).clear();
                this.f55252c = null;
                break;
            case 1:
                Cg2.m1291D(((Map.Entry) this.f55252c) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.f55252c).getValue();
                this.f55251b.remove();
                ((C8075s1) this.f55253d).f56624b.f21641e -= collection.size();
                collection.clear();
                this.f55252c = null;
                break;
            default:
                this.f55251b.remove();
                C8542z1 c8542z1 = (C8542z1) this.f55253d;
                C10229b31 c10229b31 = c8542z1.f61595e;
                c10229b31.f21641e--;
                c8542z1.m36267d();
                break;
        }
    }

    public C7932q1(C8542z1 c8542z1, ListIterator listIterator) {
        this.f55253d = c8542z1;
        this.f55252c = c8542z1.f61592b;
        this.f55251b = listIterator;
    }

    public C7932q1(C8075s1 c8075s1, Iterator it) {
        this.f55253d = c8075s1;
        this.f55251b = it;
    }

    public C7932q1(C7998r1 c7998r1) {
        this.f55253d = c7998r1;
        this.f55251b = c7998r1.f55903c.entrySet().iterator();
    }
}
