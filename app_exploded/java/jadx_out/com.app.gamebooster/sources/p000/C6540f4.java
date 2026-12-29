package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: f4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6540f4 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f44629a;

    /* renamed from: b */
    public final /* synthetic */ String f44630b;

    public /* synthetic */ C6540f4(String str, int i) {
        this.f44629a = i;
        this.f44630b = str;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f44629a) {
            case 0:
                activityHandler.removeGlobalPartnerParameterI(this.f44630b);
                break;
            default:
                activityHandler.removeGlobalCallbackParameterI(this.f44630b);
                break;
        }
    }
}
