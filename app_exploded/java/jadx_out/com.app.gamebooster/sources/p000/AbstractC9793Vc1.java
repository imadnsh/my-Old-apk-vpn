package p000;

import java.util.List;

/* renamed from: Vc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9793Vc1 {

    /* renamed from: a */
    public static final Object[] f16371a = new Object[0];

    /* renamed from: b */
    public static final E31 f16372b = new E31(0);

    /* renamed from: a */
    public static final void m7688a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            FB1.m2133G0("Index " + i + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    /* renamed from: b */
    public static final void m7689b(int i, int i2, List list) {
        int size = list.size();
        if (i > i2) {
            FB1.m2131F0("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
            throw null;
        }
        if (i < 0) {
            FB1.m2133G0("fromIndex (" + i + ") is less than 0.");
            throw null;
        }
        if (i2 <= size) {
            return;
        }
        FB1.m2133G0("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
        throw null;
    }
}
