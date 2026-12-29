package p000;

import java.util.concurrent.Executor;

/* renamed from: kM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11745kM1 extends T20 {

    /* renamed from: b */
    public ExecutorC1153RG f50789b;

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        ExecutorC1153RG.m6312g(this.f50789b, runnable, 6);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: h0 */
    public final void mo3537h0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        ExecutorC1153RG.m6312g(this.f50789b, runnable, 2);
    }

    @Override // p000.T20
    /* renamed from: k0 */
    public final Executor mo3539k0() {
        return this.f50789b;
    }
}
