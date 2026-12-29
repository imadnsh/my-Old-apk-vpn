package p000;

/* renamed from: Ii1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9103Ii1 implements InterfaceC9589Ri1 {

    /* renamed from: a */
    public final String f6547a;

    public C9103Ii1(String str) {
        this.f6547a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9103Ii1) && AbstractC10379bz0.m10859k(this.f6547a, ((C9103Ii1) obj).f6547a);
    }

    public final int hashCode() {
        return this.f6547a.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("SetGameImage(value=", this.f6547a, ")");
    }
}
