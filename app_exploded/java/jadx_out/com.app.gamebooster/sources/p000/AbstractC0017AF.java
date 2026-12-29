package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: AF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0017AF extends AbstractC7556km {
    private final InterfaceC0481HG _context;
    private transient InterfaceC8489yF intercepted;

    public AbstractC0017AF(InterfaceC8489yF interfaceC8489yF, InterfaceC0481HG interfaceC0481HG) {
        super(interfaceC8489yF);
        this._context = interfaceC0481HG;
    }

    @Override // p000.InterfaceC8489yF
    public InterfaceC0481HG getContext() {
        InterfaceC0481HG interfaceC0481HG = this._context;
        AbstractC10379bz0.m10862n(interfaceC0481HG);
        return interfaceC0481HG;
    }

    public final InterfaceC8489yF intercepted() {
        InterfaceC8489yF interfaceC8489yF = this.intercepted;
        if (interfaceC8489yF != null) {
            return interfaceC8489yF;
        }
        InterfaceC0083BF interfaceC0083BF = (InterfaceC0083BF) getContext().get(V81.f16064e);
        InterfaceC8489yF c0231du = interfaceC0083BF != null ? new C0231DU((AbstractC0685KG) interfaceC0083BF, this) : this;
        this.intercepted = c0231du;
        return c0231du;
    }

    @Override // p000.AbstractC7556km
    public void releaseIntercepted() {
        InterfaceC8489yF interfaceC8489yF = this.intercepted;
        if (interfaceC8489yF != null && interfaceC8489yF != this) {
            InterfaceC0344FG interfaceC0344FG = getContext().get(V81.f16064e);
            AbstractC10379bz0.m10862n(interfaceC0344FG);
            C0231DU c0231du = (C0231DU) interfaceC8489yF;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0231DU.f2697h;
            while (atomicReferenceFieldUpdater.get(c0231du) == AbstractC12602pe0.f54946c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(c0231du);
            C7770nu c7770nu = obj instanceof C7770nu ? (C7770nu) obj : null;
            if (c7770nu != null) {
                c7770nu.m32860n();
            }
        }
        this.intercepted = C1275TA.f14512b;
    }

    public AbstractC0017AF(InterfaceC8489yF interfaceC8489yF) {
        this(interfaceC8489yF, interfaceC8489yF != null ? interfaceC8489yF.getContext() : null);
    }
}
