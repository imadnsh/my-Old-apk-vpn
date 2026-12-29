package p000;

/* renamed from: uY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC13401uY0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f58517a;

    /* renamed from: b */
    public final /* synthetic */ C13727wY0 f58518b;

    /* renamed from: c */
    public final /* synthetic */ Object f58519c;

    /* renamed from: d */
    public final /* synthetic */ YP0 f58520d;

    /* renamed from: e */
    public final /* synthetic */ C11279hY0 f58521e;

    public /* synthetic */ RunnableC13401uY0(C13727wY0 c13727wY0, InterfaceC13890xY0 interfaceC13890xY0, YP0 yp0, C11279hY0 c11279hY0, int i) {
        this.f58517a = i;
        this.f58518b = c13727wY0;
        this.f58519c = interfaceC13890xY0;
        this.f58520d = yp0;
        this.f58521e = c11279hY0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, xY0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, xY0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, xY0] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58517a) {
            case 0:
                C13727wY0 c13727wY0 = this.f58518b;
                this.f58519c.mo7147w(c13727wY0.f59768a, c13727wY0.f59769b, this.f58520d, this.f58521e);
                break;
            case 1:
                C13727wY0 c13727wY02 = this.f58518b;
                this.f58519c.mo7108C(c13727wY02.f59768a, c13727wY02.f59769b, this.f58520d, this.f58521e);
                break;
            default:
                C13727wY0 c13727wY03 = this.f58518b;
                this.f58519c.mo7150z(c13727wY03.f59768a, c13727wY03.f59769b, this.f58520d, this.f58521e);
                break;
        }
    }
}
