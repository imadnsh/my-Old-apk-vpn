package p000;

import android.app.ActivityManager;
import java.util.concurrent.TimeUnit;

/* renamed from: tN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8167tN implements InterfaceC12024m32 {

    /* renamed from: b */
    public static final long f57677b = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: a */
    public final ActivityManager f57678a;

    public C8167tN(ActivityManager activityManager) {
        this.f57678a = activityManager;
    }

    @Override // p000.InterfaceC12024m32
    public final Object get() {
        int min = Math.min(this.f57678a.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        return new C10792eZ0(min < 33554432 ? 4194304 : min < 67108864 ? 6291456 : min / 4, 256, Integer.MAX_VALUE, f57677b, Integer.MAX_VALUE);
    }
}
