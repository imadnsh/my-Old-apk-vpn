package p000;

import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class W21 {

    /* renamed from: a */
    public static final long f16677a = AbstractC14007yB2.m36001E(14);

    /* renamed from: a */
    public static final long m7820a(long j, long j2) {
        if (!M92.m4650d(j2)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) M92.m4651e(j2)) + FilenameUtils.EXTENSION_SEPARATOR);
        }
        if (M92.m4650d(j)) {
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize is Em (" + ((Object) M92.m4651e(j2)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float m4649c = M92.m4649c(j2);
            AbstractC14007yB2.m36035l(j);
            return AbstractC14007yB2.m36013Q(M92.m4649c(j) * m4649c, j3);
        }
        float m4649c2 = M92.m4649c(j2);
        long j4 = f16677a;
        AbstractC14007yB2.m36035l(j4);
        return AbstractC14007yB2.m36013Q(M92.m4649c(j4) * m4649c2, 1095216660480L & j4);
    }
}
