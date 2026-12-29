package p000;

/* renamed from: vw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13636vw2 extends AbstractC11656jp2 {

    /* renamed from: c */
    public final String f59411c;

    public C13636vw2(String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        this.f59411c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13636vw2) && AbstractC10379bz0.m10859k(this.f59411c, ((C13636vw2) obj).f59411c);
    }

    public final int hashCode() {
        return this.f59411c.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("Error(errorMessage=", this.f59411c, ")");
    }
}
