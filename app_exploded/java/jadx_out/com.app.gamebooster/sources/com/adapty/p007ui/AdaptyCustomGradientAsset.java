package com.adapty.p007ui;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.adapty.p007ui.AdaptyUI;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0002\u0007\bB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomGradientAsset;", "Lcom/adapty/ui/AdaptyCustomAsset;", "value", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;)V", "getValue$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "ColorStop", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyCustomGradientAsset extends AdaptyCustomAsset {
    private final AdaptyUI.FlowConfiguration.Asset.Gradient value;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomGradientAsset$ColorStop;", "", C5126m4.i.f35940O, "", C5126m4.i.f35949V, "", "(FI)V", "getColor$adapty_ui_release", "()I", "getPosition$adapty_ui_release", "()F", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ColorStop {
        public static final int $stable = 0;
        private final int color;
        private final float position;

        public ColorStop(float f, int i) {
            this.position = f;
            this.color = i;
        }

        /* renamed from: getColor$adapty_ui_release, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* renamed from: getPosition$adapty_ui_release, reason: from getter */
        public final float getPosition() {
            return this.position;
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J6\u0010\u0003\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0007J&\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J6\u0010\u0013\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0007J0\u0010\u0018\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\fH\u0007J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001b\u001a\u00020\fH\u0002¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/AdaptyCustomGradientAsset$Companion;", "", "()V", "linear", "Lcom/adapty/ui/AdaptyCustomGradientAsset;", AdaptyCustomAssetTypeAdapterFactory.VALUES, "", "Lcom/adapty/ui/AdaptyCustomGradientAsset$ColorStop;", AdaptyCustomAssetTypeAdapterFactory.POINTS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;", "colorStops", "startX", "", "startY", "endX", "endY", "of", "type", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;", "radial", "centerX", "centerY", "startRadius", "endRadius", "sweep", "angle", "withFakeStartRadius", "normalizedStart", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: of */
        private final AdaptyCustomGradientAsset m11239of(AdaptyUI.FlowConfiguration.Asset.Gradient.Type type, List<ColorStop> colorStops, AdaptyUI.FlowConfiguration.Asset.Gradient.Points points) {
            List<ColorStop> list = colorStops;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            for (ColorStop colorStop : list) {
                arrayList.add(new AdaptyUI.FlowConfiguration.Asset.Gradient.Value(colorStop.getPosition(), new AdaptyUI.FlowConfiguration.Asset.Color(colorStop.getColor(), null, 2, null)));
            }
            return new AdaptyCustomGradientAsset(new AdaptyUI.FlowConfiguration.Asset.Gradient(type, arrayList, points, null, 8, null));
        }

        public static /* synthetic */ AdaptyCustomGradientAsset sweep$default(Companion companion, List list, float f, float f2, float f3, int i, Object obj) {
            if ((i & 8) != 0) {
                f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            return companion.sweep(list, f, f2, f3);
        }

        private final List<ColorStop> withFakeStartRadius(List<ColorStop> colorStops, float normalizedStart) {
            ColorStop colorStop = (ColorStop) AbstractC8207tz.m34797S0(colorStops);
            int color = colorStop != null ? colorStop.getColor() : -16777216;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ColorStop(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, color));
            arrayList.add(new ColorStop(normalizedStart, color));
            for (ColorStop colorStop2 : colorStops) {
                arrayList.add(new ColorStop((colorStop2.getPosition() * (1.0f - normalizedStart)) + normalizedStart, colorStop2.getColor()));
            }
            return arrayList;
        }

        public final AdaptyCustomGradientAsset linear(List<ColorStop> colorStops, float startX, float startY, float endX, float endY) {
            AbstractC10379bz0.m10865q(colorStops, "colorStops");
            return linear(colorStops, new AdaptyUI.FlowConfiguration.Asset.Gradient.Points(startX, startY, endX, endY));
        }

        public final AdaptyCustomGradientAsset radial(List<ColorStop> colorStops, float centerX, float centerY, float startRadius, float endRadius) {
            AbstractC10379bz0.m10865q(colorStops, "colorStops");
            long floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L);
            float intBitsToFloat = (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) * endRadius) + centerX;
            float intBitsToFloat2 = (Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) * endRadius) + centerY;
            AdaptyUI.FlowConfiguration.Asset.Gradient.Type type = AdaptyUI.FlowConfiguration.Asset.Gradient.Type.RADIAL;
            if (startRadius != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                colorStops = withFakeStartRadius(colorStops, startRadius / endRadius);
            }
            return m11239of(type, colorStops, new AdaptyUI.FlowConfiguration.Asset.Gradient.Points(centerX, centerY, intBitsToFloat, intBitsToFloat2));
        }

        public final AdaptyCustomGradientAsset sweep(List<ColorStop> colorStops, float centerX, float centerY, float angle) {
            AbstractC10379bz0.m10865q(colorStops, "colorStops");
            double radians = Math.toRadians(angle);
            return m11239of(AdaptyUI.FlowConfiguration.Asset.Gradient.Type.CONIC, colorStops, new AdaptyUI.FlowConfiguration.Asset.Gradient.Points(centerX, centerY, ((float) Math.cos(radians)) + centerX, ((float) Math.sin(radians)) + centerY));
        }

        private Companion() {
        }

        private final AdaptyCustomGradientAsset linear(List<ColorStop> values, AdaptyUI.FlowConfiguration.Asset.Gradient.Points points) {
            return m11239of(AdaptyUI.FlowConfiguration.Asset.Gradient.Type.LINEAR, values, points);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyCustomGradientAsset(AdaptyUI.FlowConfiguration.Asset.Gradient gradient) {
        super(null);
        AbstractC10379bz0.m10865q(gradient, "value");
        this.value = gradient;
    }

    public static final AdaptyCustomGradientAsset linear(List<ColorStop> list, float f, float f2, float f3, float f4) {
        return INSTANCE.linear(list, f, f2, f3, f4);
    }

    public static final AdaptyCustomGradientAsset radial(List<ColorStop> list, float f, float f2, float f3, float f4) {
        return INSTANCE.radial(list, f, f2, f3, f4);
    }

    public static final AdaptyCustomGradientAsset sweep(List<ColorStop> list, float f, float f2, float f3) {
        return INSTANCE.sweep(list, f, f2, f3);
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final AdaptyUI.FlowConfiguration.Asset.Gradient getValue() {
        return this.value;
    }
}
