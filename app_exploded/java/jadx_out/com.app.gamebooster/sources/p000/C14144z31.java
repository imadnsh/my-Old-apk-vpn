package p000;

import java.util.NoSuchElementException;

/* renamed from: z31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14144z31 extends JV0 implements AE0 {

    /* renamed from: d */
    public final C13934xn1 f61611d;

    /* renamed from: e */
    public Object f61612e;

    public C14144z31(C13934xn1 c13934xn1, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.f61611d = c13934xn1;
        this.f61612e = obj2;
    }

    @Override // p000.JV0, java.util.Map.Entry
    public final Object getValue() {
        return this.f61612e;
    }

    @Override // p000.JV0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f61612e;
        this.f61612e = obj;
        C13608vn1 c13608vn1 = (C13608vn1) this.f61611d.f60605b;
        C12793qn1 c12793qn1 = c13608vn1.f59339d;
        Object obj3 = this.f7195b;
        if (!c12793qn1.containsKey(obj3)) {
            return obj2;
        }
        boolean z = c13608vn1.f58654c;
        if (!z) {
            c12793qn1.put(obj3, obj);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            Ie2 ie2 = c13608vn1.f58652a[c13608vn1.f58653b];
            Object obj4 = ie2.f6513a[ie2.f6515c];
            c12793qn1.put(obj3, obj);
            c13608vn1.m35220c(obj4 != null ? obj4.hashCode() : 0, c12793qn1.f55772b, obj4, 0);
        }
        c13608vn1.f59342g = c12793qn1.f55774d;
        return obj2;
    }
}
