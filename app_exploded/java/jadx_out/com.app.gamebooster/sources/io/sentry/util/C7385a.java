package io.sentry.util;

import io.sentry.InterfaceC7243m0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: io.sentry.util.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7385a implements InterfaceC7243m0 {

    /* renamed from: b */
    public static final AtomicReferenceFieldUpdater f49412b = AtomicReferenceFieldUpdater.newUpdater(C7385a.class, ReentrantLock.class, "a");

    /* renamed from: a */
    public volatile ReentrantLock f49413a;

    /* renamed from: c */
    public final void m31259c() {
        ReentrantLock reentrantLock = this.f49413a;
        if (reentrantLock == null) {
            reentrantLock = new ReentrantLock();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f49412b;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, reentrantLock)) {
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    reentrantLock = this.f49413a;
                    AbstractC7386b.m31279t(reentrantLock, "lock must have been set by the winning thread");
                    break;
                }
            }
        }
        reentrantLock.lock();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f49413a;
        AbstractC7386b.m31279t(reentrantLock, "close() called before acquire()");
        reentrantLock.unlock();
    }
}
