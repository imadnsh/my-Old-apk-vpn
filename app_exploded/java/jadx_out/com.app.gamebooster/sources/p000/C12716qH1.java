package p000;

import okhttp3.Request;

/* renamed from: qH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12716qH1 {

    /* renamed from: a */
    public Request f55425a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12716qH1) && AbstractC10379bz0.m10859k(this.f55425a, ((C12716qH1) obj).f55425a);
    }

    public final int hashCode() {
        Request request = this.f55425a;
        if (request == null) {
            return 0;
        }
        return request.hashCode();
    }

    public final String toString() {
        return "RequestHolder(request=" + this.f55425a + ")";
    }
}
