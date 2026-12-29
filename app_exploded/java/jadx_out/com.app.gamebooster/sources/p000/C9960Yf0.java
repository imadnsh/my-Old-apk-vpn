package p000;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* renamed from: Yf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C9960Yf0 extends AbstractC0116Bm {

    /* renamed from: j */
    public final int[] f18748j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9960Yf0(InterfaceC11933lZ0 interfaceC11933lZ0, C12310nq1 c12310nq1, Z81 z81) {
        super(interfaceC11933lZ0, c12310nq1, z81);
        AbstractC10379bz0.m10865q(interfaceC11933lZ0, "memoryTrimmableRegistry");
        AbstractC10379bz0.m10865q(c12310nq1, "poolParams");
        AbstractC10379bz0.m10865q(z81, "poolStatsTracker");
        SparseIntArray sparseIntArray = c12310nq1.f53547c;
        if (sparseIntArray != null) {
            this.f18748j = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i = 0; i < size; i++) {
                this.f18748j[i] = sparseIntArray.keyAt(i);
            }
        } else {
            this.f18748j = new int[0];
        }
        this.f1277b.getClass();
        this.f1284i.getClass();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: b */
    public final Object mo837b(int i) {
        return new byte[i];
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: d */
    public final void mo839d(Object obj) {
        AbstractC10379bz0.m10865q((byte[]) obj, "value");
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: f */
    public final int mo841f(int i) {
        if (i <= 0) {
            throw new BasePool$InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.f18748j) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: g */
    public final int mo842g(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC10379bz0.m10865q(bArr, "value");
        return bArr.length;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: h */
    public final int mo843h(int i) {
        return i;
    }
}
