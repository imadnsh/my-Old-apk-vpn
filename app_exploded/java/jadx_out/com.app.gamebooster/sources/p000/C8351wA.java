package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* renamed from: wA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8351wA extends AbstractC0334F6 {

    /* renamed from: h */
    public static final C14190zM0 f59559h = new C14190zM0(C8351wA.class);

    /* renamed from: e */
    public AbstractC11011fs0 f59560e;

    /* renamed from: f */
    public final boolean f59561f;

    /* renamed from: g */
    public C8285vA f59562g;

    public C8351wA(AbstractC11011fs0 abstractC11011fs0, boolean z) {
        int size = abstractC11011fs0.size();
        this.f3991a = null;
        this.f3992b = size;
        this.f59560e = abstractC11011fs0;
        this.f59561f = z;
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        super.afterDone();
        AbstractC11011fs0 abstractC11011fs0 = this.f59560e;
        this.f59560e = null;
        this.f59562g = null;
        if (isCancelled() && (abstractC11011fs0 != null)) {
            boolean wasInterrupted = wasInterrupted();
            AbstractC13434uj2 it = abstractC11011fs0.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(wasInterrupted);
            }
        }
    }

    /* renamed from: h */
    public final void m35324h(AbstractC11011fs0 abstractC11011fs0) {
        int mo1465r = AbstractC0334F6.f3989c.mo1465r(this);
        Cg2.m1291D(mo1465r >= 0, "Less than 0 remaining futures");
        if (mo1465r == 0) {
            if (abstractC11011fs0 != null) {
                AbstractC13434uj2 it = abstractC11011fs0.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            AbstractC12931rf0.m33867b(future);
                        } catch (ExecutionException e) {
                            m35325i(e.getCause());
                        } catch (Throwable th) {
                            m35325i(th);
                        }
                    }
                }
            }
            this.f3991a = null;
            C8285vA c8285vA = this.f59562g;
            if (c8285vA != null) {
                try {
                    c8285vA.f58878c.execute(c8285vA);
                } catch (RejectedExecutionException e2) {
                    c8285vA.f58879d.setException(e2);
                }
            }
            this.f59560e = null;
        }
    }

    /* renamed from: i */
    public final void m35325i(Throwable th) {
        th.getClass();
        if (this.f59561f && !setException(th)) {
            Set set = this.f3991a;
            if (set == null) {
                Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                newSetFromMap.getClass();
                if (!isCancelled()) {
                    Throwable tryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
                    Objects.requireNonNull(tryInternalFastPathGetFailure);
                    while (tryInternalFastPathGetFailure != null && newSetFromMap.add(tryInternalFastPathGetFailure)) {
                        tryInternalFastPathGetFailure = tryInternalFastPathGetFailure.getCause();
                    }
                }
                AbstractC0334F6.f3989c.mo1464o(this, newSetFromMap);
                Set set2 = this.f3991a;
                Objects.requireNonNull(set2);
                set = set2;
            }
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                if (set.add(th2)) {
                }
            }
            f59559h.m36307a().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
            return;
        }
        boolean z = th instanceof Error;
        if (z) {
            f59559h.m36307a().log(Level.SEVERE, z ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    @Override // p000.AbstractC1657Z0
    public final void interruptTask() {
        C8285vA c8285vA = this.f59562g;
        if (c8285vA != null) {
            c8285vA.m2836c();
        }
    }

    /* renamed from: j */
    public final void m35326j() {
        Objects.requireNonNull(this.f59560e);
        if (this.f59560e.isEmpty()) {
            C8285vA c8285vA = this.f59562g;
            if (c8285vA != null) {
                try {
                    c8285vA.f58878c.execute(c8285vA);
                    return;
                } catch (RejectedExecutionException e) {
                    c8285vA.f58879d.setException(e);
                    return;
                }
            }
            return;
        }
        boolean z = this.f59561f;
        EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
        if (!z) {
            RunnableC7579l runnableC7579l = new RunnableC7579l(6, this, (Object) null);
            AbstractC13434uj2 it = this.f59560e.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).addListener(runnableC7579l, enumC1490WT);
            }
            return;
        }
        AbstractC13434uj2 it2 = this.f59560e.iterator();
        int i = 0;
        while (it2.hasNext()) {
            ListenableFuture listenableFuture = (ListenableFuture) it2.next();
            listenableFuture.addListener(new RunnableC7579l(this, listenableFuture, i), enumC1490WT);
            i++;
        }
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        AbstractC11011fs0 abstractC11011fs0 = this.f59560e;
        if (abstractC11011fs0 == null) {
            return super.pendingToString();
        }
        return "futures=" + abstractC11011fs0;
    }
}
