package p000;

import androidx.compose.foundation.MutationInterruptedException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: g41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11048g41 {

    /* renamed from: a */
    public final AtomicReference f45369a = new AtomicReference(null);

    /* renamed from: b */
    public final C11537j41 f45370b = new C11537j41();

    /* renamed from: a */
    public static final void m29686a(C11048g41 c11048g41, C10232b41 c10232b41) {
        AtomicReference atomicReference = c11048g41.f45369a;
        while (true) {
            C10232b41 c10232b412 = (C10232b41) atomicReference.get();
            if (c10232b412 != null && c10232b41.f21646a.compareTo(c10232b412.f21646a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(c10232b412, c10232b41)) {
                if (atomicReference.get() != c10232b412) {
                    break;
                }
            }
            if (c10232b412 != null) {
                c10232b412.f21647b.mo8854c(new MutationInterruptedException());
                return;
            }
            return;
        }
    }
}
