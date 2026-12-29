package p000;

import java.util.Iterator;
import java.util.Map;

/* renamed from: xn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13934xn1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f60604a = 0;

    /* renamed from: b */
    public final Object f60605b;

    public C13934xn1(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        this.f60605b = AbstractC12586pY0.m33297y(objArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f60604a) {
            case 0:
                return ((C13608vn1) this.f60605b).f58654c;
            default:
                return ((C6732i1) this.f60605b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f60604a) {
            case 0:
                return (Map.Entry) ((C13608vn1) this.f60605b).next();
            default:
                return ((C6732i1) this.f60605b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f60604a) {
            case 0:
                ((C13608vn1) this.f60605b).remove();
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C13934xn1(C12793qn1 c12793qn1) {
        Ie2[] ie2Arr = new Ie2[8];
        for (int i = 0; i < 8; i++) {
            ie2Arr[i] = new Ke2(this);
        }
        this.f60605b = new C13608vn1(c12793qn1, ie2Arr);
    }
}
