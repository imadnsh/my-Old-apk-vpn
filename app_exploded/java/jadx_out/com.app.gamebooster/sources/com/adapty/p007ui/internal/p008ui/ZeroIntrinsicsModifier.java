package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10837eo1;
import p000.C13157t00;
import p000.InterfaceC11202h11;
import p000.InterfaceC11440iX0;
import p000.InterfaceC11901lJ0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC9674Sy0;
import p000.InterfaceC9728Ty0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\f\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0015\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J#\u0010\u0016\u001a\u00020\u000f*\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ZeroIntrinsicsModifier;", "LlJ0;", "<init>", "()V", "LpX0;", "LiX0;", "measurable", "LqE;", "constraints", "LoX0;", "measure-3p2s80s", "(LpX0;LiX0;J)LoX0;", "measure", "LTy0;", "LSy0;", "", "width", "minIntrinsicHeight", "(LTy0;LSy0;I)I", "maxIntrinsicHeight", "height", "minIntrinsicWidth", "maxIntrinsicWidth", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ZeroIntrinsicsModifier implements InterfaceC11901lJ0 {
    public static final ZeroIntrinsicsModifier INSTANCE = new ZeroIntrinsicsModifier();

    private ZeroIntrinsicsModifier() {
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // p000.InterfaceC10876f11
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
    public Object foldIn(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public Object foldOut(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }

    @Override // p000.InterfaceC11901lJ0
    public int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return 0;
    }

    @Override // p000.InterfaceC11901lJ0
    public int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return 0;
    }

    @Override // p000.InterfaceC11901lJ0
    /* renamed from: measure-3p2s80s */
    public InterfaceC12420oX0 mo36436measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$measure");
        AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new ZeroIntrinsicsModifier$measure$1(mo936P));
    }

    @Override // p000.InterfaceC11901lJ0
    public int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return 0;
    }

    @Override // p000.InterfaceC11901lJ0
    public int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
        return 0;
    }

    @Override // p000.InterfaceC11202h11
    public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
        return super.then(interfaceC11202h11);
    }
}
