package p000;

import java.util.List;

/* renamed from: Ji1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9157Ji1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final List f7360a;

    public C9157Ji1(List list) {
        AbstractC10379bz0.m10865q(list, "value");
        this.f7360a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9157Ji1) && AbstractC10379bz0.m10859k(this.f7360a, ((C9157Ji1) obj).f7360a);
    }

    public final int hashCode() {
        return this.f7360a.hashCode();
    }

    public final String toString() {
        return "SetMonitorTypes(value=" + this.f7360a + ")";
    }
}
