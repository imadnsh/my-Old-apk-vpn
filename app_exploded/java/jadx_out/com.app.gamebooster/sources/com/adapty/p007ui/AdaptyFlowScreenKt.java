package com.adapty.p007ui;

import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.p008ui.FlowViewModelFactory;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import p000.AbstractC1010P8;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC12305no2;
import p000.AbstractC8161tH;
import p000.AbstractC9028Gz0;
import p000.C13286to2;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8014rH;
import p000.HQ0;
import p000.IF1;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13921xj0;
import p000.InterfaceC1537XB;
import p000.ND1;
import p000.RQ1;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ac\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "flowConfiguration", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "eventListener", "Lcom/adapty/ui/AdaptyFlowInsets;", "insets", "Lcom/adapty/ui/AdaptyCustomAssets;", "customAssets", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "observerModeHandler", "LTi2;", "AdaptyFlowScreen", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;LXB;II)V", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowScreenKt {
    public static final void AdaptyFlowScreen(AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        AbstractC12305no2 m6389g;
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(791542808);
        AdaptyFlowInsets adaptyFlowInsets2 = (i2 & 8) != 0 ? AdaptyFlowInsets.Unspecified : adaptyFlowInsets;
        AdaptyCustomAssets adaptyCustomAssets2 = (i2 & 16) != 0 ? AdaptyCustomAssets.Empty : adaptyCustomAssets;
        AdaptyUiTagResolver adaptyUiTagResolver2 = (i2 & 32) != 0 ? AdaptyUiTagResolver.Default : adaptyUiTagResolver;
        AdaptyUiTimerResolver adaptyUiTimerResolver2 = (i2 & 64) != 0 ? AdaptyUiTimerResolver.Default : adaptyUiTimerResolver;
        AdaptyUiObserverModeHandler adaptyUiObserverModeHandler2 = (i2 & 128) != 0 ? null : adaptyUiObserverModeHandler;
        Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            FlowViewModelArgs.Companion companion = FlowViewModelArgs.INSTANCE;
            String valueOf = String.valueOf(UUID.randomUUID().toString().hashCode());
            Locale currentLocale = UtilsKt.getCurrentLocale(context);
            AbstractC10379bz0.m10864p(currentLocale, "context.getCurrentLocale()");
            m29325L = companion.create(valueOf, currentLocale);
            c6548fC.m29358j0(m29325L);
        }
        FlowViewModelArgs flowViewModelArgs = (FlowViewModelArgs) m29325L;
        if (flowViewModelArgs == null) {
            ND1 m29369r = c6548fC.m29369r();
            if (m29369r == null) {
                return;
            }
            m29369r.f9985d = new AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2(flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets2, adaptyCustomAssets2, adaptyUiTagResolver2, adaptyUiTimerResolver2, adaptyUiObserverModeHandler2, i, i2);
            return;
        }
        String id = flowConfiguration.getId();
        FlowViewModelFactory flowViewModelFactory = new FlowViewModelFactory(flowViewModelArgs);
        c6548fC.m29338Z(1729797275);
        InterfaceC13449uo2 interfaceC13449uo2 = (InterfaceC13449uo2) c6548fC.m29357j(HQ0.f5769a);
        if (interfaceC13449uo2 == null) {
            c6548fC.m29337Y(1260197609);
            interfaceC13449uo2 = AbstractC10188ap2.m10472a((View) c6548fC.m29357j(AbstractC1010P8.f11361f));
        } else {
            c6548fC.m29337Y(1260196493);
        }
        c6548fC.m29367p(false);
        if (interfaceC13449uo2 == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC8161tH defaultViewModelCreationExtras = interfaceC13449uo2 instanceof InterfaceC13921xj0 ? ((InterfaceC13921xj0) interfaceC13449uo2).getDefaultViewModelCreationExtras() : C8014rH.f56040b;
        XD0 mo3768b = IF1.f6249a.mo3768b(FlowViewModel.class);
        C13286to2 viewModelStore = interfaceC13449uo2.getViewModelStore();
        AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
        AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        RQ1 rq1 = new RQ1(viewModelStore, flowViewModelFactory, defaultViewModelCreationExtras);
        if (id != null) {
            m6389g = rq1.m6389g(id, mo3768b);
        } else {
            String mo8167h = mo3768b.mo8167h();
            if (mo8167h == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            m6389g = rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), mo3768b);
        }
        c6548fC.m29367p(false);
        FlowViewModel flowViewModel = (FlowViewModel) m6389g;
        System.identityHashCode(flowViewModel);
        AdaptyUiObserverModeHandler adaptyUiObserverModeHandler3 = adaptyUiObserverModeHandler2;
        AdaptyCustomAssets adaptyCustomAssets3 = adaptyCustomAssets2;
        AdaptyUiTagResolver adaptyUiTagResolver3 = adaptyUiTagResolver2;
        AdaptyUiTimerResolver adaptyUiTimerResolver3 = adaptyUiTimerResolver2;
        AdaptyFlowInsets adaptyFlowInsets3 = adaptyFlowInsets2;
        AbstractC9028Gz0.m2877e(flowConfiguration, new AdaptyFlowScreenKt$AdaptyFlowScreen$1(flowViewModel, flowConfiguration, flowViewModelArgs, context, adaptyFlowEventListener, adaptyFlowInsets3, adaptyCustomAssets3, adaptyUiTagResolver3, adaptyUiTimerResolver3, adaptyUiObserverModeHandler3, list), c6548fC);
        if (flowViewModel.getDataState().getValue() != null) {
            AdaptyFlowInternalKt.AdaptyFlowInternal(flowViewModel, c6548fC, 8);
        }
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new AdaptyFlowScreenKt$AdaptyFlowScreen$2(flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets3, adaptyCustomAssets3, adaptyUiTagResolver3, adaptyUiTimerResolver3, adaptyUiObserverModeHandler3, i, i2);
    }
}
