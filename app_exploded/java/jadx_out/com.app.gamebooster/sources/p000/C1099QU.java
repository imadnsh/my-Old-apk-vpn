package p000;

import java.util.concurrent.ScheduledFuture;

/* renamed from: QU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1099QU implements InterfaceC1167RU {

    /* renamed from: a */
    public final ScheduledFuture f12493a;

    public C1099QU(ScheduledFuture scheduledFuture) {
        this.f12493a = scheduledFuture;
    }

    @Override // p000.InterfaceC1167RU
    public final void dispose() {
        this.f12493a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f12493a + ']';
    }
}
