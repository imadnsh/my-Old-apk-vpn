package p000;

import android.util.SparseArray;

/* renamed from: m01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12014m01 {

    /* renamed from: a */
    public final SparseArray f52011a;

    /* renamed from: b */
    public C11306hh2 f52012b;

    public C12014m01(int i) {
        this.f52011a = new SparseArray(i);
    }

    /* renamed from: a */
    public final void m32347a(C11306hh2 c11306hh2, int i, int i2) {
        int m30097a = c11306hh2.m30097a(i);
        SparseArray sparseArray = this.f52011a;
        C12014m01 c12014m01 = sparseArray == null ? null : (C12014m01) sparseArray.get(m30097a);
        if (c12014m01 == null) {
            c12014m01 = new C12014m01(1);
            sparseArray.put(c11306hh2.m30097a(i), c12014m01);
        }
        if (i2 > i) {
            c12014m01.m32347a(c11306hh2, i + 1, i2);
        } else {
            c12014m01.f52012b = c11306hh2;
        }
    }
}
