package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: Z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1658Z1 implements ListenableFuture {
    static final AbstractC1070Q1 ATOMIC_HELPER;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    volatile C1330U1 listeners;
    volatile Object value;
    volatile C1591Y1 waiters;
    static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger log = Logger.getLogger(AbstractC1658Z1.class.getName());

    static {
        AbstractC1070Q1 c1527x1;
        try {
            c1527x1 = new C1393V1(AtomicReferenceFieldUpdater.newUpdater(C1591Y1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1591Y1.class, C1591Y1.class, FutureC5932b.f41786b), AtomicReferenceFieldUpdater.newUpdater(AbstractC1658Z1.class, C1591Y1.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1658Z1.class, C1330U1.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1658Z1.class, Object.class, "value"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1527x1 = new C1527X1();
        }
        ATOMIC_HELPER = c1527x1;
        if (th != null) {
            log.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        NULL = new Object();
    }

    /* renamed from: b */
    public static void m8787b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            log.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: c */
    public static Object m8788c(Object obj) {
        if (obj instanceof C1138R1) {
            Throwable th = ((C1138R1) obj).f12852b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C1266T1) {
            throw new ExecutionException(((C1266T1) obj).f14315a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static void complete(AbstractC1658Z1 abstractC1658Z1) {
        C1330U1 c1330u1;
        C1330U1 c1330u12;
        C1330U1 c1330u13 = null;
        while (true) {
            C1591Y1 c1591y1 = abstractC1658Z1.waiters;
            if (ATOMIC_HELPER.mo5847c(abstractC1658Z1, c1591y1, C1591Y1.f18197c)) {
                while (c1591y1 != null) {
                    Thread thread = c1591y1.f18198a;
                    if (thread != null) {
                        c1591y1.f18198a = null;
                        LockSupport.unpark(thread);
                    }
                    c1591y1 = c1591y1.f18199b;
                }
                abstractC1658Z1.afterDone();
                do {
                    c1330u1 = abstractC1658Z1.listeners;
                } while (!ATOMIC_HELPER.mo5845a(abstractC1658Z1, c1330u1, C1330U1.f15138d));
                while (true) {
                    c1330u12 = c1330u13;
                    c1330u13 = c1330u1;
                    if (c1330u13 == null) {
                        break;
                    }
                    c1330u1 = c1330u13.f15141c;
                    c1330u13.f15141c = c1330u12;
                }
                while (c1330u12 != null) {
                    c1330u13 = c1330u12.f15141c;
                    Runnable runnable = c1330u12.f15139a;
                    if (runnable instanceof RunnableC1462W1) {
                        RunnableC1462W1 runnableC1462W1 = (RunnableC1462W1) runnable;
                        abstractC1658Z1 = runnableC1462W1.f16643a;
                        if (abstractC1658Z1.value == runnableC1462W1) {
                            if (ATOMIC_HELPER.mo5846b(abstractC1658Z1, runnableC1462W1, getFutureValue(runnableC1462W1.f16644b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m8787b(runnable, c1330u12.f15140b);
                    }
                    c1330u12 = c1330u13;
                }
                return;
            }
        }
    }

    public static Object getFutureValue(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractC1658Z1) {
            Object obj = ((AbstractC1658Z1) listenableFuture).value;
            if (!(obj instanceof C1138R1)) {
                return obj;
            }
            C1138R1 c1138r1 = (C1138R1) obj;
            return c1138r1.f12851a ? c1138r1.f12852b != null ? new C1138R1(false, c1138r1.f12852b) : C1138R1.f12850d : obj;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && isCancelled) {
            return C1138R1.f12850d;
        }
        try {
            Object uninterruptibly = getUninterruptibly(listenableFuture);
            return uninterruptibly == null ? NULL : uninterruptibly;
        } catch (CancellationException e) {
            if (isCancelled) {
                return new C1138R1(false, e);
            }
            return new C1266T1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e));
        } catch (ExecutionException e2) {
            return new C1266T1(e2.getCause());
        } catch (Throwable th) {
            return new C1266T1(th);
        }
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* renamed from: a */
    public final void m8789a(StringBuilder sb) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            sb.append("SUCCESS, result=[");
            sb.append(uninterruptibly == this ? "this future" : String.valueOf(uninterruptibly));
            sb.append(C5126m4.j.f36039e);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append(C5126m4.j.f36039e);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        checkNotNull(runnable);
        checkNotNull(executor);
        C1330U1 c1330u1 = this.listeners;
        C1330U1 c1330u12 = C1330U1.f15138d;
        if (c1330u1 != c1330u12) {
            C1330U1 c1330u13 = new C1330U1(runnable, executor);
            do {
                c1330u13.f15141c = c1330u1;
                if (ATOMIC_HELPER.mo5845a(this, c1330u1, c1330u13)) {
                    return;
                } else {
                    c1330u1 = this.listeners;
                }
            } while (c1330u1 != c1330u12);
        }
        m8787b(runnable, executor);
    }

    public void afterDone() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.value
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof p000.RunnableC1462W1
            r3 = r3 | r4
            if (r3 == 0) goto L60
            boolean r3 = p000.AbstractC1658Z1.GENERATE_CANCELLATION_CAUSES
            if (r3 == 0) goto L1f
            R1 r3 = new R1
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L26
        L1f:
            if (r8 == 0) goto L24
            R1 r3 = p000.C1138R1.f12849c
            goto L26
        L24:
            R1 r3 = p000.C1138R1.f12850d
        L26:
            r4 = r7
            r5 = r2
        L28:
            Q1 r6 = p000.AbstractC1658Z1.ATOMIC_HELPER
            boolean r6 = r6.mo5846b(r4, r0, r3)
            if (r6 == 0) goto L59
            if (r8 == 0) goto L35
            r4.interruptTask()
        L35:
            complete(r4)
            boolean r4 = r0 instanceof p000.RunnableC1462W1
            if (r4 == 0) goto L58
            W1 r0 = (p000.RunnableC1462W1) r0
            com.google.common.util.concurrent.ListenableFuture r0 = r0.f16644b
            boolean r4 = r0 instanceof p000.AbstractC1658Z1
            if (r4 == 0) goto L55
            r4 = r0
            Z1 r4 = (p000.AbstractC1658Z1) r4
            java.lang.Object r0 = r4.value
            if (r0 != 0) goto L4d
            r5 = r1
            goto L4e
        L4d:
            r5 = r2
        L4e:
            boolean r6 = r0 instanceof p000.RunnableC1462W1
            r5 = r5 | r6
            if (r5 == 0) goto L58
            r5 = r1
            goto L28
        L55:
            r0.cancel(r8)
        L58:
            return r1
        L59:
            java.lang.Object r0 = r4.value
            boolean r6 = r0 instanceof p000.RunnableC1462W1
            if (r6 != 0) goto L28
            return r5
        L60:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1658Z1.cancel(boolean):boolean");
    }

    /* renamed from: d */
    public final void m8790d(C1591Y1 c1591y1) {
        c1591y1.f18198a = null;
        while (true) {
            C1591Y1 c1591y12 = this.waiters;
            if (c1591y12 == C1591Y1.f18197c) {
                return;
            }
            C1591Y1 c1591y13 = null;
            while (c1591y12 != null) {
                C1591Y1 c1591y14 = c1591y12.f18199b;
                if (c1591y12.f18198a != null) {
                    c1591y13 = c1591y12;
                } else if (c1591y13 != null) {
                    c1591y13.f18199b = c1591y14;
                    if (c1591y13.f18198a == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.mo5847c(this, c1591y12, c1591y14)) {
                    break;
                }
                c1591y12 = c1591y14;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        boolean z;
        C1591Y1 c1591y1 = C1591Y1.f18197c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof RunnableC1462W1))) {
            return m8788c(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1591Y1 c1591y12 = this.waiters;
            if (c1591y12 != c1591y1) {
                C1591Y1 c1591y13 = new C1591Y1();
                z = true;
                do {
                    AbstractC1070Q1 abstractC1070Q1 = ATOMIC_HELPER;
                    abstractC1070Q1.mo5848d(c1591y13, c1591y12);
                    if (abstractC1070Q1.mo5847c(this, c1591y12, c1591y13)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m8790d(c1591y13);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC1462W1))) {
                                return m8788c(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m8790d(c1591y13);
                    } else {
                        c1591y12 = this.waiters;
                    }
                } while (c1591y12 != c1591y1);
            }
            return m8788c(this.value);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.value;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof RunnableC1462W1))) {
                return m8788c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC1658Z1 = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Waited ", " ");
        m4815v.append(timeUnit.toString().toLowerCase(locale));
        String sb = m4815v.toString();
        if (nanos + 1000 < 0) {
            String m4593j = AbstractC0804Lz.m4593j(sb, " (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z2 = (convert == 0 || nanos2 > 1000) ? z : false;
            if (convert > 0) {
                String str = m4593j + convert + " " + lowerCase;
                if (z2) {
                    str = AbstractC0804Lz.m4593j(str, ",");
                }
                m4593j = AbstractC0804Lz.m4593j(str, " ");
            }
            if (z2) {
                m4593j = m4593j + nanos2 + " nanoseconds ";
            }
            sb = AbstractC0804Lz.m4593j(m4593j, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(AbstractC0804Lz.m4593j(sb, " but future completed as timeout expired"));
        }
        throw new TimeoutException(AbstractC8323vk.m35212w(sb, " for ", abstractC1658Z1));
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof C1138R1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof RunnableC1462W1)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        Object obj = this.value;
        if (obj instanceof RunnableC1462W1) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ListenableFuture listenableFuture = ((RunnableC1462W1) obj).f16644b;
            return AbstractC0804Lz.m4595l(listenableFuture == this ? "this future" : String.valueOf(listenableFuture), C5126m4.j.f36039e, sb);
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.mo5846b(this, null, obj)) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.mo5846b(this, null, new C1266T1((Throwable) checkNotNull(th)))) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setFuture(ListenableFuture listenableFuture) {
        C1266T1 c1266t1;
        checkNotNull(listenableFuture);
        Object obj = this.value;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (ATOMIC_HELPER.mo5846b(this, null, getFutureValue(listenableFuture))) {
                    complete(this);
                    return true;
                }
                return false;
            }
            RunnableC1462W1 runnableC1462W1 = new RunnableC1462W1(this, listenableFuture);
            if (ATOMIC_HELPER.mo5846b(this, null, runnableC1462W1)) {
                try {
                    listenableFuture.addListener(runnableC1462W1, EnumC1555XT.f17686a);
                    return true;
                } catch (Throwable th) {
                    try {
                        c1266t1 = new C1266T1(th);
                    } catch (Throwable unused) {
                        c1266t1 = C1266T1.f14314b;
                    }
                    ATOMIC_HELPER.mo5846b(this, runnableC1462W1, c1266t1);
                    return true;
                }
            }
            obj = this.value;
        }
        if (obj instanceof C1138R1) {
            listenableFuture.cancel(((C1138R1) obj).f12851a);
        }
        return false;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m8789a(sb);
        } else {
            try {
                str = pendingToString();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                AbstractC0804Lz.m4606w("PENDING, info=[", str, sb, C5126m4.j.f36039e);
            } else if (isDone()) {
                m8789a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof C1138R1) && ((C1138R1) obj).f12851a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        Object obj;
        C1591Y1 c1591y1 = C1591Y1.f18197c;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1462W1))) {
                return m8788c(obj2);
            }
            C1591Y1 c1591y12 = this.waiters;
            if (c1591y12 != c1591y1) {
                C1591Y1 c1591y13 = new C1591Y1();
                do {
                    AbstractC1070Q1 abstractC1070Q1 = ATOMIC_HELPER;
                    abstractC1070Q1.mo5848d(c1591y13, c1591y12);
                    if (abstractC1070Q1.mo5847c(this, c1591y12, c1591y13)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                m8790d(c1591y13);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1462W1))));
                        return m8788c(obj);
                    }
                    c1591y12 = this.waiters;
                } while (c1591y12 != c1591y1);
            }
            return m8788c(this.value);
        }
        throw new InterruptedException();
    }
}
