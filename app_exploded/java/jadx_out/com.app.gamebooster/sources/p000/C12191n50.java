package p000;

/* renamed from: n50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12191n50 {

    /* renamed from: a */
    public final InterfaceC10978fh0 f52937a;

    /* renamed from: b */
    public final InterfaceC10978fh0 f52938b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C12191n50(p000.InterfaceC10978fh0 r2, int r3) {
        /*
            r1 = this;
            r3 = r3 & 2
            dh0 r0 = p000.C10652dh0.f43526a
            if (r3 == 0) goto L7
            r2 = r0
        L7:
            r1.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12191n50.<init>(fh0, int):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12191n50)) {
            return false;
        }
        C12191n50 c12191n50 = (C12191n50) obj;
        return AbstractC10379bz0.m10859k(this.f52937a, c12191n50.f52937a) && AbstractC10379bz0.m10859k(this.f52938b, c12191n50.f52938b);
    }

    public final int hashCode() {
        return this.f52938b.hashCode() + (this.f52937a.hashCode() * 31);
    }

    public final String toString() {
        return "ExtractedSizeModifiers(sizeModifiers=" + this.f52937a + ", nonSizeModifiers=" + this.f52938b + ')';
    }

    public C12191n50(InterfaceC10978fh0 interfaceC10978fh0, InterfaceC10978fh0 interfaceC10978fh02) {
        this.f52937a = interfaceC10978fh0;
        this.f52938b = interfaceC10978fh02;
    }
}
