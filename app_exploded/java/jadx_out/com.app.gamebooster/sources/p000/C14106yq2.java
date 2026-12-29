package p000;

import androidx.media3.common.C1848C;

/* renamed from: yq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14106yq2 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14106yq2)) {
            return false;
        }
        ((C14106yq2) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) + GD0.m2519a(10, AbstractC9327Mm1.m4799f(Long.hashCode(1000L) * 31, 31, 1000L), 31);
    }

    public final String toString() {
        return "Timing(statisticsIntervalMs=1000, connectionCheckIntervalMs=1000, maxFailedPings=10, simpleStatisticsFreshMs=3000)";
    }
}
