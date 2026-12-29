package p000;

import android.p002os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: CF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0148CF extends AtomicBoolean implements OutcomeReceiver {

    /* renamed from: a */
    public final C7770nu f1751a;

    public C0148CF(C7770nu c7770nu) {
        super(false);
        this.f1751a = c7770nu;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.f1751a.resumeWith(AbstractC13426uh0.m34972o(th));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f1751a.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
