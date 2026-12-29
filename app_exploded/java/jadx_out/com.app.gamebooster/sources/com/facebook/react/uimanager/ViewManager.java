package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import p000.AbstractC11979lo2;
import p000.AbstractC13498v50;
import p000.AbstractC1676ZI;
import p000.C11254hL1;
import p000.C11398iC1;
import p000.C9730Tz0;
import p000.CV0;
import p000.EnumC10372bw2;
import p000.InterfaceC10675do2;
import p000.InterfaceC10746eC1;
import p000.InterfaceC12536pA1;
import p000.InterfaceC13159t02;
import p000.JA1;
import p000.R81;
import p000.S92;
import p000.Un2;
import p000.Yn2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class ViewManager<T extends View, C extends InterfaceC10746eC1> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private Un2 mDelegate;
    private HashMap<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private Un2 getOrCreateViewManagerDelegate() {
        Un2 un2 = this.mDelegate;
        if (un2 != null) {
            return un2;
        }
        Un2 delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    private Stack<T> getRecyclableViewStack(int i, boolean z) {
        HashMap<Integer, Stack<T>> hashMap = this.mRecyclableViews;
        if (hashMap == null) {
            return null;
        }
        if (z && !hashMap.containsKey(Integer.valueOf(i))) {
            this.mRecyclableViews.put(Integer.valueOf(i), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i));
    }

    public void addEventEmitters(S92 s92, T t) {
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T createView(int i, S92 s92, C11398iC1 c11398iC1, InterfaceC13159t02 interfaceC13159t02, C9730Tz0 c9730Tz0) {
        T createViewInstance = createViewInstance(i, s92, c11398iC1, interfaceC13159t02);
        if (createViewInstance instanceof InterfaceC12536pA1) {
            ((InterfaceC12536pA1) createViewInstance).setOnInterceptTouchEventListener(c9730Tz0);
        }
        return createViewInstance;
    }

    public T createViewInstance(int i, S92 s92, C11398iC1 c11398iC1, InterfaceC13159t02 interfaceC13159t02) {
        Object updateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(s92.f13720b, true);
        T createViewInstance = (recyclableViewStack == null || recyclableViewStack.empty()) ? createViewInstance(s92) : recycleView(s92, recyclableViewStack.pop());
        createViewInstance.setId(i);
        addEventEmitters(s92, createViewInstance);
        if (c11398iC1 != null) {
            updateProperties(createViewInstance, c11398iC1);
        }
        if (interfaceC13159t02 != null && (updateState = updateState(createViewInstance, c11398iC1, interfaceC13159t02)) != null) {
            updateExtraData(createViewInstance, updateState);
        }
        return createViewInstance;
    }

    public abstract T createViewInstance(S92 s92);

    public boolean experimental_isPrefetchingEnabled() {
        return false;
    }

    public void experimental_prefetchResource(ReactContext reactContext, int i, int i2, CV0 cv0) {
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    public Un2 getDelegate() {
        if (this instanceof InterfaceC10675do2) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        C11254hL1 c11254hL1 = new C11254hL1();
        c11254hL1.f46234a = this;
        HashMap hashMap = Yn2.f18820a;
        c11254hL1.f46235b = Yn2.m8681c(getClass());
        return c11254hL1;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        Class<?> cls = getClass();
        Class<? extends C> shadowNodeClass = getShadowNodeClass();
        HashMap hashMap = Yn2.f18820a;
        HashMap hashMap2 = new HashMap();
        for (AbstractC11979lo2 abstractC11979lo2 : Yn2.m8681c(cls).f18000a.values()) {
            hashMap2.put(abstractC11979lo2.f51849a, abstractC11979lo2.f51850b);
        }
        if (shadowNodeClass != null) {
            for (AbstractC11979lo2 abstractC11979lo22 : Yn2.m8682d(shadowNodeClass).f17191a.values()) {
                hashMap2.put(abstractC11979lo22.f51849a, abstractC11979lo22.f51850b);
            }
        }
        return hashMap2;
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, EnumC10372bw2 enumC10372bw2, float f2, EnumC10372bw2 enumC10372bw22, float[] fArr) {
        return 0L;
    }

    public void onAfterUpdateTransaction(T t) {
    }

    public void onDropViewInstance(T t) {
        T prepareToRecycleView;
        Context context = t.getContext();
        if (context == null) {
            AbstractC13498v50.m35062h(TAG, "onDropViewInstance: view [" + t.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof S92)) {
            AbstractC13498v50.m35062h(TAG, "onDropViewInstance: view [" + t.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        S92 s92 = (S92) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(s92.f13720b, false);
        if (recyclableViewStack == null || (prepareToRecycleView = prepareToRecycleView(s92, t)) == null) {
            return;
        }
        R81.m6235l(prepareToRecycleView.getParent() == null, "Recycled view [" + t.getId() + "] should not be attached to a parent. View: " + t + " Parent: " + prepareToRecycleView.getParent() + " ThemedReactContext: " + s92);
        recyclableViewStack.push(prepareToRecycleView);
    }

    public void onSurfaceStopped(int i) {
        HashMap<Integer, Stack<T>> hashMap = this.mRecyclableViews;
        if (hashMap != null) {
            hashMap.remove(Integer.valueOf(i));
        }
    }

    public abstract T prepareToRecycleView(S92 s92, T t);

    @Deprecated
    public void receiveCommand(T t, int i, ReadableArray readableArray) {
    }

    public T recycleView(S92 s92, T t) {
        return t;
    }

    public void setPadding(T t, int i, int i2, int i3, int i4) {
    }

    public void setupViewRecycling() {
        if (((JA1) AbstractC1676ZI.f19141f).enableViewRecycling()) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    public void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap<>();
        }
    }

    public abstract void updateExtraData(T t, Object obj);

    public void updateProperties(T t, C11398iC1 c11398iC1) {
        Un2 orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = c11398iC1.m30256d().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.mo9R(t, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t);
    }

    public Object updateState(T t, C11398iC1 c11398iC1, InterfaceC13159t02 interfaceC13159t02) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return createShadowNodeInstance();
    }

    public void receiveCommand(T t, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().mo6D(t, str, readableArray);
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }
}
