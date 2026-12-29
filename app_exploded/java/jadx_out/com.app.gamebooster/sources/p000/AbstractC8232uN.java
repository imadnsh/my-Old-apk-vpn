package p000;

import android.util.SparseIntArray;

/* renamed from: uN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8232uN {

    /* renamed from: a */
    public static final SparseIntArray f58390a = new SparseIntArray(0);

    /* renamed from: a */
    public static final C12310nq1 m34877a() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return new C12310nq1(0, min > 16777216 ? (min / 4) * 3 : min / 2, f58390a, -1);
    }
}
