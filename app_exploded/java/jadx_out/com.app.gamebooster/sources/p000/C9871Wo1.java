package p000;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* renamed from: Wo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9871Wo1 extends AbstractC0740L1 {
    @Override // p000.AbstractC10541cy1
    /* renamed from: e */
    public final long mo8015e(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // p000.AbstractC10541cy1
    /* renamed from: f */
    public final long mo8016f(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // p000.AbstractC0740L1
    /* renamed from: g */
    public final Random mo4230g() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        AbstractC10379bz0.m10864p(current, "current(...)");
        return current;
    }
}
