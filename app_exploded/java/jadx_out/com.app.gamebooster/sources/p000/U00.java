package p000;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U00 {

    /* renamed from: a */
    public final WU1 f15130a;

    /* renamed from: b */
    public final Executor f15131b;

    public U00(WU1 wu1, Executor executor) {
        this.f15130a = wu1;
        this.f15131b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof U00) {
            return this.f15130a.equals(((U00) obj).f15130a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15130a.hashCode();
    }
}
