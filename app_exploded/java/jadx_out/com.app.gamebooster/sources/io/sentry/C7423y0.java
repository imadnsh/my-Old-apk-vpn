package io.sentry;

/* renamed from: io.sentry.y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7423y0 implements InterfaceC7158d0 {

    /* renamed from: a */
    public final Runtime f49520a = Runtime.getRuntime();

    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: a */
    public final void mo30846a() {
    }

    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: b */
    public final void mo30847b(C7318r1 c7318r1) {
        Runtime runtime = this.f49520a;
        c7318r1.f49199c = runtime.totalMemory() - runtime.freeMemory();
        c7318r1.f49200d = true;
    }
}
