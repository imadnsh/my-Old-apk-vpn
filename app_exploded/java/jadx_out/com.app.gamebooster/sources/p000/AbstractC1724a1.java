package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: a1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1724a1 implements ListenableFuture {

    /* renamed from: d */
    public static final boolean f19761d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e */
    public static final Logger f19762e = Logger.getLogger(AbstractC1724a1.class.getName());

    /* renamed from: f */
    public static final H02 f19763f;

    /* renamed from: g */
    public static final Object f19764g;

    /* renamed from: a */
    public volatile Object f19765a;

    /* renamed from: b */
    public volatile C0593J0 f19766b;

    /* renamed from: c */
    public volatile C1590Y0 f19767c;

    static {
        H02 c1002p0;
        try {
            c1002p0 = new C0739L0(AtomicReferenceFieldUpdater.newUpdater(C1590Y0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1590Y0.class, C1590Y0.class, FutureC5932b.f41786b), AtomicReferenceFieldUpdater.newUpdater(AbstractC1724a1.class, C1590Y0.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1724a1.class, C0593J0.class, FutureC5932b.f41786b), AtomicReferenceFieldUpdater.newUpdater(AbstractC1724a1.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            c1002p0 = new C1002P0();
        }
        f19763f = c1002p0;
        if (th != null) {
            f19762e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f19764g = new Object();
    }

    /* renamed from: b */
    public static void m9104b(AbstractC1724a1 abstractC1724a1) {
        C0593J0 c0593j0;
        C0593J0 c0593j02;
        C0593J0 c0593j03 = null;
        while (true) {
            C1590Y0 c1590y0 = abstractC1724a1.f19767c;
            if (f19763f.mo2956m(abstractC1724a1, c1590y0, C1590Y0.f18181c)) {
                while (c1590y0 != null) {
                    Thread thread = c1590y0.f18182a;
                    if (thread != null) {
                        c1590y0.f18182a = null;
                        LockSupport.unpark(thread);
                    }
                    c1590y0 = c1590y0.f18183b;
                }
                do {
                    c0593j0 = abstractC1724a1.f19766b;
                } while (!f19763f.mo2954k(abstractC1724a1, c0593j0, C0593J0.f6793d));
                while (true) {
                    c0593j02 = c0593j03;
                    c0593j03 = c0593j0;
                    if (c0593j03 == null) {
                        break;
                    }
                    c0593j0 = c0593j03.f6796c;
                    c0593j03.f6796c = c0593j02;
                }
                while (c0593j02 != null) {
                    c0593j03 = c0593j02.f6796c;
                    Runnable runnable = c0593j02.f6794a;
                    if (runnable instanceof RunnableC0870N0) {
                        RunnableC0870N0 runnableC0870N0 = (RunnableC0870N0) runnable;
                        abstractC1724a1 = runnableC0870N0.f9820a;
                        if (abstractC1724a1.f19765a == runnableC0870N0) {
                            if (f19763f.mo2955l(abstractC1724a1, runnableC0870N0, m9107e(runnableC0870N0.f9821b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        m9105c(runnable, c0593j02.f6795b);
                    }
                    c0593j02 = c0593j03;
                }
                return;
            }
        }
    }

    /* renamed from: c */
    public static void m9105c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f19762e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: d */
    public static Object m9106d(Object obj) {
        if (obj instanceof C0199D0) {
            Throwable th = ((C0199D0) obj).f2353b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0464H0) {
            throw new ExecutionException(((C0464H0) obj).f5420a);
        }
        if (obj == f19764g) {
            return null;
        }
        return obj;
    }

    /* renamed from: e */
    public static Object m9107e(ListenableFuture listenableFuture) {
        Object obj;
        if (listenableFuture instanceof AbstractC1724a1) {
            Object obj2 = ((AbstractC1724a1) listenableFuture).f19765a;
            if (!(obj2 instanceof C0199D0)) {
                return obj2;
            }
            C0199D0 c0199d0 = (C0199D0) obj2;
            return c0199d0.f2352a ? c0199d0.f2353b != null ? new C0199D0(false, c0199d0.f2353b) : C0199D0.f2351d : obj2;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!f19761d) && isCancelled) {
            return C0199D0.f2351d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (isCancelled) {
                    return new C0199D0(false, e);
                }
                return new C0464H0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e));
            } catch (ExecutionException e2) {
                return new C0464H0(e2.getCause());
            } catch (Throwable th2) {
                return new C0464H0(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? f19764g : obj;
    }

    /* renamed from: a */
    public final void m9108a(StringBuilder sb) {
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
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append(C5126m4.j.f36039e);
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append(C5126m4.j.f36039e);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        C0593J0 c0593j0 = this.f19766b;
        C0593J0 c0593j02 = C0593J0.f6793d;
        if (c0593j0 != c0593j02) {
            C0593J0 c0593j03 = new C0593J0(runnable, executor);
            do {
                c0593j03.f6796c = c0593j0;
                if (f19763f.mo2954k(this, c0593j0, c0593j03)) {
                    return;
                } else {
                    c0593j0 = this.f19766b;
                }
            } while (c0593j0 != c0593j02);
        }
        m9105c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.f19765a;
        if (!(obj == null) && !(obj instanceof RunnableC0870N0)) {
            return false;
        }
        C0199D0 c0199d0 = f19761d ? new C0199D0(z, new CancellationException("Future.cancel() was called.")) : z ? C0199D0.f2350c : C0199D0.f2351d;
        AbstractC1724a1 abstractC1724a1 = this;
        boolean z2 = false;
        while (true) {
            if (f19763f.mo2955l(abstractC1724a1, obj, c0199d0)) {
                m9104b(abstractC1724a1);
                if (!(obj instanceof RunnableC0870N0)) {
                    break;
                }
                ListenableFuture listenableFuture = ((RunnableC0870N0) obj).f9821b;
                if (!(listenableFuture instanceof AbstractC1724a1)) {
                    listenableFuture.cancel(z);
                    break;
                }
                abstractC1724a1 = (AbstractC1724a1) listenableFuture;
                obj = abstractC1724a1.f19765a;
                if (!(obj == null) && !(obj instanceof RunnableC0870N0)) {
                    break;
                }
                z2 = true;
            } else {
                obj = abstractC1724a1.f19765a;
                if (!(obj instanceof RunnableC0870N0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final String m9109f() {
        Object obj = this.f19765a;
        if (obj instanceof RunnableC0870N0) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ListenableFuture listenableFuture = ((RunnableC0870N0) obj).f9821b;
            return AbstractC0804Lz.m4595l(listenableFuture == this ? "this future" : String.valueOf(listenableFuture), C5126m4.j.f36039e, sb);
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* renamed from: g */
    public final void m9110g(C1590Y0 c1590y0) {
        c1590y0.f18182a = null;
        while (true) {
            C1590Y0 c1590y02 = this.f19767c;
            if (c1590y02 == C1590Y0.f18181c) {
                return;
            }
            C1590Y0 c1590y03 = null;
            while (c1590y02 != null) {
                C1590Y0 c1590y04 = c1590y02.f18183b;
                if (c1590y02.f18182a != null) {
                    c1590y03 = c1590y02;
                } else if (c1590y03 != null) {
                    c1590y03.f18183b = c1590y04;
                    if (c1590y03.f18182a == null) {
                        break;
                    }
                } else if (!f19763f.mo2956m(this, c1590y02, c1590y04)) {
                    break;
                }
                c1590y02 = c1590y04;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        C1590Y0 c1590y0 = C1590Y0.f18181c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f19765a;
        if ((obj != null) && (!(obj instanceof RunnableC0870N0))) {
            return m9106d(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C1590Y0 c1590y02 = this.f19767c;
            if (c1590y02 != c1590y0) {
                C1590Y0 c1590y03 = new C1590Y0();
                z = true;
                do {
                    H02 h02 = f19763f;
                    h02.mo2952O(c1590y03, c1590y02);
                    if (h02.mo2956m(this, c1590y02, c1590y03)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m9110g(c1590y03);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f19765a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC0870N0))) {
                                return m9106d(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m9110g(c1590y03);
                    } else {
                        c1590y02 = this.f19767c;
                    }
                } while (c1590y02 != c1590y0);
            }
            return m9106d(this.f19765a);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.f19765a;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof RunnableC0870N0))) {
                return m9106d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC1724a1 = toString();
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
        throw new TimeoutException(AbstractC8323vk.m35212w(sb, " for ", abstractC1724a1));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f19765a instanceof C0199D0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof RunnableC0870N0)) & (this.f19765a != null);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f19765a instanceof C0199D0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m9108a(sb);
        } else {
            try {
                str = m9109f();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                AbstractC0804Lz.m4606w("PENDING, info=[", str, sb, C5126m4.j.f36039e);
            } else if (isDone()) {
                m9108a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        C1590Y0 c1590y0 = C1590Y0.f18181c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f19765a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC0870N0))) {
                return m9106d(obj2);
            }
            C1590Y0 c1590y02 = this.f19767c;
            if (c1590y02 != c1590y0) {
                C1590Y0 c1590y03 = new C1590Y0();
                do {
                    H02 h02 = f19763f;
                    h02.mo2952O(c1590y03, c1590y02);
                    if (h02.mo2956m(this, c1590y02, c1590y03)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f19765a;
                            } else {
                                m9110g(c1590y03);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC0870N0))));
                        return m9106d(obj);
                    }
                    c1590y02 = this.f19767c;
                } while (c1590y02 != c1590y0);
            }
            return m9106d(this.f19765a);
        }
        throw new InterruptedException();
    }
}
