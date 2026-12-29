package p000;

/* renamed from: pX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7896pX implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54865a;

    /* renamed from: b */
    public final /* synthetic */ C8030rX f54866b;

    /* renamed from: c */
    public final /* synthetic */ Object f54867c;

    public /* synthetic */ RunnableC7896pX(C8030rX c8030rX, InterfaceC8107sX interfaceC8107sX, int i) {
        this.f54865a = i;
        this.f54866b = c8030rX;
        this.f54867c = interfaceC8107sX;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, sX] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, sX] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, sX] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f54865a) {
            case 0:
                C8030rX c8030rX = this.f54866b;
                this.f54867c.mo7110H(c8030rX.f56191a, c8030rX.f56192b);
                break;
            case 1:
                C8030rX c8030rX2 = this.f54866b;
                this.f54867c.mo7140j(c8030rX2.f56191a, c8030rX2.f56192b);
                break;
            default:
                C8030rX c8030rX3 = this.f54866b;
                this.f54867c.mo7144l(c8030rX3.f56191a, c8030rX3.f56192b);
                break;
        }
    }
}
