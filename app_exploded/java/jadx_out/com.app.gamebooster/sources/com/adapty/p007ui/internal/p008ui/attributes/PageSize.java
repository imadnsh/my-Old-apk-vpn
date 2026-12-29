package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PageSize;", "", "()V", "PageFraction", "Unit", "Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;", "Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class PageSize {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PageSize$PageFraction;", "Lcom/adapty/ui/internal/ui/attributes/PageSize;", "fraction", "", "(F)V", "getFraction$adapty_ui_release", "()F", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class PageFraction extends PageSize {
        public static final int $stable = 0;
        private final float fraction;

        public PageFraction(float f) {
            super(null);
            this.fraction = f;
        }

        /* renamed from: getFraction$adapty_ui_release, reason: from getter */
        public final float getFraction() {
            return this.fraction;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/PageSize$Unit;", "Lcom/adapty/ui/internal/ui/attributes/PageSize;", "value", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)V", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Unit extends PageSize {
        public static final int $stable = 0;
        private final DimUnit value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unit(DimUnit dimUnit) {
            super(null);
            AbstractC10379bz0.m10865q(dimUnit, "value");
            this.value = dimUnit;
        }

        /* renamed from: getValue$adapty_ui_release, reason: from getter */
        public final DimUnit getValue() {
            return this.value;
        }
    }

    public /* synthetic */ PageSize(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PageSize() {
    }
}
