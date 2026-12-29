package p000;

/* renamed from: ux0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13474ux0 {

    /* renamed from: a */
    public static final C12349o31 f58731a = new C12349o31(0);

    /* renamed from: a */
    public static final C12349o31 m35013a(int... iArr) {
        C12349o31 c12349o31 = new C12349o31(iArr.length);
        int i = c12349o31.f53714b;
        if (i < 0) {
            FB1.m2133G0("");
            throw null;
        }
        if (iArr.length == 0) {
            return c12349o31;
        }
        c12349o31.m32901b(iArr.length + i);
        int[] iArr2 = c12349o31.f53713a;
        int i2 = c12349o31.f53714b;
        if (i != i2) {
            AbstractC7626li.m32288g0(iArr.length + i, i, i2, iArr2, iArr2);
        }
        AbstractC7626li.m32292k0(i, 0, 12, iArr, iArr2);
        c12349o31.f53714b += iArr.length;
        return c12349o31;
    }
}
