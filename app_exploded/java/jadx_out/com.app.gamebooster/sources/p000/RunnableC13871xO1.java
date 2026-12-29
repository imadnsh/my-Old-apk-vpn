package p000;

/* renamed from: xO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC13871xO1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f60354a;

    /* renamed from: b */
    public final /* synthetic */ C8359wI f60355b;

    public /* synthetic */ RunnableC13871xO1(C8359wI c8359wI, int i) {
        this.f60354a = i;
        this.f60355b = c8359wI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60354a) {
            case 0:
                this.f60355b.m3092t();
                break;
            default:
                AbstractC1608YH abstractC1608YH = this.f60355b.f5714Q;
                if (abstractC1608YH instanceof ViewOnClickListenerC10883f32) {
                    abstractC1608YH.mo8489b(null);
                    break;
                }
                break;
        }
    }
}
