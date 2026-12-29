package p000;

import java.util.Iterator;

/* renamed from: Bn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8735Bn1 extends AbstractC1725a2 implements InterfaceC8789Cn1 {

    /* renamed from: d */
    public static final C8735Bn1 f1294d;

    /* renamed from: a */
    public final Object f1295a;

    /* renamed from: b */
    public final Object f1296b;

    /* renamed from: c */
    public final C13282tn1 f1297c;

    static {
        U81 u81 = U81.f15235e;
        f1294d = new C8735Bn1(u81, u81, C13282tn1.f58000c);
    }

    public C8735Bn1(Object obj, Object obj2, C13282tn1 c13282tn1) {
        this.f1295a = obj;
        this.f1296b = obj2;
        this.f1297c = c13282tn1;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f1297c.containsKey(obj);
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        C13282tn1 c13282tn1 = this.f1297c;
        c13282tn1.getClass();
        return c13282tn1.f58002b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C9852Wf0(this.f1295a, this.f1297c);
    }
}
