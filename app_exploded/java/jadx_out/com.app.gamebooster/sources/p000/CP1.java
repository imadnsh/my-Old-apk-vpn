package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class CP1 {

    /* renamed from: a */
    public static final float f1856a;

    /* renamed from: b */
    public static final float f1857b;

    /* renamed from: c */
    public static final XP1 f1858c = new XP1("SelectionHandleInfo");

    static {
        float f = 25;
        f1856a = f;
        f1857b = f;
    }

    /* renamed from: a */
    public static final long m1179a(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - 1.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
