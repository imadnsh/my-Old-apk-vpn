package p000;

/* renamed from: Jw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9184Jw0 {

    /* renamed from: a */
    public final int f7520a;

    public final boolean equals(Object obj) {
        if (obj instanceof C9184Jw0) {
            return this.f7520a == ((C9184Jw0) obj).f7520a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7520a);
    }

    public final String toString() {
        int i = this.f7520a;
        return i == 1 ? "Touch" : i == 2 ? "Keyboard" : "Error";
    }
}
