package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Xe2 extends AbstractRunnableC9026Gy0 {

    /* renamed from: c */
    public final /* synthetic */ int f17831c = 0;

    /* renamed from: d */
    public final /* synthetic */ Ye2 f17832d;

    /* renamed from: e */
    public final Object f17833e;

    public Xe2(Ye2 ye2, Callable callable) {
        this.f17832d = ye2;
        callable.getClass();
        this.f17833e = callable;
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: a */
    public final void mo2834a(Throwable th) {
        switch (this.f17831c) {
            case 0:
                this.f17832d.setException(th);
                break;
            default:
                this.f17832d.setException(th);
                break;
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: b */
    public final void mo2835b(Object obj) {
        switch (this.f17831c) {
            case 0:
                this.f17832d.setFuture((ListenableFuture) obj);
                break;
            default:
                this.f17832d.set(obj);
                break;
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: d */
    public final boolean mo2837d() {
        switch (this.f17831c) {
        }
        return this.f17832d.isDone();
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: e */
    public final Object mo2838e() {
        switch (this.f17831c) {
            case 0:
                InterfaceC0048Ai interfaceC0048Ai = (InterfaceC0048Ai) this.f17833e;
                ListenableFuture call = interfaceC0048Ai.call();
                Cg2.m1288A(interfaceC0048Ai, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", call);
                return call;
            default:
                return ((Callable) this.f17833e).call();
        }
    }

    @Override // p000.AbstractRunnableC9026Gy0
    /* renamed from: f */
    public final String mo2839f() {
        switch (this.f17831c) {
            case 0:
                return ((InterfaceC0048Ai) this.f17833e).toString();
            default:
                return ((Callable) this.f17833e).toString();
        }
    }

    public Xe2(Ye2 ye2, InterfaceC0048Ai interfaceC0048Ai) {
        this.f17832d = ye2;
        interfaceC0048Ai.getClass();
        this.f17833e = interfaceC0048Ai;
    }
}
