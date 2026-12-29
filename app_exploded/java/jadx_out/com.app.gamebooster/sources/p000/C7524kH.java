package p000;

import java.util.Comparator;

/* renamed from: kH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7524kH implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ Comparator f50738a;

    /* renamed from: b */
    public final /* synthetic */ C7665mH f50739b;

    /* renamed from: c */
    public final /* synthetic */ long f50740c;

    public C7524kH(Comparator comparator, C7665mH c7665mH, long j) {
        this.f50738a = comparator;
        this.f50739b = c7665mH;
        this.f50740c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long l;
        long j = Long.MIN_VALUE;
        int compare = this.f50738a.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        C7597lH c7597lH = C7597lH.f51452a;
        String str = ((C6618gH) obj2).f45494a;
        c7597lH.getClass();
        C7665mH c7665mH = this.f50739b;
        Long m32190e = C7597lH.m32190e(str, c7665mH);
        long j2 = this.f50740c;
        if (m32190e != null) {
            long longValue = m32190e.longValue();
            if (longValue > j2) {
                longValue = j2;
            }
            l = Long.valueOf(longValue);
        } else {
            l = Long.MIN_VALUE;
        }
        Long m32190e2 = C7597lH.m32190e(((C6618gH) obj).f45494a, c7665mH);
        if (m32190e2 != null) {
            long longValue2 = m32190e2.longValue();
            if (longValue2 <= j2) {
                j2 = longValue2;
            }
            j = Long.valueOf(j2);
        }
        return AbstractC0492HP.m3133q(l, j);
    }
}
