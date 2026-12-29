package p000;

/* renamed from: Hk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0513Hk {

    /* renamed from: a */
    public final int f5953a;

    /* renamed from: b */
    public final long f5954b;

    public C0513Hk(int i, long j) {
        if (i == 0) {
            throw new NullPointerException("Null status");
        }
        this.f5953a = i;
        this.f5954b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0513Hk)) {
            return false;
        }
        C0513Hk c0513Hk = (C0513Hk) obj;
        return AbstractC0804Lz.m4584a(this.f5953a, c0513Hk.f5953a) && this.f5954b == c0513Hk.f5954b;
    }

    public final int hashCode() {
        int m4582A = (AbstractC0804Lz.m4582A(this.f5953a) ^ 1000003) * 1000003;
        long j = this.f5954b;
        return m4582A ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.f5953a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return GD0.m2527i(this.f5954b, "}", sb);
    }
}
