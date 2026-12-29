package p000;

import java.util.Arrays;

/* renamed from: qV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7962qV extends AbstractC9391Nr1 {

    /* renamed from: a */
    public double[] f55619a;

    /* renamed from: b */
    public int f55620b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        double[] copyOf = Arrays.copyOf(this.f55619a, this.f55620b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        double[] dArr = this.f55619a;
        if (dArr.length < i) {
            int length = dArr.length * 2;
            if (i < length) {
                i = length;
            }
            double[] copyOf = Arrays.copyOf(dArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f55619a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f55620b;
    }
}
