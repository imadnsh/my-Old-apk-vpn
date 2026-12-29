package p000;

/* renamed from: LU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0770LU {

    /* renamed from: a */
    public final int f8702a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0770LU) {
            return this.f8702a == ((C0770LU) obj).f8702a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8702a);
    }

    public final String toString() {
        int i = this.f8702a;
        return i == 0 ? "Picker" : i == 1 ? "Input" : "Unknown";
    }
}
