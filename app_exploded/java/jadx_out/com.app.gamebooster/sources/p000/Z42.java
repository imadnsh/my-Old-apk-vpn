package p000;

import com.ironsource.C3638Ta;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Z42 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18985a;

    /* renamed from: b */
    public final /* synthetic */ C12400oN0 f18986b;

    /* renamed from: c */
    public final /* synthetic */ C3638Ta f18987c;

    public /* synthetic */ Z42(C12400oN0 c12400oN0, C3638Ta c3638Ta, int i) {
        this.f18985a = i;
        this.f18986b = c12400oN0;
        this.f18987c = c3638Ta;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18985a) {
            case 0:
                C3638Ta.m19733a(this.f18986b, this.f18987c);
                break;
            case 1:
                C3638Ta.m19744e(this.f18986b, this.f18987c);
                break;
            case 2:
                C3638Ta.m19740c(this.f18986b, this.f18987c);
                break;
            case 3:
                C3638Ta.m19742d(this.f18986b, this.f18987c);
                break;
            default:
                C3638Ta.m19738b(this.f18986b, this.f18987c);
                break;
        }
    }
}
