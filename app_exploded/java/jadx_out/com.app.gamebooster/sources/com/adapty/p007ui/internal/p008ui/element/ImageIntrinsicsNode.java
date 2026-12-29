package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10837eo1;
import p000.AbstractC11039g11;
import p000.C13157t00;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12227nJ0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC9674Sy0;
import p000.InterfaceC9728Ty0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0018\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J#\u0010\u0019\u001a\u00020\u0003*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/ImageIntrinsicsNode;", "Lg11;", "LnJ0;", "", "naturalWidth", "naturalHeight", "<init>", "(II)V", "LpX0;", "LiX0;", "measurable", "LqE;", "constraints", "LoX0;", "measure-3p2s80s", "(LpX0;LiX0;J)LoX0;", "measure", "LTy0;", "LSy0;", "width", "minIntrinsicHeight", "(LTy0;LSy0;I)I", "maxIntrinsicHeight", "height", "minIntrinsicWidth", "maxIntrinsicWidth", "I", "getNaturalWidth", "()I", "setNaturalWidth", "(I)V", "getNaturalHeight", "setNaturalHeight", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class ImageIntrinsicsNode extends AbstractC11039g11 implements InterfaceC12227nJ0 {
    private int naturalHeight;
    private int naturalWidth;

    public ImageIntrinsicsNode(int i, int i2) {
        this.naturalWidth = i;
        this.naturalHeight = i2;
    }

    public final int getNaturalHeight() {
        return this.naturalHeight;
    }

    public final int getNaturalWidth() {
        return this.naturalWidth;
    }

    @Override // p000.InterfaceC12227nJ0
    public int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return minIntrinsicHeight(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    public int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return minIntrinsicWidth(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$measure");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new ImageIntrinsicsNode$measure$1(mo936P));
    }

    @Override // p000.InterfaceC12227nJ0
    public int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int i2;
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        int i3 = this.naturalWidth;
        if (i3 <= 0 || (i2 = this.naturalHeight) <= 0) {
            return 0;
        }
        return (int) ((i * i2) / i3);
    }

    @Override // p000.InterfaceC12227nJ0
    public int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        int i2;
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        int i3 = this.naturalWidth;
        if (i3 <= 0 || (i2 = this.naturalHeight) <= 0) {
            return 0;
        }
        return (int) ((i * i3) / i2);
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onDensityChange() {
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onLayoutDirectionChange() {
    }

    public final void setNaturalHeight(int i) {
        this.naturalHeight = i;
    }

    public final void setNaturalWidth(int i) {
        this.naturalWidth = i;
    }
}
