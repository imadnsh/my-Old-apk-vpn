package p000;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: vn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C13608vn1 extends AbstractC13445un1 {

    /* renamed from: d */
    public final C12793qn1 f59339d;

    /* renamed from: e */
    public Object f59340e;

    /* renamed from: f */
    public boolean f59341f;

    /* renamed from: g */
    public int f59342g;

    public C13608vn1(C12793qn1 c12793qn1, Ie2[] ie2Arr) {
        super(c12793qn1.f55772b, ie2Arr);
        this.f59339d = c12793qn1;
        this.f59342g = c12793qn1.f55774d;
    }

    /* renamed from: c */
    public final void m35220c(int i, He2 he2, Object obj, int i2) {
        int i3 = i2 * 5;
        Ie2[] ie2Arr = this.f58652a;
        if (i3 <= 30) {
            int m5954H = 1 << QF0.m5954H(i, i3);
            if (he2.m3255h(m5954H)) {
                ie2Arr[i2].m3620a(he2.f5925d, Integer.bitCount(he2.f5922a) * 2, he2.m3253f(m5954H));
                this.f58653b = i2;
                return;
            } else {
                int m3266t = he2.m3266t(m5954H);
                He2 m3265s = he2.m3265s(m3266t);
                ie2Arr[i2].m3620a(he2.f5925d, Integer.bitCount(he2.f5922a) * 2, m3266t);
                m35220c(i, m3265s, obj, i2 + 1);
                return;
            }
        }
        Ie2 ie2 = ie2Arr[i2];
        Object[] objArr = he2.f5925d;
        ie2.m3620a(objArr, objArr.length, 0);
        while (true) {
            Ie2 ie22 = ie2Arr[i2];
            if (AbstractC10379bz0.m10859k(ie22.f6513a[ie22.f6515c], obj)) {
                this.f58653b = i2;
                return;
            } else {
                ie2Arr[i2].f6515c += 2;
            }
        }
    }

    @Override // p000.AbstractC13445un1, java.util.Iterator
    public final Object next() {
        if (this.f59339d.f55774d != this.f59342g) {
            throw new ConcurrentModificationException();
        }
        if (!this.f58654c) {
            throw new NoSuchElementException();
        }
        Ie2 ie2 = this.f58652a[this.f58653b];
        this.f59340e = ie2.f6513a[ie2.f6515c];
        this.f59341f = true;
        return super.next();
    }

    @Override // p000.AbstractC13445un1, java.util.Iterator
    public final void remove() {
        if (!this.f59341f) {
            throw new IllegalStateException();
        }
        boolean z = this.f58654c;
        C12793qn1 c12793qn1 = this.f59339d;
        if (!z) {
            Cg2.m1334m(c12793qn1).remove(this.f59340e);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            Ie2 ie2 = this.f58652a[this.f58653b];
            Object obj = ie2.f6513a[ie2.f6515c];
            Cg2.m1334m(c12793qn1).remove(this.f59340e);
            m35220c(obj != null ? obj.hashCode() : 0, c12793qn1.f55772b, obj, 0);
        }
        this.f59340e = null;
        this.f59341f = false;
        this.f59342g = c12793qn1.f55774d;
    }
}
