package p000;

import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M81 {

    /* renamed from: a */
    public final C7875pD f9190a;

    /* renamed from: b */
    public final LinkedHashMap f9191b;

    public M81(InterfaceC11817kp0 interfaceC11817kp0, C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f9190a = c7875pD;
        this.f9191b = new LinkedHashMap();
    }

    /* renamed from: a */
    public final boolean m4644a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        Long l = (Long) this.f9191b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue() >= ((C7791oD) this.f9190a.m32482a()).getOpRepoPostCreateDelay();
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m4645b(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        Long l = (Long) this.f9191b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue() <= ((C7791oD) this.f9190a.m32482a()).getOpRepoPostCreateRetryUpTo();
        }
        return false;
    }
}
