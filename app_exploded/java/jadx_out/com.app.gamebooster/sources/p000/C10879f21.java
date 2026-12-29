package p000;

import android.animation.TimeInterpolator;
import org.apache.commons.p027io.IOUtils;

/* renamed from: f21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10879f21 {

    /* renamed from: a */
    public long f44596a;

    /* renamed from: b */
    public long f44597b;

    /* renamed from: c */
    public TimeInterpolator f44598c;

    /* renamed from: d */
    public int f44599d;

    /* renamed from: e */
    public int f44600e;

    /* renamed from: a */
    public final TimeInterpolator m29281a() {
        TimeInterpolator timeInterpolator = this.f44598c;
        return timeInterpolator != null ? timeInterpolator : AbstractC7547kd.f51028b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10879f21)) {
            return false;
        }
        C10879f21 c10879f21 = (C10879f21) obj;
        if (this.f44596a == c10879f21.f44596a && this.f44597b == c10879f21.f44597b && this.f44599d == c10879f21.f44599d && this.f44600e == c10879f21.f44600e) {
            return m29281a().getClass().equals(c10879f21.m29281a().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f44596a;
        long j2 = this.f44597b;
        return ((((m29281a().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.f44599d) * 31) + this.f44600e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(C10879f21.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.f44596a);
        sb.append(" duration: ");
        sb.append(this.f44597b);
        sb.append(" interpolator: ");
        sb.append(m29281a().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.f44599d);
        sb.append(" repeatMode: ");
        return AbstractC0804Lz.m4590g(this.f44600e, "}\n", sb);
    }
}
