package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: un1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13445un1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final Ie2[] f58652a;

    /* renamed from: b */
    public int f58653b;

    /* renamed from: c */
    public boolean f58654c = true;

    public AbstractC13445un1(He2 he2, Ie2[] ie2Arr) {
        this.f58652a = ie2Arr;
        ie2Arr[0].m3620a(he2.f5925d, Integer.bitCount(he2.f5922a) * 2, 0);
        this.f58653b = 0;
        m34989a();
    }

    /* renamed from: a */
    public final void m34989a() {
        int i = this.f58653b;
        Ie2[] ie2Arr = this.f58652a;
        Ie2 ie2 = ie2Arr[i];
        if (ie2.f6515c < ie2.f6514b) {
            return;
        }
        while (-1 < i) {
            int m34990b = m34990b(i);
            if (m34990b == -1) {
                Ie2 ie22 = ie2Arr[i];
                int i2 = ie22.f6515c;
                Object[] objArr = ie22.f6513a;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    ie22.f6515c = i2 + 1;
                    m34990b = m34990b(i);
                }
            }
            if (m34990b != -1) {
                this.f58653b = m34990b;
                return;
            }
            if (i > 0) {
                Ie2 ie23 = ie2Arr[i - 1];
                int i3 = ie23.f6515c;
                int length2 = ie23.f6513a.length;
                ie23.f6515c = i3 + 1;
            }
            ie2Arr[i].m3620a(He2.f5921e.f5925d, 0, 0);
            i--;
        }
        this.f58654c = false;
    }

    /* renamed from: b */
    public final int m34990b(int i) {
        Ie2[] ie2Arr = this.f58652a;
        Ie2 ie2 = ie2Arr[i];
        int i2 = ie2.f6515c;
        if (i2 < ie2.f6514b) {
            return i;
        }
        Object[] objArr = ie2.f6513a;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        He2 he2 = (He2) obj;
        if (i == 6) {
            Ie2 ie22 = ie2Arr[i + 1];
            Object[] objArr2 = he2.f5925d;
            ie22.m3620a(objArr2, objArr2.length, 0);
        } else {
            ie2Arr[i + 1].m3620a(he2.f5925d, Integer.bitCount(he2.f5922a) * 2, 0);
        }
        return m34990b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58654c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f58654c) {
            throw new NoSuchElementException();
        }
        Object next = this.f58652a[this.f58653b].next();
        m34989a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
