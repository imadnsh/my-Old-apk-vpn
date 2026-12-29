package com.horcrux.svg;

import android.graphics.Rect;
import android.util.SparseArray;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.view.ReactViewManager;
import com.ironsource.C5126m4;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import p000.AbstractC10070a42;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.C11842kx1;
import p000.EnumC9441Op1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC9025Gx1;
import p000.S92;
import p000.TC1;
import p000.Un2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class SvgViewManager extends ReactViewManager implements InterfaceC9025Gx1 {
    public static final String REACT_CLASS = "RNSVGSvgViewAndroid";
    private final Un2 mDelegate = new C11842kx1(this, 20);
    private static final SparseArray<SvgView> mTagToSvgView = new SparseArray<>();
    private static final SparseArray<Runnable> mTagToRunnable = new SparseArray<>();

    public static SvgView getSvgViewByTag(int i) {
        return mTagToSvgView.get(i);
    }

    public static void runWhenViewIsAvailable(int i, Runnable runnable) {
        mTagToRunnable.put(i, runnable);
    }

    public static void setSvgView(int i, SvgView svgView) {
        mTagToSvgView.put(i, svgView);
        SparseArray<Runnable> sparseArray = mTagToRunnable;
        Runnable runnable = sparseArray.get(i);
        if (runnable != null) {
            runnable.run();
            sparseArray.delete(i);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public TC1 createViewInstance(S92 s92) {
        return new SvgView(s92);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(TC1 tc1) {
        super.onDropViewInstance(tc1);
        mTagToSvgView.remove(tc1.getId());
    }

    @Override // p000.InterfaceC9025Gx1
    public void setAccessible(SvgView svgView, boolean z) {
        super.setAccessible((TC1) svgView, z);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "align")
    public void setAlign(SvgView svgView, String str) {
        svgView.setAlign(str);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBackfaceVisibility(SvgView svgView, String str) {
        super.setBackfaceVisibility((TC1) svgView, str);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "bbHeight")
    public void setBbHeight(SvgView svgView, Dynamic dynamic) {
        svgView.setBbHeight(dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "bbWidth")
    public void setBbWidth(SvgView svgView, Dynamic dynamic) {
        svgView.setBbWidth(dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBlockColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 9, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBlockEndColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 10, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBlockStartColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 11, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBottomColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 4, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBottomEndRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 8, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBottomLeftRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 4, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBottomRightRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 3, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderBottomStartRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 7, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 0, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderEndColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 6, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderEndEndRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 9, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderEndStartRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 10, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderLeftColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 1, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 0, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderRightColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 2, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderStartColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 5, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderStartEndRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 11, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderStartStartRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 12, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderStyle(SvgView svgView, String str) {
        super.setBorderStyle((TC1) svgView, str);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderTopColor(SvgView svgView, Integer num) {
        super.setBorderColor(svgView, 3, num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderTopEndRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 6, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderTopLeftRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 1, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderTopRightRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 2, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setBorderTopStartRadius(SvgView svgView, Dynamic dynamic) {
        super.setBorderRadius(svgView, 5, dynamic);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public void setColor(SvgView svgView, Integer num) {
        svgView.setCurrentColor(num);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setFocusable(SvgView svgView, boolean z) {
        super.setFocusable((TC1) svgView, z);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setHasTVPreferredFocus(SvgView svgView, boolean z) {
        super.setTVPreferredFocus(svgView, z);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setHitSlop(SvgView svgView, Dynamic dynamic) {
        int i = AbstractC10070a42.f19802a[dynamic.getType().ordinal()];
        if (i == 1) {
            ReadableMap asMap = dynamic.asMap();
            svgView.setHitSlopRect(new Rect(asMap.hasKey("left") ? (int) AbstractC13263th0.m34703X((float) asMap.getDouble("left")) : 0, asMap.hasKey("top") ? (int) AbstractC13263th0.m34703X((float) asMap.getDouble("top")) : 0, asMap.hasKey("right") ? (int) AbstractC13263th0.m34703X((float) asMap.getDouble("right")) : 0, asMap.hasKey("bottom") ? (int) AbstractC13263th0.m34703X((float) asMap.getDouble("bottom")) : 0));
        } else {
            if (i == 2) {
                int m34703X = (int) AbstractC13263th0.m34703X((float) dynamic.asDouble());
                svgView.setHitSlopRect(new Rect(m34703X, m34703X, m34703X, m34703X));
                return;
            }
            if (i != 3) {
                AbstractC13498v50.m35073s("ReactNative", "Invalid type for 'hitSlop' value " + dynamic.getType());
            }
            svgView.setHitSlopRect(null);
        }
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "meetOrSlice")
    public void setMeetOrSlice(SvgView svgView, int i) {
        svgView.setMeetOrSlice(i);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "minX")
    public void setMinX(SvgView svgView, float f) {
        svgView.setMinX(f);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "minY")
    public void setMinY(SvgView svgView, float f) {
        svgView.setMinY(f);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNativeBackgroundAndroid(SvgView svgView, ReadableMap readableMap) {
        super.setNativeBackground(svgView, readableMap);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNativeForegroundAndroid(SvgView svgView, ReadableMap readableMap) {
        super.setNativeForeground(svgView, readableMap);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNeedsOffscreenAlphaCompositing(SvgView svgView, boolean z) {
        super.setNeedsOffscreenAlphaCompositing((TC1) svgView, z);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNextFocusDown(SvgView svgView, int i) {
        super.nextFocusDown(svgView, i);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNextFocusForward(SvgView svgView, int i) {
        super.nextFocusForward(svgView, i);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNextFocusLeft(SvgView svgView, int i) {
        super.nextFocusLeft(svgView, i);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNextFocusRight(SvgView svgView, int i) {
        super.nextFocusRight(svgView, i);
    }

    @Override // p000.InterfaceC9025Gx1
    public void setNextFocusUp(SvgView svgView, int i) {
        super.nextFocusUp(svgView, i);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "pointerEvents")
    public void setPointerEvents(SvgView svgView, String str) {
        try {
            Class<? super Object> superclass = svgView.getClass().getSuperclass();
            if (superclass != null) {
                Method declaredMethod = superclass.getDeclaredMethod("setPointerEvents", EnumC9441Op1.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(svgView, EnumC9441Op1.valueOf(str.toUpperCase(Locale.US).replace("-", "_")));
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }

    @Override // p000.InterfaceC9025Gx1
    public void setRemoveClippedSubviews(SvgView svgView, boolean z) {
        super.setRemoveClippedSubviews((SvgViewManager) svgView, z);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "vbHeight")
    public void setVbHeight(SvgView svgView, float f) {
        svgView.setVbHeight(f);
    }

    @Override // p000.InterfaceC9025Gx1
    @InterfaceC13680wB1(name = "vbWidth")
    public void setVbWidth(SvgView svgView, float f) {
        svgView.setVbWidth(f);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void updateExtraData(TC1 tc1, Object obj) {
        super.updateExtraData((SvgViewManager) tc1, obj);
        tc1.invalidate();
    }
}
