package p000;

import androidx.media3.common.util.Assertions;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UO1 {

    /* renamed from: a */
    public final XO1 f15387a;

    /* renamed from: b */
    public final XO1 f15388b;

    public UO1(XO1 xo1, XO1 xo12) {
        this.f15387a = (XO1) Assertions.checkNotNull(xo1);
        this.f15388b = (XO1) Assertions.checkNotNull(xo12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && UO1.class == obj.getClass()) {
            UO1 uo1 = (UO1) obj;
            if (this.f15387a.equals(uo1.f15387a) && this.f15388b.equals(uo1.f15388b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f15388b.hashCode() + (this.f15387a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        XO1 xo1 = this.f15387a;
        sb.append(xo1);
        XO1 xo12 = this.f15388b;
        if (xo1.equals(xo12)) {
            str = "";
        } else {
            str = ", " + xo12;
        }
        return AbstractC0804Lz.m4595l(str, C5126m4.j.f36039e, sb);
    }
}
