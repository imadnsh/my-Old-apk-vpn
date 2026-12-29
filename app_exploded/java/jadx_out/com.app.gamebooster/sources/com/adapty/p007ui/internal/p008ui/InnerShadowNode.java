package com.adapty.p007ui.internal.p008ui;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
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
import p000.C6768ia;
import p000.C8333vu;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC0882NC;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;
import p000.MJ1;

@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B*\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R+\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00100\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010!R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00067"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/InnerShadowNode;", "Lg11;", "LHW;", "LNC;", "Lzz;", C5126m4.i.f35949V, "LAS1;", "shape", "LGV;", "blurRadius", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "offset", "<init>", "(JLAS1;FLcom/adapty/ui/internal/ui/attributes/DpOffset;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lvh1;", "Landroid/graphics/Path;", "dst", "toNativePath", "(Lvh1;Landroid/graphics/Path;)Landroid/graphics/Path;", "LKE;", "LTi2;", "draw", "(LKE;)V", "J", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "LAS1;", "getShape", "()LAS1;", "setShape", "(LAS1;)V", "F", "getBlurRadius-D9Ej5fM", "()F", "setBlurRadius-0680j_4", "(F)V", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "getOffset", "()Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "setOffset", "(Lcom/adapty/ui/internal/ui/attributes/DpOffset;)V", "Landroid/graphics/Paint;", "shadowPaint", "Landroid/graphics/Paint;", "cutoutPaint", "clipPaint", "outlinePath", "Landroid/graphics/Path;", "", "cachedBlurPx", "Landroid/graphics/BlurMaskFilter;", "cachedMaskFilter", "Landroid/graphics/BlurMaskFilter;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class InnerShadowNode extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC0882NC {
    private float blurRadius;
    private float cachedBlurPx;
    private BlurMaskFilter cachedMaskFilter;
    private final Paint clipPaint;
    private long color;
    private final Paint cutoutPaint;
    private DpOffset offset;
    private final Path outlinePath;
    private final Paint shadowPaint;
    private AS1 shape;

    public /* synthetic */ InnerShadowNode(long j, AS1 as1, float f, DpOffset dpOffset, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, as1, f, dpOffset);
    }

    private final Path toNativePath(AbstractC13590vh1 abstractC13590vh1, Path path) {
        path.rewind();
        if (abstractC13590vh1 instanceof C13264th1) {
            C11403iE1 c11403iE1 = ((C13264th1) abstractC13590vh1).f57930a;
            path.addRect(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d, Path.Direction.CW);
            return path;
        }
        if (!(abstractC13590vh1 instanceof C13427uh1)) {
            if (!(abstractC13590vh1 instanceof C13101sh1)) {
                return path;
            }
            InterfaceC11809km1 interfaceC11809km1 = ((C13101sh1) abstractC13590vh1).f57148a;
            if (!(interfaceC11809km1 instanceof C6768ia)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            path.set(((C6768ia) interfaceC11809km1).f47186a);
            return path;
        }
        MJ1 mj1 = ((C13427uh1) abstractC13590vh1).f58592a;
        float f = mj1.f9277a;
        long j = mj1.f9284h;
        long j2 = mj1.f9283g;
        long j3 = mj1.f9282f;
        long j4 = mj1.f9281e;
        path.addRoundRect(f, mj1.f9278b, mj1.f9279c, mj1.f9280d, new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))}, Path.Direction.CW);
        return path;
    }

    @Override // p000.InterfaceC0499HW
    public void draw(InterfaceC0683KE interfaceC0683KE) {
        AbstractC10379bz0.m10865q(interfaceC0683KE, "<this>");
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        c13697wJ0.m35344a();
        C8333vu c8333vu = c13697wJ0.f59631a;
        int intBitsToFloat = (int) Float.intBitsToFloat((int) (c8333vu.mo3592b() >> 32));
        int intBitsToFloat2 = (int) Float.intBitsToFloat((int) (c8333vu.mo3592b() & 4294967295L));
        if (intBitsToFloat <= 0 || intBitsToFloat2 <= 0) {
            return;
        }
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14551h);
        float mo1656f0 = interfaceC2015cR.mo1656f0(this.blurRadius);
        float mo1656f02 = interfaceC2015cR.mo1656f0(this.offset.getX());
        float mo1656f03 = interfaceC2015cR.mo1656f0(this.offset.getY());
        if (this.cachedBlurPx != mo1656f0) {
            this.cachedBlurPx = mo1656f0;
            this.cachedMaskFilter = mo1656f0 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? new BlurMaskFilter(mo1656f0, BlurMaskFilter.Blur.NORMAL) : null;
        }
        this.shadowPaint.setColor(AbstractC14007yB2.m36023a0(this.color));
        this.cutoutPaint.setMaskFilter(this.cachedMaskFilter);
        AbstractC13590vh1 mo36416createOutlinePq9zytI = this.shape.mo36416createOutlinePq9zytI(c8333vu.mo3592b(), c13697wJ0.getLayoutDirection(), interfaceC2015cR);
        Canvas m29000a = AbstractC6476e8.m29000a(c8333vu.f59386b.m3155B());
        m29000a.saveLayer(null, null);
        m29000a.drawPaint(this.shadowPaint);
        m29000a.save();
        m29000a.translate(mo1656f02, mo1656f03);
        m29000a.drawPath(toNativePath(mo36416createOutlinePq9zytI, this.outlinePath), this.cutoutPaint);
        m29000a.restore();
        m29000a.drawPath(toNativePath(mo36416createOutlinePq9zytI, this.outlinePath), this.clipPaint);
        m29000a.restore();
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
    public final void m36495setBlurRadius0680j_4(float f) {
        this.blurRadius = f;
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m36496setColor8_81llA(long j) {
        this.color = j;
    }

    public final void setOffset(DpOffset dpOffset) {
        AbstractC10379bz0.m10865q(dpOffset, "<set-?>");
        this.offset = dpOffset;
    }

    public final void setShape(AS1 as1) {
        AbstractC10379bz0.m10865q(as1, "<set-?>");
        this.shape = as1;
    }

    private InnerShadowNode(long j, AS1 as1, float f, DpOffset dpOffset) {
        this.color = j;
        this.shape = as1;
        this.blurRadius = f;
        this.offset = dpOffset;
        this.shadowPaint = new Paint();
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.cutoutPaint = paint;
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.clipPaint = paint2;
        this.outlinePath = new Path();
        this.cachedBlurPx = Float.NaN;
    }
}
