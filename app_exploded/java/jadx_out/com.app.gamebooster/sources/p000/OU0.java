package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OU0 {

    /* renamed from: a */
    public final C13393uU0 f10912a;

    /* renamed from: b */
    public final Throwable f10913b;

    public OU0(C13393uU0 c13393uU0) {
        this.f10912a = c13393uU0;
        this.f10913b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OU0)) {
            return false;
        }
        OU0 ou0 = (OU0) obj;
        C13393uU0 c13393uU0 = this.f10912a;
        if (c13393uU0 != null && c13393uU0.equals(ou0.f10912a)) {
            return true;
        }
        Throwable th = this.f10913b;
        if (th == null || ou0.f10913b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10912a, this.f10913b});
    }

    public OU0(Throwable th) {
        this.f10913b = th;
        this.f10912a = null;
    }
}
