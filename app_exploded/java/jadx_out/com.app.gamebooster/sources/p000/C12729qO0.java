package p000;

/* renamed from: qO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12729qO0 {

    /* renamed from: a */
    public final int f55500a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12729qO0) {
            return this.f55500a == ((C12729qO0) obj).f55500a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55500a);
    }

    public final String toString() {
        int i = this.f55500a;
        return i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
