package p000;

/* renamed from: Yq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9982Yq0 {

    /* renamed from: a */
    public final int f18850a;

    public final boolean equals(Object obj) {
        if (obj instanceof C9982Yq0) {
            return this.f18850a == ((C9982Yq0) obj).f18850a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18850a);
    }

    public final String toString() {
        int i = this.f18850a;
        return i == 0 ? "Argb8888" : i == 1 ? "Alpha8" : i == 2 ? "Rgb565" : i == 3 ? "F16" : i == 4 ? "Gpu" : "Unknown";
    }
}
