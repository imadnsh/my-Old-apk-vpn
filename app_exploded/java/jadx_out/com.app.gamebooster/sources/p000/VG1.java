package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VG1 {

    /* renamed from: c */
    public static final VG1 f16174c = new VG1(0, false);

    /* renamed from: a */
    public final int f16175a;

    /* renamed from: b */
    public final boolean f16176b;

    public VG1(int i, boolean z) {
        this.f16175a = i;
        this.f16176b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && VG1.class == obj.getClass()) {
            VG1 vg1 = (VG1) obj;
            if (this.f16175a == vg1.f16175a && this.f16176b == vg1.f16176b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f16175a << 1) + (this.f16176b ? 1 : 0);
    }
}
