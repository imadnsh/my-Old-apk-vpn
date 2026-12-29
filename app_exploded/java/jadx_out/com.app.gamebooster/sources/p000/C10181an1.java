package p000;

import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: an1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10181an1 extends W91 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10181an1(Class cls, long j) {
        super(cls);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        AbstractC10379bz0.m10865q(timeUnit, "repeatIntervalTimeUnit");
        C12655pv2 c12655pv2 = (C12655pv2) this.f16771c;
        long millis = timeUnit.toMillis(j);
        c12655pv2.getClass();
        String str = C12655pv2.f55185x;
        if (millis < 900000) {
            C13996y80.m35989h().m35996m(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j2 = millis < 900000 ? 900000L : millis;
        long j3 = millis < 900000 ? 900000L : millis;
        if (j2 < 900000) {
            C13996y80.m35989h().m35996m(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        c12655pv2.f55194h = j2 >= 900000 ? j2 : 900000L;
        if (j3 < 300000) {
            C13996y80.m35989h().m35996m(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j3 > c12655pv2.f55194h) {
            C13996y80.m35989h().m35996m(str, "Flex duration greater than interval duration; Changed to " + j2);
        }
        c12655pv2.f55195i = C10987fk0.m29589s(j3, 300000L, c12655pv2.f55194h);
    }

    @Override // p000.W91
    /* renamed from: c */
    public final AbstractC12000lv2 mo7863c() {
        if (this.f16769a && ((C12655pv2) this.f16771c).f55196j.f54649c) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
        C12655pv2 c12655pv2 = (C12655pv2) this.f16771c;
        if (c12655pv2.f55203q) {
            throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
        }
        return new C10344bn1((UUID) this.f16770b, c12655pv2, (LinkedHashSet) this.f16772d);
    }

    @Override // p000.W91
    /* renamed from: e */
    public final W91 mo7864e() {
        return this;
    }
}
