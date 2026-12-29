package p000;

import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.core.domain.AndroidMissingContextInitFailure;

/* renamed from: X9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1535X9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17478a;

    /* renamed from: b */
    public final /* synthetic */ InitializationListener f17479b;

    public /* synthetic */ RunnableC1535X9(InitializationListener initializationListener, int i) {
        this.f17478a = i;
        this.f17479b = initializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17478a) {
            case 0:
                AndroidMissingContextInitFailure.invoke$lambda$3$lambda$2(this.f17479b);
                break;
            default:
                this.f17479b.onInitializationComplete(null);
                break;
        }
    }
}
