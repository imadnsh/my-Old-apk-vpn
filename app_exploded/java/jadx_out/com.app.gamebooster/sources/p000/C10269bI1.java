package p000;

import android.content.res.Resources;
import java.util.Objects;

/* renamed from: bI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10269bI1 {

    /* renamed from: a */
    public final Resources f21738a;

    /* renamed from: b */
    public final Resources.Theme f21739b;

    public C10269bI1(Resources resources, Resources.Theme theme) {
        this.f21738a = resources;
        this.f21739b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C10269bI1.class == obj.getClass()) {
            C10269bI1 c10269bI1 = (C10269bI1) obj;
            if (this.f21738a.equals(c10269bI1.f21738a) && Objects.equals(this.f21739b, c10269bI1.f21739b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f21738a, this.f21739b);
    }
}
