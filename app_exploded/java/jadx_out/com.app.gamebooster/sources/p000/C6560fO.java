package p000;

import java.util.concurrent.TimeUnit;

/* renamed from: fO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6560fO implements InterfaceC12024m32 {

    /* renamed from: a */
    public static final long f44945a = TimeUnit.MINUTES.toMillis(5);

    @Override // p000.InterfaceC12024m32
    public final Object get() {
        int min = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        int i = min < 16777216 ? 1048576 : min < 33554432 ? 2097152 : 4194304;
        return new C10792eZ0(i, Integer.MAX_VALUE, i, f44945a, i / 8);
    }
}
