package p000;

import java.util.List;

/* renamed from: y91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14000y91 {

    /* renamed from: a */
    public final C7576kx f60948a;

    /* renamed from: b */
    public final List f60949b;

    public C14000y91(C7576kx c7576kx, List list) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        this.f60948a = c7576kx;
        this.f60949b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14000y91)) {
            return false;
        }
        C14000y91 c14000y91 = (C14000y91) obj;
        return AbstractC10379bz0.m10859k(this.f60948a, c14000y91.f60948a) && AbstractC10379bz0.m10859k(this.f60949b, c14000y91.f60949b);
    }

    public final int hashCode() {
        return this.f60949b.hashCode() + (this.f60948a.hashCode() * 31);
    }

    public final String toString() {
        return "ClassRequest(classId=" + this.f60948a + ", typeParametersCount=" + this.f60949b + ')';
    }
}
