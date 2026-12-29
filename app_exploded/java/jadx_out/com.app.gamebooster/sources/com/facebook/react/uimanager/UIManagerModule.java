package com.facebook.react.uimanager;

import android.os.Trace;
import android.util.SparseBooleanArray;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.OnBatchCompleteListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.yoga.YogaNative;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import p000.AB1;
import p000.AbstractC10351bp2;
import p000.AbstractC10379bz0;
import p000.AbstractC10699dw2;
import p000.AbstractC10949fW0;
import p000.AbstractC11196gz1;
import p000.AbstractC11621je0;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC9327Mm1;
import p000.Bh2;
import p000.C0664Jx;
import p000.C10493ci2;
import p000.C10820ei2;
import p000.C10878f20;
import p000.C10909fC1;
import p000.C11398iC1;
import p000.C13390uS1;
import p000.C9999Yy1;
import p000.Ch2;
import p000.ComponentCallbacks2C10185ao2;
import p000.Dh2;
import p000.E91;
import p000.EB1;
import p000.Eh2;
import p000.EnumC9945Xy1;
import p000.FB1;
import p000.Fh2;
import p000.GD0;
import p000.Gh2;
import p000.Hh2;
import p000.IH0;
import p000.Ih2;
import p000.InterfaceC10348bo2;
import p000.InterfaceC10746eC1;
import p000.InterfaceC13840xA1;
import p000.Jh2;
import p000.LV1;
import p000.Nh2;
import p000.O61;
import p000.Oh2;
import p000.Qh2;
import p000.R81;
import p000.RunnableC12529p80;
import p000.S92;
import p000.Sh2;
import p000.Uh2;
import p000.Vh2;
import p000.Wh2;
import p000.Xh2;
import p000.Y51;
import p000.YM0;
import p000.Yh2;
import p000.Yn2;
import p000.Z51;
import p000.Zh2;

