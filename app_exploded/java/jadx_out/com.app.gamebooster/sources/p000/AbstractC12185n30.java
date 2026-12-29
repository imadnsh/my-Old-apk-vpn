package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import kotlin.Pair;

/* renamed from: n30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12185n30 {

    /* renamed from: a */
    public static final C13870xO0 f52896a;

    /* renamed from: b */
    public static final C13870xO0 f52897b;

    static {
        C1056Pq c1056Pq = AbstractC1191Rq.Companion;
        long j = AbstractC11370i30.f46827j;
        C8604zz c8604zz = new C8604zz(j);
        long j2 = AbstractC11370i30.f46828k;
        C1056Pq.m5715d(c1056Pq, Uv2.m7484S(c8604zz, new C8604zz(j2)));
        C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(j), new C8604zz(j2)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
        Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Pair pair = new Pair(valueOf, new C8604zz(AbstractC11370i30.f46829l));
        Float valueOf2 = Float.valueOf(1.0f);
        m32574a(new Pair[]{pair, new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46830m))}, 123.0f);
        m32574a(new Pair[]{new Pair(Float.valueOf(0.336f), new C8604zz(AbstractC11370i30.f46831n)), new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46832o))}, 22.0f);
        m32574a(new Pair[]{new Pair(valueOf, new C8604zz(AbstractC11370i30.f46833p)), new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46834q))}, 64.0f);
        C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(AbstractC11370i30.f46835r), new C8604zz(AbstractC11370i30.f46836s)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
        m32574a(new Pair[]{new Pair(valueOf, new C8604zz(AbstractC11370i30.f46837t)), new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46838u))}, 45.0f);
        m32574a(new Pair[]{new Pair(valueOf, new C8604zz(AbstractC11370i30.f46839v)), new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46840w))}, 60.0f);
        m32574a(new Pair[]{new Pair(valueOf, new C8604zz(AbstractC11370i30.f46841x)), new Pair(valueOf2, new C8604zz(AbstractC11370i30.f46842y))}, 121.0f);
        long j3 = C8604zz.f62150c;
        f52896a = m32574a(new Pair[]{new Pair(valueOf, new C8604zz(C8604zz.m36408b(0.1f, j3))), new Pair(valueOf2, new C8604zz(C8604zz.m36408b(0.05f, j3)))}, 49.0f);
        f52897b = C1056Pq.m5713b((Pair[]) Arrays.copyOf(new Pair[]{new Pair(valueOf, new C8604zz(C8604zz.m36408b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j3))), new Pair(Float.valueOf(0.5f), new C8604zz(C8604zz.m36408b(0.1f, j3))), new Pair(valueOf2, new C8604zz(C8604zz.m36408b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, j3)))}, 3), (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L), (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L));
    }

    /* renamed from: a */
    public static C13870xO0 m32574a(Pair[] pairArr, float f) {
        double d = (f * 3.1415927f) / 180.0f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        C1056Pq c1056Pq = AbstractC1191Rq.Companion;
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        float f2 = sin * 0.5f;
        long floatToRawIntBits = (Float.floatToRawIntBits(0.5f - f2) & 4294967295L) | (Float.floatToRawIntBits(0.5f - (cos * 0.5f)) << 32);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(r13 + 0.5f) << 32) | (Float.floatToRawIntBits(f2 + 0.5f) & 4294967295L);
        c1056Pq.getClass();
        return C1056Pq.m5713b(pairArr2, floatToRawIntBits, floatToRawIntBits2);
    }
}
