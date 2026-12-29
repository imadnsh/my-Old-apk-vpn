package p000;

import com.applovin.mediation.MaxAdFormat;
import com.applovin.reactnative.AppLovinMAXModuleImpl;

/* renamed from: yg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8520yg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f61323a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinMAXModuleImpl f61324b;

    /* renamed from: c */
    public final /* synthetic */ String f61325c;

    /* renamed from: d */
    public final /* synthetic */ MaxAdFormat f61326d;

    /* renamed from: e */
    public final /* synthetic */ String f61327e;

    public /* synthetic */ RunnableC8520yg(MaxAdFormat maxAdFormat, AppLovinMAXModuleImpl appLovinMAXModuleImpl, String str, String str2) {
        this.f61323a = 2;
        this.f61324b = appLovinMAXModuleImpl;
        this.f61326d = maxAdFormat;
        this.f61325c = str;
        this.f61327e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f61323a) {
            case 0:
                this.f61324b.lambda$setAdViewCustomData$6(this.f61325c, this.f61326d, this.f61327e);
                break;
            case 1:
                this.f61324b.lambda$setAdViewPlacement$5(this.f61325c, this.f61326d, this.f61327e);
                break;
            default:
                String str = this.f61325c;
                String str2 = this.f61327e;
                this.f61324b.lambda$setAdViewBackgroundColor$12(this.f61326d, str, str2);
                break;
        }
    }

    public /* synthetic */ RunnableC8520yg(AppLovinMAXModuleImpl appLovinMAXModuleImpl, String str, MaxAdFormat maxAdFormat, String str2, int i) {
        this.f61323a = i;
        this.f61324b = appLovinMAXModuleImpl;
        this.f61325c = str;
        this.f61326d = maxAdFormat;
        this.f61327e = str2;
    }
}
