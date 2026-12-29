package p000;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ErrorCallback;
import com.adapty.utils.ResultCallback;

/* renamed from: U5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1334U5 implements ResultCallback, ErrorCallback, AdaptyUiDialog.Listener {

    /* renamed from: a */
    public final /* synthetic */ int f15169a;

    /* renamed from: b */
    public final /* synthetic */ com.adapty.internal.crossplatform.ResultCallback f15170b;

    /* renamed from: c */
    public final /* synthetic */ AdaptyCallHandler f15171c;

    public /* synthetic */ C1334U5(com.adapty.internal.crossplatform.ResultCallback resultCallback, AdaptyCallHandler adaptyCallHandler, int i) {
        this.f15169a = i;
        this.f15170b = resultCallback;
        this.f15171c = adaptyCallHandler;
    }

    @Override // com.adapty.internal.crossplatform.ui.AdaptyUiDialog.Listener
    public void onDialogAction(String str) {
        AdaptyCallHandler.handleShowDialog$lambda$78(this.f15170b, this.f15171c, str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.utils.ErrorCallback
    public void onResult(AdaptyError adaptyError) {
        switch (this.f15169a) {
            case 1:
                AdaptyCallHandler.handleSetFallback$lambda$42(this.f15170b, this.f15171c, adaptyError);
                break;
            case 2:
                AdaptyCallHandler.handleUpdateAttribution$lambda$33(this.f15170b, this.f15171c, adaptyError);
                break;
            case 7:
                AdaptyCallHandler.handleOpenWebPaywall$lambda$47$lambda$46$lambda$44(this.f15170b, this.f15171c, adaptyError);
                break;
            case 8:
                AdaptyCallHandler.handleOpenWebPaywall$lambda$47$lambda$46$lambda$45(this.f15170b, this.f15171c, adaptyError);
                break;
            case 9:
                AdaptyCallHandler.handleLogShowFlow$lambda$8(this.f15170b, this.f15171c, adaptyError);
                break;
            case 11:
                AdaptyCallHandler.handleSetIntegrationId$lambda$31(this.f15170b, this.f15171c, adaptyError);
                break;
            case 16:
                AdaptyCallHandler.handleUpdateProfile$lambda$36(this.f15170b, this.f15171c, adaptyError);
                break;
            case 19:
                AdaptyCallHandler.handleLogout$lambda$51(this.f15170b, this.f15171c, adaptyError);
                break;
            default:
                AdaptyCallHandler.handleIdentify$lambda$5(this.f15170b, this.f15171c, adaptyError);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.adapty.utils.Callback
    public void onResult(AdaptyError adaptyError) {
        switch (this.f15169a) {
            case 0:
                AdaptyCallHandler.handleGetProfile$lambda$29(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 1:
                onResult(adaptyError);
                break;
            case 2:
                onResult(adaptyError);
                break;
            case 3:
                AdaptyCallHandler.handleGetOnboarding$lambda$19(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 4:
                AdaptyCallHandler.handleRestorePurchases$lambda$28(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 5:
                AdaptyCallHandler.handleGetFlow$lambda$11(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 6:
                AdaptyCallHandler.handleReportTransaction$lambda$39(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 7:
                onResult(adaptyError);
                break;
            case 8:
                onResult(adaptyError);
                break;
            case 9:
                onResult(adaptyError);
                break;
            case 10:
                AdaptyCallHandler.handleGetFlowForDefaultAudience$lambda$14(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 11:
                onResult(adaptyError);
                break;
            case 12:
                AdaptyCallHandler.handleCreateWebPaywallUrl$lambda$49(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 13:
                AdaptyCallHandler.handleGetPaywallProducts$lambda$16(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 14:
                AdaptyCallHandler.handleGetCurrentInstallationStatus$lambda$40(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 15:
                AdaptyCallHandler.handleGetOnboardingForDefaultAudience$lambda$22(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 16:
                onResult(adaptyError);
                break;
            case 17:
                AdaptyCallHandler.handleMakePurchase$lambda$27$lambda$26$lambda$25(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 18:
                AdaptyCallHandler.handleCreateWebPaywallUrl$lambda$50(this.f15170b, this.f15171c, (AdaptyResult) adaptyError);
                break;
            case 19:
                onResult(adaptyError);
                break;
            default:
                onResult(adaptyError);
                break;
        }
    }
}
