package p000;

import java.io.Serializable;
import kotlin.Lazy;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rj2 implements Lazy, Serializable {

    /* renamed from: a */
    public InterfaceC13254te0 f13309a;

    /* renamed from: b */
    public Object f13310b;

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this.f13310b == V81.f16072m) {
            InterfaceC13254te0 interfaceC13254te0 = this.f13309a;
            AbstractC10379bz0.m10862n(interfaceC13254te0);
            this.f13310b = interfaceC13254te0.invoke();
            this.f13309a = null;
        }
        return this.f13310b;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f13310b != V81.f16072m;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
