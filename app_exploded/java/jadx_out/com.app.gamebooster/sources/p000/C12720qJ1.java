package p000;

/* renamed from: qJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12720qJ1 {

    /* renamed from: a */
    public final int f55431a;

    public final boolean equals(Object obj) {
        if (obj instanceof C12720qJ1) {
            return this.f55431a == ((C12720qJ1) obj).f55431a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55431a);
    }

    public final String toString() {
        int i = this.f55431a;
        return i == 0 ? "Button" : i == 1 ? "Checkbox" : i == 2 ? "Switch" : i == 3 ? "RadioButton" : i == 4 ? "Tab" : i == 5 ? "Image" : i == 6 ? "DropdownList" : i == 7 ? "Picker" : i == 8 ? "Carousel" : "Unknown";
    }
}
