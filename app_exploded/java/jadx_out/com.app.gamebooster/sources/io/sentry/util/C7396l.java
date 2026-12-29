package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.sentry.util.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7396l implements Serializable {

    /* renamed from: c */
    public static final AtomicLong f49427c = new AtomicLong(System.nanoTime());

    /* renamed from: a */
    public long f49428a;

    /* renamed from: b */
    public final long f49429b;

    public C7396l() {
        long m31298a = m31298a();
        long m31298a2 = (m31298a() << 1) | 1;
        this.f49429b = m31298a2;
        this.f49428a = m31298a2 + m31298a;
    }

    /* renamed from: a */
    public static long m31298a() {
        AtomicLong atomicLong;
        long j;
        long j2;
        do {
            atomicLong = f49427c;
            j = atomicLong.get();
            long j3 = (j >> 12) ^ j;
            long j4 = j3 ^ (j3 << 25);
            j2 = (j4 ^ (j4 >> 27)) * 2685821657736338717L;
        } while (!atomicLong.compareAndSet(j, j2));
        return j2;
    }

    /* renamed from: b */
    public final void m31299b(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            this.f49428a = (this.f49428a * 6364136223846793005L) + this.f49429b;
            bArr[i] = (byte) ((((r1 >>> 22) ^ r1) >>> ((int) ((r1 >>> 61) + 22))) >>> 24);
        }
    }

    /* renamed from: c */
    public final double m31300c() {
        long j = this.f49428a * 6364136223846793005L;
        long j2 = this.f49429b;
        long j3 = j + j2;
        long j4 = (((j3 >>> 22) ^ j3) >>> ((int) ((j3 >>> 61) + 22))) & 4294967295L;
        this.f49428a = (j3 * 6364136223846793005L) + j2;
        return (((j4 >>> 6) << 27) + (((((r0 >>> 22) ^ r0) >>> ((int) ((r0 >>> 61) + 22))) & 4294967295L) >>> 5)) / 9.007199254740992E15d;
    }
}
