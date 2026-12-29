package com.adapty.p007ui.internal.p008ui.element;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC11854l11;
import p000.C10537cx0;
import p000.C7826oi;
import p000.GD0;
import p000.IK1;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J$\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0012J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b!\u0010\u0012¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;", "Ll11;", "Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;", "", "naturalWidth", "naturalHeight", "<init>", "(II)V", "create", "()Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;", "node", "LTi2;", "update", "(Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;)V", "Lcx0;", "inspectableProperties", "(Lcx0;)V", "component1", "()I", "component2", "copy", "(II)Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsModifier;", "", "toString", "()Ljava/lang/String;", "hashCode", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "I", "getNaturalWidth", "getNaturalHeight", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* data */ class ImageIntrinsicsModifier extends AbstractC11854l11 {
    private final int naturalHeight;
    private final int naturalWidth;

    public ImageIntrinsicsModifier(int i, int i2) {
        this.naturalWidth = i;
        this.naturalHeight = i2;
    }

    public static /* synthetic */ ImageIntrinsicsModifier copy$default(ImageIntrinsicsModifier imageIntrinsicsModifier, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = imageIntrinsicsModifier.naturalWidth;
        }
        if ((i3 & 2) != 0) {
            i2 = imageIntrinsicsModifier.naturalHeight;
        }
        return imageIntrinsicsModifier.copy(i, i2);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    /* renamed from: component1, reason: from getter */
    public final int getNaturalWidth() {
        return this.naturalWidth;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNaturalHeight() {
        return this.naturalHeight;
    }

    public final ImageIntrinsicsModifier copy(int naturalWidth, int naturalHeight) {
        return new ImageIntrinsicsModifier(naturalWidth, naturalHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageIntrinsicsModifier)) {
            return false;
        }
        ImageIntrinsicsModifier imageIntrinsicsModifier = (ImageIntrinsicsModifier) other;
        return this.naturalWidth == imageIntrinsicsModifier.naturalWidth && this.naturalHeight == imageIntrinsicsModifier.naturalHeight;
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    public final int getNaturalHeight() {
        return this.naturalHeight;
    }

    public final int getNaturalWidth() {
        return this.naturalWidth;
    }

    public int hashCode() {
        return Integer.hashCode(this.naturalHeight) + (Integer.hashCode(this.naturalWidth) * 31);
    }

    @Override // p000.AbstractC11854l11
    public void inspectableProperties(C10537cx0 c10537cx0) {
        AbstractC10379bz0.m10865q(c10537cx0, "<this>");
        c10537cx0.f42949a = "imageIntrinsics";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Integer.valueOf(this.naturalWidth), "naturalWidth");
        c7826oi.m33063c(Integer.valueOf(this.naturalHeight), "naturalHeight");
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }

    public String toString() {
        return GD0.m2525g(this.naturalWidth, "ImageIntrinsicsModifier(naturalWidth=", this.naturalHeight, ", naturalHeight=", ")");
    }

    @Override // p000.AbstractC11854l11
    public ImageIntrinsicsNode create() {
        return new ImageIntrinsicsNode(this.naturalWidth, this.naturalHeight);
    }

    @Override // p000.AbstractC11854l11
    public void update(ImageIntrinsicsNode node) {
        AbstractC10379bz0.m10865q(node, "node");
        if (node.getNaturalWidth() == this.naturalWidth && node.getNaturalHeight() == this.naturalHeight) {
            return;
        }
        node.setNaturalWidth(this.naturalWidth);
        node.setNaturalHeight(this.naturalHeight);
        IK1.m3494s0(node).m9466G();
    }
}
