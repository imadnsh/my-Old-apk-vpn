package p000;

import android.app.Activity;
import android.os.Handler;
import com.adapty.internal.crossplatform.p005ui.CreateFlowViewArgs;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ResultCallback;
import com.applovin.impl.AbstractActivityC2632l;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2643m0;
import com.applovin.impl.C2689n;
import com.applovin.impl.C2692n2;
import com.applovin.impl.C2699o;
import com.applovin.impl.C2819u;
import com.applovin.impl.C2832v2;
import com.applovin.impl.privacy.cmp.C2725a;
import com.applovin.impl.sdk.C2774d;
import com.applovin.impl.sdk.C2775e;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.facebook.react.bridge.Promise;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: EH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0281EH implements ResultCallback, OnCompleteListener, UserMessagingPlatform.OnConsentFormLoadSuccessListener, C2774d.c, AbstractC2552d.b, AbstractViewOnClickListenerC2841w2.a {

    /* renamed from: a */
    public final /* synthetic */ int f3264a;

    /* renamed from: b */
    public final /* synthetic */ Object f3265b;

    /* renamed from: c */
    public final /* synthetic */ Object f3266c;

    /* renamed from: d */
    public final /* synthetic */ Object f3267d;

    /* renamed from: e */
    public final /* synthetic */ Object f3268e;

    public /* synthetic */ C0281EH(CrossplatformUiHelper crossplatformUiHelper, AdaptyUI.FlowConfiguration flowConfiguration, CreateFlowViewArgs createFlowViewArgs, CrossplatformUiHelper.Callback callback) {
        this.f3264a = 1;
        this.f3265b = crossplatformUiHelper;
        this.f3268e = flowConfiguration;
        this.f3266c = createFlowViewArgs;
        this.f3267d = callback;
    }

    @Override // com.applovin.impl.AbstractC2552d.b
    /* renamed from: a */
    public void mo1803a(Activity activity) {
        AbstractActivityC2632l.m12867a((C2832v2) this.f3266c, (C2689n) this.f3265b, (C2699o) this.f3267d, (C2782l) this.f3268e, (MaxDebuggerAdUnitDetailActivity) activity);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        NativeRNFBTurboAnalytics.lambda$getSessionId$5((Handler) this.f3266c, (RunnableC10383c01) this.f3265b, (AtomicBoolean) this.f3267d, (Promise) this.f3268e, task);
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
    public void onConsentFormLoadSuccess(ConsentForm consentForm) {
        ((C2725a) this.f3266c).m13733a((C2725a.a) this.f3265b, (FormError) this.f3267d, (C2643m0) this.f3268e, consentForm);
    }

    @Override // com.adapty.utils.Callback
    public void onResult(Object obj) {
        switch (this.f3264a) {
            case 0:
                CrossplatformUiHelper.handleCreateFlowView$lambda$15((CreateFlowViewArgs) this.f3266c, (CrossplatformUiHelper) this.f3265b, (CrossplatformUiHelper.Callback) this.f3267d, (CrossplatformUiHelper.Callback) this.f3268e, (AdaptyResult) obj);
                break;
            default:
                CrossplatformUiHelper.handleCreateFlowView$lambda$15$lambda$14((CrossplatformUiHelper) this.f3265b, (AdaptyUI.FlowConfiguration) this.f3268e, (CreateFlowViewArgs) this.f3266c, (CrossplatformUiHelper.Callback) this.f3267d, (AdaptyResult) obj);
                break;
        }
    }

    public /* synthetic */ C0281EH(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f3264a = i;
        this.f3266c = obj;
        this.f3265b = obj2;
        this.f3267d = obj3;
        this.f3268e = obj4;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
    /* renamed from: a */
    public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
        ((AbstractActivityC2632l) this.f3266c).m12866a((C2782l) this.f3265b, (C2689n) this.f3267d, (C2699o) this.f3268e, c2692n2, c2832v2);
    }

    @Override // com.applovin.impl.sdk.C2774d.c
    /* renamed from: a */
    public void mo1847a(AbstractC2770b abstractC2770b, String str) {
        ((C2775e) this.f3266c).m14460a((C2775e.a) this.f3265b, (C2774d.a) this.f3267d, (C2819u) this.f3268e, abstractC2770b, str);
    }
}
