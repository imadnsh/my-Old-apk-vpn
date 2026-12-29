package p000;

/* renamed from: nm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7759nm implements InterfaceC0487HK {
    @Override // p000.InterfaceC0487HK
    /* renamed from: a */
    public void mo3050a(InterfaceC0890NJ interfaceC0890NJ) {
    }

    @Override // p000.InterfaceC0487HK
    /* renamed from: b */
    public final void mo3051b(InterfaceC0890NJ interfaceC0890NJ) {
        try {
            mo16839d(interfaceC0890NJ);
        } finally {
            interfaceC0890NJ.close();
        }
    }

    @Override // p000.InterfaceC0487HK
    /* renamed from: c */
    public final void mo3052c(InterfaceC0890NJ interfaceC0890NJ) {
        AbstractC8140t0 abstractC8140t0 = (AbstractC8140t0) interfaceC0890NJ;
        boolean m34533f = abstractC8140t0.m34533f();
        try {
            mo16840e(abstractC8140t0);
        } finally {
            if (m34533f) {
                abstractC8140t0.close();
            }
        }
    }

    /* renamed from: d */
    public abstract void mo16839d(InterfaceC0890NJ interfaceC0890NJ);

    /* renamed from: e */
    public abstract void mo16840e(AbstractC8140t0 abstractC8140t0);
}
