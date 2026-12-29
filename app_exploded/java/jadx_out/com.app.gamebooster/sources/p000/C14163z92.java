package p000;

/* renamed from: z92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14163z92 {

    /* renamed from: a */
    public final long f61698a;

    /* renamed from: b */
    public final long f61699b;

    public C14163z92(long j, long j2) {
        this.f61698a = j;
        this.f61699b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14163z92)) {
            return false;
        }
        C14163z92 c14163z92 = (C14163z92) obj;
        return C8604zz.m36409c(this.f61698a, c14163z92.f61698a) && C8604zz.m36409c(this.f61699b, c14163z92.f61699b);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f61699b) + (Long.hashCode(this.f61698a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        GD0.m2536r(this.f61698a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C8604zz.m36415i(this.f61699b));
        sb.append(')');
        return sb.toString();
    }
}
