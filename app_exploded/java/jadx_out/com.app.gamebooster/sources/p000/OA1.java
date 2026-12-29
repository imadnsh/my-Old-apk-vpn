package p000;

import com.facebook.react.bridge.ReactContext;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class OA1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f10712a;

    /* renamed from: b */
    public final /* synthetic */ PA1 f10713b;

    public /* synthetic */ OA1(PA1 pa1, int i) {
        this.f10712a = i;
        this.f10713b = pa1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReactContext reactContext;
        switch (this.f10712a) {
            case 0:
                PA1.m5545a(this.f10713b);
                return;
            default:
                PA1 pa1 = this.f10713b;
                synchronized (pa1.f11389c) {
                    reactContext = (ReactContext) pa1.f11391e.get();
                }
                if (reactContext == null) {
                    return;
                }
                ReactContext m5546f = PA1.m5546f(reactContext);
                synchronized (pa1.f11389c) {
                    try {
                        if (pa1.m5552h(m5546f)) {
                            pa1.f11387a.post(new OA1(pa1, 0));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
