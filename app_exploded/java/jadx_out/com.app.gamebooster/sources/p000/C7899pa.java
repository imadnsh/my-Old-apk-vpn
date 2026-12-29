package p000;

/* renamed from: pa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7899pa implements InterfaceC9657Sp1 {

    /* renamed from: b */
    public final int f54911b;

    public C7899pa(int i) {
        this.f54911b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7899pa.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f54911b == ((C7899pa) obj).f54911b;
    }

    public final int hashCode() {
        return this.f54911b;
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("AndroidPointerIcon(type="), this.f54911b, ')');
    }
}
