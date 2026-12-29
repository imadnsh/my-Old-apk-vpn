package p000;

import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: du */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6461du implements InterfaceC6526eu {

    /* renamed from: a */
    public final /* synthetic */ int f43691a;

    /* renamed from: b */
    public final Object f43692b;

    public /* synthetic */ C6461du(Object obj, int i) {
        this.f43691a = i;
        this.f43692b = obj;
    }

    @Override // p000.InterfaceC6526eu
    /* renamed from: a */
    public final void mo28933a(Throwable th) {
        switch (this.f43691a) {
            case 0:
                ((ScheduledFuture) this.f43692b).cancel(false);
                break;
            case 1:
                ((Function1) this.f43692b).invoke(th);
                break;
            default:
                ((InterfaceC1167RU) this.f43692b).dispose();
                break;
        }
    }

    public final String toString() {
        switch (this.f43691a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f43692b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((Function1) this.f43692b).getClass().getSimpleName() + '@' + AbstractC6490eM.m29044M(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC1167RU) this.f43692b) + ']';
        }
    }
}
