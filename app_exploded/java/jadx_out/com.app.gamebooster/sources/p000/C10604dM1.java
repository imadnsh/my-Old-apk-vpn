package p000;

/* renamed from: dM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10604dM1 {

    /* renamed from: a */
    public final String f43318a;

    public C10604dM1(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f43318a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10604dM1) && AbstractC10379bz0.m10859k(this.f43318a, ((C10604dM1) obj).f43318a);
    }

    public final int hashCode() {
        return this.f43318a.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("Invalid(message=", this.f43318a, ")");
    }
}
