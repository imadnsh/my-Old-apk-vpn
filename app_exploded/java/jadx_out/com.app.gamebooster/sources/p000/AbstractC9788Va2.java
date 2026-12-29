package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.PlaybackException;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.function.Supplier;

/* renamed from: Va2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9788Va2 implements Function {

    /* renamed from: f */
    public static final int f16351f;

    /* renamed from: c */
    public final InterfaceC0130C f16354c;

    /* renamed from: d */
    public final Supplier f16355d;

    /* renamed from: a */
    public long f16352a = 0;

    /* renamed from: b */
    public long f16353b = 0;

    /* renamed from: e */
    public final ReentrantLock f16356e = new ReentrantLock();

    static {
        Clock systemUTC = Clock.systemUTC();
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            i = Math.max(i, systemUTC.instant().getNano() % PlaybackException.CUSTOM_ERROR_CODE_BASE != 0 ? 2 : 1);
        }
        f16351f = i;
    }

    public AbstractC9788Va2(InterfaceC0130C interfaceC0130C, Supplier supplier) {
        this.f16354c = interfaceC0130C;
        this.f16355d = supplier;
        m7685d((Instant) supplier.get());
    }

    @Override // java.util.function.Function
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final UUID apply(Instant instant) {
        ReentrantLock reentrantLock = this.f16356e;
        reentrantLock.lock();
        try {
            if (instant != null) {
                m7685d(instant);
                return new UUID(this.f16352a, this.f16353b);
            }
            Instant instant2 = (Instant) this.f16355d.get();
            long j = this.f16352a >>> 16;
            long epochMilli = instant2.toEpochMilli();
            if (1000 > Math.abs(j - epochMilli)) {
                epochMilli = Math.max(j, epochMilli);
            }
            if (epochMilli == j) {
                mo5655b(instant2);
            } else {
                m7685d(instant2);
            }
            return new UUID(this.f16352a, this.f16353b);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: b */
    public abstract void mo5655b(Instant instant);

    /* renamed from: c */
    public final void m7684c(Instant instant) {
        if (f16351f == 1) {
            return;
        }
        long nano = ((instant.getNano() % C1848C.MICROS_PER_SECOND) << 12) / C1848C.MICROS_PER_SECOND;
        long j = this.f16352a;
        long j2 = (-61441) & j;
        long j3 = (nano & 4095) | (j & (-65536));
        if (j3 > j2) {
            j2 = j3;
        }
        this.f16352a = j2;
    }

    /* renamed from: d */
    public final void m7685d(Instant instant) {
        this.f16352a = instant.toEpochMilli() << 16;
        InterfaceC0130C interfaceC0130C = this.f16354c;
        this.f16353b = interfaceC0130C.nextLong();
        if (f16351f == 1) {
            this.f16352a = (this.f16352a & (-65536)) | interfaceC0130C.mo952F(2);
        } else {
            m7684c(instant);
        }
    }
}
