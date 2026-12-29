package p000;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* renamed from: hZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11281hZ0 extends AbstractC0116Bm {

    /* renamed from: j */
    public final int[] f46363j;

    public AbstractC11281hZ0(InterfaceC11933lZ0 interfaceC11933lZ0, C12310nq1 c12310nq1, InterfaceC12476oq1 interfaceC12476oq1) {
        super(interfaceC11933lZ0, c12310nq1, interfaceC12476oq1);
        SparseIntArray sparseIntArray = c12310nq1.f53547c;
        sparseIntArray.getClass();
        this.f46363j = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.f46363j;
            if (i >= iArr.length) {
                this.f1277b.getClass();
                this.f1284i.getClass();
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: d */
    public final void mo839d(Object obj) {
        InterfaceC11118gZ0 interfaceC11118gZ0 = (InterfaceC11118gZ0) obj;
        interfaceC11118gZ0.getClass();
        interfaceC11118gZ0.close();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: f */
    public final int mo841f(int i) {
        if (i <= 0) {
            throw new BasePool$InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.f46363j) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: g */
    public final int mo842g(Object obj) {
        InterfaceC11118gZ0 interfaceC11118gZ0 = (InterfaceC11118gZ0) obj;
        interfaceC11118gZ0.getClass();
        return interfaceC11118gZ0.getSize();
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: h */
    public final int mo843h(int i) {
        return i;
    }

    @Override // p000.AbstractC0116Bm
    /* renamed from: k */
    public final boolean mo846k(Object obj) {
        ((InterfaceC11118gZ0) obj).getClass();
        return !r1.isClosed();
    }
}
