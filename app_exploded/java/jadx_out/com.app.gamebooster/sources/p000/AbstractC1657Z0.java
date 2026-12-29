package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.Locale;
import java.util.Objects;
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

/* renamed from: Z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1657Z0 extends AbstractC13151sy0 implements ListenableFuture {
    private static final AbstractC0067B0 ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final C14190zM0 log;
    private volatile C0530I0 listeners;
    private volatile Object value;
    private volatile C1526X0 waiters;

    static {
        boolean z;
        Throwable th;
        AbstractC0067B0 c0936o0;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        GENERATE_CANCELLATION_CAUSES = z;
        log = new C14190zM0(AbstractC1657Z0.class);
        Throwable th2 = null;
        try {
            c0936o0 = new C1461W0();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                c0936o0 = new C0668K0(AtomicReferenceFieldUpdater.newUpdater(C1526X0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1526X0.class, C1526X0.class, FutureC5932b.f41786b), AtomicReferenceFieldUpdater.newUpdater(AbstractC1657Z0.class, C1526X0.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1657Z0.class, C0530I0.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1657Z0.class, Object.class, "value"));
            } catch (Error | Exception e2) {
                th2 = e2;
                c0936o0 = new C0936O0();
            }
        }
        ATOMIC_HELPER = c0936o0;
        if (th2 != null) {
            C14190zM0 c14190zM0 = log;
            Logger m36307a = c14190zM0.m36307a();
            Level level = Level.SEVERE;
            m36307a.log(level, "UnsafeAtomicHelper is broken!", th);
            c14190zM0.m36307a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        NULL = new Object();
    }

    /* renamed from: c */
    public static void m8780c(AbstractC1657Z0 abstractC1657Z0, boolean z) {
        C0530I0 c0530i0 = null;
        while (true) {
            abstractC1657Z0.getClass();
            for (C1526X0 mo418e = ATOMIC_HELPER.mo418e(abstractC1657Z0); mo418e != null; mo418e = mo418e.f17356b) {
                Thread thread = mo418e.f17355a;
                if (thread != null) {
                    mo418e.f17355a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                abstractC1657Z0.interruptTask();
                z = false;
            }
            abstractC1657Z0.afterDone();
            C0530I0 c0530i02 = c0530i0;
            C0530I0 mo417d = ATOMIC_HELPER.mo417d(abstractC1657Z0);
            C0530I0 c0530i03 = c0530i02;
            while (mo417d != null) {
                C0530I0 c0530i04 = mo417d.f6144c;
                mo417d.f6144c = c0530i03;
                c0530i03 = mo417d;
                mo417d = c0530i04;
            }
            while (c0530i03 != null) {
                c0530i0 = c0530i03.f6144c;
                Runnable runnable = c0530i03.f6142a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC0806M0) {
                    RunnableC0806M0 runnableC0806M0 = (RunnableC0806M0) runnable;
                    abstractC1657Z0 = runnableC0806M0.f9096a;
                    if (abstractC1657Z0.value == runnableC0806M0) {
                        if (ATOMIC_HELPER.mo415b(abstractC1657Z0, runnableC0806M0, m8783f(runnableC0806M0.f9097b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0530i03.f6143b;
                    Objects.requireNonNull(executor);
                    m8781d(runnable, executor);
                }
                c0530i03 = c0530i0;
            }
            return;
        }
    }

    /* renamed from: d */
    public static void m8781d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            log.m36307a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: e */
    public static Object m8782e(Object obj) {
        if (obj instanceof C0131C0) {
            Throwable th = ((C0131C0) obj).f1505b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0393G0) {
            throw new ExecutionException(((C0393G0) obj).f4721a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static Object m8783f(ListenableFuture listenableFuture) {
        Object obj;
        Throwable tryInternalFastPathGetFailure;
        if (listenableFuture instanceof InterfaceC1069Q0) {
            Object obj2 = ((AbstractC1657Z0) listenableFuture).value;
            if (obj2 instanceof C0131C0) {
                C0131C0 c0131c0 = (C0131C0) obj2;
                if (c0131c0.f1504a) {
                    obj2 = c0131c0.f1505b != null ? new C0131C0(false, c0131c0.f1505b) : C0131C0.f1503d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((listenableFuture instanceof AbstractC13151sy0) && (tryInternalFastPathGetFailure = ((AbstractC13151sy0) listenableFuture).tryInternalFastPathGetFailure()) != null) {
            return new C0393G0(tryInternalFastPathGetFailure);
        }
        boolean isCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!GENERATE_CANCELLATION_CAUSES) && isCancelled) {
            C0131C0 c0131c02 = C0131C0.f1503d;
            Objects.requireNonNull(c0131c02);
            return c0131c02;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = listenableFuture.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new C0393G0(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new C0393G0(e);
            } catch (CancellationException e3) {
                if (isCancelled) {
                    return new C0131C0(false, e3);
                }
                return new C0393G0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e3));
            } catch (ExecutionException e4) {
                if (!isCancelled) {
                    return new C0393G0(e4.getCause());
                }
                return new C0131C0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e4));
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? NULL : obj;
        }
        return new C0131C0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture));
    }

    /* renamed from: a */
    public final void m8784a(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append(C5126m4.j.f36039e);
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        m8785b(sb, obj);
        sb.append(C5126m4.j.f36039e);
    }

    public void addListener(Runnable runnable, Executor executor) {
        C0530I0 c0530i0;
        C0530I0 c0530i02 = C0530I0.f6141d;
        Cg2.m1354z(runnable, "Runnable was null.");
        Cg2.m1354z(executor, "Executor was null.");
        if (!isDone() && (c0530i0 = this.listeners) != c0530i02) {
            C0530I0 c0530i03 = new C0530I0(runnable, executor);
            do {
                c0530i03.f6144c = c0530i0;
                if (ATOMIC_HELPER.mo414a(this, c0530i0, c0530i03)) {
                    return;
                } else {
                    c0530i0 = this.listeners;
                }
            } while (c0530i0 != c0530i02);
        }
        m8781d(runnable, executor);
    }

    public void afterDone() {
    }

    /* renamed from: b */
    public final void m8785b(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cancel(boolean r8) {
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
            boolean r4 = r0 instanceof p000.RunnableC0806M0
            r3 = r3 | r4
            if (r3 == 0) goto L5e
            boolean r3 = p000.AbstractC1657Z0.GENERATE_CANCELLATION_CAUSES
            if (r3 == 0) goto L1f
            C0 r3 = new C0
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L29
        L1f:
            if (r8 == 0) goto L24
            C0 r3 = p000.C0131C0.f1502c
            goto L26
        L24:
            C0 r3 = p000.C0131C0.f1503d
        L26:
            java.util.Objects.requireNonNull(r3)
        L29:
            r4 = r7
            r5 = r2
        L2b:
            B0 r6 = p000.AbstractC1657Z0.ATOMIC_HELPER
            boolean r6 = r6.mo415b(r4, r0, r3)
            if (r6 == 0) goto L57
            m8780c(r4, r8)
            boolean r4 = r0 instanceof p000.RunnableC0806M0
            if (r4 == 0) goto L56
            M0 r0 = (p000.RunnableC0806M0) r0
            com.google.common.util.concurrent.ListenableFuture r0 = r0.f9097b
            boolean r4 = r0 instanceof p000.InterfaceC1069Q0
            if (r4 == 0) goto L53
            r4 = r0
            Z0 r4 = (p000.AbstractC1657Z0) r4
            java.lang.Object r0 = r4.value
            if (r0 != 0) goto L4b
            r5 = r1
            goto L4c
        L4b:
            r5 = r2
        L4c:
            boolean r6 = r0 instanceof p000.RunnableC0806M0
            r5 = r5 | r6
            if (r5 == 0) goto L56
            r5 = r1
            goto L2b
        L53:
            r0.cancel(r8)
        L56:
            return r1
        L57:
            java.lang.Object r0 = r4.value
            boolean r6 = r0 instanceof p000.RunnableC0806M0
            if (r6 != 0) goto L2b
            return r5
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1657Z0.cancel(boolean):boolean");
    }

    /* renamed from: g */
    public final void m8786g(C1526X0 c1526x0) {
        c1526x0.f17355a = null;
        while (true) {
            C1526X0 c1526x02 = this.waiters;
            if (c1526x02 == C1526X0.f17354c) {
                return;
            }
            C1526X0 c1526x03 = null;
            while (c1526x02 != null) {
                C1526X0 c1526x04 = c1526x02.f17356b;
                if (c1526x02.f17355a != null) {
                    c1526x03 = c1526x02;
                } else if (c1526x03 != null) {
                    c1526x03.f17356b = c1526x04;
                    if (c1526x03.f17355a == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.mo416c(this, c1526x02, c1526x04)) {
                    break;
                }
                c1526x02 = c1526x04;
            }
            return;
        }
    }

    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        boolean z;
        long j2;
        C1526X0 c1526x0 = C1526X0.f17354c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof RunnableC0806M0))) {
            return m8782e(obj);
        }
        long j3 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1526X0 c1526x02 = this.waiters;
            if (c1526x02 != c1526x0) {
                C1526X0 c1526x03 = new C1526X0();
                z = true;
                while (true) {
                    ATOMIC_HELPER.mo419f(c1526x03, c1526x02);
                    if (ATOMIC_HELPER.mo416c(this, c1526x02, c1526x03)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                m8786g(c1526x03);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0806M0))) {
                                return m8782e(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m8786g(c1526x03);
                    } else {
                        long j4 = j3;
                        c1526x02 = this.waiters;
                        if (c1526x02 == c1526x0) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m8782e(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.value;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof RunnableC0806M0))) {
                return m8782e(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC1657Z0 = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Waited ", " ");
        m4815v.append(timeUnit.toString().toLowerCase(locale));
        String sb = m4815v.toString();
        if (nanos + 1000 < j2) {
            String m4593j = AbstractC0804Lz.m4593j(sb, " (plus ");
            long j5 = -nanos;
            long convert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(convert);
            boolean z2 = (convert == j2 || nanos2 > 1000) ? z : false;
            if (convert > j2) {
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
        throw new TimeoutException(AbstractC8323vk.m35212w(sb, " for ", abstractC1657Z0));
    }

    public void interruptTask() {
    }

    public boolean isCancelled() {
        return this.value instanceof C0131C0;
    }

    public boolean isDone() {
        return (!(r0 instanceof RunnableC0806M0)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.mo415b(this, null, obj)) {
            return false;
        }
        m8780c(this, false);
        return true;
    }

    public boolean setException(Throwable th) {
        th.getClass();
        if (!ATOMIC_HELPER.mo415b(this, null, new C0393G0(th))) {
            return false;
        }
        m8780c(this, false);
        return true;
    }

    public boolean setFuture(ListenableFuture listenableFuture) {
        C0393G0 c0393g0;
        listenableFuture.getClass();
        Object obj = this.value;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (ATOMIC_HELPER.mo415b(this, null, m8783f(listenableFuture))) {
                    m8780c(this, false);
                    return true;
                }
                return false;
            }
            RunnableC0806M0 runnableC0806M0 = new RunnableC0806M0(this, listenableFuture);
            if (ATOMIC_HELPER.mo415b(this, null, runnableC0806M0)) {
                try {
                    listenableFuture.addListener(runnableC0806M0, EnumC1490WT.f16950a);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0393g0 = new C0393G0(th);
                    } catch (Error | Exception unused) {
                        c0393g0 = C0393G0.f4720b;
                    }
                    ATOMIC_HELPER.mo415b(this, runnableC0806M0, c0393g0);
                    return true;
                }
            }
            obj = this.value;
        }
        if (obj instanceof C0131C0) {
            listenableFuture.cancel(((C0131C0) obj).f1504a);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto Lc9
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.m8784a(r0)
            goto Lc9
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.value
            boolean r4 = r3 instanceof p000.RunnableC0806M0
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L93
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            M0 r3 = (p000.RunnableC0806M0) r3
            com.google.common.util.concurrent.ListenableFuture r3 = r3.f9097b
            if (r3 != r6) goto L81
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L7d:
            r3 = move-exception
            goto L85
        L7f:
            r3 = move-exception
            goto L85
        L81:
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L85:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8f:
            r0.append(r2)
            goto Lb9
        L93:
            java.lang.String r3 = r6.pendingToString()     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            boolean r4 = p000.AbstractC13426uh0.m34953R(r3)     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            if (r4 == 0) goto Lb2
            r3 = 0
            goto Lb2
        L9f:
            r3 = move-exception
            goto La2
        La1:
            r3 = move-exception
        La2:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        Lb2:
            if (r3 == 0) goto Lb9
            java.lang.String r4 = ", info=["
            p000.AbstractC0804Lz.m4606w(r4, r3, r0, r2)
        Lb9:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Lc9
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.m8784a(r0)
        Lc9:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1657Z0.toString():java.lang.String");
    }

    @Override // p000.AbstractC13151sy0
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof InterfaceC1069Q0)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof C0393G0) {
            return ((C0393G0) obj).f4721a;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof C0131C0) && ((C0131C0) obj).f1504a;
    }

    public Object get() throws InterruptedException, ExecutionException {
        Object obj;
        C1526X0 c1526x0 = C1526X0.f17354c;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0806M0))) {
                return m8782e(obj2);
            }
            C1526X0 c1526x02 = this.waiters;
            if (c1526x02 != c1526x0) {
                C1526X0 c1526x03 = new C1526X0();
                do {
                    ATOMIC_HELPER.mo419f(c1526x03, c1526x02);
                    if (ATOMIC_HELPER.mo416c(this, c1526x02, c1526x03)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                m8786g(c1526x03);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0806M0))));
                        return m8782e(obj);
                    }
                    c1526x02 = this.waiters;
                } while (c1526x02 != c1526x0);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m8782e(obj3);
        }
        throw new InterruptedException();
    }
}
