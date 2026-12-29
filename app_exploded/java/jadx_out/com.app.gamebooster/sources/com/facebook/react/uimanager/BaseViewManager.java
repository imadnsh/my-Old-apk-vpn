package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.ironsource.C5266r2;
import com.speedchecker.android.sdk.Models.Config.Debug;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import p000.AbstractC10351bp2;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC12602pe0;
import p000.AbstractC12631pn2;
import p000.AbstractC12776qh2;
import p000.AbstractC13263th0;
import p000.AbstractC13481uz1;
import p000.AbstractC13498v50;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C0990Op;
import p000.C12994s00;
import p000.C13641vy1;
import p000.C13753wh1;
import p000.C6654gq;
import p000.C90;
import p000.EnumC13315ty1;
import p000.EnumC13478uy1;
import p000.EnumC14078yh1;
import p000.EnumC9333Mp1;
import p000.GD0;
import p000.InterfaceC10422cD1;
import p000.InterfaceC13680wB1;
import p000.S92;
import p000.V81;
import p000.ViewOnFocusChangeListenerC1250Sm;
import p000.WW0;
import p000.YJ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BaseViewManager<T extends View, C extends YJ0> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final WW0 sMatrixDecompositionContext = new WW0();
    private static final double[] sTransformDecompositionArray = new double[16];

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        AbstractC13498v50.m35075u("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    private static void setPointerEventsFlag(View view, EnumC9333Mp1 enumC9333Mp1, boolean z) {
        Integer num = (Integer) view.getTag(2131362445);
        int intValue = num != null ? num.intValue() : 0;
        int ordinal = 1 << enumC9333Mp1.ordinal();
        view.setTag(2131362445, Integer.valueOf(z ? ordinal | intValue : (~ordinal) & intValue));
    }

    private void updateViewContentDescription(T t) {
        Dynamic dynamic;
        String str = (String) t.getTag(2131361845);
        ReadableMap readableMap = (ReadableMap) t.getTag(2131361850);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t.getTag(2131361852);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(nextKey);
                if (nextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t.getContext().getString(2131952235));
                } else if (nextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t.getContext().getString(2131952231));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 s92, T t) {
        super.addEventEmitters(s92, t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        ViewOnFocusChangeListenerC1250Sm viewOnFocusChangeListenerC1250Sm = new ViewOnFocusChangeListenerC1250Sm();
        viewOnFocusChangeListenerC1250Sm.f14116a = onFocusChangeListener;
        t.setOnFocusChangeListener(viewOnFocusChangeListenerC1250Sm);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        C0990Op c0990Op = new C0990Op(5);
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerCancel", "onPointerCancelCapture")), "topPointerCancel");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerDown", "onPointerDownCapture")), "topPointerDown");
        Boolean bool = Boolean.TRUE;
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10766C("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool)), "topPointerEnter");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10766C("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool)), "topPointerLeave");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerMove", "onPointerMoveCapture")), "topPointerMove");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerUp", "onPointerUpCapture")), "topPointerUp");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerOut", "onPointerOutCapture")), "topPointerOut");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onPointerOver", "onPointerOverCapture")), "topPointerOver");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onClick", "onClickCapture")), "topClick");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onBlur", "onBlurCapture")), "topBlur");
        c0990Op.m5405t(AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10767D("onFocus", "onFocusCapture")), "topFocus");
        exportedCustomDirectEventTypeConstants.putAll(c0990Op.m5387a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("topAccessibilityAction", AbstractC10369bv2.m10765B("registrationName", "onAccessibilityAction"));
        exportedCustomDirectEventTypeConstants.putAll(hashMap);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(T t) {
        super.onAfterUpdateTransaction(t);
        updateViewAccessibility(t);
        Boolean bool = (Boolean) t.getTag(2131362276);
        if (bool != null && bool.booleanValue()) {
            t.addOnLayoutChangeListener(this);
            setTransformProperty(t, (ReadableArray) t.getTag(2131362624), (ReadableArray) t.getTag(2131362625));
            t.setTag(2131362276, Boolean.FALSE);
        }
        AbstractC12776qh2.m33643j(t, (ReadableArray) t.getTag(2131362210), (Boolean) t.getTag(2131362642));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t) {
        super.onDropViewInstance(t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof ViewOnFocusChangeListenerC1250Sm) {
            t.setOnFocusChangeListener(((ViewOnFocusChangeListenerC1250Sm) onFocusChangeListener).f14116a);
        }
        if (t instanceof ViewGroup) {
            ((ViewGroup) t).setOnHierarchyChangeListener(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i7 - i5;
        int i10 = i3 - i;
        if (i4 - i2 == i8 - i6 && i10 == i9) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(2131362625);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(2131362624);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public T prepareToRecycleView(S92 s92, T t) {
        t.setTag(null);
        t.setTag(2131362445, null);
        t.setTag(2131362458, null);
        t.setTag(2131362649, null);
        t.setTag(2131362286, null);
        t.setTag(2131361845, null);
        t.setTag(2131361844, null);
        t.setTag(2131361849, null);
        t.setTag(2131361850, null);
        t.setTag(2131361809, null);
        t.setTag(2131361852, null);
        t.setTag(2131361851, null);
        t.setTag(2131362646, null);
        setTransformProperty(t, null, null);
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return null;
        }
        t.resetPivot();
        t.setTop(0);
        t.setBottom(0);
        t.setLeft(0);
        t.setRight(0);
        t.setElevation(0.0f);
        if (i >= 29) {
            t.setAnimationMatrix(null);
        }
        t.setTag(2131362624, null);
        t.setTag(2131362625, null);
        t.setTag(2131362276, null);
        t.removeOnLayoutChangeListener(this);
        t.setTag(2131362642, null);
        t.setTag(2131362210, null);
        t.setTag(2131362333, null);
        AbstractC12776qh2.m33643j(t, null, null);
        if (i >= 28) {
            t.setOutlineAmbientShadowColor(-16777216);
            t.setOutlineSpotShadowColor(-16777216);
        }
        t.setNextFocusDownId(-1);
        t.setNextFocusForwardId(-1);
        t.setNextFocusRightId(-1);
        t.setNextFocusUpId(-1);
        t.setFocusable(false);
        t.setFocusableInTouchMode(false);
        t.setElevation(0.0f);
        t.setAlpha(1.0f);
        setPadding(t, 0, 0, 0, 0);
        t.setForeground(null);
        return t;
    }

    @InterfaceC13680wB1(name = "accessibilityActions")
    public void setAccessibilityActions(T t, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t.setTag(2131361809, readableArray);
    }

    @InterfaceC13680wB1(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t, ReadableMap readableMap) {
        t.setTag(2131361810, readableMap);
    }

    @InterfaceC13680wB1(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t, ReadableMap readableMap) {
        t.setTag(2131361811, readableMap);
    }

    @InterfaceC13680wB1(name = "accessibilityHint")
    public void setAccessibilityHint(T t, String str) {
        t.setTag(2131361844, str);
        updateViewContentDescription(t);
    }

    @InterfaceC13680wB1(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t, String str) {
        t.setTag(2131361845, str);
        updateViewContentDescription(t);
    }

    @InterfaceC13680wB1(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t, Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t.setTag(2131362286, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t.setTag(2131362286, dynamic.asArray().getString(0));
        }
    }

    @InterfaceC13680wB1(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t, String str) {
        if (str == null || str.equals("none")) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            t.setAccessibilityLiveRegion(0);
        } else if (str.equals("polite")) {
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            t.setAccessibilityLiveRegion(1);
        } else if (str.equals("assertive")) {
            WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
            t.setAccessibilityLiveRegion(2);
        }
    }

    @InterfaceC13680wB1(name = "accessibilityRole")
    public void setAccessibilityRole(T t, String str) {
        if (str == null) {
            t.setTag(2131361849, null);
        } else {
            t.setTag(2131361849, EnumC13315ty1.m34772a(str));
        }
    }

    @InterfaceC13680wB1(name = "accessibilityValue")
    public void setAccessibilityValue(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            t.setTag(2131361852, null);
            t.setContentDescription(null);
        } else {
            t.setTag(2131361852, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t);
            }
        }
    }

    @InterfaceC13680wB1(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(T t, int i) {
        AbstractC8978Ga2.m2699h0(t, Integer.valueOf(i));
    }

    public void setBorderBottomLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_LEFT_RADIUS);
    }

    public void setBorderBottomRightRadius(T t, float f) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS);
    }

    public void setBorderRadius(T t, float f) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_RADIUS);
    }

    public void setBorderTopLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_LEFT_RADIUS);
    }

    public void setBorderTopRightRadius(T t, float f) {
        logUnsupportedPropertyWarning(Snapshot.BORDER_TOP_RIGHT_RADIUS);
    }

    @InterfaceC13680wB1(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t, ReadableArray readableArray) {
        AbstractC10379bz0.m10865q(t, AdaptyUiEventListener.VIEW);
        if (readableArray == null) {
            AbstractC8978Ga2.m2709n0(t, C12994s00.f56619a);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            Context context = t.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            C6654gq m1069U = C90.m1069U(context, map);
            if (m1069U == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(m1069U);
        }
        AbstractC8978Ga2.m2709n0(t, arrayList);
    }

    @InterfaceC13680wB1(name = "onClick")
    public void setClick(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9657c, z);
    }

    @InterfaceC13680wB1(name = "onClickCapture")
    public void setClickCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9658d, z);
    }

    @InterfaceC13680wB1(name = "elevation")
    public void setElevation(T t, float f) {
        float m34703X = AbstractC13263th0.m34703X(f);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33422k(t, m34703X);
    }

    @InterfaceC13680wB1(customType = "Filter", name = "filter")
    public void setFilter(T t, ReadableArray readableArray) {
        if (AbstractC10351bp2.m10730b(t) == 2) {
            t.setTag(2131362210, readableArray);
        }
    }

    @InterfaceC13680wB1(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t, String str) {
        if (str == null || str.equals("auto")) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            t.setImportantForAccessibility(0);
            return;
        }
        if (str.equals(Debug.UNIQUE_ID_YES_MODE)) {
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            t.setImportantForAccessibility(1);
        } else if (str.equals(Debug.UNIQUE_ID_NO_MODE)) {
            WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
            t.setImportantForAccessibility(2);
        } else if (str.equals("no-hide-descendants")) {
            WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
            t.setImportantForAccessibility(4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        if (r5.equals(com.adjust.sdk.Constants.NORMAL) != false) goto L62;
     */
    @p000.InterfaceC13680wB1(name = "mixBlendMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setMixBlendMode(T r4, java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.BaseViewManager.setMixBlendMode(android.view.View, java.lang.String):void");
    }

    @InterfaceC13680wB1(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "nativeID")
    public void setNativeId(T t, String str) {
        t.setTag(2131362649, str);
        ArrayList arrayList = AbstractC13481uz1.f58772a;
        Object tag = t.getTag(2131362649);
        String str2 = tag instanceof String ? (String) tag : null;
        if (str2 == null) {
            return;
        }
        Iterator it = AbstractC13481uz1.f58772a.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        for (Map.Entry entry : AbstractC13481uz1.f58773b.entrySet()) {
            if (entry.getKey() != null) {
                throw new ClassCastException();
            }
            if (((Set) entry.getValue()).contains(str2)) {
                throw null;
            }
        }
    }

    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t, float f) {
        t.setAlpha(f);
    }

    @InterfaceC13680wB1(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t, Integer num) {
        int intValue;
        AbstractC10379bz0.m10865q(t, AdaptyUiEventListener.VIEW);
        if (AbstractC10351bp2.m10730b(t) != 2) {
            return;
        }
        C13753wh1 m2669B = AbstractC8978Ga2.m2669B(t);
        if (num == null || (intValue = num.intValue()) == m2669B.f59885f) {
            return;
        }
        m2669B.f59885f = intValue;
        m2669B.f59887h.setColor(intValue);
        m2669B.invalidateSelf();
    }

    @InterfaceC13680wB1(name = "outlineOffset")
    public void setOutlineOffset(T t, float f) {
        AbstractC10379bz0.m10865q(t, AdaptyUiEventListener.VIEW);
        if (AbstractC10351bp2.m10730b(t) != 2) {
            return;
        }
        C13753wh1 m2669B = AbstractC8978Ga2.m2669B(t);
        float m34703X = AbstractC13263th0.m34703X(f);
        if (m34703X == m2669B.f59883d) {
            return;
        }
        m2669B.f59883d = m34703X;
        m2669B.invalidateSelf();
    }

    @InterfaceC13680wB1(name = "outlineStyle")
    public void setOutlineStyle(T t, String str) {
        EnumC14078yh1 enumC14078yh1 = null;
        if (str != null) {
            EnumC14078yh1.f61338a.getClass();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            int hashCode = lowerCase.hashCode();
            if (hashCode != -1338941519) {
                if (hashCode != -1325970902) {
                    if (hashCode == 109618859 && lowerCase.equals("solid")) {
                        enumC14078yh1 = EnumC14078yh1.f61339b;
                    }
                } else if (lowerCase.equals("dotted")) {
                    enumC14078yh1 = EnumC14078yh1.f61341d;
                }
            } else if (lowerCase.equals("dashed")) {
                enumC14078yh1 = EnumC14078yh1.f61340c;
            }
        }
        AbstractC10379bz0.m10865q(t, AdaptyUiEventListener.VIEW);
        if (AbstractC10351bp2.m10730b(t) != 2) {
            return;
        }
        C13753wh1 m2669B = AbstractC8978Ga2.m2669B(t);
        if (enumC14078yh1 == null || enumC14078yh1 == m2669B.f59884e) {
            return;
        }
        m2669B.f59884e = enumC14078yh1;
        m2669B.f59887h.setPathEffect(C13753wh1.m35495b(enumC14078yh1, m2669B.f59886g));
        m2669B.invalidateSelf();
    }

    @InterfaceC13680wB1(name = "outlineWidth")
    public void setOutlineWidth(T t, float f) {
        AbstractC10379bz0.m10865q(t, AdaptyUiEventListener.VIEW);
        if (AbstractC10351bp2.m10730b(t) != 2) {
            return;
        }
        C13753wh1 m2669B = AbstractC8978Ga2.m2669B(t);
        float m34703X = AbstractC13263th0.m34703X(f);
        Paint paint = m2669B.f59887h;
        if (m34703X == m2669B.f59886g) {
            return;
        }
        m2669B.f59886g = m34703X;
        paint.setStrokeWidth(m34703X);
        paint.setPathEffect(C13753wh1.m35495b(m2669B.f59884e, m34703X));
        m2669B.invalidateSelf();
    }

    @InterfaceC13680wB1(name = "onPointerEnter")
    public void setPointerEnter(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9661g, z);
    }

    @InterfaceC13680wB1(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9662h, z);
    }

    @InterfaceC13680wB1(name = "onPointerLeave")
    public void setPointerLeave(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9663i, z);
    }

    @InterfaceC13680wB1(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9664j, z);
    }

    @InterfaceC13680wB1(name = "onPointerMove")
    public void setPointerMove(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9665k, z);
    }

    @InterfaceC13680wB1(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9666l, z);
    }

    @InterfaceC13680wB1(name = "onPointerOut")
    public void setPointerOut(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9669o, z);
    }

    @InterfaceC13680wB1(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9670p, z);
    }

    @InterfaceC13680wB1(name = "onPointerOver")
    public void setPointerOver(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9671q, z);
    }

    @InterfaceC13680wB1(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t, boolean z) {
        setPointerEventsFlag(t, EnumC9333Mp1.f9672r, z);
    }

    @InterfaceC13680wB1(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t, boolean z) {
        t.setTag(2131362642, Boolean.valueOf(z));
    }

    @InterfaceC13680wB1(name = "onResponderEnd")
    public void setResponderEnd(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderGrant")
    public void setResponderGrant(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderMove")
    public void setResponderMove(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderReject")
    public void setResponderReject(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderRelease")
    public void setResponderRelease(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderStart")
    public void setResponderStart(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderTerminate")
    public void setResponderTerminate(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "role")
    public void setRole(T t, String str) {
        EnumC13478uy1 enumC13478uy1 = null;
        if (str == null) {
            t.setTag(2131362482, null);
            return;
        }
        EnumC13478uy1[] values = EnumC13478uy1.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            EnumC13478uy1 enumC13478uy12 = values[i];
            if (enumC13478uy12.name().equalsIgnoreCase(str)) {
                enumC13478uy1 = enumC13478uy12;
                break;
            }
            i++;
        }
        t.setTag(2131362482, enumC13478uy1);
    }

    @Deprecated
    @InterfaceC13680wB1(name = "rotation")
    public void setRotation(T t, float f) {
        t.setRotation(f);
    }

    @Deprecated
    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "scaleX")
    public void setScaleX(T t, float f) {
        t.setScaleX(f);
    }

    @Deprecated
    @InterfaceC13680wB1(defaultFloat = 1.0f, name = "scaleY")
    public void setScaleY(T t, float f) {
        t.setScaleY(f);
    }

    @InterfaceC13680wB1(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(T t, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setScreenReaderFocusable(z);
        }
    }

    @InterfaceC13680wB1(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setOutlineAmbientShadowColor(i);
            t.setOutlineSpotShadowColor(i);
        }
    }

    @InterfaceC13680wB1(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "testID")
    public void setTestId(T t, String str) {
        t.setTag(2131362458, str);
        t.setTag(str);
    }

    @InterfaceC13680wB1(name = "onTouchCancel")
    public void setTouchCancel(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onTouchEnd")
    public void setTouchEnd(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onTouchMove")
    public void setTouchMove(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "onTouchStart")
    public void setTouchStart(T t, boolean z) {
    }

    @InterfaceC13680wB1(name = "transform")
    public void setTransform(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(2131362624), readableArray)) {
            return;
        }
        t.setTag(2131362624, readableArray);
        t.setTag(2131362276, Boolean.TRUE);
    }

    @InterfaceC13680wB1(name = "transformOrigin")
    public void setTransformOrigin(T t, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(2131362625), readableArray)) {
            return;
        }
        t.setTag(2131362625, readableArray);
        t.setTag(2131362276, Boolean.TRUE);
    }

    public void setTransformProperty(T t, ReadableArray readableArray, ReadableArray readableArray2) {
        if (readableArray == null) {
            t.setTranslationX(AbstractC13263th0.m34703X(0.0f));
            t.setTranslationY(AbstractC13263th0.m34703X(0.0f));
            t.setRotation(0.0f);
            t.setRotationX(0.0f);
            t.setRotationY(0.0f);
            t.setScaleX(1.0f);
            t.setScaleY(1.0f);
            t.setCameraDistance(0.0f);
            return;
        }
        boolean z = AbstractC10351bp2.m10730b(t) == 2;
        WW0 ww0 = sMatrixDecompositionContext;
        V81.m7573a(ww0.f16996a);
        V81.m7573a(ww0.f16997b);
        V81.m7573a(ww0.f16998c);
        V81.m7573a(ww0.f16999d);
        V81.m7573a(ww0.f17000e);
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.m16245c(readableArray, dArr, AbstractC13263th0.m34702W(t.getWidth()), AbstractC13263th0.m34702W(t.getHeight()), readableArray2, z);
        AbstractC12602pe0.m33380s(dArr, ww0);
        t.setTranslationX(AbstractC13263th0.m34703X(sanitizeFloatPropertyValue((float) ww0.f16999d[0])));
        t.setTranslationY(AbstractC13263th0.m34703X(sanitizeFloatPropertyValue((float) ww0.f16999d[1])));
        t.setRotation(sanitizeFloatPropertyValue((float) ww0.f17000e[2]));
        t.setRotationX(sanitizeFloatPropertyValue((float) ww0.f17000e[0]));
        t.setRotationY(sanitizeFloatPropertyValue((float) ww0.f17000e[1]));
        t.setScaleX(sanitizeFloatPropertyValue((float) ww0.f16997b[0]));
        t.setScaleY(sanitizeFloatPropertyValue((float) ww0.f16997b[1]));
        double[] dArr2 = ww0.f16996a;
        if (dArr2.length > 2) {
            float f = (float) dArr2[2];
            if (f == 0.0f) {
                f = 7.8125E-4f;
            }
            float f2 = (-1.0f) / f;
            float f3 = AbstractC1676ZI.m8947z().density;
            t.setCameraDistance(sanitizeFloatPropertyValue(f3 * f3 * f2 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @Deprecated
    @InterfaceC13680wB1(defaultFloat = 0.0f, name = "translateX")
    public void setTranslateX(T t, float f) {
        t.setTranslationX(AbstractC13263th0.m34703X(f));
    }

    @Deprecated
    @InterfaceC13680wB1(defaultFloat = 0.0f, name = "translateY")
    public void setTranslateY(T t, float f) {
        t.setTranslationY(AbstractC13263th0.m34703X(f));
    }

    @InterfaceC13680wB1(name = "accessibilityState")
    public void setViewState(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t.setTag(2131361851, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean isSelected = t.isSelected();
            boolean z = readableMap.getBoolean("selected");
            t.setSelected(z);
            if (t.isAccessibilityFocused() && isSelected && !z) {
                t.announceForAccessibility(t.getContext().getString(2131952240));
            }
        } else {
            t.setSelected(false);
        }
        t.setTag(2131361850, readableMap);
        if (readableMap.hasKey(C5266r2.f37147e) && !readableMap.getBoolean(C5266r2.f37147e)) {
            t.setEnabled(true);
        }
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (nextKey.equals(STATE_BUSY) || nextKey.equals(STATE_EXPANDED) || (nextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t);
                return;
            } else if (t.isAccessibilityFocused()) {
                t.sendAccessibilityEvent(1);
            }
        }
    }

    @InterfaceC13680wB1(name = "zIndex")
    public void setZIndex(T t, float f) {
        ViewGroupManager.setViewZIndex(t, Math.round(f));
        ViewParent parent = t.getParent();
        if (parent instanceof InterfaceC10422cD1) {
            ((InterfaceC10422cD1) parent).updateDrawingOrder();
        }
    }

    public void updateViewAccessibility(T t) {
        boolean isFocusable = t.isFocusable();
        int importantForAccessibility = t.getImportantForAccessibility();
        HashMap hashMap = C13641vy1.f59425u;
        if (AbstractC13935xn2.m35846f(t) != null) {
            return;
        }
        if (t.getTag(2131361849) == null && t.getTag(2131361850) == null && t.getTag(2131361809) == null && t.getTag(2131362458) == null && t.getTag(2131361811) == null && t.getTag(2131361846) == null && t.getTag(2131362482) == null) {
            return;
        }
        AbstractC13935xn2.m35857q(t, new C13641vy1(t, importantForAccessibility, isFocusable));
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }
}
