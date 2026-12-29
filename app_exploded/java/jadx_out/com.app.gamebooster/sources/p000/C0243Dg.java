package p000;

import com.applovin.impl.C2648m5;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: Dg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0243Dg implements InterfaceC9418Oe0 {

    /* renamed from: a */
    public final /* synthetic */ int f2811a;

    /* renamed from: b */
    public final /* synthetic */ AppLovinNativeAdImpl f2812b;

    public /* synthetic */ C0243Dg(AppLovinNativeAdImpl appLovinNativeAdImpl, int i) {
        this.f2811a = i;
        this.f2812b = appLovinNativeAdImpl;
    }

    @Override // p000.InterfaceC9418Oe0
    public final Object apply(Object obj) {
        List lambda$getCustomTabsNavigationAbortedPostbacks$6;
        List lambda$getOpenMeasurementVerificationScriptResources$10;
        List lambda$getDirectClickTrackingPostbacks$9;
        List lambda$getCustomTabsNavigationFinishedPostbacks$4;
        List lambda$getCustomTabsNavigationFailedPostbacks$5;
        Map lambda$getCustomTabsHeaders$2;
        List lambda$getCustomTabsTabShownPostbacks$7;
        List lambda$getCustomTabsTabHiddenPostbacks$8;
        List lambda$getCustomTabsNavigationStartedPostbacks$3;
        switch (this.f2811a) {
            case 0:
                lambda$getCustomTabsNavigationAbortedPostbacks$6 = this.f2812b.lambda$getCustomTabsNavigationAbortedPostbacks$6((C2648m5) obj);
                return lambda$getCustomTabsNavigationAbortedPostbacks$6;
            case 1:
                lambda$getOpenMeasurementVerificationScriptResources$10 = this.f2812b.lambda$getOpenMeasurementVerificationScriptResources$10((JSONArray) obj);
                return lambda$getOpenMeasurementVerificationScriptResources$10;
            case 2:
                lambda$getDirectClickTrackingPostbacks$9 = this.f2812b.lambda$getDirectClickTrackingPostbacks$9((C2648m5) obj);
                return lambda$getDirectClickTrackingPostbacks$9;
            case 3:
                lambda$getCustomTabsNavigationFinishedPostbacks$4 = this.f2812b.lambda$getCustomTabsNavigationFinishedPostbacks$4((C2648m5) obj);
                return lambda$getCustomTabsNavigationFinishedPostbacks$4;
            case 4:
                lambda$getCustomTabsNavigationFailedPostbacks$5 = this.f2812b.lambda$getCustomTabsNavigationFailedPostbacks$5((C2648m5) obj);
                return lambda$getCustomTabsNavigationFailedPostbacks$5;
            case 5:
                lambda$getCustomTabsHeaders$2 = this.f2812b.lambda$getCustomTabsHeaders$2((C2648m5) obj);
                return lambda$getCustomTabsHeaders$2;
            case 6:
                lambda$getCustomTabsTabShownPostbacks$7 = this.f2812b.lambda$getCustomTabsTabShownPostbacks$7((C2648m5) obj);
                return lambda$getCustomTabsTabShownPostbacks$7;
            case 7:
                lambda$getCustomTabsTabHiddenPostbacks$8 = this.f2812b.lambda$getCustomTabsTabHiddenPostbacks$8((C2648m5) obj);
                return lambda$getCustomTabsTabHiddenPostbacks$8;
            default:
                lambda$getCustomTabsNavigationStartedPostbacks$3 = this.f2812b.lambda$getCustomTabsNavigationStartedPostbacks$3((C2648m5) obj);
                return lambda$getCustomTabsNavigationStartedPostbacks$3;
        }
    }
}
