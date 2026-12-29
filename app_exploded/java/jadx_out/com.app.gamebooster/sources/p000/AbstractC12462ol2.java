package p000;

import java.util.UUID;

/* renamed from: ol2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC12462ol2 {

    /* renamed from: a */
    public final long f54258a;

    public AbstractC12462ol2() {
        this.f54258a = 0 << 12;
    }

    /* renamed from: a */
    public abstract UUID mo6038a();

    /* renamed from: b */
    public final UUID m33080b(long j, long j2) {
        return new UUID((j & (-61441)) | this.f54258a, (j2 & 4611686018427387903L) | Long.MIN_VALUE);
    }

    public AbstractC12462ol2(int i) {
        this.f54258a = AbstractC0804Lz.m4582A(i) << 12;
    }
}
