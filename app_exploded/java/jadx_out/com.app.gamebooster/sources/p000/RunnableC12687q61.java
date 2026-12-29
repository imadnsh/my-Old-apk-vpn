package p000;

import com.swmansion.rnscreens.NativeProxy;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: q61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC12687q61 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55311a;

    /* renamed from: b */
    public final /* synthetic */ DM1 f55312b;

    public /* synthetic */ RunnableC12687q61(DM1 dm1, int i) {
        this.f55311a = i;
        this.f55312b = dm1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f55311a;
        DM1 dm1 = this.f55312b;
        switch (i) {
            case 0:
                ConcurrentHashMap concurrentHashMap = NativeProxy.f41324a;
                if (!dm1.f2618q) {
                    dm1.f2618q = true;
                    dm1.m1508g(dm1);
                    break;
                }
                break;
            default:
                dm1.getParent().requestLayout();
                dm1.m1506e();
                break;
        }
    }
}
