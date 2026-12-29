package p000;

import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: KU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0706KU {

    /* renamed from: a */
    public final DisplayCutout f7975a;

    public C0706KU(DisplayCutout displayCutout) {
        this.f7975a = displayCutout;
    }

    /* renamed from: a */
    public final C9670Sw0 m4133a() {
        return Build.VERSION.SDK_INT >= 30 ? C9670Sw0.m6814d(AbstractC1331U2.m7218e(this.f7975a)) : C9670Sw0.f14251e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0706KU.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f7975a, ((C0706KU) obj).f7975a);
    }

    public final int hashCode() {
        int hashCode;
        hashCode = this.f7975a.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f7975a + "}";
    }
}
