package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: vA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8285vA extends AbstractRunnableC9026Gy0 {

    /* renamed from: c */
    public final Executor f58878c;

    /* renamed from: d */
    public final /* synthetic */ C8351wA f58879d;

    /* renamed from: e */
    public final /* synthetic */ int f58880e;

    /* renamed from: f */
    public final /* synthetic */ C8351wA f58881f;

    /* renamed from: g */
    public final Object f58882g;

    public C8285vA(C8351wA c8351wA, Executor executor) {
        this.f58879d = c8351wA;
        executor.getClass();
        this.f58878c = executor;
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: a */
    public final void mo2834a(Throwable th) {
        C8351wA c8351wA = this.f58879d;
        c8351wA.f59562g = null;
        if (th instanceof ExecutionException) {
            c8351wA.setException(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            c8351wA.cancel(false);
        } else {
            c8351wA.setException(th);
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: b */
    public final void mo2835b(Object obj) {
        this.f58879d.f59562g = null;
        switch (this.f58880e) {
            case 0:
                this.f58881f.setFuture((ListenableFuture) obj);
                break;
            default:
                this.f58881f.set(obj);
                break;
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: d */
    public final boolean mo2837d() {
        return this.f58879d.isDone();
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: e */
    public final Object mo2838e() {
        switch (this.f58880e) {
            case 0:
                InterfaceC0048Ai interfaceC0048Ai = (InterfaceC0048Ai) this.f58882g;
                ListenableFuture call = interfaceC0048Ai.call();
                Cg2.m1288A(interfaceC0048Ai, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", call);
                return call;
            default:
                return ((Callable) this.f58882g).call();
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: f */
    public final String mo2839f() {
        switch (this.f58880e) {
            case 0:
                return ((InterfaceC0048Ai) this.f58882g).toString();
            default:
                return ((Callable) this.f58882g).toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8285vA(C8351wA c8351wA, InterfaceC0048Ai interfaceC0048Ai, Executor executor) {
        this(c8351wA, executor);
        this.f58880e = 0;
        this.f58881f = c8351wA;
        interfaceC0048Ai.getClass();
        this.f58882g = interfaceC0048Ai;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8285vA(C8351wA c8351wA, Callable callable) {
        this(c8351wA, EnumC1490WT.f16950a);
        this.f58880e = 1;
        this.f58881f = c8351wA;
        this.f58882g = callable;
    }
}
