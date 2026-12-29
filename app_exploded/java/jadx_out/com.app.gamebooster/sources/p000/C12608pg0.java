package p000;

/* renamed from: pg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12608pg0 {

    /* renamed from: a */
    public final boolean f54974a;

    public C12608pg0(boolean z) {
        this.f54974a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12608pg0)) {
            return false;
        }
        C12608pg0 c12608pg0 = (C12608pg0) obj;
        c12608pg0.getClass();
        return this.f54974a == c12608pg0.f54974a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54974a) + 1169068184;
    }

    public final String toString() {
        return "GetTopicsRequest: adsSdkName=com.google.android.gms.ads, shouldRecordObservation=" + this.f54974a;
    }
}
