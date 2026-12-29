package p000;

import com.ironsource.C3638Ta;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class X42 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17390a;

    /* renamed from: b */
    public final /* synthetic */ C3638Ta f17391b;

    public /* synthetic */ X42(C3638Ta c3638Ta, int i) {
        this.f17390a = i;
        this.f17391b = c3638Ta;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17390a) {
            case 0:
                C3638Ta.m19736b(this.f17391b);
                break;
            case 1:
                C3638Ta.m19741d(this.f17391b);
                break;
            case 2:
                C3638Ta.m19739c(this.f17391b);
                break;
            default:
                C3638Ta.m19728a(this.f17391b);
                break;
        }
    }
}
