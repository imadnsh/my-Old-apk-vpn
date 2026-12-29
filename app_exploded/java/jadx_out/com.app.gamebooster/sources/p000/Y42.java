package p000;

import com.ironsource.C3585Qa;
import com.ironsource.C3638Ta;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class Y42 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18229a;

    /* renamed from: b */
    public final /* synthetic */ C3638Ta f18230b;

    /* renamed from: c */
    public final /* synthetic */ C3585Qa f18231c;

    public /* synthetic */ Y42(C3638Ta c3638Ta, C3585Qa c3585Qa, int i) {
        this.f18229a = i;
        this.f18230b = c3638Ta;
        this.f18231c = c3585Qa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18229a) {
            case 0:
                C3638Ta.m19737b(this.f18230b, this.f18231c);
                break;
            default:
                C3638Ta.m19729a(this.f18230b, this.f18231c);
                break;
        }
    }
}
