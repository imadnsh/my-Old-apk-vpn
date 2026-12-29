package com.facebook.react.views.scroll;

import android.view.View;
import android.widget.OverScroller;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10256bC1;
import p000.AbstractC10379bz0;
import p000.AbstractC12631pn2;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.AbstractC8975Fz1;
import p000.AbstractC8978Ga2;
import p000.C11257hN0;
import p000.C11398iC1;
import p000.C12580pV0;
import p000.C13916xh1;
import p000.C8921Ez1;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.EnumC9441Op1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.InterfaceC7607lR;
import p000.InterfaceC9414Oc0;
import p000.MB1;
import p000.NB1;
import p000.OB1;
import p000.S92;
import p000.ViewGroupOnHierarchyChangeListenerC8867Dz1;
import p000.W81;

@InterfaceC13840xA1(name = ReactHorizontalScrollViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 h2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001iB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\"\u0010\u001bJ\u001f\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001dH\u0007¢\u0006\u0004\b$\u0010 J!\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0017H\u0007¢\u0006\u0004\b-\u0010\u001bJ\u001f\u0010/\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0017H\u0007¢\u0006\u0004\b/\u0010\u001bJ\u001f\u00101\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0017H\u0007¢\u0006\u0004\b1\u0010\u001bJ\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0017H\u0007¢\u0006\u0004\b3\u0010\u001bJ!\u00105\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b5\u0010'J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0017H\u0007¢\u0006\u0004\b7\u0010\u001bJ!\u00108\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b8\u0010'J!\u00109\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b9\u0010\u001bJ)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010(H\u0017¢\u0006\u0004\b>\u0010?J)\u0010>\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b>\u0010@J\u0017\u0010A\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u00022\u0006\u0010D\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010J\u001a\u00020;H\u0007¢\u0006\u0004\bK\u0010LJ)\u0010O\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010N\u001a\u00020\u001dH\u0007¢\u0006\u0004\bO\u0010PJ#\u0010R\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bR\u0010'J)\u0010T\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010M\u001a\u00020;2\u0006\u0010S\u001a\u00020\u001dH\u0007¢\u0006\u0004\bT\u0010PJ)\u0010U\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010M\u001a\u00020;2\b\u0010J\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0004\bU\u0010VJ!\u0010X\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010W\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bX\u0010'J\u001f\u0010Y\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\bY\u0010\u001bJ\u001f\u0010[\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020ZH\u0007¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007¢\u0006\u0004\b^\u0010_J!\u0010`\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010]H\u0007¢\u0006\u0004\b`\u0010_J!\u0010b\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010a\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bb\u0010'J\u001f\u0010d\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010c\u001a\u00020;H\u0007¢\u0006\u0004\bd\u0010LJ!\u0010f\u001a\u00020\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010e\u001a\u00020\u0017H\u0007¢\u0006\u0004\bf\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010g¨\u0006j"}, m32050d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LDz1;", "LMB1;", "LOc0;", "fpsListener", "<init>", "(LOc0;)V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LDz1;", AdaptyUiEventListener.VIEW, "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LDz1;LiC1;Lt02;)Ljava/lang/Object;", "", "value", "LTi2;", "setScrollEnabled", "(LDz1;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(LDz1;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(LDz1;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(LDz1;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(LDz1;ILcom/facebook/react/bridge/ReadableArray;)V", "(LDz1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(LDz1;)V", "LNB1;", "data", "scrollTo", "(LDz1;LNB1;)V", "LOB1;", "scrollToEnd", "(LDz1;LOB1;)V", C5126m4.i.f35949V, "setBottomFillColor", "(LDz1;I)V", FirebaseAnalytics.Param.INDEX, Snapshot.BORDER_RADIUS, "setBorderRadius", "(LDz1;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(LDz1;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(LDz1;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(LDz1;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "LOc0;", "Companion", "Ez1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ReactHorizontalScrollViewManager extends ViewGroupManager<ViewGroupOnHierarchyChangeListenerC8867Dz1> implements MB1 {
    public static final C8921Ez1 Companion = new C8921Ez1();
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private final InterfaceC9414Oc0 fpsListener;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactHorizontalScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC13843xB1(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, int index, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.f22516b, color);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, int index, float borderRadius) {
        if (view != null) {
            AbstractC8978Ga2.m2703k0(view, (EnumC0252Dp) EnumC0252Dp.f2944g.get(index), Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
        }
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public final void setBorderStyle(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String borderStyle) {
        EnumC0452Gp m7857l;
        if (view != null) {
            if (borderStyle == null) {
                m7857l = null;
            } else {
                EnumC0452Gp.f5279a.getClass();
                m7857l = W81.m7857l(borderStyle);
            }
            AbstractC8978Ga2.m2705l0(view, m7857l);
        }
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, int index, float width) {
        if (view != null) {
            AbstractC8978Ga2.m2707m0(view, (EnumC10453cT0) EnumC10453cT0.f22529o.get(index), Float.valueOf(width));
        }
    }

    @InterfaceC13680wB1(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, int color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEndFillColor(color);
    }

    @InterfaceC13680wB1(name = "contentOffset")
    public final void setContentOffset(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null) {
            view.scrollTo(0, 0);
            return;
        }
        boolean hasKey = value.hasKey("x");
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d2 = hasKey ? value.getDouble("x") : 0.0d;
        if (value.hasKey("y")) {
            d = value.getDouble("y");
        }
        view.scrollTo((int) AbstractC13263th0.m34703X((float) d2), (int) AbstractC13263th0.m34703X((float) d));
    }

    @InterfaceC13680wB1(name = "decelerationRate")
    public final void setDecelerationRate(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, float decelerationRate) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDecelerationRate(decelerationRate);
    }

    @InterfaceC13680wB1(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean disableIntervalMomentum) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @InterfaceC13680wB1(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, Dynamic value) {
        ReadableMap asMap;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(value, "value");
        int i = AbstractC8975Fz1.f4710a[value.getType().ordinal()];
        if (i == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i == 2 && (asMap = value.asMap()) != null) {
            int i2 = (!asMap.hasKey("start") || asMap.getInt("start") <= 0) ? 0 : asMap.getInt("start");
            int i3 = (!asMap.hasKey("end") || asMap.getInt("end") <= 0) ? 0 : asMap.getInt("end");
            view.setFadingEdgeLengthStart(i2);
            view.setFadingEdgeLengthEnd(i3);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(AbstractC13263th0.m34703X(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @InterfaceC13680wB1(name = "horizontal")
    public final void setHorizontal(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean horizontal) {
    }

    @InterfaceC13680wB1(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value != null) {
            view.setMaintainVisibleContentPosition(new C12580pV0(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @InterfaceC13680wB1(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33423l(view, value);
        }
    }

    @InterfaceC13680wB1(name = "overScrollMode")
    public void setOverScrollMode(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverScrollMode(AbstractC10256bC1.m10624h(value));
    }

    @InterfaceC13680wB1(name = "overflow")
    public final void setOverflow(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String overflow) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverflow(overflow);
    }

    @InterfaceC13680wB1(name = "pagingEnabled")
    public final void setPagingEnabled(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean pagingEnabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPagingEnabled(pagingEnabled);
    }

    @InterfaceC13680wB1(name = "persistentScrollbar")
    public final void setPersistentScrollbar(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollbarFadingEnabled(!value);
    }

    @InterfaceC13680wB1(name = "pointerEvents")
    public final void setPointerEvents(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String pointerEventsStr) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EnumC9441Op1.f11158a.getClass();
        view.setPointerEvents(C13916xh1.m35825g(pointerEventsStr));
    }

    @InterfaceC13680wB1(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean removeClippedSubviews) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollEnabled(value);
    }

    @InterfaceC13680wB1(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, int scrollEventThrottle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @InterfaceC13680wB1(name = "scrollPerfTag")
    public final void setScrollPerfTag(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String scrollPerfTag) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollPerfTag(scrollPerfTag);
    }

    @InterfaceC13680wB1(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean sendMomentumEvents) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setHorizontalScrollBarEnabled(value);
    }

    @InterfaceC13680wB1(name = "snapToAlignment")
    public final void setSnapToAlignment(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, String alignment) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToAlignment(AbstractC10256bC1.m10625i(alignment));
    }

    @InterfaceC13680wB1(name = "snapToEnd")
    public final void setSnapToEnd(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean snapToEnd) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToEnd(snapToEnd);
    }

    @InterfaceC13680wB1(name = "snapToInterval")
    public final void setSnapToInterval(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, float snapToInterval) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapInterval((int) (snapToInterval * AbstractC1676ZI.m8901A().density));
    }

    @InterfaceC13680wB1(name = "snapToOffsets")
    public final void setSnapToOffsets(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, ReadableArray snapToOffsets) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float f = AbstractC1676ZI.m8901A().density;
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i) * f)));
        }
        view.setSnapOffsets(arrayList);
    }

    @InterfaceC13680wB1(name = "snapToStart")
    public final void setSnapToStart(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, boolean snapToStart) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToStart(snapToStart);
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(InterfaceC9414Oc0 interfaceC9414Oc0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : interfaceC9414Oc0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public ViewGroupOnHierarchyChangeListenerC8867Dz1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new ViewGroupOnHierarchyChangeListenerC8867Dz1(context);
    }

    @Override // p000.MB1
    public void flashScrollIndicators(ViewGroupOnHierarchyChangeListenerC8867Dz1 scrollView) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        scrollView.m1683f();
    }

    @Override // p000.MB1
    public void scrollTo(ViewGroupOnHierarchyChangeListenerC8867Dz1 scrollView, NB1 data) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(data, "data");
        int i = data.f9973b;
        int i2 = data.f9972a;
        OverScroller overScroller = scrollView.f3062c;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.f9974c) {
            scrollView.mo1680b(i2, i);
        } else {
            scrollView.scrollTo(i2, i);
        }
    }

    @Override // p000.MB1
    public void scrollToEnd(ViewGroupOnHierarchyChangeListenerC8867Dz1 scrollView, OB1 data) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int paddingRight = scrollView.getPaddingRight() + childAt.getWidth();
        OverScroller overScroller = scrollView.f3062c;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.f10721a) {
            scrollView.mo1680b(paddingRight, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(paddingRight, scrollView.getScrollY());
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ViewGroupOnHierarchyChangeListenerC8867Dz1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }

    public ReactHorizontalScrollViewManager(InterfaceC9414Oc0 interfaceC9414Oc0) {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC7607lR
    public void receiveCommand(ViewGroupOnHierarchyChangeListenerC8867Dz1 scrollView, int commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC13019s81.m34087b0(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ViewGroupOnHierarchyChangeListenerC8867Dz1 scrollView, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        AbstractC13019s81.m34089c0(this, scrollView, commandId, args);
    }
}
