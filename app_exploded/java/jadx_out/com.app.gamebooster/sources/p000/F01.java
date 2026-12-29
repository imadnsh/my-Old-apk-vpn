package p000;

import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F01 implements ZO1 {

    /* renamed from: a */
    public final long[] f3904a;

    /* renamed from: b */
    public final long[] f3905b;

    /* renamed from: c */
    public final long f3906c;

    public F01(long[] jArr, long[] jArr2, long j) {
        this.f3904a = jArr;
        this.f3905b = jArr2;
        this.f3906c = j == C1848C.TIME_UNSET ? Util.msToUs(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: a */
    public static Pair m2058a(long j, long[] jArr, long[] jArr2) {
        int binarySearchFloor = Util.binarySearchFloor(jArr, j, true, true);
        long j2 = jArr[binarySearchFloor];
        long j3 = jArr2[binarySearchFloor];
        int i = binarySearchFloor + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        Pair m2058a = m2058a(Util.usToMs(Util.constrainValue(j, 0L, this.f3906c)), this.f3905b, this.f3904a);
        XO1 xo1 = new XO1(Util.msToUs(((Long) m2058a.first).longValue()), ((Long) m2058a.second).longValue());
        return new UO1(xo1, xo1);
    }

    @Override // p000.ZO1
    /* renamed from: f */
    public final long mo2059f() {
        return -1L;
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.ZO1
    /* renamed from: h */
    public final long mo2060h(long j) {
        return Util.msToUs(((Long) m2058a(j, this.f3904a, this.f3905b).second).longValue());
    }

    @Override // p000.ZO1
    /* renamed from: j */
    public final int mo2061j() {
        return C1848C.RATE_UNSET_INT;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f3906c;
    }
}
