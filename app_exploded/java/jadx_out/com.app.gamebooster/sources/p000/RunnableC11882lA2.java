package p000;

import com.applovin.impl.AbstractC2702o2;
import com.applovin.impl.AbstractC2745r8;
import com.applovin.impl.sdk.C2782l;

/* renamed from: lA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC11882lA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51397a;

    /* renamed from: b */
    public final /* synthetic */ C2782l f51398b;

    public /* synthetic */ RunnableC11882lA2(int i, C2782l c2782l) {
        this.f51397a = i;
        this.f51398b = c2782l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51397a) {
            case 0:
                this.f51398b.m14564M0();
                break;
            case 1:
                this.f51398b.m14565N0();
                break;
            case 2:
                this.f51398b.m14562K0();
                break;
            case 3:
                this.f51398b.m14563L0();
                break;
            case 4:
                AbstractC2702o2.m13547a(this.f51398b);
                break;
            case 5:
                AbstractC2745r8.m14016d(this.f51398b);
                break;
            default:
                AbstractC2745r8.m14017e(this.f51398b);
                break;
        }
    }
}
