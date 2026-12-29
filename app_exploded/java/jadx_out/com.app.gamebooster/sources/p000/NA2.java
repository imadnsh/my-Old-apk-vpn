package p000;

import com.vungle.ads.internal.presenter.C6235u;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class NA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f9966a;

    /* renamed from: b */
    public final /* synthetic */ C6235u f9967b;

    public /* synthetic */ NA2(C6235u c6235u, int i) {
        this.f9966a = i;
        this.f9967b = c6235u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9966a) {
            case 0:
                C6235u.m28258d(this.f9967b);
                break;
            case 1:
                C6235u.m28257c(this.f9967b);
                break;
            default:
                C6235u.m28259e(this.f9967b);
                break;
        }
    }
}
