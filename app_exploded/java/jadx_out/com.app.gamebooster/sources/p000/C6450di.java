package p000;

import java.util.Arrays;
import java.util.Iterator;

/* renamed from: di */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6450di extends AbstractC1773ai {

    /* renamed from: a */
    public Object[] f43540a;

    /* renamed from: b */
    public int f43541b;

    @Override // p000.AbstractC1773ai
    /* renamed from: a */
    public final int mo9311a() {
        return this.f43541b;
    }

    @Override // p000.AbstractC1773ai
    /* renamed from: b */
    public final void mo9312b(int i, C1565Xd c1565Xd) {
        Object[] objArr = this.f43540a;
        if (objArr.length <= i) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i);
            Object[] copyOf = Arrays.copyOf(this.f43540a, length);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f43540a = copyOf;
        }
        Object[] objArr2 = this.f43540a;
        if (objArr2[i] == null) {
            this.f43541b++;
        }
        objArr2[i] = c1565Xd;
    }

    @Override // p000.AbstractC1773ai
    public final Object get(int i) {
        return AbstractC7626li.m32263A0(i, this.f43540a);
    }

    @Override // p000.AbstractC1773ai, java.lang.Iterable
    public final Iterator iterator() {
        return new C2035ci(this);
    }
}
