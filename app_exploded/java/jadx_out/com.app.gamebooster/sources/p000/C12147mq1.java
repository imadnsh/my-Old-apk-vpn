package p000;

import android.util.SparseIntArray;
import androidx.media3.common.C1848C;

/* renamed from: mq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12147mq1 {

    /* renamed from: a */
    public final C12310nq1 f52761a;

    /* renamed from: b */
    public final Z81 f52762b;

    /* renamed from: c */
    public final C12310nq1 f52763c;

    /* renamed from: d */
    public final Y81 f52764d;

    /* renamed from: e */
    public final C12310nq1 f52765e;

    /* renamed from: f */
    public final Z81 f52766f;

    /* renamed from: g */
    public final C12310nq1 f52767g;

    /* renamed from: h */
    public final Z81 f52768h;

    /* renamed from: i */
    public final String f52769i;

    /* renamed from: j */
    public final int f52770j;

    public C12147mq1(C9695Th1 c9695Th1) {
        AbstractC12602pe0.m33331F();
        this.f52761a = AbstractC8232uN.m34877a();
        this.f52762b = Z81.m8821y();
        int i = AbstractC7531kO.f50796a;
        int i2 = i * 4194304;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i3 = 131072; i3 <= 4194304; i3 *= 2) {
            sparseIntArray.put(i3, i);
        }
        this.f52763c = new C12310nq1(4194304, i2, sparseIntArray, AbstractC7531kO.f50796a);
        this.f52764d = Y81.m8446r();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(1024, 5);
        sparseIntArray2.put(2048, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(C1848C.DEFAULT_BUFFER_SEGMENT_SIZE, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(1048576, 2);
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        int i4 = min < 16777216 ? 3145728 : min < 33554432 ? 6291456 : 12582912;
        int min2 = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        this.f52765e = new C12310nq1(i4, min2 < 16777216 ? min2 / 2 : (min2 / 4) * 3, sparseIntArray2, -1);
        this.f52766f = Z81.m8821y();
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(16384, 5);
        this.f52767g = new C12310nq1(81920, 1048576, sparseIntArray3, -1);
        this.f52768h = Z81.m8821y();
        this.f52769i = "legacy";
        this.f52770j = 4194304;
        AbstractC12602pe0.m33331F();
    }
}
