package p000;

/* renamed from: pO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12566pO0 {

    /* renamed from: a */
    public final int f54790a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12566pO0) {
            return this.f54790a == ((C12566pO0) obj).f54790a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f54790a);
    }

    public final String toString() {
        int i = this.f54790a;
        return i == 0 ? "LineHeightStyle.Mode.Fixed" : i == 1 ? "LineHeightStyle.Mode.Minimum" : i == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
    }
}
