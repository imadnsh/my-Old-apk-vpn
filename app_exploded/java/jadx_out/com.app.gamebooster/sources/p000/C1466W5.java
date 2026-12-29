package p000;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.ResultCallback;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiBridgeError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiFlowView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiOnboardingView;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;

/* renamed from: W5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1466W5 implements CrossplatformUiHelper.Callback {

    /* renamed from: a */
    public final /* synthetic */ int f16692a;

    /* renamed from: b */
    public final /* synthetic */ ResultCallback f16693b;

    /* renamed from: c */
    public final /* synthetic */ AdaptyCallHandler f16694c;

    public /* synthetic */ C1466W5(ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, int i) {
        this.f16692a = i;
        this.f16693b = resultCallback;
        this.f16694c = adaptyCallHandler;
    }

    @Override // com.adapty.internal.crossplatform.ui.CrossplatformUiHelper.Callback
    public final void invoke(Object obj) {
        switch (this.f16692a) {
            case 0:
                AdaptyCallHandler.handleCreateOnboardingView$lambda$62(this.f16693b, this.f16694c, (AdaptyUiOnboardingView) obj);
                break;
            case 1:
                AdaptyCallHandler.handleCreateOnboardingView$lambda$63(this.f16693b, this.f16694c, (AdaptyError) obj);
                break;
            case 2:
                AdaptyCallHandler.handleDismissFlowView$lambda$59(this.f16693b, this.f16694c, (Ti2) obj);
                break;
            case 3:
                AdaptyCallHandler.handleDismissFlowView$lambda$60(this.f16693b, this.f16694c, (AdaptyUiBridgeError) obj);
                break;
            case 4:
                AdaptyCallHandler.handlePresentFlowView$lambda$56(this.f16693b, this.f16694c, (Ti2) obj);
                break;
            case 5:
                AdaptyCallHandler.handlePresentFlowView$lambda$57(this.f16693b, this.f16694c, (AdaptyUiBridgeError) obj);
                break;
            case 6:
                AdaptyCallHandler.handleCreateFlowView$lambda$53(this.f16693b, this.f16694c, (AdaptyUiFlowView) obj);
                break;
            case 7:
                AdaptyCallHandler.handleCreateFlowView$lambda$54(this.f16693b, this.f16694c, (AdaptyError) obj);
                break;
            case 8:
                AdaptyCallHandler.handleDismissOnboardingView$lambda$68(this.f16693b, this.f16694c, (Ti2) obj);
                break;
            case 9:
                AdaptyCallHandler.handleDismissOnboardingView$lambda$69(this.f16693b, this.f16694c, (AdaptyUiBridgeError) obj);
                break;
            case 10:
                AdaptyCallHandler.handlePresentOnboardingView$lambda$65(this.f16693b, this.f16694c, (Ti2) obj);
                break;
            case 11:
                AdaptyCallHandler.handlePresentOnboardingView$lambda$66(this.f16693b, this.f16694c, (AdaptyUiBridgeError) obj);
                break;
            default:
                AdaptyCallHandler.handleShowDialog$lambda$79(this.f16693b, this.f16694c, (AdaptyUiBridgeError) obj);
                break;
        }
    }
}
