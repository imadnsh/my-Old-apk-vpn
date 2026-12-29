package p000;

import android.os.SystemClock;
import io.sentry.android.core.internal.util.C6979c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: FW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0362FW {

    /* renamed from: a */
    public long f4286a;

    /* renamed from: b */
    public int f4287b;

    /* renamed from: c */
    public Object f4288c;

    /* renamed from: d */
    public Object f4289d;

    /* renamed from: e */
    public final Object f4290e;

    public C0362FW(long j, int i) {
        this.f4289d = new AtomicInteger(0);
        this.f4290e = new AtomicLong(0L);
        this.f4288c = C6979c.f48072a;
        this.f4286a = j;
        this.f4287b = i <= 0 ? 1 : i;
    }

    /* renamed from: a */
    public boolean m2300a() {
        AtomicInteger atomicInteger = (AtomicInteger) this.f4289d;
        ((C6979c) this.f4288c).getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        AtomicLong atomicLong = (AtomicLong) this.f4290e;
        if (atomicLong.get() == 0 || atomicLong.get() + this.f4286a <= uptimeMillis) {
            atomicInteger.set(0);
            atomicLong.set(uptimeMillis);
            return false;
        }
        if (atomicInteger.incrementAndGet() < this.f4287b) {
            return false;
        }
        atomicInteger.set(0);
        return true;
    }

    public C0362FW() {
        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        this.f4286a = 0L;
        this.f4287b = 0;
        this.f4290e = new C8333vu();
    }
}
