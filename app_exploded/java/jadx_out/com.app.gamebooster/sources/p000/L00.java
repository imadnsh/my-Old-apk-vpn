package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class L00 {

    /* renamed from: a */
    public final String f8375a;

    public L00(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f8375a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L00)) {
            return false;
        }
        return this.f8375a.equals(((L00) obj).f8375a);
    }

    public final int hashCode() {
        return this.f8375a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f8375a, "\"}", new StringBuilder("Encoding{name=\""));
    }
}
