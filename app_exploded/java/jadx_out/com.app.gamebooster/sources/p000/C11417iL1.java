package p000;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;

/* renamed from: iL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11417iL1 implements Lazy, Serializable {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f47072c = AtomicReferenceFieldUpdater.newUpdater(C11417iL1.class, Object.class, FutureC5932b.f41786b);

    /* renamed from: a */
    public volatile InterfaceC13254te0 f47073a;

    /* renamed from: b */
    public volatile Object f47074b;

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this.f47074b;
        V81 v81 = V81.f16072m;
        if (obj != v81) {
            return obj;
        }
        InterfaceC13254te0 interfaceC13254te0 = this.f47073a;
        if (interfaceC13254te0 != null) {
            Object invoke = interfaceC13254te0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47072c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, v81, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != v81) {
                }
            }
            this.f47073a = null;
            return invoke;
        }
        return this.f47074b;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f47074b != V81.f16072m;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
