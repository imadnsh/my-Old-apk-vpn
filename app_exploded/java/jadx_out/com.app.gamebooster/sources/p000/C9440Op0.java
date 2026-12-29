package p000;

/* renamed from: Op0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9440Op0 implements InterfaceC9494Pp0 {

    /* renamed from: a */
    public final String f11157a;

    public C9440Op0(String str) {
        this.f11157a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9440Op0) && AbstractC10379bz0.m10859k(this.f11157a, ((C9440Op0) obj).f11157a);
    }

    public final int hashCode() {
        return this.f11157a.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("Update(metricsJson=", this.f11157a, ")");
    }
}
