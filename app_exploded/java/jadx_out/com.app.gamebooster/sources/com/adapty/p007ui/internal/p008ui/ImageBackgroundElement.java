package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import com.adapty.p007ui.AdaptyUI;
import com.facebook.react.modules.appstate.AppStateModule;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006("}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ImageBackgroundElement;", "Ll11;", "Lcom/adapty/ui/internal/ui/ImageBackgroundNode;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", AppStateModule.APP_STATE_BACKGROUND, "LAS1;", "shape", "Landroid/content/Context;", "context", "<init>", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Landroid/content/Context;)V", "component1", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "component2", "()LAS1;", "component3", "()Landroid/content/Context;", "create", "()Lcom/adapty/ui/internal/ui/ImageBackgroundNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/ImageBackgroundNode;)V", "copy", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;LAS1;Landroid/content/Context;)Lcom/adapty/ui/internal/ui/ImageBackgroundElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "LAS1;", "Landroid/content/Context;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* data */ class ImageBackgroundElement extends AbstractC11854l11 {
    private final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> background;
    private final Context context;
    private final AS1 shape;

    public ImageBackgroundElement(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> composite, AS1 as1, Context context) {
        AbstractC10379bz0.m10865q(composite, AppStateModule.APP_STATE_BACKGROUND);
        AbstractC10379bz0.m10865q(as1, "shape");
        AbstractC10379bz0.m10865q(context, "context");
        this.background = composite;
        this.shape = as1;
        this.context = context;
    }

    private final AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> component1() {
        return this.background;
    }

    /* renamed from: component2, reason: from getter */
    private final AS1 getShape() {
        return this.shape;
    }

    /* renamed from: component3, reason: from getter */
    private final Context getContext() {
        return this.context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageBackgroundElement copy$default(ImageBackgroundElement imageBackgroundElement, AdaptyUI.FlowConfiguration.Asset.Composite composite, AS1 as1, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            composite = imageBackgroundElement.background;
        }
        if ((i & 2) != 0) {
            as1 = imageBackgroundElement.shape;
        }
        if ((i & 4) != 0) {
            context = imageBackgroundElement.context;
        }
        return imageBackgroundElement.copy(composite, as1, context);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final ImageBackgroundElement copy(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Filling.Local> background, AS1 shape, Context context) {
        AbstractC10379bz0.m10865q(background, AppStateModule.APP_STATE_BACKGROUND);
        AbstractC10379bz0.m10865q(shape, "shape");
        AbstractC10379bz0.m10865q(context, "context");
        return new ImageBackgroundElement(background, shape, context);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageBackgroundElement)) {
            return false;
        }
        ImageBackgroundElement imageBackgroundElement = (ImageBackgroundElement) other;
        return AbstractC10379bz0.m10859k(this.background, imageBackgroundElement.background) && AbstractC10379bz0.m10859k(this.shape, imageBackgroundElement.shape) && AbstractC10379bz0.m10859k(this.context, imageBackgroundElement.context);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    public int hashCode() {
        return this.context.hashCode() + ((this.shape.hashCode() + (this.background.hashCode() * 31)) * 31);
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return "ImageBackgroundElement(background=" + this.background + ", shape=" + this.shape + ", context=" + this.context + ")";
    }

    @Override // p000.AbstractC11854l11
    public ImageBackgroundNode create() {
        return new ImageBackgroundNode(this.background, this.shape, this.context);
    }

    @Override // p000.AbstractC11854l11
    public void update(ImageBackgroundNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        node.setBackground(this.background);
        node.setShape(this.shape);
        node.setContext(this.context);
    }
}
