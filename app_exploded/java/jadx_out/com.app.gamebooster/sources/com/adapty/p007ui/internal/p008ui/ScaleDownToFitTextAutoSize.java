package com.adapty.p007ui.internal.p008ui;

import android.text.Layout;
import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11064g92;
import p000.AbstractC12776qh2;
import p000.AbstractC9327Mm1;
import p000.C10738e92;
import p000.C12132ml1;
import p000.C7945qE;
import p000.C8380wd;
import p000.EnumC10270bJ0;
import p000.F92;
import p000.M92;
import p000.N92;
import p000.S21;
import p000.U21;
import p000.V21;
import p000.W21;
import p000.W62;
import p000.X62;
import p000.Z82;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u0002*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001d\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;", "LW62;", "LM92;", "minFontSize", "maxFontSize", "stepSize", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/ui/OverflowResult;", "LTi2;", "onOverflowAtMin", "<init>", "(JJJLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "LX62;", "LqE;", "constraints", "Lwd;", "text", "getFontSize-Ci0_558", "(LX62;JLwd;)J", "getFontSize", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getMinFontSize-XSAIIZE", "()J", "getMaxFontSize-XSAIIZE", "Lkotlin/jvm/functions/Function1;", "lastChosenK", "Ljava/lang/Integer;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ScaleDownToFitTextAutoSize implements W62 {
    private Integer lastChosenK;
    private final long maxFontSize;
    private final long minFontSize;
    private final Function1 onOverflowAtMin;
    private final long stepSize;

    public /* synthetic */ ScaleDownToFitTextAutoSize(long j, long j2, long j3, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, function1);
    }

    private static final OverflowResult getFontSize_Ci0_558$checkOverflowAt(X62 x62, long j, C8380wd c8380wd, long j2, float f) {
        long j3;
        long mo1662u = x62.mo1662u(f);
        U21 u21 = (U21) x62;
        V21 v21 = u21.f15152b;
        F92 f92 = v21.f15967l;
        if (M92.m4650d(mo1662u)) {
            mo1662u = W21.m7820a(v21.f15967l.f4060a.f11632b, mo1662u);
        }
        long j4 = mo1662u;
        if (!M92.m4647a(j4, v21.f15967l.f4060a.f11632b)) {
            v21.m7563f(F92.m2119a(v21.f15967l, 0L, j4, null, null, 0L, null, 0L, null, null, 16777213));
        }
        boolean z = true;
        if (v21.f15961f > 1) {
            EnumC10270bJ0 enumC10270bJ0 = v21.f15969n;
            AbstractC10379bz0.m10862n(enumC10270bJ0);
            j3 = v21.m7565h(j, enumC10270bJ0);
        } else {
            j3 = j;
        }
        EnumC10270bJ0 enumC10270bJ02 = v21.f15969n;
        AbstractC10379bz0.m10862n(enumC10270bJ02);
        S21 m7559b = v21.m7559b(j3, enumC10270bJ02);
        EnumC10270bJ0 enumC10270bJ03 = v21.f15969n;
        AbstractC10379bz0.m10862n(enumC10270bJ03);
        C10738e92 m7564g = v21.m7564g(enumC10270bJ03, j3, m7559b);
        S21 s21 = m7564g.f43866b;
        Z82 z82 = m7564g.f43865a;
        long j5 = m7564g.f43867c;
        u21.f15151a = m7564g;
        v21.m7563f(f92);
        boolean z2 = C7945qE.m33509d(j2) && ((int) (j5 >> 32)) > C7945qE.m33513h(j2);
        boolean z3 = C7945qE.m33508c(j2) && ((int) (j5 & 4294967295L)) > C7945qE.m33512g(j2);
        int i = z82.f19054f;
        if (i == 1 || i == 3) {
            z = m7564g.m29013d();
        } else {
            if (i != 4 && i != 5 && i != 2) {
                throw new IllegalStateException(("TextOverflow " + AbstractC12776qh2.m33659s0(z82.f19054f) + " is not supported.").toString());
            }
            int i2 = s21.f13602f;
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    s21.m6616m(i3);
                    ArrayList arrayList = s21.f13604h;
                    Layout layout = ((C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i3, arrayList))).f52690a.f43445d.f18293f;
                    ThreadLocal threadLocal = AbstractC11064g92.f45403a;
                    if (layout.getEllipsisCount(i3) > 0) {
                        break;
                    }
                    i3++;
                } else if (!m7564g.m29013d()) {
                    z = false;
                }
            }
        }
        return new OverflowResult(z, z2, z3);
    }

    private static final float getFontSize_Ci0_558$pxForK(float f, float f2, int i) {
        return (i * f2) + f;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ScaleDownToFitTextAutoSize)) {
            return false;
        }
        ScaleDownToFitTextAutoSize scaleDownToFitTextAutoSize = (ScaleDownToFitTextAutoSize) other;
        return M92.m4647a(scaleDownToFitTextAutoSize.minFontSize, this.minFontSize) && M92.m4647a(scaleDownToFitTextAutoSize.maxFontSize, this.maxFontSize) && M92.m4647a(scaleDownToFitTextAutoSize.stepSize, this.stepSize);
    }

    @Override // p000.W62
    /* renamed from: getFontSize-Ci0_558 */
    public long mo36439getFontSizeCi0_558(X62 x62, long j, C8380wd c8380wd) {
        int i = 0;
        AbstractC10379bz0.m10865q(x62, "$this$getFontSize");
        AbstractC10379bz0.m10865q(c8380wd, "text");
        U21 u21 = (U21) x62;
        float mo1650I = u21.mo1650I(this.stepSize);
        float mo1650I2 = u21.mo1650I(this.minFontSize);
        float mo1650I3 = u21.mo1650I(this.maxFontSize);
        if (Float.isInfinite(mo1650I) || Float.isNaN(mo1650I) || mo1650I <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return x62.mo1662u(mo1650I2);
        }
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mo1650I2);
        if (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mo1650I3) <= max) {
            this.lastChosenK = 0;
            return x62.mo1662u(max);
        }
        int floor = (int) Math.floor((r2 - max) / mo1650I);
        if (floor < 0) {
            floor = 0;
        }
        long m33506a = C7945qE.m33506a(j, 0, 0, 0, Integer.MAX_VALUE, 7);
        Integer num = this.lastChosenK;
        if (num != null) {
            floor = Math.min(num.intValue(), floor);
        }
        int i2 = floor;
        OverflowResult fontSize_Ci0_558$checkOverflowAt = getFontSize_Ci0_558$checkOverflowAt(x62, m33506a, c8380wd, j, getFontSize_Ci0_558$pxForK(max, mo1650I, 0));
        if (fontSize_Ci0_558$checkOverflowAt.getDidOverflow()) {
            this.lastChosenK = 0;
            Function1 function1 = this.onOverflowAtMin;
            if (function1 != null) {
                function1.invoke(fontSize_Ci0_558$checkOverflowAt);
            }
            return this.minFontSize;
        }
        float fontSize_Ci0_558$pxForK = getFontSize_Ci0_558$pxForK(max, mo1650I, i2);
        if (!getFontSize_Ci0_558$checkOverflowAt(x62, m33506a, c8380wd, j, fontSize_Ci0_558$pxForK).getDidOverflow()) {
            this.lastChosenK = Integer.valueOf(i2);
            return x62.mo1662u(fontSize_Ci0_558$pxForK);
        }
        int i3 = i2 - 1;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = 0;
        while (i <= i3) {
            int i5 = (i + i3) >>> 1;
            if (getFontSize_Ci0_558$checkOverflowAt(x62, m33506a, c8380wd, j, getFontSize_Ci0_558$pxForK(max, mo1650I, i5)).getDidOverflow()) {
                i3 = i5 - 1;
            } else {
                i = i5 + 1;
                i4 = i5;
            }
        }
        this.lastChosenK = Integer.valueOf(i4);
        return x62.mo1662u(getFontSize_Ci0_558$pxForK(max, mo1650I, i4));
    }

    /* renamed from: getMaxFontSize-XSAIIZE, reason: not valid java name and from getter */
    public final long getMaxFontSize() {
        return this.maxFontSize;
    }

    /* renamed from: getMinFontSize-XSAIIZE, reason: not valid java name and from getter */
    public final long getMinFontSize() {
        return this.minFontSize;
    }

    public int hashCode() {
        long j = this.minFontSize;
        N92[] n92Arr = M92.f9202b;
        return Long.hashCode(this.stepSize) + AbstractC9327Mm1.m4799f(Long.hashCode(j) * 31, 31, this.maxFontSize);
    }

    private ScaleDownToFitTextAutoSize(long j, long j2, long j3, Function1 function1) {
        this.minFontSize = j;
        this.maxFontSize = j2;
        this.stepSize = j3;
        this.onOverflowAtMin = function1;
    }
}
