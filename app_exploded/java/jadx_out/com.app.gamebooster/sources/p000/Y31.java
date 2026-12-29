package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Y31 {
    /* renamed from: a */
    public static final void m8384a(int i, List list) {
        int size = list.size();
        if (i < 0 || i >= size) {
            m8386c(i, size);
        }
    }

    /* renamed from: b */
    public static final void m8385b(int i, int i2, List list) {
        if (i > i2) {
            m8389f(i, i2);
        }
        if (i < 0) {
            m8387d(i);
        }
        if (i2 > list.size()) {
            m8388e(i2, list.size());
        }
    }

    /* renamed from: c */
    private static final void m8386c(int i, int i2) {
        throw new IndexOutOfBoundsException(GD0.m2525g(i, "Index ", i2, " is out of bounds. The list has ", " elements."));
    }

    /* renamed from: d */
    private static final void m8387d(int i) {
        throw new IndexOutOfBoundsException(GD0.m2526h(i, "fromIndex (", ") is less than 0."));
    }

    /* renamed from: e */
    private static final void m8388e(int i, int i2) {
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is more than than the list size (" + i2 + ')');
    }

    /* renamed from: f */
    private static final void m8389f(int i, int i2) {
        throw new IllegalArgumentException(GD0.m2525g(i, "Indices are out of order. fromIndex (", i2, ") is greater than toIndex (", ")."));
    }
}
