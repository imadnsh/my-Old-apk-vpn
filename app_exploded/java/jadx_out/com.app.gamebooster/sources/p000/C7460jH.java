package p000;

import java.util.Comparator;

/* renamed from: jH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7460jH implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ Comparator f49904a;

    /* renamed from: b */
    public final /* synthetic */ C7665mH f49905b;

    /* renamed from: c */
    public final /* synthetic */ long f49906c;

    public C7460jH(Comparator comparator, C7665mH c7665mH, long j) {
        this.f49904a = comparator;
        this.f49905b = c7665mH;
        this.f49906c = j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long l;
        long j = Long.MIN_VALUE;
        int compare = this.f49904a.compare(obj, obj2);
        if (compare != 0) {
            return compare;
        }
        C7597lH.f51452a.getClass();
        C7665mH c7665mH = this.f49905b;
        Long m32186a = C7597lH.m32186a((C6618gH) obj2, c7665mH);
        long j2 = this.f49906c;
        if (m32186a != null) {
            long longValue = m32186a.longValue();
            if (longValue > j2) {
                longValue = j2;
            }
            l = Long.valueOf(longValue);
        } else {
            l = Long.MIN_VALUE;
        }
        Long m32186a2 = C7597lH.m32186a((C6618gH) obj, c7665mH);
        if (m32186a2 != null) {
            long longValue2 = m32186a2.longValue();
            if (longValue2 <= j2) {
                j2 = longValue2;
            }
            j = Long.valueOf(j2);
        }
        return AbstractC0492HP.m3133q(l, j);
    }
}
