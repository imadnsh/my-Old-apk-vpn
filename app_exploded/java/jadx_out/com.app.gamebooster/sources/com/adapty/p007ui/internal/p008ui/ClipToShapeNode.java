package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC1277TC;
import p000.AbstractC13590vh1;
import p000.C13101sh1;
import p000.C13697wJ0;
import p000.C8333vu;
import p000.EnumC10270bJ0;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;
import p000.InterfaceC8202tu;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0007R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\f¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ClipToShapeNode;", "Lg11;", "LHW;", "LNC;", "LAS1;", "shape", "<init>", "(LAS1;)V", "LKE;", "LTi2;", "draw", "(LKE;)V", "LAS1;", "getShape", "()LAS1;", "setShape", "", "useCustomClip", "Ljava/lang/Boolean;", "cachedShape", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class ClipToShapeNode extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC0882NC {
    private AS1 cachedShape;
    private AS1 shape;
    private Boolean useCustomClip;

    public ClipToShapeNode(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "shape");
        this.shape = as1;
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14551h);
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14557n);
        if (!AbstractC10379bz0.m10859k(this.cachedShape, this.shape)) {
            AS1 as1 = this.shape;
            this.cachedShape = as1;
            this.useCustomClip = Boolean.valueOf(as1.mo36416createOutlinePq9zytI((Float.floatToRawIntBits(100.0f) << 32) | (Float.floatToRawIntBits(100.0f) & 4294967295L), enumC10270bJ0, interfaceC2015cR) instanceof C13101sh1);
        }
        if (!AbstractC10379bz0.m10859k(this.useCustomClip, Boolean.TRUE)) {
            ((C13697wJ0) interfaceC0683KE).m35344a();
            return;
        }
        AS1 as12 = this.shape;
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        C8333vu c8333vu = c13697wJ0.f59631a;
        AbstractC13590vh1 mo36416createOutlinePq9zytI = as12.mo36416createOutlinePq9zytI(c8333vu.mo3592b(), enumC10270bJ0, interfaceC2015cR);
        AbstractC10379bz0.m10863o(mo36416createOutlinePq9zytI, "null cannot be cast to non-null type androidx.compose.ui.graphics.Outline.Generic");
        InterfaceC11809km1 interfaceC11809km1 = ((C13101sh1) mo36416createOutlinePq9zytI).f57148a;
        InterfaceC8202tu m3155B = c8333vu.f59386b.m3155B();
        m3155B.mo28761n();
        m3155B.mo28749b(interfaceC11809km1);
        c13697wJ0.m35344a();
        m3155B.mo28755h();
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

    public final void setShape(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "<set-?>");
        this.shape = as1;
    }
}
