package p000;

/* renamed from: m20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12019m20 implements InterfaceC12674q20 {

    /* renamed from: a */
    public final String f52035a;

    public C12019m20(String str) {
        this.f52035a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12019m20) && AbstractC10379bz0.m10859k(this.f52035a, ((C12019m20) obj).f52035a);
    }

    public final int hashCode() {
        return this.f52035a.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("Failed(message=", this.f52035a, ")");
    }
}
