package com.adapty.p007ui.internal.utils;

import com.adapty.p007ui.AdaptyFlowInsets;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.EnumC10270bJ0;
import p000.InterfaceC11994lt2;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/InsetWrapper;", "", "<init>", "()V", "LcR;", "density", "", "getTop", "(LcR;)I", "getBottom", "LbJ0;", "layoutDirection", "getLeft", "(LcR;LbJ0;)I", "getRight", "", "isCustom", "()Z", "Custom", "System", "Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;", "Lcom/adapty/ui/internal/utils/InsetWrapper$System;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class InsetWrapper {

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;", "Lcom/adapty/ui/internal/utils/InsetWrapper;", "Lcom/adapty/ui/AdaptyFlowInsets;", "insets", "<init>", "(Lcom/adapty/ui/AdaptyFlowInsets;)V", "LcR;", "density", "", "getBottom", "(LcR;)I", "LbJ0;", "layoutDirection", "getLeft", "(LcR;LbJ0;)I", "getRight", "getTop", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/adapty/ui/AdaptyFlowInsets;", "getInsets$adapty_ui_release", "()Lcom/adapty/ui/AdaptyFlowInsets;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Custom extends InsetWrapper {
        public static final int $stable = 0;
        private final AdaptyFlowInsets insets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(AdaptyFlowInsets adaptyFlowInsets) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyFlowInsets, "insets");
            this.insets = adaptyFlowInsets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Custom.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.ui.internal.utils.InsetWrapper.Custom");
            return AbstractC10379bz0.m10859k(this.insets, ((Custom) other).insets);
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getBottom(InterfaceC2015cR density) {
            AbstractC10379bz0.m10865q(density, "density");
            return this.insets.getBottom();
        }

        /* renamed from: getInsets$adapty_ui_release, reason: from getter */
        public final AdaptyFlowInsets getInsets() {
            return this.insets;
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getLeft(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection) {
            AbstractC10379bz0.m10865q(density, "density");
            AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
            return layoutDirection == EnumC10270bJ0.f21743b ? this.insets.getEnd() : this.insets.getStart();
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getRight(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection) {
            AbstractC10379bz0.m10865q(density, "density");
            AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
            return layoutDirection == EnumC10270bJ0.f21743b ? this.insets.getStart() : this.insets.getEnd();
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getTop(InterfaceC2015cR density) {
            AbstractC10379bz0.m10865q(density, "density");
            return this.insets.getTop();
        }

        public int hashCode() {
            return this.insets.hashCode();
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/InsetWrapper$System;", "Lcom/adapty/ui/internal/utils/InsetWrapper;", "Llt2;", "insets", "<init>", "(Llt2;)V", "LcR;", "density", "", "getBottom", "(LcR;)I", "LbJ0;", "layoutDirection", "getLeft", "(LcR;LbJ0;)I", "getRight", "getTop", "", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Llt2;", "getInsets$adapty_ui_release", "()Llt2;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class System extends InsetWrapper {
        public static final int $stable = 0;
        private final InterfaceC11994lt2 insets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public System(InterfaceC11994lt2 interfaceC11994lt2) {
            super(null);
            AbstractC10379bz0.m10865q(interfaceC11994lt2, "insets");
            this.insets = interfaceC11994lt2;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!System.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.ui.internal.utils.InsetWrapper.System");
            return AbstractC10379bz0.m10859k(this.insets, ((System) other).insets);
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getBottom(InterfaceC2015cR density) {
            AbstractC10379bz0.m10865q(density, "density");
            return this.insets.mo2377c(density);
        }

        /* renamed from: getInsets$adapty_ui_release, reason: from getter */
        public final InterfaceC11994lt2 getInsets() {
            return this.insets;
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getLeft(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection) {
            AbstractC10379bz0.m10865q(density, "density");
            AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
            return this.insets.mo2378d(density, layoutDirection);
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getRight(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection) {
            AbstractC10379bz0.m10865q(density, "density");
            AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
            return this.insets.mo2376b(density, layoutDirection);
        }

        @Override // com.adapty.p007ui.internal.utils.InsetWrapper
        public int getTop(InterfaceC2015cR density) {
            AbstractC10379bz0.m10865q(density, "density");
            return this.insets.mo2375a(density);
        }

        public int hashCode() {
            return this.insets.hashCode();
        }
    }

    public /* synthetic */ InsetWrapper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int getBottom(InterfaceC2015cR density);

    public abstract int getLeft(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection);

    public abstract int getRight(InterfaceC2015cR density, EnumC10270bJ0 layoutDirection);

    public abstract int getTop(InterfaceC2015cR density);

    public final boolean isCustom() {
        return this instanceof Custom;
    }

    private InsetWrapper() {
    }
}
