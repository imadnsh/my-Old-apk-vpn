package p000;

/* renamed from: vF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13526vF0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f58935a;

    /* renamed from: b */
    public final AbstractC13689wF0 f58936b;

    public /* synthetic */ C13526vF0(AbstractC13689wF0 abstractC13689wF0, int i) {
        this.f58935a = i;
        this.f58936b = abstractC13689wF0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f58935a) {
            case 0:
                AbstractC13689wF0 abstractC13689wF0 = this.f58936b;
                C9125It1 setter = abstractC13689wF0.mo2253u().mo7883p().getSetter();
                return setter == null ? AbstractC12776qh2.m33665w(abstractC13689wF0.mo2253u().mo7883p(), W81.f16751c) : setter;
            default:
                return Uv2.m7506h(this.f58936b, false);
        }
    }
}
