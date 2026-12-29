package p000;

import com.applovin.impl.sdk.C2783m;

/* renamed from: qA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC12700qA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55375a;

    /* renamed from: b */
    public final /* synthetic */ C2783m f55376b;

    public /* synthetic */ RunnableC12700qA2(C2783m c2783m, int i) {
        this.f55375a = i;
        this.f55376b = c2783m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55375a) {
            case 0:
                this.f55376b.m14737W();
                break;
            case 1:
                this.f55376b.m14738X();
                break;
            default:
                this.f55376b.m14736V();
                break;
        }
    }
}
