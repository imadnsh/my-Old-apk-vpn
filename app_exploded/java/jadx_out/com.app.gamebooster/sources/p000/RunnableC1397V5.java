package p000;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.WorkDatabase;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.MakePurchaseArgs;
import com.adapty.internal.crossplatform.ResultCallback;
import com.adapty.internal.crossplatform.WebPaywallArgs;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialogConfig;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.PurchaseEffectHandler;
import com.applovin.impl.AbstractC2605i2;
import com.applovin.impl.C2584g1;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2643m0;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.privacy.cmp.C2725a;
import com.applovin.impl.sdk.C2774d;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.bridge.Callback;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.android.ump.FormError;
import com.ironsource.AbstractC5397w3;
import com.ironsource.C3469K2;
import com.ironsource.C3487L2;
import com.ironsource.C3589Qe;
import com.ironsource.C3674Va;
import com.ironsource.C3696We;
import com.ironsource.C4929c3;
import com.ironsource.C5247q2;
import com.ironsource.InterfaceC3340D;
import com.ironsource.InterfaceC4943ch;
import com.ironsource.adapters.ironsource.nativeAd.IronSourceNativeAdAdapter;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.swmansion.reanimated.layoutReanimation.ReanimatedNativeHierarchyManager;
import com.vungle.ads.internal.downloader.C5872c;
import com.vungle.ads.internal.downloader.C5881l;
import com.vungle.ads.internal.load.AbstractC5991i;
import com.vungle.ads.internal.load.C5985c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: V5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1397V5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16021a;

    /* renamed from: b */
    public final /* synthetic */ Object f16022b;

    /* renamed from: c */
    public final /* synthetic */ Object f16023c;

    /* renamed from: d */
    public final /* synthetic */ Object f16024d;

    /* renamed from: e */
    public final /* synthetic */ Object f16025e;

    public /* synthetic */ RunnableC1397V5(Activity activity, Object obj, Object obj2, Object obj3, int i) {
        this.f16021a = i;
        this.f16022b = activity;
        this.f16025e = obj;
        this.f16023c = obj2;
        this.f16024d = obj3;
    }

    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.Object, xY0] */
    @Override // java.lang.Runnable
    public final void run() {
        C1320Ts c1320Ts;
        IR0 ir0;
        switch (this.f16021a) {
            case 0:
                AdaptyCallHandler.handleOpenWebPaywall$lambda$47$lambda$46((WebPaywallArgs) this.f16025e, (Activity) this.f16022b, (ResultCallback) this.f16023c, (AdaptyCallHandler) this.f16024d);
                break;
            case 1:
                AdaptyCallHandler.handleMakePurchase$lambda$27$lambda$26((Activity) this.f16022b, (MakePurchaseArgs) this.f16025e, (ResultCallback) this.f16023c, (AdaptyCallHandler) this.f16024d);
                break;
            case 2:
                CrossplatformUiHelper.handleShowDialog$lambda$12$lambda$11((CrossplatformUiHelper) this.f16025e, (AdaptyUiDialog.Listener) this.f16022b, (AdaptyUiDialogConfig) this.f16023c, (FragmentActivity) this.f16024d);
                break;
            case 3:
                Integer num = (Integer) this.f16025e;
                Integer num2 = (Integer) this.f16022b;
                C0495HS c0495hs = (C0495HS) this.f16023c;
                String str = (String) this.f16024d;
                String format = (num == null || num2 == null || num2.intValue() <= 0) ? "" : String.format(Locale.getDefault(), " %.1f%%", Arrays.copyOf(new Object[]{Float.valueOf((num.intValue() / num2.intValue()) * 100)}, 1));
                TextView textView = (TextView) c0495hs.f5794b;
                if (textView != null) {
                    if (str == null) {
                        str = "Loading";
                    }
                    textView.setText(str + format + "…");
                    break;
                }
                break;
            case 4:
                AbstractC0622JS abstractC0622JS = (AbstractC0622JS) this.f16025e;
                String str2 = (String) this.f16022b;
                C12425oZ1[] c12425oZ1Arr = (C12425oZ1[]) this.f16023c;
                U10 u10 = (U10) this.f16024d;
                abstractC0622JS.f7149i = str2;
                abstractC0622JS.f7150j = c12425oZ1Arr;
                abstractC0622JS.f7151k = u10;
                if (abstractC0622JS.f7157q == null) {
                    C1320Ts c1320Ts2 = new C1320Ts(abstractC0622JS);
                    c1320Ts2.mo437p(NativeRedBoxSpec.NAME);
                    abstractC0622JS.f7157q = c1320Ts2;
                }
                C1320Ts c1320Ts3 = abstractC0622JS.f7157q;
                if ((c1320Ts3 == null || (ir0 = (IR0) c1320Ts3.f15040d) == null || !ir0.isShowing()) && (c1320Ts = abstractC0622JS.f7157q) != null) {
                    c1320Ts.show();
                    break;
                }
                break;
            case 5:
                ((EventServiceImpl) this.f16025e).m14207b((String) this.f16022b, (Map) this.f16023c, (Map) this.f16024d);
                break;
            case 6:
                ImageStoreManager.getBase64ForTag$lambda$0((ImageStoreManager) this.f16025e, (String) this.f16022b, (Callback) this.f16023c, (Callback) this.f16024d);
                break;
            case 7:
                ImageViewUtils.m15078a((String) this.f16025e, (C2782l) this.f16022b, (ImageView) this.f16023c, (Uri) this.f16024d);
                break;
            case 8:
                IronSourceNativeAdAdapter.loadNativeAdForBidding$lambda$0((IronSourceNativeAdAdapter) this.f16025e, (JSONObject) this.f16022b, (NativeAdSmashListener) this.f16023c, (String) this.f16024d);
                break;
            case 9:
                C3487L2.b.m18928a((C3487L2) this.f16025e, (InterfaceC3340D) this.f16022b, (InterfaceC4943ch) this.f16023c, (C3469K2) this.f16024d);
                break;
            case 10:
                C3487L2.b.m18929a((C3487L2) this.f16025e, (InterfaceC3340D) this.f16022b, (InterfaceC4943ch) this.f16023c, (C5247q2) this.f16024d);
                break;
            case 11:
                LevelPlayNativeAd.m22480a((LevelPlayNativeAd) this.f16025e, (AdapterNativeAdData) this.f16022b, (AdapterNativeAdViewBinder) this.f16023c, (AdInfo) this.f16024d);
                break;
            case 12:
                ((MaxFullscreenAdImpl) this.f16025e).m13167a((Activity) this.f16022b, (Context) this.f16023c, (EnumC2602i) this.f16024d);
                break;
            case 13:
                ((MaxFullscreenAdImpl) this.f16025e).m13177a((String) this.f16023c, (String) this.f16024d, (Activity) this.f16022b);
                break;
            case 14:
                this.f16022b.mo7129d(((C13727wY0) this.f16025e).f59768a, (C12912rY0) this.f16023c, (C11279hY0) this.f16024d);
                break;
            case 15:
                ((MediationServiceImpl) this.f16025e).m13075a((C2586g3) this.f16022b, (Long) this.f16023c, (MaxAdListener) this.f16024d);
                break;
            case 16:
                PurchaseEffectHandler.handle$lambda$0((Activity) this.f16022b, (Effect) this.f16025e, (PurchaseEffectHandler) this.f16023c, (Function1) this.f16024d);
                break;
            case 17:
                ReanimatedNativeHierarchyManager.lambda$manageChildren$0((ArrayList) this.f16025e, (View) this.f16022b, (ViewGroupManager) this.f16023c, (ViewGroup) this.f16024d);
                break;
            case 18:
                List list = (List) this.f16025e;
                Tu2 tu2 = (Tu2) this.f16022b;
                C8087sD c8087sD = (C8087sD) this.f16023c;
                WorkDatabase workDatabase = (WorkDatabase) this.f16024d;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC11419iM1) it.next()).mo1946b(tu2.f15078a);
                }
                AbstractC12071mM1.m32453b(c8087sD, workDatabase, list);
                break;
            case 19:
                C3674Va.m19928a((C3674Va) this.f16025e, (C4929c3) this.f16022b, (AbstractC5397w3) this.f16023c, (Long) this.f16024d);
                break;
            case 20:
                C3696We.m20105a((C3696We) this.f16025e, (Context) this.f16022b, (C3589Qe) this.f16023c, (C3696We.b) this.f16024d);
                break;
            case 21:
                ((C2725a) this.f16025e).m13736a((FormError) this.f16022b, (C2643m0) this.f16023c, (C2725a.a) this.f16024d);
                break;
            case 22:
                C5985c.m27830a((File) this.f16025e, (C5985c) this.f16022b, (C5881l) this.f16023c, (AbstractC5991i) this.f16024d);
                break;
            case 23:
                C5985c.m27829a((C5881l) this.f16025e, (AbstractC5991i) this.f16022b, (C5985c) this.f16023c, (C5872c) this.f16024d);
                break;
            case 24:
                ((C2774d) this.f16025e).m14438a((File) this.f16022b, (C2774d.c) this.f16023c, (C2774d.a) this.f16024d);
                break;
            case 25:
                ((C2584g1) this.f16025e).m12323a((AppLovinNativeAdImpl) this.f16023c, (Activity) this.f16022b, (Uri) this.f16024d);
                break;
            case 26:
                ((C2584g1) this.f16025e).m12320a((C2508a) this.f16023c, (Activity) this.f16022b, (Uri) this.f16024d);
                break;
            case 27:
                ((C2683h) this.f16025e).m13387a((MaxAdapter.OnCompletionListener) this.f16023c, (MaxAdapterInitializationParameters) this.f16024d, (Activity) this.f16022b);
                break;
            case 28:
                ((C2683h) this.f16025e).m13390a((MaxAdapterResponseParameters) this.f16023c, (MaxAdFormat) this.f16024d, (Activity) this.f16022b);
                break;
            default:
                ((AbstractC2605i2) this.f16025e).m12552a((String) this.f16022b, (C2595h2) this.f16023c, (JSONObject) this.f16024d);
                break;
        }
    }

    public /* synthetic */ RunnableC1397V5(C2584g1 c2584g1, Object obj, Activity activity, Uri uri, int i) {
        this.f16021a = i;
        this.f16025e = c2584g1;
        this.f16023c = obj;
        this.f16022b = activity;
        this.f16024d = uri;
    }

    public /* synthetic */ RunnableC1397V5(Object obj, Object obj2, Object obj3, Activity activity, int i) {
        this.f16021a = i;
        this.f16025e = obj;
        this.f16023c = obj2;
        this.f16024d = obj3;
        this.f16022b = activity;
    }

    public /* synthetic */ RunnableC1397V5(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f16021a = i;
        this.f16025e = obj;
        this.f16022b = obj2;
        this.f16023c = obj3;
        this.f16024d = obj4;
    }
}
