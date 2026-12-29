package p000;

import java.util.Comparator;

/* renamed from: iH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6749iH implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ long f47022a;

    /* renamed from: b */
    public final /* synthetic */ C7665mH f47023b;

    public C6749iH(long j, C7665mH c7665mH) {
        this.f47022a = j;
        this.f47023b = c7665mH;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        C6618gH c6618gH = (C6618gH) obj2;
        C7597lH.f51452a.getClass();
        C7665mH c7665mH = this.f47023b;
        Long m32186a = C7597lH.m32186a(c6618gH, c7665mH);
        long j = c7665mH.f52305a;
        int i2 = 3;
        long j2 = this.f47022a;
        if (m32186a == null || m32186a.longValue() - j2 <= j) {
            Long m32186a2 = C7597lH.m32186a(c6618gH, c7665mH);
            i = (m32186a2 == null || j2 - m32186a2.longValue() <= j) ? C7597lH.m32186a(c6618gH, c7665mH) == null ? 2 : 3 : 1;
        } else {
            i = 0;
        }
        Integer valueOf = Integer.valueOf(i);
        C6618gH c6618gH2 = (C6618gH) obj;
        Long m32186a3 = C7597lH.m32186a(c6618gH2, c7665mH);
        if (m32186a3 == null || m32186a3.longValue() - j2 <= j) {
            Long m32186a4 = C7597lH.m32186a(c6618gH2, c7665mH);
            if (m32186a4 != null && j2 - m32186a4.longValue() > j) {
                i2 = 1;
            } else if (C7597lH.m32186a(c6618gH2, c7665mH) == null) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        return AbstractC0492HP.m3133q(valueOf, Integer.valueOf(i2));
    }
}
