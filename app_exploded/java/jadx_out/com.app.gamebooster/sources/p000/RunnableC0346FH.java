package p000;

import androidx.fragment.app.FragmentActivity;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;

/* renamed from: FH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0346FH implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f4125a;

    /* renamed from: b */
    public final /* synthetic */ FragmentActivity f4126b;

    /* renamed from: c */
    public final /* synthetic */ String f4127c;

    /* renamed from: d */
    public final /* synthetic */ CrossplatformUiHelper f4128d;

    public /* synthetic */ RunnableC0346FH(FragmentActivity fragmentActivity, String str, CrossplatformUiHelper crossplatformUiHelper, int i) {
        this.f4125a = i;
        this.f4126b = fragmentActivity;
        this.f4127c = str;
        this.f4128d = crossplatformUiHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4125a) {
            case 0:
                CrossplatformUiHelper.handleDismissView$lambda$6$lambda$5(this.f4126b, this.f4127c, this.f4128d);
                break;
            default:
                CrossplatformUiHelper.handleDismissOnboardingView$lambda$22$lambda$21(this.f4126b, this.f4127c, this.f4128d);
                break;
        }
    }
}
