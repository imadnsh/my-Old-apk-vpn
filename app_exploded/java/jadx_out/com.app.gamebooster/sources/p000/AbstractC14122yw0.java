package p000;

/* renamed from: yw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC14122yw0 {

    /* renamed from: a */
    public static final long f61506a = m36230a(Float.NaN, Float.NaN);

    /* renamed from: b */
    public static final /* synthetic */ int f61507b = 0;

    /* renamed from: a */
    public static long m36230a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: b */
    public static String m36231b(long j) {
        return "InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }
}
