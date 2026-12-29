package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: l4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7584l4 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f51336a;

    /* renamed from: b */
    public final /* synthetic */ AdjustThirdPartySharing f51337b;

    public /* synthetic */ C7584l4(AdjustThirdPartySharing adjustThirdPartySharing, int i) {
        this.f51336a = i;
        this.f51337b = adjustThirdPartySharing;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f51336a) {
            case 0:
                activityHandler.tryTrackThirdPartySharingI(this.f51337b);
                break;
            default:
                activityHandler.tryTrackThirdPartySharingI(this.f51337b);
                break;
        }
    }
}
