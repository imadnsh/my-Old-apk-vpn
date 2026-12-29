package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: u6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8215u6 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f58195a;

    /* renamed from: b */
    public final /* synthetic */ String f58196b;

    /* renamed from: c */
    public final /* synthetic */ String f58197c;

    public /* synthetic */ C8215u6(String str, String str2, int i) {
        this.f58195a = i;
        this.f58196b = str;
        this.f58197c = str2;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f58195a) {
            case 0:
                activityHandler.addGlobalCallbackParameterI(this.f58196b, this.f58197c);
                break;
            default:
                activityHandler.addGlobalPartnerParameterI(this.f58196b, this.f58197c);
                break;
        }
    }
}
