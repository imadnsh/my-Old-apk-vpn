package p000;

import java.util.Arrays;

/* renamed from: qQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12733qQ0 {

    /* renamed from: a */
    public final long f55511a;

    /* renamed from: b */
    public final float f55512b;

    /* renamed from: c */
    public final long f55513c;

    public C12733qQ0(C12570pQ0 c12570pQ0) {
        this.f55511a = c12570pQ0.f54804a;
        this.f55512b = c12570pQ0.f54805b;
        this.f55513c = c12570pQ0.f54806c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12733qQ0)) {
            return false;
        }
        C12733qQ0 c12733qQ0 = (C12733qQ0) obj;
        return this.f55511a == c12733qQ0.f55511a && this.f55512b == c12733qQ0.f55512b && this.f55513c == c12733qQ0.f55513c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f55511a), Float.valueOf(this.f55512b), Long.valueOf(this.f55513c)});
    }
}
