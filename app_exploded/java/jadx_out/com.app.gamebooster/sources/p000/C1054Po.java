package p000;

/* renamed from: Po */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1054Po extends AbstractC0262Dz {

    /* renamed from: b */
    public final long f11888b;

    /* renamed from: c */
    public final int f11889c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1054Po(long r4, int r6) {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L16
            p000.AbstractC1932b8.m10566f()
            int r0 = p000.AbstractC14007yB2.m36023a0(r4)
            android.graphics.BlendMode r1 = p000.AbstractC13426uh0.m34955T(r6)
            android.graphics.BlendModeColorFilter r0 = p000.AbstractC1932b8.m10564d(r0, r1)
            goto L23
        L16:
            android.graphics.PorterDuffColorFilter r0 = new android.graphics.PorterDuffColorFilter
            int r1 = p000.AbstractC14007yB2.m36023a0(r4)
            android.graphics.PorterDuff$Mode r2 = p000.AbstractC13426uh0.m34956U(r6)
            r0.<init>(r1, r2)
        L23:
            r3.<init>(r0)
            r3.f11888b = r4
            r3.f11889c = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1054Po.<init>(long, int):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054Po)) {
            return false;
        }
        C1054Po c1054Po = (C1054Po) obj;
        return C8604zz.m36409c(this.f11888b, c1054Po.f11888b) && this.f11889c == c1054Po.f11889c;
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Integer.hashCode(this.f11889c) + (Long.hashCode(this.f11888b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        GD0.m2536r(this.f11888b, ", blendMode=", sb);
        sb.append((Object) C0989Oo.m5384a(this.f11889c));
        sb.append(')');
        return sb.toString();
    }
}
