package p000;

/* renamed from: q91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C12696q91 {

    /* renamed from: a */
    public final X31 f55365a = new X31(new C10410c91[16]);

    /* renamed from: b */
    public final E31 f55366b = new E31(10);

    /* renamed from: a */
    public boolean mo10996a(ST0 st0, YI0 yi0, C11437iV1 c11437iV1, boolean z) {
        X31 x31 = this.f55365a;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((C10410c91) objArr[i2]).mo10996a(st0, yi0, c11437iV1, z) || z2;
        }
        return z2;
    }

    /* renamed from: b */
    public void mo10997b(C11437iV1 c11437iV1) {
        X31 x31 = this.f55365a;
        int i = x31.f17380c;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((C10410c91) x31.f17378a[i]).f22291d.f43601b == 0) {
                x31.m8116l(i);
            }
        }
    }
}
