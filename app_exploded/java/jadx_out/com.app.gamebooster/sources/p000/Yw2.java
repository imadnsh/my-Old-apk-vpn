package p000;

import com.ironsource.lifecycle.C5120b;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Yw2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18922a;

    /* renamed from: b */
    public final /* synthetic */ C5120b f18923b;

    public /* synthetic */ Yw2(C5120b c5120b, int i) {
        this.f18922a = i;
        this.f18923b = c5120b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18922a) {
            case 0:
                this.f18923b.m22369g();
                break;
            case 1:
                this.f18923b.m22370h();
                break;
            case 2:
                this.f18923b.m22371i();
                break;
            case 3:
                this.f18923b.m22372j();
                break;
            default:
                this.f18923b.m22373k();
                break;
        }
    }
}
