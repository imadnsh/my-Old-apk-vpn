package p000;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EH1 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final Executor f3270a;

    /* renamed from: b */
    public final C9076Hw0 f3271b;

    /* renamed from: c */
    public final InterfaceC13460us1 f3272c;

    /* renamed from: d */
    public final boolean f3273d;

    /* renamed from: e */
    public final InterfaceC9498Pr0 f3274e;

    public EH1(Executor executor, C9076Hw0 c9076Hw0, InterfaceC13460us1 interfaceC13460us1, boolean z, InterfaceC9498Pr0 interfaceC9498Pr0) {
        executor.getClass();
        this.f3270a = executor;
        c9076Hw0.getClass();
        this.f3271b = c9076Hw0;
        this.f3272c = interfaceC13460us1;
        interfaceC9498Pr0.getClass();
        this.f3274e = interfaceC9498Pr0;
        this.f3273d = z;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        this.f3272c.mo1850b(new DH1(this, abstractC7491jm, interfaceC13623vs1, this.f3273d, this.f3274e), interfaceC13623vs1);
    }
}
