package p000;

/* renamed from: vc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8314vc {

    /* renamed from: a */
    public int f59194a;

    /* renamed from: b */
    public int f59195b;

    /* renamed from: c */
    public int f59196c;

    /* renamed from: d */
    public int f59197d;

    /* renamed from: e */
    public int f59198e;

    /* renamed from: a */
    public boolean m35172a() {
        int i = this.f59194a;
        int i2 = 2;
        if ((i & 7) != 0) {
            int i3 = this.f59197d;
            int i4 = this.f59195b;
            if (((i3 > i4 ? 1 : i3 == i4 ? 2 : 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 112) != 0) {
            int i5 = this.f59197d;
            int i6 = this.f59196c;
            if ((((i5 > i6 ? 1 : i5 == i6 ? 2 : 4) << 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 1792) != 0) {
            int i7 = this.f59198e;
            int i8 = this.f59195b;
            if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 8) & i) == 0) {
                return false;
            }
        }
        if ((i & 28672) != 0) {
            int i9 = this.f59198e;
            int i10 = this.f59196c;
            if (i9 > i10) {
                i2 = 1;
            } else if (i9 != i10) {
                i2 = 4;
            }
            if ((i & (i2 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
