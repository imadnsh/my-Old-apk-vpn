package p000;

/* renamed from: Zs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10041Zs1 {

    /* renamed from: a */
    public final int f19657a;

    /* renamed from: b */
    public final boolean f19658b;

    public C10041Zs1(int i, boolean z) {
        this.f19657a = i;
        this.f19658b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10041Zs1.class != obj.getClass()) {
            return false;
        }
        C10041Zs1 c10041Zs1 = (C10041Zs1) obj;
        return this.f19657a == c10041Zs1.f19657a && this.f19658b == c10041Zs1.f19658b;
    }

    public final int hashCode() {
        return (this.f19657a * 31) + (this.f19658b ? 1 : 0);
    }
}
