package p000;

import java.util.Map;

/* renamed from: Pg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9476Pg0 {

    /* renamed from: a */
    public final Map f11744a;

    /* renamed from: b */
    public final Map f11745b;

    public C9476Pg0(Map map, Map map2) {
        this.f11744a = map;
        this.f11745b = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9476Pg0)) {
            return false;
        }
        C9476Pg0 c9476Pg0 = (C9476Pg0) obj;
        return AbstractC10379bz0.m10859k(this.f11744a, c9476Pg0.f11744a) && AbstractC10379bz0.m10859k(this.f11745b, c9476Pg0.f11745b);
    }

    public final int hashCode() {
        return this.f11745b.hashCode() + (this.f11744a.hashCode() * 31);
    }

    public final String toString() {
        return "State(receiverToProviderName=" + this.f11744a + ", providerNameToReceivers=" + this.f11745b + ')';
    }
}
