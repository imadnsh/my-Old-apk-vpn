package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: v6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8280v6 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f58841a;

    /* renamed from: b */
    public final /* synthetic */ String f58842b;

    public /* synthetic */ C8280v6(String str, int i) {
        this.f58841a = i;
        this.f58842b = str;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f58841a) {
            case 0:
                activityHandler.removeGlobalCallbackParameterI(this.f58842b);
                break;
            default:
                activityHandler.removeGlobalPartnerParameterI(this.f58842b);
                break;
        }
    }
}
