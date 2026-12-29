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
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10256bC1;
import p000.AbstractC10379bz0;
import p000.AbstractC10583dC1;
import p000.AbstractC10949fW0;
import p000.AbstractC12631pn2;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C10419cC1;
import p000.C11257hN0;
import p000.C11398iC1;
import p000.C12580pV0;
import p000.C13750wg1;
import p000.C13916xh1;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.EnumC13543vN1;
import p000.EnumC9441Op1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.InterfaceC7607lR;
import p000.InterfaceC9414Oc0;
import p000.KB1;
import p000.MB1;
import p000.NB1;
import p000.OB1;
import p000.S92;
import p000.W81;

@InterfaceC13840xA1(name = ReactScrollViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0017\u0018\u0000 n2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001oB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J!\u0010 \u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0010H\u0007¢\u0006\u0004\b&\u0010\u0014J\u001f\u0010(\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0010H\u0007¢\u0006\u0004\b(\u0010\u0014J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0010H\u0007¢\u0006\u0004\b*\u0010\u0014J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0010H\u0007¢\u0006\u0004\b,\u0010\u0014J!\u0010.\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b.\u0010$J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0010H\u0007¢\u0006\u0004\b0\u0010\u0014J\u001f\u00103\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b5\u0010$J!\u00106\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b6\u0010\u0014J\u001d\u00108\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000201\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J)\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u0002012\b\u0010<\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b=\u0010>J)\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b=\u0010?J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0002H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ)\u0010H\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\u0006\u0010G\u001a\u00020\u0016H\u0007¢\u0006\u0004\bH\u0010IJ#\u0010K\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bK\u0010$J)\u0010M\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\u0006\u0010L\u001a\u00020\u0016H\u0007¢\u0006\u0004\bM\u0010IJ+\u0010N\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000101H\u0007¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bQ\u0010$J\u001f\u0010S\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00022\u0006\u0010C\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\bU\u0010\u0014J\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020VH\u0007¢\u0006\u0004\bW\u0010XJ!\u0010Z\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010YH\u0007¢\u0006\u0004\bZ\u0010[J!\u0010\\\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010YH\u0007¢\u0006\u0004\b\\\u0010[J)\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\bb\u0010cJ\u001d\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020a\u0018\u000107H\u0016¢\u0006\u0004\bd\u00109J!\u0010f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010e\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\bf\u0010$J\u001f\u0010h\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010g\u001a\u000201H\u0007¢\u0006\u0004\bh\u00104J!\u0010j\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010i\u001a\u00020\u0010H\u0007¢\u0006\u0004\bj\u0010\u0014J\u001f\u0010l\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010k\u001a\u00020\u0010H\u0007¢\u0006\u0004\bl\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010m¨\u0006p"}, m32050d2 = {"Lcom/facebook/react/views/scroll/ReactScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LKB1;", "LMB1;", "LOc0;", "fpsListener", "<init>", "(LOc0;)V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LKB1;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setScrollEnabled", "(LKB1;Z)V", "setShowsVerticalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(LKB1;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "snapToInterval", "setSnapToInterval", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(LKB1;Lcom/facebook/react/bridge/ReadableArray;)V", "alignment", "setSnapToAlignment", "(LKB1;Ljava/lang/String;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "", C5126m4.i.f35949V, "setBottomFillColor", "(LKB1;I)V", "setOverScrollMode", "setNestedScrollEnabled", "", "getCommandsMap", "()Ljava/util/Map;", "scrollView", "commandId", "args", "receiveCommand", "(LKB1;ILcom/facebook/react/bridge/ReadableArray;)V", "(LKB1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(LKB1;)V", "LNB1;", "data", "scrollTo", "(LKB1;LNB1;)V", FirebaseAnalytics.Param.INDEX, Snapshot.BORDER_RADIUS, "setBorderRadius", "(LKB1;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(LKB1;ILjava/lang/Integer;)V", "overflow", "setOverflow", "LOB1;", "scrollToEnd", "(LKB1;LOB1;)V", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(LKB1;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(LKB1;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LKB1;LiC1;Lt02;)Ljava/lang/Object;", "getExportedCustomDirectEventTypeConstants", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "applyFix", "setIsInvertedVirtualizedList", "LOc0;", "Companion", "cC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ReactScrollViewManager extends ViewGroupManager<KB1> implements MB1 {
    public static final C10419cC1 Companion = new C10419cC1();
    public static final String REACT_CLASS = "RCTScrollView";
    private final InterfaceC9414Oc0 fpsListener;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC10949fW0.m29436i0(new Pair("scrollTo", 1), new Pair("scrollToEnd", 2), new Pair("flashScrollIndicators", 3));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        Companion.getClass();
        C13750wg1 c13750wg1 = EnumC13543vN1.f59023a;
        EnumC13543vN1 enumC13543vN1 = EnumC13543vN1.f59026d;
        c13750wg1.getClass();
        exportedCustomDirectEventTypeConstants.putAll(AbstractC10949fW0.m29437j0(new Pair(C13750wg1.m35493g(enumC13543vN1), AbstractC0804Lz.m4599p("registrationName", "onScroll")), new Pair(C13750wg1.m35493g(EnumC13543vN1.f59024b), AbstractC0804Lz.m4599p("registrationName", "onScrollBeginDrag")), new Pair(C13750wg1.m35493g(EnumC13543vN1.f59025c), AbstractC0804Lz.m4599p("registrationName", "onScrollEndDrag")), new Pair(C13750wg1.m35493g(EnumC13543vN1.f59027e), AbstractC0804Lz.m4599p("registrationName", "onMomentumScrollBegin")), new Pair(C13750wg1.m35493g(EnumC13543vN1.f59028f), AbstractC0804Lz.m4599p("registrationName", "onMomentumScrollEnd"))));
        return exportedCustomDirectEventTypeConstants;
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
    public final void setBorderColor(KB1 view, int index, Integer color) {
        if (view != null) {
            AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.f22516b, color);
        }
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(KB1 view, int index, float borderRadius) {
        if (view != null) {
            AbstractC8978Ga2.m2703k0(view, (EnumC0252Dp) EnumC0252Dp.f2944g.get(index), Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
        }
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public final void setBorderStyle(KB1 view, String borderStyle) {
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
    public final void setBorderWidth(KB1 view, int index, float width) {
        if (view != null) {
            AbstractC8978Ga2.m2707m0(view, (EnumC10453cT0) EnumC10453cT0.f22529o.get(index), Float.valueOf(width));
        }
    }

    @InterfaceC13680wB1(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(KB1 view, int color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEndFillColor(color);
    }

    @InterfaceC13680wB1(customType = "Point", name = "contentOffset")
    public final void setContentOffset(KB1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setContentOffset(value);
    }

    @InterfaceC13680wB1(name = "decelerationRate")
    public final void setDecelerationRate(KB1 view, float decelerationRate) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDecelerationRate(decelerationRate);
    }

    @InterfaceC13680wB1(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(KB1 view, boolean disableIntervalMomentum) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @InterfaceC13680wB1(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(KB1 view, Dynamic value) {
        ReadableMap asMap;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(value, "value");
        int i = AbstractC10583dC1.f43239a[value.getType().ordinal()];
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
            view.setVerticalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(AbstractC13263th0.m34703X(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setVerticalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @InterfaceC13680wB1(name = "horizontal")
    public final void setHorizontal(KB1 view, boolean horizontal) {
    }

    @InterfaceC13680wB1(name = "isInvertedVirtualizedList")
    public final void setIsInvertedVirtualizedList(KB1 view, boolean applyFix) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (applyFix) {
            view.setVerticalScrollbarPosition(1);
        } else {
            view.setVerticalScrollbarPosition(0);
        }
    }

    @InterfaceC13680wB1(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(KB1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value != null) {
            view.setMaintainVisibleContentPosition(new C12580pV0(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @InterfaceC13680wB1(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(KB1 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33423l(view, value);
        }
    }

    @InterfaceC13680wB1(name = "overScrollMode")
    public void setOverScrollMode(KB1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverScrollMode(AbstractC10256bC1.m10624h(value));
    }

    @InterfaceC13680wB1(name = "overflow")
    public final void setOverflow(KB1 view, String overflow) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverflow(overflow);
    }

    @InterfaceC13680wB1(name = "pagingEnabled")
    public final void setPagingEnabled(KB1 view, boolean pagingEnabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPagingEnabled(pagingEnabled);
    }

    @InterfaceC13680wB1(name = "persistentScrollbar")
    public final void setPersistentScrollbar(KB1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollbarFadingEnabled(!value);
    }

    @InterfaceC13680wB1(name = "pointerEvents")
    public final void setPointerEvents(KB1 view, String pointerEventsStr) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EnumC9441Op1.f11158a.getClass();
        view.setPointerEvents(C13916xh1.m35825g(pointerEventsStr));
    }

    @InterfaceC13680wB1(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(KB1 view, boolean removeClippedSubviews) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(KB1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollEnabled(value);
        view.setFocusable(value);
    }

    @InterfaceC13680wB1(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(KB1 view, int scrollEventThrottle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @InterfaceC13680wB1(name = "scrollPerfTag")
    public final void setScrollPerfTag(KB1 view, String scrollPerfTag) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScrollPerfTag(scrollPerfTag);
    }

    @InterfaceC13680wB1(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(KB1 view, boolean sendMomentumEvents) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "showsVerticalScrollIndicator")
    public final void setShowsVerticalScrollIndicator(KB1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setVerticalScrollBarEnabled(value);
    }

    @InterfaceC13680wB1(name = "snapToAlignment")
    public final void setSnapToAlignment(KB1 view, String alignment) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToAlignment(AbstractC10256bC1.m10625i(alignment));
    }

    @InterfaceC13680wB1(name = "snapToEnd")
    public final void setSnapToEnd(KB1 view, boolean snapToEnd) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToEnd(snapToEnd);
    }

    @InterfaceC13680wB1(name = "snapToInterval")
    public final void setSnapToInterval(KB1 view, float snapToInterval) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapInterval((int) (snapToInterval * AbstractC1676ZI.m8901A().density));
    }

    @InterfaceC13680wB1(name = "snapToOffsets")
    public final void setSnapToOffsets(KB1 view, ReadableArray snapToOffsets) {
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
    public final void setSnapToStart(KB1 view, boolean snapToStart) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSnapToStart(snapToStart);
    }

    public /* synthetic */ ReactScrollViewManager(InterfaceC9414Oc0 interfaceC9414Oc0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : interfaceC9414Oc0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public KB1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new KB1(context);
    }

    @Override // p000.MB1
    public void flashScrollIndicators(KB1 scrollView) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        scrollView.m4085e();
    }

    @Override // p000.MB1
    public void scrollTo(KB1 scrollView, NB1 data) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(data, "data");
        int i = data.f9973b;
        int i2 = data.f9972a;
        OverScroller overScroller = scrollView.f7742b;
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
    public void scrollToEnd(KB1 scrollView, OB1 data) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int paddingBottom = scrollView.getPaddingBottom() + childAt.getHeight();
        OverScroller overScroller = scrollView.f7742b;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.f10721a) {
            scrollView.mo1680b(scrollView.getScrollX(), paddingBottom);
        } else {
            scrollView.scrollTo(scrollView.getScrollX(), paddingBottom);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(KB1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }

    public ReactScrollViewManager(InterfaceC9414Oc0 interfaceC9414Oc0) {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC7607lR
    public void receiveCommand(KB1 scrollView, int commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC13019s81.m34087b0(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(KB1 scrollView, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(scrollView, "scrollView");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        AbstractC13019s81.m34089c0(this, scrollView, commandId, args);
    }
}
