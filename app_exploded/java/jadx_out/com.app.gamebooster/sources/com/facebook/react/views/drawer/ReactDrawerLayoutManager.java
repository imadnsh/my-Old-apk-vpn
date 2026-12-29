package com.facebook.react.views.drawer;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC13935xn2;
import p000.C12011lz1;
import p000.C12174mz1;
import p000.C12337nz1;
import p000.C6570fX;
import p000.C7720n9;
import p000.GD0;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC7607lR;
import p000.InterfaceC7787o9;
import p000.LV1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = ReactDrawerLayoutManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002DEB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0013\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001cJ!\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\"\u0010\u0014J!\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010\u001bJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020#0,H\u0016¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010/\u001a\u00020#2\b\u00101\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002040,H\u0016¢\u0006\u0004\b5\u0010.J\u001b\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002040,H\u0016¢\u0006\u0004\b6\u0010.J'\u0010;\u001a\u00020\f2\u0006\u00107\u001a\u00020\u00022\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020#H\u0016¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0014R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, m32050d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Llz1;", "Lo9;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", AdaptyUiEventListener.VIEW, "LTi2;", "addEventEmitters", "(LS92;Llz1;)V", "context", "createViewInstance", "(LS92;)Llz1;", "value", "setDrawerPosition", "(Llz1;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "drawerPosition", "(Llz1;Lcom/facebook/react/bridge/Dynamic;)V", "", "width", "setDrawerWidth", "(Llz1;F)V", "(Llz1;Ljava/lang/Float;)V", "drawerLockMode", "setDrawerLockMode", ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER, "(Llz1;)V", ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER, "setKeyboardDismissMode", "", "setDrawerBackgroundColor", "(Llz1;Ljava/lang/Integer;)V", "setStatusBarBackgroundColor", "elevation", "setElevation", "", "needsCustomLayoutForChildren", "()Z", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Llz1;ILcom/facebook/react/bridge/ReadableArray;)V", "", "getExportedViewConstants", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", FirebaseAnalytics.Param.INDEX, "addView", "(Llz1;Landroid/view/View;I)V", "LUn2;", "getDelegate", "()LUn2;", "setDrawerPositionInternal", "delegate", "LUn2;", "Companion", "nz1", "mz1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ReactDrawerLayoutManager extends ViewGroupManager<C12011lz1> implements InterfaceC7787o9 {
    public static final int CLOSE_DRAWER = 2;
    public static final String COMMAND_CLOSE_DRAWER = "closeDrawer";
    public static final String COMMAND_OPEN_DRAWER = "openDrawer";
    public static final C12174mz1 Companion = new C12174mz1();
    private static final String DRAWER_POSITION = "DrawerPosition";
    private static final String DRAWER_POSITION_LEFT = "Left";
    private static final String DRAWER_POSITION_RIGHT = "Right";
    public static final int OPEN_DRAWER = 1;
    public static final String REACT_CLASS = "AndroidDrawerLayout";
    private final Un2 delegate;

    public ReactDrawerLayoutManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 0);
    }

    private final void setDrawerPositionInternal(C12011lz1 view, String drawerPosition) {
        if (AbstractC10379bz0.m10859k(drawerPosition, "left")) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (AbstractC10379bz0.m10859k(drawerPosition, "right")) {
            view.setDrawerPosition$ReactAndroid_release(8388613);
            return;
        }
        AbstractC13498v50.m35073s("ReactNative", "drawerPosition must be 'left' or 'right', received" + drawerPosition);
        view.setDrawerPosition$ReactAndroid_release(8388611);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC10949fW0.m29437j0(new Pair(COMMAND_OPEN_DRAWER, 1), new Pair(COMMAND_CLOSE_DRAWER, 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topDrawerSlide", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onDrawerSlide")));
        exportedCustomDirectEventTypeConstants.put("topDrawerOpen", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onDrawerOpen")));
        exportedCustomDirectEventTypeConstants.put("topDrawerClose", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onDrawerClose")));
        exportedCustomDirectEventTypeConstants.put("topDrawerStateChanged", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onDrawerStateChanged")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return AbstractC11112gW0.m29787f0(new Pair(DRAWER_POSITION, AbstractC10949fW0.m29437j0(new Pair(DRAWER_POSITION_LEFT, 8388611), new Pair(DRAWER_POSITION_RIGHT, 8388613))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p000.InterfaceC7787o9
    @InterfaceC13680wB1(customType = "Color", name = "drawerBackgroundColor")
    public void setDrawerBackgroundColor(C12011lz1 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC7787o9
    @InterfaceC13680wB1(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(C12011lz1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC7787o9
    @InterfaceC13680wB1(customType = "Color", name = "statusBarBackgroundColor")
    public void setStatusBarBackgroundColor(C12011lz1 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, C12011lz1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EventDispatcher m4412z = LV1.m4412z(reactContext, view.getId());
        if (m4412z == null) {
            return;
        }
        C12337nz1 c12337nz1 = new C12337nz1(view, m4412z);
        if (view.f50923t == null) {
            view.f50923t = new ArrayList();
        }
        view.f50923t.add(c12337nz1);
    }

    @Override // p000.InterfaceC7787o9
    public void closeDrawer(C12011lz1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.m32342r();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C12011lz1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C12011lz1 c12011lz1 = new C12011lz1(context);
        c12011lz1.f51997I = 8388611;
        c12011lz1.f51998J = -1;
        AbstractC13935xn2.m35857q(c12011lz1, new C6570fX(5));
        return c12011lz1;
    }

    @Override // p000.InterfaceC7787o9
    public void openDrawer(C12011lz1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.m32343s();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @InterfaceC7607lR
    public void receiveCommand(C12011lz1 view, int commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (commandId == 1) {
            view.m32343s();
        } else {
            if (commandId != 2) {
                return;
            }
            view.m32342r();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r5.equals("unlocked") != false) goto L25;
     */
    @Override // p000.InterfaceC7787o9
    @p000.InterfaceC13680wB1(name = "drawerLockMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDrawerLockMode(p000.C12011lz1 r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            r0 = 0
            if (r5 == 0) goto L4f
            int r1 = r5.hashCode()
            r2 = -1292600945(0xffffffffb2f4798f, float:-2.8460617E-8)
            if (r1 == r2) goto L33
            r2 = -210949405(0xfffffffff36d2ae3, float:-1.8790347E31)
            if (r1 == r2) goto L2a
            r2 = 168848173(0xa106b2d, float:6.953505E-33)
            if (r1 == r2) goto L1c
            goto L3b
        L1c:
            java.lang.String r1 = "locked-open"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L25
            goto L3b
        L25:
            r5 = 2
            r4.setDrawerLockMode(r5)
            return
        L2a:
            java.lang.String r1 = "unlocked"
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L3b
            goto L4f
        L33:
            java.lang.String r1 = "locked-closed"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L4a
        L3b:
            java.lang.String r1 = "Unknown drawerLockMode "
            java.lang.String r5 = r1.concat(r5)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r5)
            r4.setDrawerLockMode(r0)
            return
        L4a:
            r5 = 1
            r4.setDrawerLockMode(r5)
            return
        L4f:
            r4.setDrawerLockMode(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.drawer.ReactDrawerLayoutManager.setDrawerLockMode(lz1, java.lang.String):void");
    }

    @Override // p000.InterfaceC7787o9
    public void setDrawerPosition(C12011lz1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
        } else {
            setDrawerPositionInternal(view, value);
        }
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "drawerWidth")
    public final void setDrawerWidth(C12011lz1 view, float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDrawerWidth$ReactAndroid_release(Float.isNaN(width) ? -1 : Math.round(AbstractC13263th0.m34703X(width)));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setElevation(C12011lz1 view, float elevation) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDrawerElevation(AbstractC13263th0.m34703X(elevation));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(C12011lz1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (getChildCount((ReactDrawerLayoutManager) parent) >= 2) {
            throw new JSApplicationIllegalArgumentException("The Drawer cannot have more than two children");
        }
        if (index != 0 && index != 1) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(index, "The only valid indices for drawer's child are 0 or 1. Got ", " instead."));
        }
        parent.addView(child, index);
        parent.m32344t();
    }

    @InterfaceC13680wB1(name = "drawerPosition")
    public final void setDrawerPosition(C12011lz1 view, Dynamic drawerPosition) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(drawerPosition, "drawerPosition");
        if (drawerPosition.isNull()) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (drawerPosition.getType() == ReadableType.Number) {
            int asInt = drawerPosition.asInt();
            if (8388611 != asInt && 8388613 != asInt) {
                AbstractC13498v50.m35073s("ReactNative", "Unknown drawerPosition " + asInt);
                view.setDrawerPosition$ReactAndroid_release(8388611);
                return;
            }
            view.setDrawerPosition$ReactAndroid_release(asInt);
            return;
        }
        if (drawerPosition.getType() == ReadableType.String) {
            String asString = drawerPosition.asString();
            if (asString == null) {
                throw new IllegalStateException("Required value was null.");
            }
            setDrawerPositionInternal(view, asString);
            return;
        }
        AbstractC13498v50.m35073s("ReactNative", "drawerPosition must be a string or int");
        view.setDrawerPosition$ReactAndroid_release(8388611);
    }

    @Override // p000.InterfaceC7787o9
    public void setDrawerWidth(C12011lz1 view, Float width) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDrawerWidth$ReactAndroid_release(width != null ? Math.round(AbstractC13263th0.m34703X(width.floatValue())) : -1);
    }
}
