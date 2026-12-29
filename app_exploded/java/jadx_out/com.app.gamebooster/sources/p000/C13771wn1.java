package p000;

import java.util.Iterator;
import java.util.Map;

/* renamed from: wn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13771wn1 extends AbstractC0531I1 {

    /* renamed from: a */
    public final /* synthetic */ int f59968a;

    /* renamed from: b */
    public final C12793qn1 f59969b;

    public /* synthetic */ C13771wn1(int i, C12793qn1 c12793qn1) {
        this.f59968a = i;
        this.f59969b = c12793qn1;
    }

    @Override // p000.AbstractC0531I1
    /* renamed from: a */
    public final int mo3213a() {
        switch (this.f59968a) {
            case 0:
                C12793qn1 c12793qn1 = this.f59969b;
                c12793qn1.getClass();
                return c12793qn1.f55775e;
            default:
                C12793qn1 c12793qn12 = this.f59969b;
                c12793qn12.getClass();
                return c12793qn12.f55775e;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f59968a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f59968a) {
            case 0:
                this.f59969b.clear();
                break;
            default:
                this.f59969b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f59968a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                Object key = entry.getKey();
                C12793qn1 c12793qn1 = this.f59969b;
                Object obj2 = c12793qn1.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c12793qn1.containsKey(entry.getKey());
            default:
                return this.f59969b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f59968a) {
            case 0:
                return new C13934xn1(this.f59969b);
            default:
                Ie2[] ie2Arr = new Ie2[8];
                for (int i = 0; i < 8; i++) {
                    ie2Arr[i] = new Je2(1);
                }
                return new C14096yn1(this.f59969b, ie2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f59968a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if ((entry != null ? entry : null) == null) {
                    return false;
                }
                return this.f59969b.remove(entry.getKey(), entry.getValue());
            default:
                C12793qn1 c12793qn1 = this.f59969b;
                if (!c12793qn1.containsKey(obj)) {
                    return false;
                }
                c12793qn1.remove(obj);
                return true;
        }
    }
}
