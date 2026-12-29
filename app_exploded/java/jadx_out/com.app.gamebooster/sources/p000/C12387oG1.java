package p000;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: oG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12387oG1 implements InterfaceC0149CG {

    /* renamed from: a */
    public final float f53889a;

    public C12387oG1(float f) {
        this.f53889a = f;
    }

    @Override // p000.InterfaceC0149CG
    /* renamed from: a */
    public final float mo1136a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f53889a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12387oG1) && this.f53889a == ((C12387oG1) obj).f53889a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f53889a)});
    }

    public final String toString() {
        return AbstractC0804Lz.m4590g((int) (this.f53889a * 100.0f), "%", new StringBuilder());
    }
}
