package p000;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: wW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13724wW1 implements Iterator {

    /* renamed from: a */
    public boolean f59764a;

    /* renamed from: b */
    public final int f59765b;

    /* renamed from: c */
    public final /* synthetic */ C13887xW1 f59766c;

    public C13724wW1(C13887xW1 c13887xW1) {
        int i;
        this.f59766c = c13887xW1;
        i = ((AbstractList) c13887xW1).modCount;
        this.f59765b = i;
    }

    /* renamed from: a */
    public final void m35400a() {
        int i;
        int i2;
        C13887xW1 c13887xW1 = this.f59766c;
        i = ((AbstractList) c13887xW1).modCount;
        int i3 = this.f59765b;
        if (i == i3) {
            return;
        }
        StringBuilder sb = new StringBuilder("ModCount: ");
        i2 = ((AbstractList) c13887xW1).modCount;
        sb.append(i2);
        sb.append("; expected: ");
        sb.append(i3);
        throw new ConcurrentModificationException(sb.toString());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f59764a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f59764a) {
            throw new NoSuchElementException();
        }
        this.f59764a = true;
        m35400a();
        return this.f59766c.f60422b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        m35400a();
        this.f59766c.clear();
    }
}
