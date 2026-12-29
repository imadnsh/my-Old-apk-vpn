package com.adapty.p007ui.internal.p008ui;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%¨\u0006&"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;", "Ll11;", "Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;", "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "crossFadeBrush", "LAS1;", "shape", "", "isDarkTheme", "<init>", "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)V", "component1", "()Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "component2", "()LAS1;", "component3", "()Z", "create", "()Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeNode;)V", "copy", "(Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;LAS1;Z)Lcom/adapty/ui/internal/ui/BackgroundWithCrossFadeElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "Lcom/adapty/ui/internal/ui/CrossFadeGradientBrush;", "LAS1;", "Z", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* data */ class BackgroundWithCrossFadeElement extends AbstractC11854l11 {
    private final CrossFadeGradientBrush crossFadeBrush;
    private final boolean isDarkTheme;
    private final AS1 shape;

    public BackgroundWithCrossFadeElement(CrossFadeGradientBrush crossFadeGradientBrush, AS1 as1, boolean z) {
        AbstractC10379bz0.m10865q(crossFadeGradientBrush, "crossFadeBrush");
        AbstractC10379bz0.m10865q(as1, "shape");
        this.crossFadeBrush = crossFadeGradientBrush;
        this.shape = as1;
        this.isDarkTheme = z;
    }

    /* renamed from: component1, reason: from getter */
    private final CrossFadeGradientBrush getCrossFadeBrush() {
        return this.crossFadeBrush;
    }

    /* renamed from: component2, reason: from getter */
    private final AS1 getShape() {
        return this.shape;
    }

    /* renamed from: component3, reason: from getter */
    private final boolean getIsDarkTheme() {
        return this.isDarkTheme;
    }

    public static /* synthetic */ BackgroundWithCrossFadeElement copy$default(BackgroundWithCrossFadeElement backgroundWithCrossFadeElement, CrossFadeGradientBrush crossFadeGradientBrush, AS1 as1, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            crossFadeGradientBrush = backgroundWithCrossFadeElement.crossFadeBrush;
        }
        if ((i & 2) != 0) {
            as1 = backgroundWithCrossFadeElement.shape;
        }
        if ((i & 4) != 0) {
            z = backgroundWithCrossFadeElement.isDarkTheme;
        }
        return backgroundWithCrossFadeElement.copy(crossFadeGradientBrush, as1, z);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final BackgroundWithCrossFadeElement copy(CrossFadeGradientBrush crossFadeBrush, AS1 shape, boolean isDarkTheme) {
        AbstractC10379bz0.m10865q(crossFadeBrush, "crossFadeBrush");
        AbstractC10379bz0.m10865q(shape, "shape");
        return new BackgroundWithCrossFadeElement(crossFadeBrush, shape, isDarkTheme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundWithCrossFadeElement)) {
            return false;
        }
        BackgroundWithCrossFadeElement backgroundWithCrossFadeElement = (BackgroundWithCrossFadeElement) other;
        return AbstractC10379bz0.m10859k(this.crossFadeBrush, backgroundWithCrossFadeElement.crossFadeBrush) && AbstractC10379bz0.m10859k(this.shape, backgroundWithCrossFadeElement.shape) && this.isDarkTheme == backgroundWithCrossFadeElement.isDarkTheme;
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = (this.shape.hashCode() + (this.crossFadeBrush.hashCode() * 31)) * 31;
        boolean z = this.isDarkTheme;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return "BackgroundWithCrossFadeElement(crossFadeBrush=" + this.crossFadeBrush + ", shape=" + this.shape + ", isDarkTheme=" + this.isDarkTheme + ")";
    }

    @Override // p000.AbstractC11854l11
    public BackgroundWithCrossFadeNode create() {
        return new BackgroundWithCrossFadeNode(this.crossFadeBrush, this.shape, this.isDarkTheme);
    }

    @Override // p000.AbstractC11854l11
    public void update(BackgroundWithCrossFadeNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        node.setCrossFadeBrush(this.crossFadeBrush);
        node.setShape(this.shape);
        node.setDarkTheme(this.isDarkTheme);
    }
}
