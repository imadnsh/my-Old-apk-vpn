package p000;

import java.io.Serializable;
import kotlin.Lazy;

/* renamed from: v42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13497v42 implements Lazy, Serializable {

    /* renamed from: a */
    public InterfaceC13254te0 f58833a;

    /* renamed from: b */
    public volatile Object f58834b;

    /* renamed from: c */
    public final Object f58835c;

    public C13497v42(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "initializer");
        this.f58833a = interfaceC13254te0;
        this.f58834b = V81.f16072m;
        this.f58835c = this;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f58834b;
        V81 v81 = V81.f16072m;
        if (obj2 != v81) {
            return obj2;
        }
        synchronized (this.f58835c) {
            obj = this.f58834b;
            if (obj == v81) {
                InterfaceC13254te0 interfaceC13254te0 = this.f58833a;
                AbstractC10379bz0.m10862n(interfaceC13254te0);
                obj = interfaceC13254te0.invoke();
                this.f58834b = obj;
                this.f58833a = null;
            }
        }
        return obj;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f58834b != V81.f16072m;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
