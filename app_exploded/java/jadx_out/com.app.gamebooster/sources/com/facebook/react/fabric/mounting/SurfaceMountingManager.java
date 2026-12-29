package com.facebook.react.fabric.mounting;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewManager;
import com.ironsource.C5126m4;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000.AB1;
import p000.AbstractC0804Lz;
import p000.AbstractC11621je0;
import p000.AbstractC13498v50;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.C11398iC1;
import p000.C12895rP1;
import p000.C9730Tz0;
import p000.ComponentCallbacks2C10185ao2;
import p000.EB1;
import p000.GD0;
import p000.InterfaceC11884lB1;
import p000.InterfaceC12798qp0;
import p000.InterfaceC13159t02;
import p000.JA1;
import p000.R81;
import p000.RunnableC10740eA1;
import p000.S92;
import p000.WX1;
import p000.Zn2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class SurfaceMountingManager {
    private static final boolean SHOW_CHANGED_VIEW_HIERARCHIES = false;
    public static final String TAG = "SurfaceMountingManager";
    private C9730Tz0 mJSResponderHandler;
    private MountingManager.MountItemExecutor mMountItemExecutor;
    private RootViewManager mRootViewManager;
    private final int mSurfaceId;
    private WX1 mTagSetForStoppedSurface;
    private S92 mThemedReactContext;
    private ComponentCallbacks2C10185ao2 mViewManagerRegistry;
    private volatile boolean mIsStopped = false;
    private volatile boolean mRootViewAttached = false;
    private ConcurrentHashMap<Integer, ViewState> mTagToViewState = new ConcurrentHashMap<>();
    private Queue<MountItem> mOnViewAttachMountItems = new ArrayDeque();
    private final Set<Integer> mErroneouslyReaddedReactTags = new HashSet();
    private final Set<Integer> mViewsWithActiveTouches = new HashSet();
    private final Set<Integer> mViewsToDeleteAfterTouchFinishes = new HashSet();

    public static class PendingViewEvent {
        private final boolean mCanCoalesceEvent;
        private final int mEventCategory;
        private final String mEventName;
        private final WritableMap mParams;

        public PendingViewEvent(String str, WritableMap writableMap, int i, boolean z) {
            this.mEventName = str;
            this.mParams = writableMap;
            this.mEventCategory = i;
            this.mCanCoalesceEvent = z;
        }

        public void dispatch(EventEmitterWrapper eventEmitterWrapper) {
            if (this.mCanCoalesceEvent) {
                eventEmitterWrapper.dispatchUnique(this.mEventName, this.mParams);
            } else {
                eventEmitterWrapper.dispatch(this.mEventName, this.mParams, this.mEventCategory);
            }
        }
    }

    public static class ViewState {
        ReadableMap mCurrentLocalData;
        C11398iC1 mCurrentProps;
        EventEmitterWrapper mEventEmitter;
        final boolean mIsRoot;
        Queue<PendingViewEvent> mPendingEventQueue;
        final int mReactTag;
        InterfaceC13159t02 mStateWrapper;
        View mView;
        ViewManager mViewManager;

        public /* synthetic */ ViewState(int i, int i2) {
            this(i);
        }

        public String toString() {
            return "ViewState [" + this.mReactTag + "] - isRoot: " + this.mIsRoot + " - props: " + this.mCurrentProps + " - localData: " + this.mCurrentLocalData + " - viewManager: " + this.mViewManager + " - isLayoutOnly: " + (this.mViewManager == null);
        }

        public /* synthetic */ ViewState(int i, View view, ViewManager viewManager) {
            this(i, view, viewManager, true);
        }

        private ViewState(int i) {
            this(i, null, null, false);
        }

        private ViewState(int i, View view, ViewManager viewManager, boolean z) {
            this.mCurrentProps = null;
            this.mCurrentLocalData = null;
            this.mStateWrapper = null;
            this.mEventEmitter = null;
            this.mPendingEventQueue = null;
            this.mReactTag = i;
            this.mView = view;
            this.mIsRoot = z;
            this.mViewManager = viewManager;
        }
    }

    public SurfaceMountingManager(int i, C9730Tz0 c9730Tz0, ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2, RootViewManager rootViewManager, MountingManager.MountItemExecutor mountItemExecutor, S92 s92) {
        this.mSurfaceId = i;
        this.mJSResponderHandler = c9730Tz0;
        this.mViewManagerRegistry = componentCallbacks2C10185ao2;
        this.mRootViewManager = rootViewManager;
        this.mMountItemExecutor = mountItemExecutor;
        this.mThemedReactContext = s92;
    }

    private void addRootView(final View view) {
        if (isStopped()) {
            return;
        }
        this.mTagToViewState.put(Integer.valueOf(this.mSurfaceId), new ViewState(this.mSurfaceId, view, this.mRootViewManager));
        S92 s92 = this.mThemedReactContext;
        R81.m6236m(s92);
        GuardedRunnable guardedRunnable = new GuardedRunnable(s92) { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.1
            @Override // com.facebook.react.bridge.GuardedRunnable
            public void runGuarded() {
                if (SurfaceMountingManager.this.isStopped()) {
                    return;
                }
                if (view.getId() == SurfaceMountingManager.this.mSurfaceId) {
                    ReactSoftExceptionLogger.logSoftException(SurfaceMountingManager.TAG, new IllegalViewOperationException("Race condition in addRootView detected. Trying to set an id of [" + SurfaceMountingManager.this.mSurfaceId + "] on the RootView, but that id has already been set. "));
                } else if (view.getId() != -1) {
                    String str = SurfaceMountingManager.TAG;
                    AbstractC13498v50.m35064j(str, "Trying to add RootTag to RootView that already has a tag: existing tag: [%d] new tag: [%d]", Integer.valueOf(view.getId()), Integer.valueOf(SurfaceMountingManager.this.mSurfaceId));
                    ReactSoftExceptionLogger.logSoftException(str, new IllegalViewOperationException("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                }
                view.setId(SurfaceMountingManager.this.mSurfaceId);
                KeyEvent.Callback callback = view;
                if (callback instanceof AB1) {
                    ((EB1) ((AB1) callback)).setRootViewTag(SurfaceMountingManager.this.mSurfaceId);
                }
                SurfaceMountingManager.this.executeMountItemsOnViewAttach();
                SurfaceMountingManager.this.mRootViewAttached = true;
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            guardedRunnable.run();
        } else {
            UiThreadUtil.runOnUiThread(guardedRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeMountItemsOnViewAttach() {
        this.mMountItemExecutor.executeItems(this.mOnViewAttachMountItems);
    }

    private ViewState getNullableViewState(int i) {
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get(Integer.valueOf(i));
    }

    private static InterfaceC12798qp0 getViewGroupManager(ViewState viewState) {
        NativeModule nativeModule = viewState.mViewManager;
        if (nativeModule != null) {
            return (InterfaceC12798qp0) nativeModule;
        }
        throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
    }

    private ViewState getViewState(int i) {
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i));
        if (viewState != null) {
            return viewState;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Unable to find viewState for tag ", ". Surface stopped: ");
        m4814u.append(isStopped());
        throw new RetryableMountingLayerException(m4814u.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$stopSurface$0() {
        ArrayList arrayList;
        if (((JA1) AbstractC1676ZI.f19141f).enableViewRecycling()) {
            ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2 = this.mViewManagerRegistry;
            int i = this.mSurfaceId;
            synchronized (componentCallbacks2C10185ao2) {
                arrayList = new ArrayList(componentCallbacks2C10185ao2.f21534a.values());
            }
            C12895rP1 c12895rP1 = new C12895rP1(arrayList, i, 1);
            if (UiThreadUtil.isOnUiThread()) {
                c12895rP1.invoke();
            } else {
                UiThreadUtil.runOnUiThread(new Zn2(c12895rP1, 1));
            }
        }
        this.mTagSetForStoppedSurface = new WX1(0);
        for (Map.Entry<Integer, ViewState> entry : this.mTagToViewState.entrySet()) {
            this.mTagSetForStoppedSurface.m7963d(entry.getKey().intValue(), this);
            onViewStateDeleted(entry.getValue());
        }
        this.mTagToViewState = null;
        this.mJSResponderHandler = null;
        this.mRootViewManager = null;
        this.mMountItemExecutor = null;
        this.mThemedReactContext = null;
        this.mOnViewAttachMountItems.clear();
        AbstractC13498v50.m35062h(TAG, "Surface [" + this.mSurfaceId + "] was stopped on SurfaceMountingManager.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logViewHierarchy(ViewGroup viewGroup, boolean z) {
        int id = viewGroup.getId();
        String str = TAG;
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(id, "  <ViewGroup tag=", " class=");
        m4814u.append(viewGroup.getClass().toString());
        m4814u.append(">");
        AbstractC13498v50.m35062h(str, m4814u.toString());
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            String str2 = TAG;
            StringBuilder m4814u2 = AbstractC9327Mm1.m4814u(i, "     <View idx=", " tag=");
            m4814u2.append(viewGroup.getChildAt(i).getId());
            m4814u2.append(" class=");
            m4814u2.append(viewGroup.getChildAt(i).getClass().toString());
            m4814u2.append(">");
            AbstractC13498v50.m35062h(str2, m4814u2.toString());
        }
        String str3 = TAG;
        AbstractC13498v50.m35062h(str3, "  </ViewGroup tag=" + id + ">");
        if (z) {
            AbstractC13498v50.m35062h(str3, "Displaying Ancestors:");
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                int id2 = viewGroup2 == null ? -1 : viewGroup2.getId();
                String str4 = TAG;
                StringBuilder m4814u3 = AbstractC9327Mm1.m4814u(id2, "<ViewParent tag=", " class=");
                m4814u3.append(parent.getClass().toString());
                m4814u3.append(">");
                AbstractC13498v50.m35062h(str4, m4814u3.toString());
            }
        }
    }

    private void onViewStateDeleted(ViewState viewState) {
        InterfaceC13159t02 interfaceC13159t02 = viewState.mStateWrapper;
        if (interfaceC13159t02 != null) {
            interfaceC13159t02.destroyState();
            viewState.mStateWrapper = null;
        }
        EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
        if (eventEmitterWrapper != null) {
            eventEmitterWrapper.destroy();
            viewState.mEventEmitter = null;
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewState.mIsRoot || viewManager == null) {
            return;
        }
        viewManager.onDropViewInstance(viewState.mView);
    }

    public void addViewAt(final int i, final int i2, final int i3) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        View view = viewState.mView;
        if (!(view instanceof ViewGroup)) {
            StringBuilder m2533o = GD0.m2533o(i, "Unable to add a view into a view that is not a ViewGroup. ParentTag: ", i2, " - Tag: ", " - Index: ");
            m2533o.append(i3);
            String sb = m2533o.toString();
            AbstractC13498v50.m35062h(TAG, sb);
            throw new IllegalStateException(sb);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        ViewState viewState2 = getViewState(i2);
        View view2 = viewState2.mView;
        if (view2 == null) {
            throw new IllegalStateException("Unable to find view for viewState " + viewState2 + " and tag " + i2);
        }
        boolean z = SHOW_CHANGED_VIEW_HIERARCHIES;
        if (z) {
            String str = TAG;
            StringBuilder m2533o2 = GD0.m2533o(i2, "addViewAt: [", i, "] -> [", "] idx: ");
            m2533o2.append(i3);
            m2533o2.append(" BEFORE");
            AbstractC13498v50.m35062h(str, m2533o2.toString());
            logViewHierarchy(viewGroup, false);
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            boolean z2 = parent instanceof ViewGroup;
            int id = z2 ? ((ViewGroup) parent).getId() : -1;
            String str2 = TAG;
            StringBuilder m2533o3 = GD0.m2533o(i2, "addViewAt: cannot insert view [", i, "] into parent [", "]: View already has a parent: [");
            m2533o3.append(id);
            m2533o3.append("]  Parent: ");
            m2533o3.append(parent.getClass().getSimpleName());
            m2533o3.append(" View: ");
            m2533o3.append(view2.getClass().getSimpleName());
            ReactSoftExceptionLogger.logSoftException(str2, new IllegalStateException(m2533o3.toString()));
            if (z2) {
                ((ViewGroup) parent).removeView(view2);
            }
            this.mErroneouslyReaddedReactTags.add(Integer.valueOf(i2));
        }
        try {
            getViewGroupManager(viewState).addView(viewGroup, view2, i3);
            if (z) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC13498v50.m35062h(SurfaceMountingManager.TAG, "addViewAt: [" + i2 + "] -> [" + i + "] idx: " + i3 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (IllegalStateException | IndexOutOfBoundsException e) {
            StringBuilder m2533o4 = GD0.m2533o(i2, "addViewAt: failed to insert view [", i, "] into parent [", "] at index ");
            m2533o4.append(i3);
            throw new IllegalStateException(m2533o4.toString(), e);
        }
    }

    public void attachRootView(View view, S92 s92) {
        this.mThemedReactContext = s92;
        addRootView(view);
    }

    public void createView(String str, int i, ReadableMap readableMap, InterfaceC13159t02 interfaceC13159t02, EventEmitterWrapper eventEmitterWrapper, boolean z) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i);
        if (nullableViewState == null || nullableViewState.mView == null) {
            createViewUnsafe(str, i, readableMap, interfaceC13159t02, eventEmitterWrapper, z);
        }
    }

    public void createViewUnsafe(String str, int i, ReadableMap readableMap, InterfaceC13159t02 interfaceC13159t02, EventEmitterWrapper eventEmitterWrapper, boolean z) {
        AbstractC11621je0.m31682i("SurfaceMountingManager::createViewUnsafe(" + str + ")");
        try {
            C11398iC1 c11398iC1 = new C11398iC1(readableMap);
            ViewState viewState = new ViewState(i, 0);
            viewState.mCurrentProps = c11398iC1;
            viewState.mStateWrapper = interfaceC13159t02;
            viewState.mEventEmitter = eventEmitterWrapper;
            this.mTagToViewState.put(Integer.valueOf(i), viewState);
            if (z) {
                ViewManager m10469a = this.mViewManagerRegistry.m10469a(str);
                viewState.mView = m10469a.createView(i, this.mThemedReactContext, c11398iC1, interfaceC13159t02, this.mJSResponderHandler);
                viewState.mViewManager = m10469a;
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void deleteView(int i) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new ReactNoCrashSoftException(GD0.m2526h(i, "Unable to find viewState for tag: ", " for deleteView")));
        } else if (this.mViewsWithActiveTouches.contains(Integer.valueOf(i))) {
            this.mViewsToDeleteAfterTouchFinishes.add(Integer.valueOf(i));
        } else {
            this.mTagToViewState.remove(Integer.valueOf(i));
            onViewStateDeleted(nullableViewState);
        }
    }

    public void enqueuePendingEvent(int i, String str, boolean z, WritableMap writableMap, int i2) {
        final ViewState viewState;
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null || (viewState = concurrentHashMap.get(Integer.valueOf(i))) == null) {
            return;
        }
        final PendingViewEvent pendingViewEvent = new PendingViewEvent(str, writableMap, i2, z);
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.4
            @Override // java.lang.Runnable
            public void run() {
                ViewState viewState2 = viewState;
                EventEmitterWrapper eventEmitterWrapper = viewState2.mEventEmitter;
                if (eventEmitterWrapper != null) {
                    pendingViewEvent.dispatch(eventEmitterWrapper);
                    return;
                }
                if (viewState2.mPendingEventQueue == null) {
                    viewState2.mPendingEventQueue = new LinkedList();
                }
                viewState.mPendingEventQueue.add(pendingViewEvent);
            }
        });
    }

    public S92 getContext() {
        return this.mThemedReactContext;
    }

    public EventEmitterWrapper getEventEmitter(int i) {
        ViewState nullableViewState = getNullableViewState(i);
        if (nullableViewState == null) {
            return null;
        }
        return nullableViewState.mEventEmitter;
    }

    public int getSurfaceId() {
        return this.mSurfaceId;
    }

    public View getView(int i) {
        ViewState nullableViewState = getNullableViewState(i);
        View view = nullableViewState == null ? null : nullableViewState.mView;
        if (view != null) {
            return view;
        }
        throw new IllegalViewOperationException(GD0.m2526h(i, "Trying to resolve view with tag ", " which doesn't exist"));
    }

    public boolean getViewExists(int i) {
        WX1 wx1 = this.mTagSetForStoppedSurface;
        if (wx1 != null) {
            if (AbstractC1609YI.m8521c(wx1.f17006c, i, wx1.f17004a) >= 0) {
                return true;
            }
        }
        ConcurrentHashMap<Integer, ViewState> concurrentHashMap = this.mTagToViewState;
        if (concurrentHashMap == null) {
            return false;
        }
        return concurrentHashMap.containsKey(Integer.valueOf(i));
    }

    public boolean isRootViewAttached() {
        return this.mRootViewAttached;
    }

    public boolean isStopped() {
        return this.mIsStopped;
    }

    public void markActiveTouchForTag(int i) {
        this.mViewsWithActiveTouches.add(Integer.valueOf(i));
    }

    public void preallocateView(String str, int i, ReadableMap readableMap, InterfaceC13159t02 interfaceC13159t02, boolean z) {
        UiThreadUtil.assertOnUiThread();
        if (!isStopped() && getNullableViewState(i) == null) {
            createViewUnsafe(str, i, readableMap, interfaceC13159t02, null, z);
        }
    }

    public void printSurfaceState() {
        AbstractC13498v50.m35064j(TAG, "Views created for surface {%d}:", Integer.valueOf(getSurfaceId()));
        for (ViewState viewState : this.mTagToViewState.values()) {
            ViewManager viewManager = viewState.mViewManager;
            Integer num = null;
            String name = viewManager != null ? viewManager.getName() : null;
            View view = viewState.mView;
            View view2 = view != null ? (View) view.getParent() : null;
            if (view2 != null) {
                num = Integer.valueOf(view2.getId());
            }
            AbstractC13498v50.m35064j(TAG, "<%s id=%d parentTag=%s isRoot=%b />", name, Integer.valueOf(viewState.mReactTag), num, Boolean.valueOf(viewState.mIsRoot));
        }
    }

    @Deprecated
    public void receiveCommand(int i, int i2, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i);
        if (nullableViewState == null) {
            throw new RetryableMountingLayerException(GD0.m2524f(i, "Unable to find viewState for tag: [", i2, "] for commandId: "));
        }
        ViewManager viewManager = nullableViewState.mViewManager;
        if (viewManager == null) {
            throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewManager for tag "));
        }
        View view = nullableViewState.mView;
        if (view == null) {
            throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewState view for tag "));
        }
        viewManager.receiveCommand((ViewManager) view, i2, readableArray);
    }

    public void removeViewAt(final int i, final int i2, int i3) {
        final int i4;
        if (isStopped()) {
            return;
        }
        if (this.mErroneouslyReaddedReactTags.contains(Integer.valueOf(i))) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException(GD0.m2526h(i, "removeViewAt tried to remove a React View that was actually reused. This indicates a bug in the Differ (specifically instruction ordering). [", C5126m4.j.f36039e)));
            return;
        }
        UiThreadUtil.assertOnUiThread();
        ViewState nullableViewState = getNullableViewState(i2);
        if (nullableViewState == null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SURFACE_MOUNTING_MANAGER_MISSING_VIEWSTATE, new IllegalStateException(GD0.m2526h(i2, "Unable to find viewState for tag: [", "] for removeViewAt")));
            return;
        }
        View view = nullableViewState.mView;
        if (!(view instanceof ViewGroup)) {
            StringBuilder m2533o = GD0.m2533o(i2, "Unable to remove a view from a view that is not a ViewGroup. ParentTag: ", i, " - Tag: ", " - Index: ");
            m2533o.append(i3);
            String sb = m2533o.toString();
            AbstractC13498v50.m35062h(TAG, sb);
            throw new IllegalStateException(sb);
        }
        final ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup == null) {
            throw new IllegalStateException(GD0.m2526h(i2, "Unable to find view for tag [", C5126m4.j.f36039e));
        }
        int i5 = 0;
        if (SHOW_CHANGED_VIEW_HIERARCHIES) {
            String str = TAG;
            StringBuilder m2533o2 = GD0.m2533o(i, "removeViewAt: [", i2, "] -> [", "] idx: ");
            m2533o2.append(i3);
            m2533o2.append(" BEFORE");
            AbstractC13498v50.m35062h(str, m2533o2.toString());
            logViewHierarchy(viewGroup, false);
        }
        InterfaceC12798qp0 viewGroupManager = getViewGroupManager(nullableViewState);
        View childAt = viewGroupManager.getChildAt(viewGroup, i3);
        int id = childAt != null ? childAt.getId() : -1;
        if (id != i) {
            int childCount = viewGroup.getChildCount();
            while (true) {
                if (i5 >= childCount) {
                    i5 = -1;
                    break;
                } else if (viewGroup.getChildAt(i5).getId() == i) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 == -1) {
                String str2 = TAG;
                StringBuilder m2533o3 = GD0.m2533o(i, "removeViewAt: [", i2, "] -> [", "] @");
                m2533o3.append(i3);
                m2533o3.append(": view already removed from parent! Children in parent: ");
                m2533o3.append(childCount);
                AbstractC13498v50.m35062h(str2, m2533o3.toString());
                return;
            }
            logViewHierarchy(viewGroup, true);
            String str3 = TAG;
            StringBuilder m2533o4 = GD0.m2533o(i, "Tried to remove view [", i2, "] of parent [", "] at index ");
            AbstractC0804Lz.m4601r(i3, id, ", but got view tag ", " - actual index of view: ", m2533o4);
            m2533o4.append(i5);
            ReactSoftExceptionLogger.logSoftException(str3, new IllegalStateException(m2533o4.toString()));
            i4 = i5;
        } else {
            i4 = i3;
        }
        try {
            viewGroupManager.removeViewAt(viewGroup, i4);
            if (SHOW_CHANGED_VIEW_HIERARCHIES) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.fabric.mounting.SurfaceMountingManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC13498v50.m35062h(SurfaceMountingManager.TAG, "removeViewAt: [" + i + "] -> [" + i2 + "] idx: " + i4 + " AFTER");
                        SurfaceMountingManager.logViewHierarchy(viewGroup, false);
                    }
                });
            }
        } catch (RuntimeException e) {
            int childCount2 = viewGroupManager.getChildCount(viewGroup);
            logViewHierarchy(viewGroup, true);
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i4, "Cannot remove child at index ", " from parent ViewGroup [");
            m4814u.append(viewGroup.getId());
            m4814u.append("], only ");
            m4814u.append(childCount2);
            m4814u.append(" children in parent. Warning: childCount may be incorrect!");
            throw new IllegalStateException(m4814u.toString(), e);
        }
    }

    public void scheduleMountItemOnViewAttach(MountItem mountItem) {
        this.mOnViewAttachMountItems.add(mountItem);
    }

    public void sendAccessibilityEvent(int i, int i2) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        if (viewState.mViewManager == null) {
            throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewState manager for tag "));
        }
        View view = viewState.mView;
        if (view == null) {
            throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewState view for tag "));
        }
        view.sendAccessibilityEvent(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void setJSResponder(int i, int i2, boolean z) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        if (!z) {
            this.mJSResponderHandler.m7205a(i2, null);
            return;
        }
        ViewState viewState = getViewState(i);
        View view = viewState.mView;
        if (i2 != i && (view instanceof ViewParent)) {
            this.mJSResponderHandler.m7205a(i2, (ViewParent) view);
            return;
        }
        if (view == 0) {
            SoftAssertions.assertUnreachable("Cannot find view for tag [" + i + "].");
            return;
        }
        if (viewState.mIsRoot) {
            SoftAssertions.assertUnreachable("Cannot block native responder on [" + i + "] that is a root view");
        }
        this.mJSResponderHandler.m7205a(i2, view.getParent());
    }

    public void stopSurface() {
        AbstractC13498v50.m35062h(TAG, "Stopping surface [" + this.mSurfaceId + C5126m4.j.f36039e);
        if (isStopped()) {
            return;
        }
        this.mIsStopped = true;
        for (ViewState viewState : this.mTagToViewState.values()) {
            InterfaceC13159t02 interfaceC13159t02 = viewState.mStateWrapper;
            if (interfaceC13159t02 != null) {
                interfaceC13159t02.destroyState();
                viewState.mStateWrapper = null;
            }
            EventEmitterWrapper eventEmitterWrapper = viewState.mEventEmitter;
            if (eventEmitterWrapper != null) {
                eventEmitterWrapper.destroy();
                viewState.mEventEmitter = null;
            }
        }
        RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 17);
        if (UiThreadUtil.isOnUiThread()) {
            runnableC10740eA1.run();
        } else {
            UiThreadUtil.runOnUiThread(runnableC10740eA1);
        }
    }

    public void sweepActiveTouchForTag(int i) {
        this.mViewsWithActiveTouches.remove(Integer.valueOf(i));
        if (this.mViewsToDeleteAfterTouchFinishes.contains(Integer.valueOf(i))) {
            this.mViewsToDeleteAfterTouchFinishes.remove(Integer.valueOf(i));
            deleteView(i);
        }
    }

    public void updateEventEmitter(int i, EventEmitterWrapper eventEmitterWrapper) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = this.mTagToViewState.get(Integer.valueOf(i));
        if (viewState == null) {
            viewState = new ViewState(i, 0);
            this.mTagToViewState.put(Integer.valueOf(i), viewState);
        }
        EventEmitterWrapper eventEmitterWrapper2 = viewState.mEventEmitter;
        viewState.mEventEmitter = eventEmitterWrapper;
        if (eventEmitterWrapper2 != eventEmitterWrapper && eventEmitterWrapper2 != null) {
            eventEmitterWrapper2.destroy();
        }
        Queue<PendingViewEvent> queue = viewState.mPendingEventQueue;
        if (queue != null) {
            Iterator<PendingViewEvent> it = queue.iterator();
            while (it.hasNext()) {
                it.next().dispatch(eventEmitterWrapper);
            }
            viewState.mPendingEventQueue = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateLayout(int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        /*
            r3 = this;
            boolean r0 = r3.isStopped()
            if (r0 == 0) goto L8
            goto L75
        L8:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r0 = r3.getViewState(r4)
            boolean r1 = r0.mIsRoot
            if (r1 == 0) goto L11
            goto L75
        L11:
            android.view.View r0 = r0.mView
            if (r0 == 0) goto L76
            r4 = 0
            r1 = 1
            if (r11 != r1) goto L1b
            r1 = r4
            goto L20
        L1b:
            r2 = 2
            if (r11 != r2) goto L1f
            goto L20
        L1f:
            r1 = r2
        L20:
            r0.setLayoutDirection(r1)
            r11 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r11)
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r11)
            r0.measure(r1, r11)
            android.view.ViewParent r11 = r0.getParent()
            boolean r1 = r11 instanceof p000.DJ1
            if (r1 == 0) goto L3b
            r11.requestLayout()
        L3b:
            com.facebook.react.fabric.mounting.SurfaceMountingManager$ViewState r11 = r3.getNullableViewState(r5)
            if (r11 != 0) goto L54
            com.facebook.react.bridge.ReactNoCrashSoftException r11 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r1 = "Unable to find viewState for tag: "
            java.lang.String r2 = " for updateLayout"
            java.lang.String r5 = p000.GD0.m2526h(r5, r1, r2)
            r11.<init>(r5)
            java.lang.String r5 = "SurfaceMountingManager:MissingViewState"
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r5, r11)
            goto L5b
        L54:
            com.facebook.react.uimanager.ViewManager r5 = r11.mViewManager
            if (r5 == 0) goto L5b
            qp0 r5 = (p000.InterfaceC12798qp0) r5
            goto L5c
        L5b:
            r5 = 0
        L5c:
            if (r5 == 0) goto L64
            boolean r5 = r5.needsCustomLayoutForChildren()
            if (r5 != 0) goto L69
        L64:
            int r8 = r8 + r6
            int r9 = r9 + r7
            r0.layout(r6, r7, r8, r9)
        L69:
            if (r10 != 0) goto L6c
            r4 = 4
        L6c:
            int r5 = r0.getVisibility()
            if (r5 == r4) goto L75
            r0.setVisibility(r4)
        L75:
            return
        L76:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Unable to find View for tag: "
            java.lang.String r4 = p000.AbstractC9327Mm1.m4805l(r4, r6)
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.mounting.SurfaceMountingManager.updateLayout(int, int, int, int, int, int, int, int):void");
    }

    public void updateOverflowInset(int i, int i2, int i3, int i4, int i5) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        if (viewState.mIsRoot) {
            return;
        }
        KeyEvent.Callback callback = viewState.mView;
        if (callback == null) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Unable to find View for tag: "));
        }
        if (callback instanceof InterfaceC11884lB1) {
            ((InterfaceC11884lB1) callback).setOverflowInset(i2, i3, i4, i5);
        }
    }

    public void updatePadding(int i, int i2, int i3, int i4, int i5) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        if (viewState.mIsRoot) {
            return;
        }
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Unable to find View for tag: "));
        }
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager != null) {
            viewManager.setPadding(view, i2, i3, i4, i5);
        } else {
            throw new IllegalStateException("Unable to find ViewManager for view: " + viewState);
        }
    }

    public void updateProps(int i, ReadableMap readableMap) {
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        viewState.mCurrentProps = new C11398iC1(readableMap);
        View view = viewState.mView;
        if (view == null) {
            throw new IllegalStateException(GD0.m2526h(i, "Unable to find view for tag [", C5126m4.j.f36039e));
        }
        ViewManager viewManager = viewState.mViewManager;
        R81.m6236m(viewManager);
        viewManager.updateProperties(view, viewState.mCurrentProps);
    }

    public void updateState(int i, InterfaceC13159t02 interfaceC13159t02) {
        UiThreadUtil.assertOnUiThread();
        if (isStopped()) {
            return;
        }
        ViewState viewState = getViewState(i);
        InterfaceC13159t02 interfaceC13159t022 = viewState.mStateWrapper;
        viewState.mStateWrapper = interfaceC13159t02;
        ViewManager viewManager = viewState.mViewManager;
        if (viewManager == null) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Unable to find ViewManager for tag: "));
        }
        Object updateState = viewManager.updateState(viewState.mView, viewState.mCurrentProps, interfaceC13159t02);
        if (updateState != null) {
            viewManager.updateExtraData(viewState.mView, updateState);
        }
        if (interfaceC13159t022 != null) {
            interfaceC13159t022.destroyState();
        }
    }

    public void receiveCommand(int i, String str, ReadableArray readableArray) {
        if (isStopped()) {
            return;
        }
        ViewState nullableViewState = getNullableViewState(i);
        if (nullableViewState != null) {
            ViewManager viewManager = nullableViewState.mViewManager;
            if (viewManager != null) {
                View view = nullableViewState.mView;
                if (view != null) {
                    viewManager.receiveCommand((ViewManager) view, str, readableArray);
                    return;
                }
                throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewState view for tag "));
            }
            throw new RetryableMountingLayerException(AbstractC9327Mm1.m4805l(i, "Unable to find viewState manager for tag "));
        }
        throw new RetryableMountingLayerException(AbstractC8432xM.m35717c(i, "Unable to find viewState for tag: ", " for commandId: ", str));
    }
}
