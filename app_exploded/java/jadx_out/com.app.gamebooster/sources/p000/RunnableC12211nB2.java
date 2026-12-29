package p000;

import android.os.Bundle;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: nB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC12211nB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f53003a;

    /* renamed from: b */
    public final /* synthetic */ String f53004b;

    /* renamed from: c */
    public final /* synthetic */ int f53005c;

    /* renamed from: d */
    public final /* synthetic */ Object f53006d;

    /* renamed from: e */
    public final /* synthetic */ Object f53007e;

    public /* synthetic */ RunnableC12211nB2(Object obj, String str, int i, Object obj2, int i2) {
        this.f53003a = i2;
        this.f53006d = obj;
        this.f53004b = str;
        this.f53005c = i;
        this.f53007e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53003a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = ((C13029sB2) ((BinderC12048mB2) this.f53006d).f52192c).f56794c;
                String str = this.f53004b;
                C13844xB2 c13844xB2 = (C13844xB2) concurrentHashMap.remove(str);
                if (c13844xB2 != null) {
                    String str2 = (String) this.f53007e;
                    Bundle bundle = new Bundle();
                    bundle.putString("targetPackage", str);
                    bundle.putInt("errorCode", this.f53005c);
                    bundle.putString("errorMessage", str2);
                    c13844xB2.f60207b.onError(bundle);
                    break;
                } else {
                    AbstractC6925S.m30769z("HsdpClientImpl", "No active overlay for target package: " + str + ". Cannot report error.");
                    break;
                }
            default:
                C13029sB2 c13029sB2 = (C13029sB2) this.f53006d;
                Runnable runnable = (Runnable) this.f53007e;
                C13844xB2 c13844xB22 = (C13844xB2) c13029sB2.f56794c.get(this.f53004b);
                if (c13844xB22 != null && c13844xB22.m35668a(this.f53005c) && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
