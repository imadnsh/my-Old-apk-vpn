package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8340w implements InterfaceC0149CG {

    /* renamed from: a */
    public final float f59440a;

    public C8340w(float f) {
        this.f59440a = f;
    }

    @Override // p000.InterfaceC0149CG
    /* renamed from: a */
    public final float mo1136a(RectF rectF) {
        return this.f59440a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8340w) && this.f59440a == ((C8340w) obj).f59440a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f59440a)});
    }

    public final String toString() {
        return this.f59440a + "px";
    }
}
