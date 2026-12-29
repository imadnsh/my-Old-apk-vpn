package com.adapty.p007ui.internal.p008ui;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC1277TC;
import p000.AbstractC13590vh1;
import p000.AbstractC14007yB2;
import p000.AbstractC6476e8;
import p000.C11403iE1;
import p000.C13101sh1;
import p000.C13264th1;
import p000.C13427uh1;
import p000.C13697wJ0;
import p000.C1760aa;
import p000.C8333vu;
import p000.H02;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC10991fl1;
import p000.InterfaceC2015cR;
import p000.InterfaceC8202tu;
import p000.MJ1;

@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B:\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010 R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ShadowNode;", "Lg11;", "LHW;", "LNC;", "Lzz;", C5126m4.i.f35949V, "LAS1;", "shape", "LGV;", "blurRadius", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "offset", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "rotation", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "scale", "<init>", "(JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "LKE;", "LTi2;", "draw", "(LKE;)V", "J", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "LAS1;", "getShape", "()LAS1;", "setShape", "(LAS1;)V", "F", "getBlurRadius-D9Ej5fM", "()F", "setBlurRadius-0680j_4", "(F)V", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "getOffset", "()Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "setOffset", "(Lcom/adapty/ui/internal/ui/attributes/DpOffset;)V", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "getRotation", "()Lcom/adapty/ui/internal/ui/attributes/Rotation;", "setRotation", "(Lcom/adapty/ui/internal/ui/attributes/Rotation;)V", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "getScale", "()Lcom/adapty/ui/internal/ui/attributes/Scale;", "setScale", "(Lcom/adapty/ui/internal/ui/attributes/Scale;)V", "Lfl1;", "paint", "Lfl1;", "", "cachedBlurPx", "Landroid/graphics/BlurMaskFilter;", "cachedMaskFilter", "Landroid/graphics/BlurMaskFilter;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class ShadowNode extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC0882NC {
    private float blurRadius;
    private float cachedBlurPx;
    private BlurMaskFilter cachedMaskFilter;
    private long color;
    private DpOffset offset;
    private final InterfaceC10991fl1 paint;
    private Rotation rotation;
    private Scale scale;
    private AS1 shape;

    public /* synthetic */ ShadowNode(long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, as1, f, dpOffset, rotation, scale);
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14551h);
        float mo1656f0 = interfaceC2015cR.mo1656f0(this.blurRadius);
        float mo1656f02 = interfaceC2015cR.mo1656f0(this.offset.getX());
        float mo1656f03 = interfaceC2015cR.mo1656f0(this.offset.getY());
        float x = this.scale.getX() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.MIN_VALUE : this.scale.getX();
        float y = this.scale.getY() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Float.MIN_VALUE : this.scale.getY();
        double radians = Math.toRadians(-this.rotation.getDegrees());
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d = mo1656f02 / x;
        double d2 = mo1656f03 / y;
        float f = (float) ((d * cos) - (d2 * sin));
        float f2 = (float) ((d2 * cos) + (d * sin));
        float sqrt = mo1656f0 / ((float) Math.sqrt(x * y < Float.MIN_VALUE ? Float.MIN_VALUE : r6));
        if (this.cachedBlurPx != sqrt) {
            this.cachedBlurPx = sqrt;
            this.cachedMaskFilter = sqrt > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? new BlurMaskFilter(sqrt, BlurMaskFilter.Blur.NORMAL) : null;
        }
        AS1 as1 = this.shape;
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        C8333vu c8333vu = c13697wJ0.f59631a;
        AbstractC13590vh1 mo36416createOutlinePq9zytI = as1.mo36416createOutlinePq9zytI(c8333vu.mo3592b(), c13697wJ0.getLayoutDirection(), interfaceC2015cR);
        Paint paint = (Paint) ((C1760aa) this.paint).f20129b;
        paint.setColor(AbstractC14007yB2.m36023a0(this.color));
        paint.setMaskFilter(this.cachedMaskFilter);
        InterfaceC8202tu m3155B = c8333vu.f59386b.m3155B();
        m3155B.mo28761n();
        m3155B.mo28753f(f, f2);
        if (mo36416createOutlinePq9zytI instanceof C13264th1) {
            C11403iE1 c11403iE1 = ((C13264th1) mo36416createOutlinePq9zytI).f57930a;
            m3155B.mo28766t(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d, this.paint);
        } else if (mo36416createOutlinePq9zytI instanceof C13427uh1) {
            MJ1 mj1 = ((C13427uh1) mo36416createOutlinePq9zytI).f58592a;
            Canvas m29000a = AbstractC6476e8.m29000a(m3155B);
            float f3 = mj1.f9277a;
            long j = mj1.f9281e;
            m29000a.drawRoundRect(f3, mj1.f9278b, mj1.f9279c, mj1.f9280d, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), (Paint) ((C1760aa) this.paint).f20129b);
        } else if (mo36416createOutlinePq9zytI instanceof C13101sh1) {
            m3155B.mo28760m(((C13101sh1) mo36416createOutlinePq9zytI).f57148a, this.paint);
        }
        m3155B.mo28755h();
        c13697wJ0.m35344a();
    }

    /* renamed from: getBlurRadius-D9Ej5fM, reason: not valid java name and from getter */
    public final float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final DpOffset getOffset() {
        return this.offset;
    }

    public final Rotation getRotation() {
        return this.rotation;
    }

    public final Scale getScale() {
        return this.scale;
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

    /* renamed from: setBlurRadius-0680j_4, reason: not valid java name */
    public final void m36540setBlurRadius0680j_4(float f) {
        this.blurRadius = f;
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m36541setColor8_81llA(long j) {
        this.color = j;
    }

    public final void setOffset(DpOffset dpOffset) {
        AbstractC10379bz0.m10865q(dpOffset, "<set-?>");
        this.offset = dpOffset;
    }

    public final void setRotation(Rotation rotation) {
        AbstractC10379bz0.m10865q(rotation, "<set-?>");
        this.rotation = rotation;
    }

    public final void setScale(Scale scale) {
        AbstractC10379bz0.m10865q(scale, "<set-?>");
        this.scale = scale;
    }

    public final void setShape(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "<set-?>");
        this.shape = as1;
    }

    private ShadowNode(long j, AS1 as1, float f, DpOffset dpOffset, Rotation rotation, Scale scale) {
        this.color = j;
        this.shape = as1;
        this.blurRadius = f;
        this.offset = dpOffset;
        this.rotation = rotation;
        this.scale = scale;
        this.paint = H02.m2933e();
        this.cachedBlurPx = Float.NaN;
    }
}
