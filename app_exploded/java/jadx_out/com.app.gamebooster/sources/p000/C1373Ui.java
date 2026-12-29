package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: Ui */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1373Ui extends AbstractC1506Wi {

    /* renamed from: c */
    public final long f15658c;

    /* renamed from: d */
    public final ArrayList f15659d;

    /* renamed from: e */
    public final ArrayList f15660e;

    public C1373Ui(int i, long j) {
        super(i, 0);
        this.f15658c = j;
        this.f15659d = new ArrayList();
        this.f15660e = new ArrayList();
    }

    /* renamed from: t */
    public final C1373Ui m7400t(int i) {
        ArrayList arrayList = this.f15660e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1373Ui c1373Ui = (C1373Ui) arrayList.get(i2);
            if (c1373Ui.f17139b == i) {
                return c1373Ui;
            }
        }
        return null;
    }

    @Override // p000.AbstractC1506Wi
    public final String toString() {
        return AbstractC1506Wi.m7983h(this.f17139b) + " leaves: " + Arrays.toString(this.f15659d.toArray()) + " containers: " + Arrays.toString(this.f15660e.toArray());
    }

    /* renamed from: u */
    public final C1439Vi m7401u(int i) {
        ArrayList arrayList = this.f15659d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1439Vi c1439Vi = (C1439Vi) arrayList.get(i2);
            if (c1439Vi.f17139b == i) {
                return c1439Vi;
            }
        }
        return null;
    }
}
