package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001a\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR+\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/StaticOffsetNode;", "Lg11;", "LnJ0;", "LGV;", "offsetX", "offsetY", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "LpX0;", "LiX0;", "measurable", "LqE;", "constraints", "LoX0;", "measure-3p2s80s", "(LpX0;LiX0;J)LoX0;", "measure", "F", "getOffsetX-D9Ej5fM", "()F", "setOffsetX-0680j_4", "(F)V", "getOffsetY-D9Ej5fM", "setOffsetY-0680j_4", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class StaticOffsetNode extends AbstractC11039g11 implements InterfaceC12227nJ0 {
    private float offsetX;
    private float offsetY;

    public /* synthetic */ StaticOffsetNode(float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2);
    }

    /* renamed from: getOffsetX-D9Ej5fM, reason: not valid java name and from getter */
    public final float getOffsetX() {
        return this.offsetX;
    }

    /* renamed from: getOffsetY-D9Ej5fM, reason: not valid java name and from getter */
    public final float getOffsetY() {
        return this.offsetY;
    }

    @Override // p000.InterfaceC12227nJ0
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return super.maxIntrinsicHeight(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return super.maxIntrinsicWidth(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$measure");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        int mo1649G = interfaceC12584pX0.mo1649G(this.offsetX);
        int mo1649G2 = interfaceC12584pX0.mo1649G(this.offsetY);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new StaticOffsetNode$measure$1(mo936P, mo1649G, mo1649G2));
    }

    @Override // p000.InterfaceC12227nJ0
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return super.minIntrinsicHeight(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        return super.minIntrinsicWidth(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onDensityChange() {
    }

    @Override // p000.InterfaceC0620JQ
    public /* bridge */ /* synthetic */ void onLayoutDirectionChange() {
    }

    /* renamed from: setOffsetX-0680j_4, reason: not valid java name */
    public final void m36548setOffsetX0680j_4(float f) {
        this.offsetX = f;
    }

    /* renamed from: setOffsetY-0680j_4, reason: not valid java name */
    public final void m36549setOffsetY0680j_4(float f) {
        this.offsetY = f;
    }

    private StaticOffsetNode(float f, float f2) {
        this.offsetX = f;
        this.offsetY = f2;
    }
}
