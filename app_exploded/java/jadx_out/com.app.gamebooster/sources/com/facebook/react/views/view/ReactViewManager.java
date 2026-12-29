package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10351bp2;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11848kz1;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C11257hN0;
import p000.C12848r52;
import p000.C13916xh1;
import p000.C8364wN;
import p000.EnumC0252Dp;
import p000.EnumC0452Gp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.EnumC9441Op1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.InterfaceC7607lR;
import p000.JA1;
import p000.LV1;
import p000.S92;
import p000.TC1;
import p000.UC1;
import p000.VC1;
import p000.ViewOnClickListenerC7924pv;
import p000.W81;

@InterfaceC13840xA1(name = ReactViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010%\n\u0002\b\u0010\b\u0017\u0018\u0000 c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0016\u0010\u0010J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001f\u0010\u001cJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b \u0010\u001cJ'\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b$\u0010%J'\u0010$\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0017¢\u0006\u0004\b$\u0010(J!\u0010+\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\"H\u0017¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b1\u0010,J!\u00104\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u000102H\u0017¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u000102H\u0017¢\u0006\u0004\b7\u00105J\u001f\u00109\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u00108\u001a\u00020\rH\u0017¢\u0006\u0004\b9\u0010\u0010J'\u0010;\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010:\u001a\u00020&H\u0017¢\u0006\u0004\b;\u0010(J)\u0010=\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\b\u0010<\u001a\u0004\u0018\u00010\u0019H\u0017¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\rH\u0017¢\u0006\u0004\b@\u0010\u0010J\u001f\u0010B\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\rH\u0017¢\u0006\u0004\bB\u0010\u0010J\u001f\u0010D\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010C\u001a\u00020\rH\u0017¢\u0006\u0004\bD\u0010\u0010J!\u0010F\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\bF\u0010,J\u001f\u0010H\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010G\u001a\u00020)H\u0017¢\u0006\u0004\bH\u0010,J\u001f\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010I\u001a\u00020&H\u0016¢\u0006\u0004\bJ\u0010KJ+\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u00112\b\u0010M\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020)H\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0005H\u0016¢\u0006\u0004\bS\u0010TJ\u001b\u0010V\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00190UH\u0016¢\u0006\u0004\bV\u0010WJ)\u0010[\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020\u00192\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b[\u0010\\J)\u0010[\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020)2\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b[\u0010]J\u001b\u0010_\u001a\u00020\u0019*\u0002022\u0006\u0010^\u001a\u00020)H\u0002¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\ba\u0010\u0014J!\u0010b\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u00022\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bb\u0010\u0014¨\u0006e"}, m32050d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "LTC1;", "<init>", "()V", "LS92;", "reactContext", AdaptyUiEventListener.VIEW, "prepareToRecycleView", "(LS92;LTC1;)LTC1;", "LTi2;", "onDropViewInstance", "(LTC1;)V", "", "accessible", "setAccessible", "(LTC1;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "nativeIds", "setAccessibilityOrder", "(LTC1;Lcom/facebook/react/bridge/ReadableArray;)V", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "", "viewId", "nextFocusDown", "(LTC1;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", FirebaseAnalytics.Param.INDEX, "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(LTC1;ILcom/facebook/react/bridge/Dynamic;)V", "", Snapshot.BORDER_RADIUS, "(LTC1;IF)V", "", "borderStyle", "setBorderStyle", "(LTC1;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(LTC1;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", "Lcom/facebook/react/bridge/ReadableMap;", AppStateModule.APP_STATE_BACKGROUND, "setNativeBackground", "(LTC1;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "width", "setBorderWidth", C5126m4.i.f35949V, "setBorderColor", "(LTC1;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable", "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(LTC1;F)V", "transforms", "transformOrigin", "setTransformProperty", "(LTC1;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(LS92;)LTC1;", "", "getCommandsMap", "()Ljava/util/Map;", "root", "commandId", "args", "receiveCommand", "(LTC1;ILcom/facebook/react/bridge/ReadableArray;)V", "(LTC1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "key", "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "handleSetPressed", "handleHotspotUpdate", "Companion", "UC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ReactViewManager extends ReactClippingViewManager<TC1> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    public static final UC1 Companion = new UC1();
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    public ReactViewManager() {
        if (((JA1) AbstractC1676ZI.f19141f).enableViewRecyclingForView()) {
            setupViewRecycling();
        }
    }

    private final void handleHotspotUpdate(TC1 root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'updateHotspot' command");
        }
        root.drawableHotspotChanged(AbstractC13263th0.m34703X((float) args.getDouble(0)), AbstractC13263th0.m34703X((float) args.getDouble(1)));
    }

    private final void handleSetPressed(TC1 root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'setPressed' command");
        }
        root.setPressed(args.getBoolean(0));
    }

    /* renamed from: px */
    private final int m16261px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) AbstractC13263th0.m34703X((float) readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$2(TC1 tc1, View view) {
        Context context = tc1.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z((ReactContext) context, tc1.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(LV1.m4349E(tc1.getContext()), tc1.getId(), 26));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC10949fW0.m29439l0(new Pair(HOTSPOT_UPDATE_KEY, 1), new Pair("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(TC1 view, int viewId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNextFocusDownId(viewId);
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(TC1 view, int viewId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNextFocusForwardId(viewId);
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(TC1 view, int viewId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNextFocusLeftId(viewId);
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(TC1 view, int viewId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNextFocusRightId(viewId);
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(TC1 view, int viewId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNextFocusUpId(viewId);
    }

    @InterfaceC13680wB1(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(TC1 view, ReadableArray nativeIds) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (((JA1) AbstractC1676ZI.f19141f).enableAccessibilityOrder()) {
            int childCount = view.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = view.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                C8364wN.m35374u(childAt);
            }
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i2 = 0; i2 < size; i2++) {
                String string = nativeIds.getString(i2);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @InterfaceC13680wB1(name = "accessible")
    public void setAccessible(TC1 view, boolean accessible) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFocusable(accessible);
    }

    @InterfaceC13680wB1(name = "backfaceVisibility")
    public void setBackfaceVisibility(TC1 view, String backfaceVisibility) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(backfaceVisibility, "backfaceVisibility");
        view.setBackfaceVisibility(backfaceVisibility);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    @p000.InterfaceC13680wB1(customType = "BackgroundImage", name = "experimental_backgroundImage")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBackgroundImage(p000.TC1 r26, com.facebook.react.bridge.ReadableArray r27) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.view.ReactViewManager.setBackgroundImage(TC1, com.facebook.react.bridge.ReadableArray):void");
    }

    @InterfaceC13843xB1(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(TC1 view, int index, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C8364wN c8364wN = EnumC10453cT0.f22515a;
        int i = SPACING_TYPES[index];
        c8364wN.getClass();
        AbstractC8978Ga2.m2701j0(view, C8364wN.m35358C(i), color);
    }

    @InterfaceC13843xB1(names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(TC1 view, int index, Dynamic rawBorderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(rawBorderRadius, "rawBorderRadius");
        C11257hN0 m8915O = AbstractC1676ZI.m8915O(rawBorderRadius);
        if (AbstractC10351bp2.m10730b(view) != 2 && m8915O != null && m8915O.f46239b == EnumC11420iN0.f47087b) {
            m8915O = null;
        }
        AbstractC8978Ga2.m2703k0(view, EnumC0252Dp.values()[index], m8915O);
    }

    @InterfaceC13680wB1(name = "borderStyle")
    public void setBorderStyle(TC1 view, String borderStyle) {
        EnumC0452Gp m7857l;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (borderStyle == null) {
            m7857l = null;
        } else {
            EnumC0452Gp.f5279a.getClass();
            m7857l = W81.m7857l(borderStyle);
        }
        AbstractC8978Ga2.m2705l0(view, m7857l);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(TC1 view, int index, float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2707m0(view, EnumC10453cT0.values()[index], Float.valueOf(width));
    }

    @InterfaceC13680wB1(name = "collapsable")
    public void setCollapsable(TC1 view, boolean collapsable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @InterfaceC13680wB1(name = "collapsableChildren")
    public void setCollapsableChildren(TC1 view, boolean collapsableChildren) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @InterfaceC13680wB1(name = "focusable")
    public void setFocusable(TC1 view, boolean focusable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (focusable) {
            view.setOnClickListener(new ViewOnClickListenerC7924pv(view, 17));
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @InterfaceC13680wB1(name = "hitSlop")
    public void setHitSlop(TC1 view, Dynamic hitSlop) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(hitSlop, "hitSlop");
        int i = VC1.f16127a[hitSlop.getType().ordinal()];
        if (i == 1) {
            ReadableMap asMap = hitSlop.asMap();
            if (asMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(m16261px(asMap, "left"), m16261px(asMap, "top"), m16261px(asMap, "right"), m16261px(asMap, "bottom")));
                return;
            }
        }
        if (i == 2) {
            int m34703X = (int) AbstractC13263th0.m34703X((float) hitSlop.asDouble());
            view.setHitSlopRect(new Rect(m34703X, m34703X, m34703X, m34703X));
        } else {
            if (i == 3) {
                view.setHitSlopRect(null);
                return;
            }
            AbstractC13498v50.m35073s("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @InterfaceC13680wB1(name = "nativeBackgroundAndroid")
    public void setNativeBackground(TC1 view, ReadableMap background) {
        Drawable drawable;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (background != null) {
            Context context = view.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            drawable = AbstractC11848kz1.m32117a(context, background);
        } else {
            drawable = null;
        }
        AbstractC8978Ga2.m2711o0(view, drawable);
    }

    @InterfaceC13680wB1(name = "nativeForegroundAndroid")
    public void setNativeForeground(TC1 view, ReadableMap foreground) {
        Drawable drawable;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (foreground != null) {
            Context context = view.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            drawable = AbstractC11848kz1.m32117a(context, foreground);
        } else {
            drawable = null;
        }
        view.setForeground(drawable);
    }

    @InterfaceC13680wB1(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(TC1 view, boolean needsOffscreenAlphaCompositing) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @InterfaceC13680wB1(name = "overflow")
    public void setOverflow(TC1 view, String overflow) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOverflow(overflow);
    }

    @InterfaceC13680wB1(name = "pointerEvents")
    public void setPointerEvents(TC1 view, String pointerEventsStr) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EnumC9441Op1.f11158a.getClass();
        view.setPointerEvents(C13916xh1.m35825g(pointerEventsStr));
    }

    @InterfaceC13680wB1(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(TC1 view, boolean hasTVPreferredFocus) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public TC1 createViewInstance(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new TC1(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(TC1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance((ReactViewManager) view);
        view.cleanUpAxOrderListener();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public TC1 prepareToRecycleView(S92 reactContext, TC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRemoveClippedSubviews(false);
        TC1 tc1 = (TC1) super.prepareToRecycleView(reactContext, (S92) view);
        if (tc1 != null) {
            tc1.recycleView$ReactAndroid_release();
        }
        return tc1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(TC1 view, float opacity) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOpacityIfPossible(opacity);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(TC1 view, ReadableArray transforms, ReadableArray transformOrigin) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.setTransformProperty((ReactViewManager) view, transforms, transformOrigin);
        view.setBackfaceVisibilityDependantOpacity();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC7607lR
    public void receiveCommand(TC1 root, int commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(root, "root");
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(TC1 root, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
            handleHotspotUpdate(root, args);
        } else if (commandId.equals("setPressed")) {
            handleSetPressed(root, args);
        }
    }

    @InterfaceC7607lR
    public void setBorderRadius(TC1 view, int index, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }
}
