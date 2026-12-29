package p000;

import android.app.Activity;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;

/* renamed from: DH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0218DH implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f2548a;

    /* renamed from: b */
    public final /* synthetic */ CrossplatformUiHelper f2549b;

    /* renamed from: c */
    public final /* synthetic */ Activity f2550c;

    /* renamed from: d */
    public final /* synthetic */ String f2551d;

    /* renamed from: e */
    public final /* synthetic */ CrossplatformUiHelper.Callback f2552e;

    /* renamed from: f */
    public final /* synthetic */ CrossplatformUiHelper.Callback f2553f;

    public /* synthetic */ RunnableC0218DH(CrossplatformUiHelper crossplatformUiHelper, Activity activity, String str, CrossplatformUiHelper.Callback callback, CrossplatformUiHelper.Callback callback2, int i) {
        this.f2548a = i;
        this.f2549b = crossplatformUiHelper;
        this.f2550c = activity;
        this.f2551d = str;
        this.f2552e = callback;
        this.f2553f = callback2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2548a) {
            case 0:
                CrossplatformUiHelper.handlePresentView$lambda$3$lambda$2(this.f2549b, this.f2550c, this.f2551d, this.f2552e, this.f2553f);
                break;
            default:
                CrossplatformUiHelper.handlePresentOnboardingView$lambda$19$lambda$18(this.f2549b, this.f2550c, this.f2551d, this.f2552e, this.f2553f);
                break;
        }
    }
}
