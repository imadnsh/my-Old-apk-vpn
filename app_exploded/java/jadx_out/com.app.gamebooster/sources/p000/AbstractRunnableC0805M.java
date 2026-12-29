package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;

/* renamed from: M */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractRunnableC0805M extends AbstractC8760Ca0 implements Runnable {

    /* renamed from: e */
    public static final /* synthetic */ int f9092e = 0;

    /* renamed from: b */
    public ListenableFuture f9093b;

    /* renamed from: c */
    public Class f9094c;

    /* renamed from: d */
    public Object f9095d;

    public AbstractRunnableC0805M(ListenableFuture listenableFuture, Class cls, Object obj) {
        listenableFuture.getClass();
        this.f9093b = listenableFuture;
        this.f9094c = cls;
        obj.getClass();
        this.f9095d = obj;
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        maybePropagateCancellationTo(this.f9093b);
        this.f9093b = null;
        this.f9094c = null;
        this.f9095d = null;
    }

    /* renamed from: h */
    public abstract Object mo3943h(Object obj, Throwable th);

    /* renamed from: i */
    public abstract void mo3944i(Object obj);

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        String str;
        ListenableFuture listenableFuture = this.f9093b;
        Class cls = this.f9094c;
        Object obj = this.f9095d;
        String pendingToString = super.pendingToString();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (pendingToString != null) {
                return AbstractC0804Lz.m4593j(str, pendingToString);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + C5126m4.j.f36039e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            com.google.common.util.concurrent.ListenableFuture r0 = r8.f9093b
            java.lang.Class r1 = r8.f9094c
            java.lang.Object r2 = r8.f9095d
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto La4
            boolean r3 = r8.isCancelled()
            if (r3 == 0) goto L21
            goto La4
        L21:
            r3 = 0
            r8.f9093b = r3
            boolean r4 = r0 instanceof p000.AbstractC13151sy0     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            if (r4 == 0) goto L34
            r4 = r0
            sy0 r4 = (p000.AbstractC13151sy0) r4     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            java.lang.Throwable r4 = r4.tryInternalFastPathGetFailure()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L35
        L30:
            r4 = move-exception
            goto L3c
        L32:
            r4 = move-exception
            goto L3e
        L34:
            r4 = r3
        L35:
            if (r4 != 0) goto L3c
            java.lang.Object r5 = p000.AbstractC12931rf0.m33867b(r0)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L6e
        L3c:
            r5 = r3
            goto L6e
        L3e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L6c
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Future type "
            r6.<init>(r7)
            java.lang.Class r7 = r0.getClass()
            r6.append(r7)
            java.lang.String r7 = " threw "
            r6.append(r7)
            java.lang.Class r4 = r4.getClass()
            r6.append(r4)
            java.lang.String r4 = " without a cause"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
        L6c:
            r4 = r5
            goto L3c
        L6e:
            if (r4 != 0) goto L74
            r8.set(r5)
            return
        L74:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L7e
            r8.setFuture(r0)
            return
        L7e:
            java.lang.Object r0 = r8.mo3943h(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r8.f9094c = r3
            r8.f9095d = r3
            r8.mo3944i(r0)
            return
        L8a:
            r0 = move-exception
            boolean r1 = r0 instanceof java.lang.InterruptedException     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L96
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L9e
            r1.interrupt()     // Catch: java.lang.Throwable -> L9e
        L96:
            r8.setException(r0)     // Catch: java.lang.Throwable -> L9e
            r8.f9094c = r3
            r8.f9095d = r3
            return
        L9e:
            r0 = move-exception
            r8.f9094c = r3
            r8.f9095d = r3
            throw r0
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractRunnableC0805M.run():void");
    }
}
