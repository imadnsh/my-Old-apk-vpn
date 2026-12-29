package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.facebook.react.modules.appstate.AppStateModule;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC1277TC;
import p000.AbstractC13590vh1;
import p000.AbstractC6476e8;
import p000.AbstractC6490eM;
import p000.AbstractC7544ka;
import p000.C13101sh1;
import p000.C13264th1;
import p000.C13427uh1;
import p000.C13697wJ0;
import p000.C6768ia;
import p000.C8333vu;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;
import p000.InterfaceC8202tu;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ImageBackgroundNode;", "Lg11;", "LHW;", "LNC;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", AppStateModule.APP_STATE_BACKGROUND, "LAS1;", "shape", "Landroid/content/Context;", "context", "<init>", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Landroid/content/Context;)V", "LKE;", "LTi2;", "draw", "(LKE;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "getBackground", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "setBackground", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;)V", "LAS1;", "getShape", "()LAS1;", "setShape", "(LAS1;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class ImageBackgroundNode extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC0882NC {
    private AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> background;
    private Context context;
    private AS1 shape;

    public ImageBackgroundNode(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> composite, AS1 as1, Context context) {
        AbstractC10379bz0.m10865q(composite, AppStateModule.APP_STATE_BACKGROUND);
        AbstractC10379bz0.m10865q(as1, "shape");
        AbstractC10379bz0.m10865q(context, "context");
        this.background = composite;
        this.shape = as1;
        this.context = context;
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> composite = this.background;
        AbstractC10379bz0.m10863o(composite, "null cannot be cast to non-null type com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite<T of com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Composite.cast>");
        Context context = this.context;
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        C8333vu c8333vu = c13697wJ0.f59631a;
        ComposeFill.Image m36551toComposeFillcSwnlzA = ShapeKt.m36551toComposeFillcSwnlzA(composite, context, c8333vu.mo3592b());
        if (m36551toComposeFillcSwnlzA != null) {
            InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14551h);
            InterfaceC8202tu m3155B = c8333vu.f59386b.m3155B();
            m3155B.mo28761n();
            if (!AbstractC10379bz0.m10859k(this.shape, AbstractC6490eM.f44028d)) {
                C6768ia m32011a = AbstractC7544ka.m32011a();
                AbstractC13590vh1 mo36416createOutlinePq9zytI = this.shape.mo36416createOutlinePq9zytI(c8333vu.mo3592b(), c13697wJ0.getLayoutDirection(), interfaceC2015cR);
                if (mo36416createOutlinePq9zytI instanceof C13264th1) {
                    InterfaceC11809km1.m32042a(m32011a, ((C13264th1) mo36416createOutlinePq9zytI).f57930a);
                } else if (mo36416createOutlinePq9zytI instanceof C13427uh1) {
                    InterfaceC11809km1.m32044c(m32011a, ((C13427uh1) mo36416createOutlinePq9zytI).f58592a);
                } else if (mo36416createOutlinePq9zytI instanceof C13101sh1) {
                    InterfaceC11809km1.m32043b(m32011a, ((C13101sh1) mo36416createOutlinePq9zytI).f57148a);
                }
                m3155B.mo28749b(m32011a);
            }
            AbstractC6476e8.m29000a(m3155B).drawBitmap(m36551toComposeFillcSwnlzA.getImage(), m36551toComposeFillcSwnlzA.getMatrix(), m36551toComposeFillcSwnlzA.getPaint());
            m3155B.mo28755h();
        }
        c13697wJ0.m35344a();
    }

    public final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> getBackground() {
        return this.background;
    }

    public final Context getContext() {
        return this.context;
    }

    public final AS1 getShape() {
        return this.shape;
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onDensityChange() {
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onLayoutDirectionChange() {
    }

    @Override // p000.InterfaceC0499HW
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
    }

    public final void setBackground(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> composite) {
        AbstractC10379bz0.m10865q(composite, "<set-?>");
        this.background = composite;
    }

    public final void setContext(Context context) {
        AbstractC10379bz0.m10865q(context, "<set-?>");
        this.context = context;
    }

    public final void setShape(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "<set-?>");
        this.shape = as1;
    }
}
