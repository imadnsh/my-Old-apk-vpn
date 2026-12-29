package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: n4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7715n4 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f52907a;

    /* renamed from: b */
    public final /* synthetic */ boolean f52908b;

    public /* synthetic */ C7715n4(boolean z, int i) {
        this.f52907a = i;
        this.f52908b = z;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f52907a) {
            case 0:
                activityHandler.tryTrackMeasurementConsentI(this.f52908b);
                break;
            default:
                activityHandler.tryTrackMeasurementConsentI(this.f52908b);
                break;
        }
    }
}
