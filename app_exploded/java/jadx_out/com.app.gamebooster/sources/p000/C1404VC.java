package p000;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: VC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1404VC extends AbstractC8883Eg1 implements Serializable {

    /* renamed from: a */
    public final Comparator[] f16122a;

    public C1404VC(C1192Rr c1192Rr, C1192Rr c1192Rr2) {
        this.f16122a = new Comparator[]{c1192Rr, c1192Rr2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.f16122a;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1404VC) {
            return Arrays.equals(this.f16122a, ((C1404VC) obj).f16122a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16122a);
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(Arrays.toString(this.f16122a), ")", new StringBuilder("Ordering.compound("));
    }
}
