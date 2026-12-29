package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.event.EventHandler;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;

@Metadata(m32049d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0001RB\u009b\u0001\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017¢\u0006\u0002\u0010\u0019J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u0013HÀ\u0003¢\u0006\u0002\b5J\u0010\u00106\u001a\u0004\u0018\u00010\u0015HÀ\u0003¢\u0006\u0002\b7J\u0016\u00108\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017HÀ\u0003¢\u0006\u0002\b9J\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0004\b=\u0010/J\u0010\u0010>\u001a\u0004\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b?J\u0010\u0010@\u001a\u0004\u0018\u00010\nHÀ\u0003¢\u0006\u0002\bAJ\u0010\u0010B\u001a\u0004\u0018\u00010\fHÀ\u0003¢\u0006\u0002\bCJ\u000e\u0010D\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\bEJ\u0010\u0010F\u001a\u0004\u0018\u00010\u000fHÀ\u0003¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0011HÀ\u0003¢\u0006\u0002\bIJ¢\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u000fHÖ\u0001R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001f¨\u0006S"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseProps;", "", "widthSpec", "Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "heightSpec", "weight", "", "shape", "Lcom/adapty/ui/internal/ui/attributes/Shape;", "padding", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "offset", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "opacity", "focusId", "", "rotation", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "scale", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "uiEnabled", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "eventHandlers", "", "Lcom/adapty/ui/internal/ui/event/EventHandler;", "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)V", "getEventHandlers$adapty_ui_release", "()Ljava/util/List;", "getFocusId$adapty_ui_release", "()Ljava/lang/String;", "getHeightSpec$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "getOffset$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Offset;", "getOpacity$adapty_ui_release", "()F", "getPadding$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "getRotation$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Rotation;", "getScale$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Scale;", "getShape$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape;", "getUiEnabled$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "getWeight$adapty_ui_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getWidthSpec$adapty_ui_release", "component1", "component1$adapty_ui_release", "component10", "component10$adapty_ui_release", "component11", "component11$adapty_ui_release", "component12", "component12$adapty_ui_release", "component2", "component2$adapty_ui_release", "component3", "component3$adapty_ui_release", "component4", "component4$adapty_ui_release", "component5", "component5$adapty_ui_release", "component6", "component6$adapty_ui_release", "component7", "component7$adapty_ui_release", "component8", "component8$adapty_ui_release", "component9", "component9$adapty_ui_release", "copy", "(Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/Shape;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Lcom/adapty/ui/internal/ui/attributes/Offset;FLjava/lang/String;Lcom/adapty/ui/internal/ui/attributes/Rotation;Lcom/adapty/ui/internal/ui/attributes/Scale;Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;)Lcom/adapty/ui/internal/ui/element/BaseProps;", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class BaseProps {
    private final List<EventHandler> eventHandlers;
    private final String focusId;
    private final DimSpec heightSpec;
    private final Offset offset;
    private final float opacity;
    private final EdgeEntities padding;
    private final Rotation rotation;
    private final Scale scale;
    private final Shape shape;
    private final OneWayBinding uiEnabled;
    private final Float weight;
    private final DimSpec widthSpec;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final BaseProps EMPTY = new BaseProps(null, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4095, null);

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseProps$Companion;", "", "()V", "EMPTY", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getEMPTY", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BaseProps getEMPTY() {
            return BaseProps.EMPTY;
        }

        private Companion() {
        }
    }

    public BaseProps() {
        this(null, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ BaseProps copy$default(BaseProps baseProps, DimSpec dimSpec, DimSpec dimSpec2, Float f, Shape shape, EdgeEntities edgeEntities, Offset offset, float f2, String str, Rotation rotation, Scale scale, OneWayBinding oneWayBinding, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            dimSpec = baseProps.widthSpec;
        }
        if ((i & 2) != 0) {
            dimSpec2 = baseProps.heightSpec;
        }
        if ((i & 4) != 0) {
            f = baseProps.weight;
        }
        if ((i & 8) != 0) {
            shape = baseProps.shape;
        }
        if ((i & 16) != 0) {
            edgeEntities = baseProps.padding;
        }
        if ((i & 32) != 0) {
            offset = baseProps.offset;
        }
        if ((i & 64) != 0) {
            f2 = baseProps.opacity;
        }
        if ((i & 128) != 0) {
            str = baseProps.focusId;
        }
        if ((i & 256) != 0) {
            rotation = baseProps.rotation;
        }
        if ((i & 512) != 0) {
            scale = baseProps.scale;
        }
        if ((i & 1024) != 0) {
            oneWayBinding = baseProps.uiEnabled;
        }
        if ((i & 2048) != 0) {
            list = baseProps.eventHandlers;
        }
        OneWayBinding oneWayBinding2 = oneWayBinding;
        List list2 = list;
        Rotation rotation2 = rotation;
        Scale scale2 = scale;
        float f3 = f2;
        String str2 = str;
        EdgeEntities edgeEntities2 = edgeEntities;
        Offset offset2 = offset;
        return baseProps.copy(dimSpec, dimSpec2, f, shape, edgeEntities2, offset2, f3, str2, rotation2, scale2, oneWayBinding2, list2);
    }

    /* renamed from: component1$adapty_ui_release, reason: from getter */
    public final DimSpec getWidthSpec() {
        return this.widthSpec;
    }

    /* renamed from: component10$adapty_ui_release, reason: from getter */
    public final Scale getScale() {
        return this.scale;
    }

    /* renamed from: component11$adapty_ui_release, reason: from getter */
    public final OneWayBinding getUiEnabled() {
        return this.uiEnabled;
    }

    public final List<EventHandler> component12$adapty_ui_release() {
        return this.eventHandlers;
    }

    /* renamed from: component2$adapty_ui_release, reason: from getter */
    public final DimSpec getHeightSpec() {
        return this.heightSpec;
    }

    /* renamed from: component3$adapty_ui_release, reason: from getter */
    public final Float getWeight() {
        return this.weight;
    }

    /* renamed from: component4$adapty_ui_release, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    /* renamed from: component5$adapty_ui_release, reason: from getter */
    public final EdgeEntities getPadding() {
        return this.padding;
    }

    /* renamed from: component6$adapty_ui_release, reason: from getter */
    public final Offset getOffset() {
        return this.offset;
    }

    /* renamed from: component7$adapty_ui_release, reason: from getter */
    public final float getOpacity() {
        return this.opacity;
    }

    /* renamed from: component8$adapty_ui_release, reason: from getter */
    public final String getFocusId() {
        return this.focusId;
    }

    /* renamed from: component9$adapty_ui_release, reason: from getter */
    public final Rotation getRotation() {
        return this.rotation;
    }

    public final BaseProps copy(DimSpec widthSpec, DimSpec heightSpec, Float weight, Shape shape, EdgeEntities padding, Offset offset, float opacity, String focusId, Rotation rotation, Scale scale, OneWayBinding uiEnabled, List<EventHandler> eventHandlers) {
        return new BaseProps(widthSpec, heightSpec, weight, shape, padding, offset, opacity, focusId, rotation, scale, uiEnabled, eventHandlers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseProps)) {
            return false;
        }
        BaseProps baseProps = (BaseProps) other;
        return AbstractC10379bz0.m10859k(this.widthSpec, baseProps.widthSpec) && AbstractC10379bz0.m10859k(this.heightSpec, baseProps.heightSpec) && AbstractC10379bz0.m10859k(this.weight, baseProps.weight) && AbstractC10379bz0.m10859k(this.shape, baseProps.shape) && AbstractC10379bz0.m10859k(this.padding, baseProps.padding) && AbstractC10379bz0.m10859k(this.offset, baseProps.offset) && Float.compare(this.opacity, baseProps.opacity) == 0 && AbstractC10379bz0.m10859k(this.focusId, baseProps.focusId) && AbstractC10379bz0.m10859k(this.rotation, baseProps.rotation) && AbstractC10379bz0.m10859k(this.scale, baseProps.scale) && AbstractC10379bz0.m10859k(this.uiEnabled, baseProps.uiEnabled) && AbstractC10379bz0.m10859k(this.eventHandlers, baseProps.eventHandlers);
    }

    public final List<EventHandler> getEventHandlers$adapty_ui_release() {
        return this.eventHandlers;
    }

    public final String getFocusId$adapty_ui_release() {
        return this.focusId;
    }

    public final DimSpec getHeightSpec$adapty_ui_release() {
        return this.heightSpec;
    }

    public final Offset getOffset$adapty_ui_release() {
        return this.offset;
    }

    public final float getOpacity$adapty_ui_release() {
        return this.opacity;
    }

    public final EdgeEntities getPadding$adapty_ui_release() {
        return this.padding;
    }

    public final Rotation getRotation$adapty_ui_release() {
        return this.rotation;
    }

    public final Scale getScale$adapty_ui_release() {
        return this.scale;
    }

    public final Shape getShape$adapty_ui_release() {
        return this.shape;
    }

    public final OneWayBinding getUiEnabled$adapty_ui_release() {
        return this.uiEnabled;
    }

    public final Float getWeight$adapty_ui_release() {
        return this.weight;
    }

    public final DimSpec getWidthSpec$adapty_ui_release() {
        return this.widthSpec;
    }

    public int hashCode() {
        DimSpec dimSpec = this.widthSpec;
        int hashCode = (dimSpec == null ? 0 : dimSpec.hashCode()) * 31;
        DimSpec dimSpec2 = this.heightSpec;
        int hashCode2 = (hashCode + (dimSpec2 == null ? 0 : dimSpec2.hashCode())) * 31;
        Float f = this.weight;
        int hashCode3 = (hashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Shape shape = this.shape;
        int hashCode4 = (hashCode3 + (shape == null ? 0 : shape.hashCode())) * 31;
        EdgeEntities edgeEntities = this.padding;
        int hashCode5 = (hashCode4 + (edgeEntities == null ? 0 : edgeEntities.hashCode())) * 31;
        Offset offset = this.offset;
        int m35716b = AbstractC8432xM.m35716b(this.opacity, (hashCode5 + (offset == null ? 0 : offset.hashCode())) * 31, 31);
        String str = this.focusId;
        int hashCode6 = (m35716b + (str == null ? 0 : str.hashCode())) * 31;
        Rotation rotation = this.rotation;
        int hashCode7 = (hashCode6 + (rotation == null ? 0 : rotation.hashCode())) * 31;
        Scale scale = this.scale;
        int hashCode8 = (hashCode7 + (scale == null ? 0 : scale.hashCode())) * 31;
        OneWayBinding oneWayBinding = this.uiEnabled;
        int hashCode9 = (hashCode8 + (oneWayBinding == null ? 0 : oneWayBinding.hashCode())) * 31;
        List<EventHandler> list = this.eventHandlers;
        return hashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "BaseProps(widthSpec=" + this.widthSpec + ", heightSpec=" + this.heightSpec + ", weight=" + this.weight + ", shape=" + this.shape + ", padding=" + this.padding + ", offset=" + this.offset + ", opacity=" + this.opacity + ", focusId=" + this.focusId + ", rotation=" + this.rotation + ", scale=" + this.scale + ", uiEnabled=" + this.uiEnabled + ", eventHandlers=" + this.eventHandlers + ")";
    }

    public BaseProps(DimSpec dimSpec, DimSpec dimSpec2, Float f, Shape shape, EdgeEntities edgeEntities, Offset offset, float f2, String str, Rotation rotation, Scale scale, OneWayBinding oneWayBinding, List<EventHandler> list) {
        this.widthSpec = dimSpec;
        this.heightSpec = dimSpec2;
        this.weight = f;
        this.shape = shape;
        this.padding = edgeEntities;
        this.offset = offset;
        this.opacity = f2;
        this.focusId = str;
        this.rotation = rotation;
        this.scale = scale;
        this.uiEnabled = oneWayBinding;
        this.eventHandlers = list;
    }

    public /* synthetic */ BaseProps(DimSpec dimSpec, DimSpec dimSpec2, Float f, Shape shape, EdgeEntities edgeEntities, Offset offset, float f2, String str, Rotation rotation, Scale scale, OneWayBinding oneWayBinding, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dimSpec, (i & 2) != 0 ? null : dimSpec2, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : shape, (i & 16) != 0 ? null : edgeEntities, (i & 32) != 0 ? null : offset, (i & 64) != 0 ? 1.0f : f2, (i & 128) != 0 ? null : str, (i & 256) != 0 ? null : rotation, (i & 512) != 0 ? null : scale, (i & 1024) != 0 ? null : oneWayBinding, (i & 2048) != 0 ? null : list);
    }
}
