package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* renamed from: Pq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1056Pq {
    /* renamed from: a */
    public static C13870xO0 m5712a(C1056Pq c1056Pq, List list, float f, int i) {
        float f2 = (i & 4) != 0 ? Float.POSITIVE_INFINITY : f;
        c1056Pq.getClass();
        return new C13870xO0(list, null, (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L));
    }

    /* renamed from: b */
    public static C13870xO0 m5713b(Pair[] pairArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            arrayList.add(new C8604zz(((C8604zz) pair.f51158b).f62156a));
        }
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair2 : pairArr) {
            arrayList2.add(Float.valueOf(((Number) pair2.f51157a).floatValue()));
        }
        return new C13870xO0(arrayList, arrayList2, j, j2);
    }

    /* renamed from: c */
    public static C13870xO0 m5714c(C1056Pq c1056Pq, List list) {
        c1056Pq.getClass();
        return new C13870xO0(list, null, 0L, 9187343241974906880L);
    }

    /* renamed from: d */
    public static C13870xO0 m5715d(C1056Pq c1056Pq, List list) {
        c1056Pq.getClass();
        return new C13870xO0(list, null, (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L), (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) & 4294967295L));
    }
}
