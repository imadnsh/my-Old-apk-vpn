package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: Yh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1636Yh implements Iterator, Map.Entry {

    /* renamed from: a */
    public int f18767a;

    /* renamed from: b */
    public int f18768b = -1;

    /* renamed from: c */
    public boolean f18769c;

    /* renamed from: d */
    public final /* synthetic */ C1969bi f18770d;

    public C1636Yh(C1969bi c1969bi) {
        this.f18770d = c1969bi;
        this.f18767a = c1969bi.f22544c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f18769c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.f18768b;
        C1969bi c1969bi = this.f18770d;
        return AbstractC10379bz0.m10859k(key, c1969bi.m11054f(i)) && AbstractC10379bz0.m10859k(entry.getValue(), c1969bi.m11055j(this.f18768b));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f18769c) {
            return this.f18770d.m11054f(this.f18768b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f18769c) {
            return this.f18770d.m11055j(this.f18768b);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18768b < this.f18767a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f18769c) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.f18768b;
        C1969bi c1969bi = this.f18770d;
        Object m11054f = c1969bi.m11054f(i);
        Object m11055j = c1969bi.m11055j(this.f18768b);
        return (m11054f == null ? 0 : m11054f.hashCode()) ^ (m11055j != null ? m11055j.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f18768b++;
        this.f18769c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f18769c) {
            throw new IllegalStateException();
        }
        this.f18770d.mo7767h(this.f18768b);
        this.f18768b--;
        this.f18767a--;
        this.f18769c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f18769c) {
            return this.f18770d.mo7768i(this.f18768b, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
