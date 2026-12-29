package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: o1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7778o1 implements Iterator {

    /* renamed from: a */
    public final Iterator f53699a;

    /* renamed from: b */
    public Object f53700b = null;

    /* renamed from: c */
    public Collection f53701c = null;

    /* renamed from: d */
    public Iterator f53702d = EnumC8704Az0.f728a;

    /* renamed from: e */
    public final /* synthetic */ C10229b31 f53703e;

    public C7778o1(C10229b31 c10229b31) {
        this.f53703e = c10229b31;
        this.f53699a = c10229b31.f21640d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53699a.hasNext() || this.f53702d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f53702d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f53699a.next();
            this.f53700b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f53701c = collection;
            this.f53702d = collection.iterator();
        }
        return this.f53702d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f53702d.remove();
        Collection collection = this.f53701c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f53699a.remove();
        }
        C10229b31 c10229b31 = this.f53703e;
        c10229b31.f21641e--;
    }
}
