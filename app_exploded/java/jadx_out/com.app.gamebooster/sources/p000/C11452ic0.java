package p000;

/* renamed from: ic0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11452ic0 {

    /* renamed from: a */
    public final int f47208a;

    public final boolean equals(Object obj) {
        if (obj instanceof C11452ic0) {
            return this.f47208a == ((C11452ic0) obj).f47208a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f47208a);
    }

    public final String toString() {
        int i = this.f47208a;
        return i == 0 ? "None" : i == 1 ? "Weight" : i == 2 ? "Style" : i == 65535 ? "All" : "Invalid";
    }
}
