package p000;

import java.util.Objects;

/* renamed from: gG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11081gG1 extends AbstractC12315ns0 {

    /* renamed from: e */
    public static final C11081gG1 f45491e = new C11081gG1(new Object[0], 0);

    /* renamed from: c */
    public final transient Object[] f45492c;

    /* renamed from: d */
    public final transient int f45493d;

    public C11081gG1(Object[] objArr, int i) {
        this.f45492c = objArr;
        this.f45493d = i;
    }

    @Override // p000.AbstractC12315ns0, p000.AbstractC11011fs0
    /* renamed from: b */
    public final int mo29646b(int i, Object[] objArr) {
        Object[] objArr2 = this.f45492c;
        int i2 = this.f45493d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: d */
    public final Object[] mo29647d() {
        return this.f45492c;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: f */
    public final int mo29648f() {
        return this.f45493d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Cg2.m1351w(i, this.f45493d);
        Object obj = this.f45492c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: j */
    public final int mo29649j() {
        return 0;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45493d;
    }
}
