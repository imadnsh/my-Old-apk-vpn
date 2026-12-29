package p000;

import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.IRunActivityHandler;

/* renamed from: k4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7511k4 implements IRunActivityHandler {

    /* renamed from: a */
    public final /* synthetic */ int f50569a;

    /* renamed from: b */
    public final /* synthetic */ String f50570b;

    /* renamed from: c */
    public final /* synthetic */ String f50571c;

    public /* synthetic */ C7511k4(String str, String str2, int i) {
        this.f50569a = i;
        this.f50570b = str;
        this.f50571c = str2;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        switch (this.f50569a) {
            case 0:
                activityHandler.addGlobalPartnerParameterI(this.f50570b, this.f50571c);
                break;
            default:
                activityHandler.addGlobalCallbackParameterI(this.f50570b, this.f50571c);
                break;
        }
    }
}
