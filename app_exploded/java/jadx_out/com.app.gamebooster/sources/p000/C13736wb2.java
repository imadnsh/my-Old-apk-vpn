package p000;

/* renamed from: wb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13736wb2 {

    /* renamed from: a */
    public final int f59812a;

    public final boolean equals(Object obj) {
        if (obj instanceof C13736wb2) {
            return this.f59812a == ((C13736wb2) obj).f59812a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59812a);
    }

    public final String toString() {
        int i = this.f59812a;
        return i == 0 ? "Hour" : i == 1 ? "Minute" : "";
    }
}