@InterfaceC13840xA1(name = UIManagerModule.NAME)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class UIManagerModule extends ReactContextBaseJavaModule implements OnBatchCompleteListener, LifecycleEventListener, UIManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG;
    public static final String NAME = "UIManager";
    public static final String TAG;
    private int mBatchId;
    private final Map<String, Object> mCustomDirectEvents;
    private final EventDispatcher mEventDispatcher;
    private final List<Jh2> mListeners;
    private final Hh2 mMemoryTrimCallback;
    private final Map<String, Object> mModuleConstants;
    private final Ch2 mUIImplementation;
    private final CopyOnWriteArrayList<UIManagerListener> mUIManagerListeners;
    private final ComponentCallbacks2C10185ao2 mViewManagerRegistry;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        TAG = "UIManagerModule";
        AbstractC10379bz0.m10865q(AbstractC11196gz1.f45975d, "tag");
        DEBUG = false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.Object>] */
    public UIManagerModule(ReactApplicationContext reactApplicationContext, InterfaceC10348bo2 interfaceC10348bo2, int i) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new Hh2();
        this.mListeners = new ArrayList();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        this.mBatchId = 0;
        AbstractC1676ZI.m8905E(reactApplicationContext);
        C10878f20 c10878f20 = new C10878f20(reactApplicationContext);
        this.mEventDispatcher = c10878f20;
        this.mModuleConstants = createConstants(interfaceC10348bo2);
        this.mCustomDirectEvents = Ih2.f6539b;
        ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2 = new ComponentCallbacks2C10185ao2(interfaceC10348bo2);
        this.mViewManagerRegistry = componentCallbacks2C10185ao2;
        this.mUIImplementation = new Ch2(reactApplicationContext, componentCallbacks2C10185ao2, c10878f20, i);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private static Map<String, Object> createConstants(InterfaceC10348bo2 interfaceC10348bo2) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.TRUE.toString());
        AbstractC11621je0.m31682i("CreateUIManagerConstants".concat(""));
        try {
            return AbstractC1609YI.m8536r(interfaceC10348bo2);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public static WritableMap getConstantsForViewManager(ViewManager viewManager, Map<String, Object> map) {
        IH0 ih0 = new IH0("UIManagerModule.getConstantsForViewManager", 1);
        ih0.m3441a(viewManager.getName(), "ViewManager");
        ih0.m3441a(Boolean.TRUE, "Lazy");
        ih0.m3442b();
        try {
            return Arguments.makeNativeMap(AbstractC1609YI.m8538t(viewManager, null, map));
        } finally {
            Trace.endSection();
        }
    }

    public <T extends View> int addRootView(T t) {
        return addRootView(t, null);
    }

    public void addUIBlock(Bh2 bh2) {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44319h.add(new Zh2(c10820ei2, bh2));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.add(uIManagerListener);
    }

    @Deprecated
    public void addUIManagerListener(Jh2 jh2) {
        this.mListeners.add(jh2);
    }

    @ReactMethod
    public void clearJSResponder() {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44319h.add(new Nh2(c10820ei2, 0, 0, true, false));
    }

    @ReactMethod
    public void configureNextLayoutAnimation(ReadableMap readableMap, Callback callback, Callback callback2) {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44319h.add(new Oh2(c10820ei2, readableMap, callback));
    }

    @ReactMethod
    public void createView(int i, String str, int i2, ReadableMap readableMap) {
        C11398iC1 c11398iC1;
        if (DEBUG) {
            String str2 = "(UIManager.createView) tag: " + i + ", class: " + str + ", props: " + readableMap;
            AbstractC13498v50.m35056b("ReactNative", str2);
            AbstractC10379bz0.m10865q(AbstractC11196gz1.f45975d, "tag");
            AbstractC10379bz0.m10865q(str2, "message");
        }
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            synchronized (ch2.f2155a) {
                try {
                    InterfaceC10746eC1 createShadowNodeInstance = ch2.f2159e.m10469a(str).createShadowNodeInstance(ch2.f2157c);
                    InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i2);
                    R81.m6237n(m34905a, "Root node with tag " + i2 + " doesn't exist");
                    ((C10909fC1) createShadowNodeInstance).f44793a = i;
                    ((C10909fC1) createShadowNodeInstance).f44794b = str;
                    ((C10909fC1) createShadowNodeInstance).f44795c = ((C10909fC1) m34905a).f44793a;
                    S92 s92 = ((C10909fC1) m34905a).f44796d;
                    R81.m6236m(s92);
                    createShadowNodeInstance.mo115a(s92);
                    C13390uS1 c13390uS1 = ch2.f2158d;
                    c13390uS1.getClass();
                    c13390uS1.f58454c.m3989p();
                    c13390uS1.f58452a.put(((C10909fC1) createShadowNodeInstance).f44793a, createShadowNodeInstance);
                    if (readableMap != null) {
                        c11398iC1 = new C11398iC1(readableMap);
                        ((C10909fC1) createShadowNodeInstance).m29384G(c11398iC1);
                    } else {
                        c11398iC1 = null;
                    }
                    ch2.m1367g(createShadowNodeInstance, c11398iC1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, int i2, ReadableArray readableArray) {
        Ch2 ch2 = this.mUIImplementation;
        ch2.getClass();
        if (ch2.m1364d(i, "dispatchViewManagerCommand: " + i2)) {
            C10820ei2 c10820ei2 = ch2.f2160f;
            c10820ei2.getClass();
            c10820ei2.f44318g.add(new Qh2(c10820ei2, i, i2, readableArray));
        }
    }

    @ReactMethod
    public void dispatchViewManagerCommand(int i, Dynamic dynamic, ReadableArray readableArray) {
        UIManager m4351G = LV1.m4351G(getReactApplicationContext(), AbstractC10351bp2.m10729a(i));
        if (m4351G == null) {
            return;
        }
        if (dynamic.getType() == ReadableType.Number) {
            m4351G.dispatchCommand(i, dynamic.asInt(), readableArray);
        } else if (dynamic.getType() == ReadableType.String) {
            m4351G.dispatchCommand(i, dynamic.asString(), readableArray);
        }
    }

    @ReactMethod
    public void findSubviewIn(int i, ReadableArray readableArray, Callback callback) {
        Ch2 ch2 = this.mUIImplementation;
        float round = Math.round(AbstractC13263th0.m34703X((float) readableArray.getDouble(0)));
        float round2 = Math.round(AbstractC13263th0.m34703X((float) readableArray.getDouble(1)));
        C10820ei2 c10820ei2 = ch2.f2160f;
        c10820ei2.f44319h.add(new Uh2(c10820ei2, i, round, round2, callback));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.mModuleConstants;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getDefaultEventTypes() {
        return Arguments.makeNativeMap((Map<String, Object>) AbstractC10949fW0.m29437j0(new Pair("bubblingEventTypes", Ih2.f6538a), new Pair("directEventTypes", Ih2.f6539b)));
    }

    @Deprecated
    public Gh2 getDirectEventNamesResolver() {
        return new Dh2(this);
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("CommitStartTime", Long.valueOf(c10820ei2.f44327p));
        hashMap.put("CommitEndTime", Long.valueOf(c10820ei2.f44328q));
        hashMap.put("LayoutTime", Long.valueOf(c10820ei2.f44329r));
        hashMap.put("DispatchViewUpdatesTime", Long.valueOf(c10820ei2.f44330s));
        hashMap.put("RunStartTime", Long.valueOf(c10820ei2.f44331t));
        hashMap.put("RunEndTime", Long.valueOf(c10820ei2.f44332u));
        hashMap.put("BatchedExecutionTime", Long.valueOf(c10820ei2.f44333v));
        hashMap.put("NonBatchedExecutionTime", Long.valueOf(c10820ei2.f44334w));
        hashMap.put("NativeModulesThreadCpuTime", Long.valueOf(c10820ei2.f44335x));
        hashMap.put("CreateViewCount", Long.valueOf(c10820ei2.f44336y));
        hashMap.put("UpdatePropsCount", Long.valueOf(c10820ei2.f44337z));
        return hashMap;
    }

    @Deprecated
    public Ch2 getUIImplementation() {
        return this.mUIImplementation;
    }

    @Deprecated
    public ComponentCallbacks2C10185ao2 getViewManagerRegistry_DO_NOT_USE() {
        return this.mViewManagerRegistry;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        getReactApplicationContext().registerComponentCallbacks(this.mMemoryTrimCallback);
        getReactApplicationContext().registerComponentCallbacks(this.mViewManagerRegistry);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        this.mEventDispatcher.mo84e();
        Ch2 ch2 = this.mUIImplementation;
        ch2.f2164j = false;
        ch2.f2159e.m10471c();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.unregisterComponentCallbacks(this.mMemoryTrimCallback);
        reactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        ((C0664Jx) AbstractC10699dw2.f43715a.getValue()).m3941c();
        Yn2.m8679a();
    }

    public void invalidateNodeLayout(int i) {
        InterfaceC10746eC1 m34905a = this.mUIImplementation.f2158d.m34905a(i);
        if (m34905a != null) {
            ((C10909fC1) m34905a).m29386k();
            this.mUIImplementation.m1365e(-1);
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Warning : attempted to dirty a non-existent react shadow node. reactTag=" + i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (r27 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r12 != r27.size()) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
    
        throw new com.facebook.react.uimanager.IllegalViewOperationException("Size of addChildTags != size of addAtIndices!");
     */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, kotlin.Lazy] */
    @com.facebook.react.bridge.ReactMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void manageChildren(int r23, com.facebook.react.bridge.ReadableArray r24, com.facebook.react.bridge.ReadableArray r25, com.facebook.react.bridge.ReadableArray r26, com.facebook.react.bridge.ReadableArray r27, com.facebook.react.bridge.ReadableArray r28) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.UIManagerModule.manageChildren(int, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableArray):void");
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i, int i2) {
    }

    @ReactMethod
    public void measure(int i, Callback callback) {
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            C10820ei2 c10820ei2 = ch2.f2160f;
            c10820ei2.f44319h.add(new Vh2(c10820ei2, i, callback, 1));
        }
    }

    @ReactMethod
    public void measureInWindow(int i, Callback callback) {
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            C10820ei2 c10820ei2 = ch2.f2160f;
            c10820ei2.f44319h.add(new Vh2(c10820ei2, i, callback, 0));
        }
    }

    @ReactMethod
    public void measureLayout(int i, int i2, Callback callback, Callback callback2) {
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            try {
                ch2.m1368h(i, i2, ch2.f2162h);
                callback2.invoke(Float.valueOf(AbstractC13263th0.m34702W(ch2.f2162h[0])), Float.valueOf(AbstractC13263th0.m34702W(ch2.f2162h[1])), Float.valueOf(AbstractC13263th0.m34702W(ch2.f2162h[2])), Float.valueOf(AbstractC13263th0.m34702W(ch2.f2162h[3])));
            } catch (IllegalViewOperationException e) {
                callback.invoke(e.getMessage());
            }
        }
    }

    public void onBatchComplete() {
        int i = this.mBatchId;
        this.mBatchId = i + 1;
        new ArrayList().add("BatchId: " + String.valueOf(i));
        AbstractC11621je0.m31682i("onBatchCompleteUI".concat(""));
        Iterator<Jh2> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().willDispatchViewUpdates(this);
        }
        Iterator<UIManagerListener> it2 = this.mUIManagerListeners.iterator();
        while (it2.hasNext()) {
            it2.next().willDispatchViewUpdates(this);
        }
        try {
            if (this.mUIImplementation.f2160f.f44313b.getRootViewNum() > 0) {
                this.mUIImplementation.m1365e(i);
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        this.mUIImplementation.getClass();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44323l = false;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8778d(EnumC9945Xy1.f18155b, c10820ei2.f44316e);
        c10820ei2.m29180c();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44323l = true;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8776b(EnumC9945Xy1.f18155b, c10820ei2.f44316e);
    }

    public void prependUIBlock(Bh2 bh2) {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44319h.add(0, new Zh2(c10820ei2, bh2));
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44325n = true;
        c10820ei2.f44327p = 0L;
        c10820ei2.f44336y = 0L;
        c10820ei2.f44337z = 0L;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i, String str, WritableMap writableMap) {
        receiveEvent(-1, i, str, writableMap);
    }

    @ReactMethod
    public void removeRootView(int i) {
        Ch2 ch2 = this.mUIImplementation;
        synchronized (ch2.f2155a) {
            C13390uS1 c13390uS1 = ch2.f2158d;
            SparseBooleanArray sparseBooleanArray = c13390uS1.f58453b;
            c13390uS1.f58454c.m3989p();
            if (i != -1) {
                if (!sparseBooleanArray.get(i)) {
                    throw new IllegalViewOperationException(GD0.m2526h(i, "View with tag ", " is not registered as a root view"));
                }
                c13390uS1.f58452a.remove(i);
                sparseBooleanArray.delete(i);
            }
        }
        C10820ei2 c10820ei2 = ch2.f2160f;
        c10820ei2.f44319h.add(new Wh2(c10820ei2, i));
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.remove(uIManagerListener);
    }

    @Deprecated
    public void removeUIManagerListener(Jh2 jh2) {
        this.mListeners.remove(jh2);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        Map map;
        return (str == null || (map = (Map) this.mCustomDirectEvents.get(str)) == null) ? str : (String) map.get("registrationName");
    }

    @Deprecated
    public int resolveRootTagFromReactTag(int i) {
        if (i % 10 != 1) {
            C13390uS1 c13390uS1 = this.mUIImplementation.f2158d;
            c13390uS1.f58454c.m3989p();
            if (!c13390uS1.f58453b.get(i)) {
                InterfaceC10746eC1 m34905a = c13390uS1.m34905a(i);
                if (m34905a != null) {
                    C10909fC1 c10909fC1 = (C10909fC1) m34905a;
                    R81.m6234k(c10909fC1.f44795c != 0);
                    return c10909fC1.f44795c;
                }
                AbstractC13498v50.m35073s("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i);
                return 0;
            }
        }
        return i;
    }

    @Override // com.facebook.react.bridge.UIManager, com.facebook.react.fabric.interop.UIBlockViewResolver
    public View resolveView(int i) {
        UiThreadUtil.assertOnUiThread();
        return this.mUIImplementation.f2160f.f44313b.resolveView(i);
    }

    @ReactMethod
    public void sendAccessibilityEvent(int i, int i2) {
        int m10729a = AbstractC10351bp2.m10729a(i);
        if (m10729a != 2) {
            C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
            c10820ei2.f44319h.add(new Xh2(c10820ei2, i, i2));
        } else {
            UIManager m4351G = LV1.m4351G(getReactApplicationContext(), m10729a);
            if (m4351G != null) {
                m4351G.sendAccessibilityEvent(i, i2);
            }
        }
    }

    @ReactMethod
    public void setChildren(int i, ReadableArray readableArray) {
        if (DEBUG) {
            String str = "(UIManager.setChildren) tag: " + i + ", children: " + readableArray;
            AbstractC13498v50.m35056b("ReactNative", str);
            AbstractC10379bz0.m10865q(AbstractC11196gz1.f45975d, "tag");
            AbstractC10379bz0.m10865q(str, "message");
        }
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            synchronized (ch2.f2155a) {
                try {
                    InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i);
                    for (int i2 = 0; i2 < readableArray.size(); i2++) {
                        InterfaceC10746eC1 m34905a2 = ch2.f2158d.m34905a(readableArray.getInt(i2));
                        if (m34905a2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i2));
                        }
                        m34905a.mo4762h(m34905a2, i2);
                    }
                    O61 o61 = ch2.f2161g;
                    o61.getClass();
                    for (int i3 = 0; i3 < readableArray.size(); i3++) {
                        o61.m5172c(m34905a, o61.f10654b.m34905a(readableArray.getInt(i3)), i3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @ReactMethod
    public void setJSResponder(int i, boolean z) {
        Ch2 ch2 = this.mUIImplementation;
        InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i);
        if (m34905a == null) {
            return;
        }
        while (true) {
            C10909fC1 c10909fC1 = (C10909fC1) m34905a;
            if (c10909fC1.m29389n() != Z51.f18991c) {
                C10820ei2 c10820ei2 = ch2.f2160f;
                c10820ei2.f44319h.add(new Nh2(c10820ei2, c10909fC1.f44793a, i, false, z));
                return;
            }
            m34905a = c10909fC1.f44800h;
        }
    }

    @ReactMethod
    public void setLayoutAnimationEnabledExperimental(boolean z) {
        C10820ei2 c10820ei2 = this.mUIImplementation.f2160f;
        c10820ei2.f44319h.add(new Yh2(c10820ei2, z));
    }

    public void setViewHierarchyUpdateDebugListener(E91 e91) {
        this.mUIImplementation.f2160f.f44322k = e91;
    }

    public void setViewLocalData(int i, Object obj) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.assertOnUiQueueThread();
        reactApplicationContext.runOnNativeModulesQueueThread(new Eh2(this, reactApplicationContext, i, obj));
    }

    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i, int i2) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i, ReadableMap readableMap) {
        Ch2 ch2 = this.mUIImplementation;
        C11398iC1 c11398iC1 = new C11398iC1(readableMap);
        ch2.getClass();
        UiThreadUtil.assertOnUiThread();
        ch2.f2160f.f44313b.updateProperties(i, c11398iC1);
    }

    public void updateInsetsPadding(int i, int i2, int i3, int i4, int i5) {
        getReactApplicationContext().assertOnNativeModulesQueueThread();
        Ch2 ch2 = this.mUIImplementation;
        InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i);
        if (m34905a == null) {
            AbstractC13498v50.m35073s("ReactNative", "Tried to update size of non-existent tag: " + i);
        } else {
            m34905a.mo117c(i3, 4);
            m34905a.mo117c(i2, 1);
            m34905a.mo117c(i5, 5);
            m34905a.mo117c(i4, 3);
            ch2.m1366f();
        }
    }

    public void updateNodeSize(int i, int i2, int i3) {
        getReactApplicationContext().assertOnNativeModulesQueueThread();
        Ch2 ch2 = this.mUIImplementation;
        InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i);
        if (m34905a == null) {
            AbstractC13498v50.m35073s("ReactNative", "Tried to update size of non-existent tag: " + i);
        } else {
            C10909fC1 c10909fC1 = (C10909fC1) m34905a;
            YogaNative.jni_YGNodeStyleSetWidthJNI(c10909fC1.f44813u.f26898f, i2);
            YogaNative.jni_YGNodeStyleSetHeightJNI(c10909fC1.f44813u.f26898f, i3);
            ch2.m1366f();
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i, int i2, int i3, int i4, int i5) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.runOnNativeModulesQueueThread(new Fh2(this, reactApplicationContext, i, i2, i3));
    }

    @ReactMethod
    public void updateView(int i, String str, ReadableMap readableMap) {
        if (DEBUG) {
            String str2 = "(UIManager.updateView) tag: " + i + ", class: " + str + ", props: " + readableMap;
            AbstractC13498v50.m35056b("ReactNative", str2);
            AbstractC10379bz0.m10865q(AbstractC11196gz1.f45975d, "tag");
            AbstractC10379bz0.m10865q(str2, "message");
        }
        Ch2 ch2 = this.mUIImplementation;
        if (ch2.f2164j) {
            ch2.f2159e.m10469a(str);
            InterfaceC10746eC1 m34905a = ch2.f2158d.m34905a(i);
            if (m34905a == null) {
                throw new IllegalViewOperationException(AbstractC9327Mm1.m4805l(i, "Trying to update non-existent view with tag "));
            }
            if (readableMap != null) {
                C11398iC1 c11398iC1 = new C11398iC1(readableMap);
                C10909fC1 c10909fC1 = (C10909fC1) m34905a;
                c10909fC1.m29384G(c11398iC1);
                if (m34905a.mo7869e()) {
                    return;
                }
                O61 o61 = ch2.f2161g;
                o61.getClass();
                if (c10909fC1.f44802j && !O61.m5169f(c11398iC1)) {
                    o61.m5176h(m34905a, c11398iC1);
                } else {
                    if (c10909fC1.f44802j) {
                        return;
                    }
                    C10820ei2 c10820ei2 = o61.f10653a;
                    int i2 = c10909fC1.f44793a;
                    c10820ei2.f44337z++;
                    c10820ei2.f44319h.add(new C10493ci2(c10820ei2, i2, c11398iC1, 0));
                }
            }
        }
    }

    @ReactMethod
    @Deprecated
    public void viewIsDescendantOf(int i, int i2, Callback callback) {
        boolean z;
        C13390uS1 c13390uS1 = this.mUIImplementation.f2158d;
        InterfaceC10746eC1 m34905a = c13390uS1.m34905a(i);
        InterfaceC10746eC1 m34905a2 = c13390uS1.m34905a(i2);
        if (m34905a == null || m34905a2 == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        C10909fC1 c10909fC1 = (C10909fC1) m34905a2;
        C10909fC1 c10909fC12 = ((C10909fC1) m34905a).f44800h;
        while (true) {
            if (c10909fC12 == null) {
                z = false;
                break;
            } else {
                if (c10909fC12 == c10909fC1) {
                    z = true;
                    break;
                }
                c10909fC12 = c10909fC12.f44800h;
            }
        }
        callback.invoke(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int addRootView(T t, WritableMap writableMap) {
        AbstractC13263th0.m34717h("UIManagerModule.addRootView");
        int m2159i0 = FB1.m2159i0();
        S92 s92 = new S92(getReactApplicationContext(), t.getContext(), ((EB1) ((AB1) t)).getSurfaceID(), -1);
        Ch2 ch2 = this.mUIImplementation;
        synchronized (ch2.f2155a) {
            C10909fC1 c10909fC1 = new C10909fC1();
            if (Y51.m8403J(ch2.f2157c)) {
                YogaNative.jni_YGNodeStyleSetDirectionJNI(c10909fC1.f44813u.f26898f, 2);
            }
            c10909fC1.f44794b = "Root";
            c10909fC1.f44793a = m2159i0;
            c10909fC1.f44796d = s92;
            s92.runOnNativeModulesQueueThread(new RunnableC12529p80(17, ch2, c10909fC1));
            ch2.f2160f.f44313b.addRootView(m2159i0, t);
        }
        Trace.endSection();
        return m2159i0;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
        ((RCTEventEmitter) getReactApplicationContext().getJSModule(RCTEventEmitter.class)).receiveEvent(i2, str, writableMap);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void dispatchCommand(int i, String str, ReadableArray readableArray) {
        Ch2 ch2 = this.mUIImplementation;
        ch2.getClass();
        if (ch2.m1364d(i, "dispatchViewManagerCommand: " + str)) {
            C10820ei2 c10820ei2 = ch2.f2160f;
            c10820ei2.getClass();
            c10820ei2.f44318g.add(new Sh2(c10820ei2, i, str, readableArray));
        }
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getConstantsForViewManager(String str) {
        ViewManager viewManager;
        ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2 = this.mUIImplementation.f2159e;
        synchronized (componentCallbacks2C10185ao2) {
            AbstractC10379bz0.m10865q(str, "className");
            viewManager = (ViewManager) componentCallbacks2C10185ao2.f21534a.get(str);
            if (viewManager == null) {
                viewManager = componentCallbacks2C10185ao2.f21535b != null ? componentCallbacks2C10185ao2.m10470b(str) : null;
            }
        }
        if (viewManager == null) {
            return null;
        }
        return getConstantsForViewManager(viewManager, this.mCustomDirectEvents);
    }

    public static Map<String, Object> createConstants(List<ViewManager> list, Map<String, Object> map, Map<String, Object> map2) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        AbstractC11621je0.m31682i("CreateUIManagerConstants".concat(""));
        try {
            return AbstractC1609YI.m8537s(list, map, map2);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public UIManagerModule(ReactApplicationContext reactApplicationContext, List<ViewManager> list, int i) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new Hh2();
        this.mListeners = new ArrayList();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        this.mBatchId = 0;
        AbstractC1676ZI.m8905E(reactApplicationContext);
        C10878f20 c10878f20 = new C10878f20(reactApplicationContext);
        this.mEventDispatcher = c10878f20;
        HashMap hashMap = new HashMap();
        this.mCustomDirectEvents = hashMap;
        this.mModuleConstants = createConstants(list, null, hashMap);
        ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2 = new ComponentCallbacks2C10185ao2(list);
        this.mViewManagerRegistry = componentCallbacks2C10185ao2;
        this.mUIImplementation = new Ch2(reactApplicationContext, componentCallbacks2C10185ao2, c10878f20, i);
        reactApplicationContext.addLifecycleEventListener(this);
    }
}
