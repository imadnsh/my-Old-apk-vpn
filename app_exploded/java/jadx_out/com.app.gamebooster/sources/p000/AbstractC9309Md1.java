package p000;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: Md1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9309Md1 {
    private final CopyOnWriteArrayList<InterfaceC7565ku> cancellables = new CopyOnWriteArrayList<>();
    private InterfaceC13254te0 enabledChangedCallback;
    private boolean isEnabled;

    public AbstractC9309Md1(boolean z) {
        this.isEnabled = z;
    }

    public final void addCancellable(InterfaceC7565ku interfaceC7565ku) {
        AbstractC10379bz0.m10865q(interfaceC7565ku, "cancellable");
        this.cancellables.add(interfaceC7565ku);
    }

    public final InterfaceC13254te0 getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public void handleOnBackCancelled() {
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C8192tl c8192tl) {
        AbstractC10379bz0.m10865q(c8192tl, "backEvent");
    }

    public void handleOnBackStarted(C8192tl c8192tl) {
        AbstractC10379bz0.m10865q(c8192tl, "backEvent");
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((InterfaceC7565ku) it.next()).cancel();
        }
    }

    public final void removeCancellable(InterfaceC7565ku interfaceC7565ku) {
        AbstractC10379bz0.m10865q(interfaceC7565ku, "cancellable");
        this.cancellables.remove(interfaceC7565ku);
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        InterfaceC13254te0 interfaceC13254te0 = this.enabledChangedCallback;
        if (interfaceC13254te0 != null) {
            interfaceC13254te0.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(InterfaceC13254te0 interfaceC13254te0) {
        this.enabledChangedCallback = interfaceC13254te0;
    }
}
