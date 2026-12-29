package p000;

/* renamed from: Tr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9714Tr0 {

    /* renamed from: k */
    public static int f15020k;

    /* renamed from: l */
    public static final Z81 f15021l = new Z81(25);

    /* renamed from: a */
    public final String f15022a;

    /* renamed from: b */
    public final float f15023b;

    /* renamed from: c */
    public final float f15024c;

    /* renamed from: d */
    public final float f15025d;

    /* renamed from: e */
    public final float f15026e;

    /* renamed from: f */
    public final C11484im2 f15027f;

    /* renamed from: g */
    public final long f15028g;

    /* renamed from: h */
    public final int f15029h;

    /* renamed from: i */
    public final boolean f15030i;

    /* renamed from: j */
    public final int f15031j;

    public C9714Tr0(String str, float f, float f2, float f3, float f4, C11484im2 c11484im2, long j, int i, boolean z) {
        int i2;
        synchronized (f15021l) {
            i2 = f15020k;
            f15020k = i2 + 1;
        }
        this.f15022a = str;
        this.f15023b = f;
        this.f15024c = f2;
        this.f15025d = f3;
        this.f15026e = f4;
        this.f15027f = c11484im2;
        this.f15028g = j;
        this.f15029h = i;
        this.f15030i = z;
        this.f15031j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9714Tr0)) {
            return false;
        }
        C9714Tr0 c9714Tr0 = (C9714Tr0) obj;
        return AbstractC10379bz0.m10859k(this.f15022a, c9714Tr0.f15022a) && C0432GV.m2636b(this.f15023b, c9714Tr0.f15023b) && C0432GV.m2636b(this.f15024c, c9714Tr0.f15024c) && this.f15025d == c9714Tr0.f15025d && this.f15026e == c9714Tr0.f15026e && this.f15027f.equals(c9714Tr0.f15027f) && C8604zz.m36409c(this.f15028g, c9714Tr0.f15028g) && this.f15029h == c9714Tr0.f15029h && this.f15030i == c9714Tr0.f15030i;
    }

    public final int hashCode() {
        int hashCode = (this.f15027f.hashCode() + AbstractC8432xM.m35716b(this.f15026e, AbstractC8432xM.m35716b(this.f15025d, AbstractC8432xM.m35716b(this.f15024c, AbstractC8432xM.m35716b(this.f15023b, this.f15022a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = C8604zz.f62155h;
        return Boolean.hashCode(this.f15030i) + GD0.m2519a(this.f15029h, AbstractC9327Mm1.m4799f(hashCode, 31, this.f15028g), 31);
    }
}
