package p000;

/* renamed from: vq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13618vq2 implements InterfaceC13944xq2 {

    /* renamed from: a */
    public final Object f59370a;

    public C13618vq2(Object obj) {
        this.f59370a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13618vq2) && AbstractC10379bz0.m10859k(this.f59370a, ((C13618vq2) obj).f59370a);
    }

    public final int hashCode() {
        Object obj = this.f59370a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return AbstractC8323vk.m35203n("SessionEnded(status=", C11574jI1.m31479b(this.f59370a), ")");
    }
}
