package com.adapty.p007ui.internal.p008ui;

import android.graphics.Path;
import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC13590vh1;
import p000.AbstractC7544ka;
import p000.C11403iE1;
import p000.C13101sh1;
import p000.C6768ia;
import p000.EnumC10270bJ0;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006$"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/RectWithArcShape;", "LAS1;", "", "arcHeight", "", "segments", "<init>", "(FI)V", "Lkm1;", "path", "LiE1;", "bounds", "startY", "peakY", "LTi2;", "addParabola", "(Lkm1;LiE1;FFI)V", "LoV1;", "size", "LbJ0;", "layoutDirection", "LcR;", "density", "Lvh1;", "createOutline-Pq9zytI", "(JLbJ0;LcR;)Lvh1;", "createOutline", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "F", "I", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RectWithArcShape implements AS1 {
    private final float arcHeight;
    private final int segments;

    public RectWithArcShape(float f, int i) {
        this.arcHeight = f;
        this.segments = i;
    }

    private final void addParabola(InterfaceC11809km1 path, C11403iE1 bounds, float startY, float peakY, int segments) {
        float f = bounds.f47007c;
        float f2 = bounds.f47005a;
        double d = 2;
        float pow = ((startY - peakY) * 4) / ((float) Math.pow(f - f2, d));
        if (segments < 0) {
            return;
        }
        int i = 0;
        while (true) {
            ((C6768ia) path).m30346e((((bounds.f47007c - f2) * i) / segments) + f2, (((float) Math.pow(r2 - Float.intBitsToFloat((int) (bounds.m30267b() >> 32)), d)) * pow) + peakY);
            if (i == segments) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public AbstractC13590vh1 mo36416createOutlinePq9zytI(long size, EnumC10270bJ0 layoutDirection, InterfaceC2015cR density) {
        AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
        AbstractC10379bz0.m10865q(density, "density");
        C6768ia m32011a = AbstractC7544ka.m32011a();
        float intBitsToFloat = Float.intBitsToFloat((int) (size >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (size & 4294967295L));
        C11403iE1 c11403iE1 = new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat, intBitsToFloat2);
        Path path = m32011a.f47186a;
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat2);
        float f = this.arcHeight;
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f2 = f + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            m32011a.m30346e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
            addParabola(m32011a, c11403iE1, f2, (this.arcHeight / 2.0f) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.segments);
            m32011a = m32011a;
        } else if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m32011a.m30346e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            addParabola(m32011a, c11403iE1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - (this.arcHeight / 2.0f), this.segments);
        } else {
            m32011a.m30346e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            m32011a.m30346e(intBitsToFloat, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        m32011a.m30346e(intBitsToFloat, intBitsToFloat2);
        path.close();
        return new C13101sh1(m32011a);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!RectWithArcShape.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.ui.internal.ui.RectWithArcShape");
        RectWithArcShape rectWithArcShape = (RectWithArcShape) other;
        return this.arcHeight == rectWithArcShape.arcHeight && this.segments == rectWithArcShape.segments;
    }

    public int hashCode() {
        return (Float.hashCode(this.arcHeight) * 31) + this.segments;
    }

    public /* synthetic */ RectWithArcShape(float f, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i2 & 2) != 0 ? 50 : i);
    }
}
