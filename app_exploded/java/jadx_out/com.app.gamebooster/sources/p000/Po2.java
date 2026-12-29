package p000;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Po2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicInteger f11895a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f11896b;

    /* renamed from: c */
    public final /* synthetic */ Xx2 f11897c;

    /* renamed from: d */
    public final /* synthetic */ AtomicBoolean f11898d;

    /* renamed from: e */
    public final /* synthetic */ AtomicReference f11899e;

    /* renamed from: f */
    public final /* synthetic */ AtomicBoolean f11900f;

    public Po2(AtomicInteger atomicInteger, CountDownLatch countDownLatch, Xx2 xx2, AtomicBoolean atomicBoolean, AtomicReference atomicReference, AtomicBoolean atomicBoolean2) {
        this.f11895a = atomicInteger;
        this.f11896b = countDownLatch;
        this.f11897c = xx2;
        this.f11898d = atomicBoolean;
        this.f11899e = atomicReference;
        this.f11900f = atomicBoolean2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean = this.f11900f;
        boolean compareAndSet = this.f11895a.compareAndSet(0, 1);
        CountDownLatch countDownLatch = this.f11896b;
        if (!compareAndSet) {
            countDownLatch.countDown();
            return;
        }
        try {
            this.f11897c.m8347a0(this.f11898d);
        } finally {
            try {
            } finally {
            }
        }
    }
}
