package p000;

import java.util.concurrent.Executor;

/* renamed from: IO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ExecutorC0554IO extends T20 implements Executor {

    /* renamed from: b */
    public static final ExecutorC0554IO f6345b = new ExecutorC0554IO();

    /* renamed from: c */
    public static final AbstractC0685KG f6346c;

    static {
        C13108sj2 c13108sj2 = C13108sj2.f57178b;
        int i = U42.f15168a;
        if (64 >= i) {
            i = 64;
        }
        f6346c = c13108sj2.mo3538j0(C90.m1086f0(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo3536g0(C12505p00.f54523a, runnable);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        f6346c.mo3536g0(interfaceC0481HG, runnable);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: h0 */
    public final void mo3537h0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        f6346c.mo3537h0(interfaceC0481HG, runnable);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: j0 */
    public final AbstractC0685KG mo3538j0(int i) {
        return C13108sj2.f57178b.mo3538j0(i);
    }

    @Override // p000.T20
    /* renamed from: k0 */
    public final Executor mo3539k0() {
        return this;
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        return "Dispatchers.IO";
    }
}
