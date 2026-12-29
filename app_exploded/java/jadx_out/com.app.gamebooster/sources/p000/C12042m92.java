package p000;

/* renamed from: m92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12042m92 {

    /* renamed from: a */
    public final int f52158a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12042m92) {
            return this.f52158a == ((C12042m92) obj).f52158a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f52158a);
    }

    public final String toString() {
        int i = this.f52158a;
        return i == 1 ? "Linearity.Linear" : i == 2 ? "Linearity.FontHinting" : i == 3 ? "Linearity.None" : "Invalid";
    }
}
