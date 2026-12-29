package p000;

import android.app.PendingIntent;

/* renamed from: jB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11559jB2 extends II1 {

    /* renamed from: a */
    public final PendingIntent f49862a;

    /* renamed from: b */
    public final boolean f49863b;

    public C11559jB2(PendingIntent pendingIntent, boolean z) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f49862a = pendingIntent;
        this.f49863b = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof II1) {
            II1 ii1 = (II1) obj;
            if (this.f49862a.equals(((C11559jB2) ii1).f49862a)) {
                if (this.f49863b == ((C11559jB2) ii1).f49863b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f49862a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f49863b ? 1237 : 1231);
    }

    public final String toString() {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("ReviewInfo{pendingIntent=", this.f49862a.toString(), ", isNoOp=");
        m4597n.append(this.f49863b);
        m4597n.append("}");
        return m4597n.toString();
    }
}
