package p000;

/* renamed from: o20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12345o20 implements InterfaceC12674q20 {

    /* renamed from: a */
    public final String f53709a;

    public C12345o20(String str) {
        this.f53709a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12345o20) && AbstractC10379bz0.m10859k(this.f53709a, ((C12345o20) obj).f53709a);
    }

    public final int hashCode() {
        return this.f53709a.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("InvalidUrl(message=", this.f53709a, ")");
    }
}
