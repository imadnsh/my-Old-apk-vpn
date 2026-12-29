package p000;

import java.util.Objects;

/* renamed from: kG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11733kG1 extends AbstractC12315ns0 {

    /* renamed from: c */
    public final transient Object[] f50735c;

    /* renamed from: d */
    public final transient int f50736d;

    /* renamed from: e */
    public final transient int f50737e;

    public C11733kG1(Object[] objArr, int i, int i2) {
        this.f50735c = objArr;
        this.f50736d = i;
        this.f50737e = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Cg2.m1351w(i, this.f50737e);
        Object obj = this.f50735c[(i * 2) + this.f50736d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.AbstractC11011fs0
    /* renamed from: k */
    public final boolean mo29650k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f50737e;
    }
}
