package p000;

/* renamed from: jy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11682jy1 {

    /* renamed from: a */
    public final ZZ0 f50501a;

    /* renamed from: b */
    public final String f50502b;

    /* renamed from: c */
    public final Object[] f50503c;

    /* renamed from: d */
    public final int f50504d;

    public C11682jy1(ZZ0 zz0, String str, Object[] objArr) {
        this.f50501a = zz0;
        this.f50502b = str;
        this.f50503c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f50504d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.f50504d = i | (charAt2 << i2);
                return;
            } else {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    /* renamed from: a */
    public final int m31822a() {
        int i = this.f50504d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
