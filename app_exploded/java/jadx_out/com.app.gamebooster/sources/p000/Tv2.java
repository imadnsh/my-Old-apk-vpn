package p000;

import com.ironsource.C3728Ya;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Tv2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15084a;

    /* renamed from: b */
    public final /* synthetic */ C3728Ya f15085b;

    public /* synthetic */ Tv2(C3728Ya c3728Ya, int i) {
        this.f15084a = i;
        this.f15085b = c3728Ya;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15084a) {
            case 0:
                C3728Ya.m20273b(this.f15085b);
                break;
            default:
                C3728Ya.m20271a(this.f15085b);
                break;
        }
    }
}
