package p000;

import com.ironsource.C5266r2;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class W91 {

    /* renamed from: a */
    public boolean f16769a;

    /* renamed from: b */
    public Object f16770b;

    /* renamed from: c */
    public Object f16771c;

    /* renamed from: d */
    public Object f16772d;

    public W91(Class cls) {
        UUID randomUUID = UUID.randomUUID();
        AbstractC10379bz0.m10864p(randomUUID, "randomUUID()");
        this.f16770b = randomUUID;
        String uuid = ((UUID) this.f16770b).toString();
        AbstractC10379bz0.m10864p(uuid, "id.toString()");
        this.f16771c = new C12655pv2(uuid, (Vu2) null, cls.getName(), (String) null, (C8093sJ) null, (C8093sJ) null, 0L, 0L, 0L, (C7876pE) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(1));
        AbstractC7626li.m32276N0(strArr, linkedHashSet);
        this.f16772d = linkedHashSet;
    }

    /* renamed from: a */
    public abstract void mo6667a(C1320Ts c1320Ts);

    /* renamed from: b */
    public AbstractC12000lv2 m7862b() {
        AbstractC12000lv2 mo7863c = mo7863c();
        C7876pE c7876pE = ((C12655pv2) this.f16771c).f55196j;
        boolean z = c7876pE.m33189a() || c7876pE.f54650d || c7876pE.f54648b || c7876pE.f54649c;
        C12655pv2 c12655pv2 = (C12655pv2) this.f16771c;
        if (c12655pv2.f55203q) {
            if (z) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            if (c12655pv2.f55193g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed");
            }
        }
        UUID randomUUID = UUID.randomUUID();
        AbstractC10379bz0.m10864p(randomUUID, "randomUUID()");
        this.f16770b = randomUUID;
        String uuid = randomUUID.toString();
        AbstractC10379bz0.m10864p(uuid, "id.toString()");
        C12655pv2 c12655pv22 = (C12655pv2) this.f16771c;
        AbstractC10379bz0.m10865q(c12655pv22, C5266r2.f37146d);
        this.f16771c = new C12655pv2(uuid, c12655pv22.f55188b, c12655pv22.f55189c, c12655pv22.f55190d, new C8093sJ(c12655pv22.f55191e), new C8093sJ(c12655pv22.f55192f), c12655pv22.f55193g, c12655pv22.f55194h, c12655pv22.f55195i, new C7876pE(c12655pv22.f55196j), c12655pv22.f55197k, c12655pv22.f55198l, c12655pv22.f55199m, c12655pv22.f55200n, c12655pv22.f55201o, c12655pv22.f55202p, c12655pv22.f55203q, c12655pv22.f55204r, c12655pv22.f55205s, c12655pv22.f55207u, c12655pv22.f55208v, c12655pv22.f55209w, 524288);
        return mo7863c;
    }

    /* renamed from: c */
    public abstract AbstractC12000lv2 mo7863c();

    /* renamed from: d */
    public abstract String mo6668d();

    /* renamed from: e */
    public abstract W91 mo7864e();

    /* renamed from: f */
    public W91 m7865f() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC8432xM.m35732r(1, "backoffPolicy");
        AbstractC10379bz0.m10865q(timeUnit, "timeUnit");
        this.f16769a = true;
        C12655pv2 c12655pv2 = (C12655pv2) this.f16771c;
        c12655pv2.f55198l = 1;
        long millis = timeUnit.toMillis(10000L);
        String str = C12655pv2.f55185x;
        if (millis > 18000000) {
            C13996y80.m35989h().m35996m(str, "Backoff delay duration exceeds maximum value");
        }
        if (millis < 10000) {
            C13996y80.m35989h().m35996m(str, "Backoff delay duration less than minimum value");
        }
        c12655pv2.f55199m = C10987fk0.m29589s(millis, 10000L, 18000000L);
        return (C10181an1) this;
    }

    /* renamed from: g */
    public W91 m7866g(long j, TimeUnit timeUnit) {
        AbstractC10379bz0.m10865q(timeUnit, "timeUnit");
        ((C12655pv2) this.f16771c).f55193g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > ((C12655pv2) this.f16771c).f55193g) {
            return mo7864e();
        }
        throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
    }

    /* renamed from: h */
    public W91 m7867h(C8093sJ c8093sJ) {
        AbstractC10379bz0.m10865q(c8093sJ, "inputData");
        ((C12655pv2) this.f16771c).f55191e = c8093sJ;
        return mo7864e();
    }

    public W91() {
        this.f16769a = false;
    }
}
