package p000;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: gy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11193gy1 {

    /* renamed from: a */
    public static final Random f45955a = new Random();

    /* renamed from: b */
    public static final int f45956b;

    /* renamed from: c */
    public static final Random[] f45957c;

    /* renamed from: d */
    public static final ReentrantLock f45958d;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r0 > 32) goto L4;
     */
    static {
        /*
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            p000.AbstractC11193gy1.f45955a = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            r1 = 4
            if (r0 >= r1) goto L14
        L12:
            r0 = r1
            goto L19
        L14:
            r1 = 32
            if (r0 <= r1) goto L19
            goto L12
        L19:
            p000.AbstractC11193gy1.f45956b = r0
            java.util.Random[] r0 = new java.util.Random[r0]
            p000.AbstractC11193gy1.f45957c = r0
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            p000.AbstractC11193gy1.f45958d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11193gy1.<clinit>():void");
    }

    /* renamed from: a */
    public static byte[] m29924a(int i) {
        SecureRandom secureRandom;
        byte[] bArr = new byte[i];
        int id = (int) Thread.currentThread().getId();
        int i2 = f45956b;
        int i3 = id % i2;
        ReentrantLock reentrantLock = f45958d;
        reentrantLock.lock();
        try {
            Random[] randomArr = f45957c;
            if (randomArr[i3] == null) {
                String m6206D = R81.m6206D("securerandom");
                if (m6206D != null) {
                    try {
                        secureRandom = SecureRandom.getInstance(m6206D);
                    } catch (NoSuchAlgorithmException unused) {
                        secureRandom = new SecureRandom();
                    }
                } else {
                    secureRandom = new SecureRandom();
                }
                randomArr[i3] = secureRandom;
            }
            Random random = randomArr[i3];
            reentrantLock.unlock();
            random.nextBytes(bArr);
            if (i <= 0 || bArr[0] != 0) {
                return bArr;
            }
            int nextInt = f45955a.nextInt(i2);
            reentrantLock.lock();
            try {
                randomArr[nextInt] = null;
                return bArr;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
