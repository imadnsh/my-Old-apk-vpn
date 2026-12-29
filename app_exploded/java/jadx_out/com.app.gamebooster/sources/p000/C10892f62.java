package p000;

/* renamed from: f62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10892f62 {

    /* renamed from: a */
    public final long f44653a;

    public C10892f62(long j) {
        this.f44653a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10892f62) && this.f44653a == ((C10892f62) obj).f44653a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f44653a);
    }

    public final String toString() {
        return AbstractC9327Mm1.m4806m(this.f44653a, "Persisted(tappedAtMs=", ")");
    }
}
