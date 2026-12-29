package com.facebook.react.fabric;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spanned;
import android.view.View;
import android.widget.EditText;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.DevToolsReactPerfLogger;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.internal.interop.InteropUIBlockListener;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.fabric.mounting.LayoutMetricsConversions;
import com.facebook.react.fabric.mounting.MountItemDispatcher;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.fabric.mounting.mountitems.BatchMountItem;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItemFactory;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.PreparedLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C5126m4;
import com.ironsource.C5192n4;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.A50;
import p000.AB1;
import p000.AbstractC10379bz0;
import p000.AbstractC10575d92;
import p000.AbstractC11330hp2;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC13935xn2;
import p000.AbstractC1676ZI;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.AbstractChoreographerFrameCallbackC9804Vi0;
import p000.B50;
import p000.C10085a92;
import p000.C10987fk0;
import p000.C6769ib;
import p000.C9999Yy1;
import p000.ComponentCallbacks2C10185ao2;
import p000.EB1;
import p000.EnumC10372bw2;
import p000.EnumC9945Xy1;
import p000.FB1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13660w42;
import p000.InterfaceC7837on;
import p000.JA1;
import p000.LC1;
import p000.QF0;
import p000.R81;
import p000.RunnableC14149z50;
import p000.S92;
import p000.W81;
import p000.Y51;
import p000.Yn2;

@SuppressLint({"MissingNativeLoadLibrary"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class FabricUIManager implements UIManager, LifecycleEventListener, UIBlockViewResolver, InterfaceC13660w42 {
    private static final DevToolsReactPerfLogger.DevToolsReactPerfLoggerListener FABRIC_PERF_LOGGER = new B50();
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    public static final String TAG = "FabricUIManager";
    private final InterfaceC7837on mBatchEventDispatchedListener;
    private FabricUIManagerBinding mBinding;
    public DevToolsReactPerfLogger mDevToolsReactPerfLogger;
    private final DispatchUIFrameCallback mDispatchUIFrameCallback;
    private final A50 mEventDispatcher;
    private InteropUIBlockListener mInteropUIBlockListener;
    private final MountItemDispatcher mMountItemDispatcher;
    private final MountingManager.MountItemExecutor mMountItemExecutor;
    private final MountingManager mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final ComponentCallbacks2C10185ao2 mViewManagerRegistry;
    private final CopyOnWriteArrayList<UIManagerListener> mListeners = new CopyOnWriteArrayList<>();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<SynchronousEvent> mSynchronousEvents = new HashSet();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private boolean mDriveCxxNativeAnimated = ((JA1) AbstractC1676ZI.f19141f).cxxNativeAnimatedEnabled();
    private long mDispatchViewUpdatesTime = 0;
    private long mCommitStartTime = 0;
    private long mLayoutTime = 0;
    private long mFinishTransactionTime = 0;
    private long mFinishTransactionCPPTime = 0;
    private int mCurrentSynchronousCommitNumber = 10000;

    public class DispatchUIFrameCallback extends AbstractChoreographerFrameCallbackC9804Vi0 {
        private volatile boolean mIsMountingEnabled;
        private boolean mIsScheduled;
        private boolean mShouldSchedule;

        public /* synthetic */ DispatchUIFrameCallback(FabricUIManager fabricUIManager, ReactApplicationContext reactApplicationContext) {
            this((ReactContext) reactApplicationContext);
        }

        private void schedule() {
            if (this.mIsScheduled || !this.mShouldSchedule) {
                return;
            }
            this.mIsScheduled = true;
            C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
            if (c9999Yy1 == null) {
                throw new IllegalStateException("ReactChoreographer needs to be initialized.");
            }
            c9999Yy1.m8776b(EnumC9945Xy1.f18155b, this);
        }

        @Override // p000.AbstractChoreographerFrameCallbackC9804Vi0
        public void doFrameGuarded(long j) {
            this.mIsScheduled = false;
            if (!this.mIsMountingEnabled) {
                AbstractC13498v50.m35073s(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
                return;
            }
            if (FabricUIManager.this.mDestroyed) {
                AbstractC13498v50.m35073s(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
                return;
            }
            if ((FabricUIManager.this.mDriveCxxAnimations || FabricUIManager.this.mDriveCxxNativeAnimated) && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.driveCxxAnimations();
            }
            if (FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.drainPreallocateViewsQueue();
            }
            try {
                try {
                    FabricUIManager.this.mMountItemDispatcher.dispatchPreMountItems(j);
                    FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                    schedule();
                    FabricUIManager.this.mSynchronousEvents.clear();
                } catch (Exception e) {
                    AbstractC13498v50.m35063i(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", e);
                    this.mIsMountingEnabled = false;
                    throw e;
                }
            } catch (Throwable th) {
                schedule();
                throw th;
            }
        }

        public void pause() {
            C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
            if (c9999Yy1 == null) {
                throw new IllegalStateException("ReactChoreographer needs to be initialized.");
            }
            c9999Yy1.m8778d(EnumC9945Xy1.f18155b, this);
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }

        public void resume() {
            this.mShouldSchedule = true;
            schedule();
        }

        private DispatchUIFrameCallback(ReactContext reactContext) {
            super(reactContext);
            this.mIsMountingEnabled = true;
            this.mShouldSchedule = false;
            this.mIsScheduled = false;
        }
    }

    public class MountItemDispatchListener implements MountItemDispatcher.ItemDispatchListener {
        public /* synthetic */ MountItemDispatchListener(FabricUIManager fabricUIManager, int i) {
            this();
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didDispatchMountItems() {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didDispatchMountItems(FabricUIManager.this);
            }
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void didMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didMountItems(FabricUIManager.this);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            for (MountItem mountItem : list) {
                if (mountItem != null && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem.getSurfaceId()))) {
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem.getSurfaceId()));
                }
            }
            if (FabricUIManager.this.mMountNotificationScheduled || FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
                return;
            }
            FabricUIManager.this.mMountNotificationScheduled = true;
            UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new Runnable() { // from class: com.facebook.react.fabric.FabricUIManager.MountItemDispatchListener.1
                @Override // java.lang.Runnable
                public void run() {
                    FabricUIManager.this.mMountNotificationScheduled = false;
                    List list2 = FabricUIManager.this.mSurfaceIdsWithPendingMountNotification;
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification = new ArrayList();
                    FabricUIManagerBinding fabricUIManagerBinding = FabricUIManager.this.mBinding;
                    if (fabricUIManagerBinding == null || FabricUIManager.this.mDestroyed) {
                        return;
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        fabricUIManagerBinding.reportMount(((Integer) it2.next()).intValue());
                    }
                }
            });
        }

        @Override // com.facebook.react.fabric.mounting.MountItemDispatcher.ItemDispatchListener
        public void willMountItems(List<? extends MountItem> list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).willMountItems(FabricUIManager.this);
            }
        }

        private MountItemDispatchListener() {
        }
    }

    static {
        FabricSoLoader.staticInit();
    }

    public FabricUIManager(ReactApplicationContext reactApplicationContext, ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2, InterfaceC7837on interfaceC7837on) {
        MountingManager.MountItemExecutor mountItemExecutor = new MountingManager.MountItemExecutor() { // from class: com.facebook.react.fabric.FabricUIManager.1
            @Override // com.facebook.react.fabric.mounting.MountingManager.MountItemExecutor
            public void executeItems(Queue<MountItem> queue) {
                FabricUIManager.this.mMountItemDispatcher.dispatchMountItems(queue);
            }
        };
        this.mMountItemExecutor = mountItemExecutor;
        this.mDispatchUIFrameCallback = new DispatchUIFrameCallback(this, reactApplicationContext);
        this.mReactApplicationContext = reactApplicationContext;
        MountingManager mountingManager = new MountingManager(componentCallbacks2C10185ao2, mountItemExecutor);
        this.mMountingManager = mountingManager;
        this.mMountItemDispatcher = new MountItemDispatcher(mountingManager, new MountItemDispatchListener(this, 0));
        this.mEventDispatcher = new A50(reactApplicationContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = interfaceC7837on;
        reactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = componentCallbacks2C10185ao2;
        reactApplicationContext.registerComponentCallbacks(componentCallbacks2C10185ao2);
    }

    private MountItem createIntBufferBatchMountItem(int i, int[] iArr, Object[] objArr, int i2) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return MountItemFactory.createIntBufferBatchMountItem(i, iArr, objArr, i2);
    }

    private void destroyUnmountedView(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createDestroyViewMountItem(i, i2));
    }

    private InteropUIBlockListener getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            InteropUIBlockListener interopUIBlockListener = new InteropUIBlockListener();
            this.mInteropUIBlockListener = interopUIBlockListener;
            addUIManagerEventListener(interopUIBlockListener);
        }
        return this.mInteropUIBlockListener;
    }

    @SuppressLint({"NotInvokedPrivateMethod"})
    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(DevToolsReactPerfLogger.FabricCommitPoint fabricCommitPoint) {
        long commitDuration = fabricCommitPoint.getCommitDuration();
        long layoutDuration = fabricCommitPoint.getLayoutDuration();
        long diffDuration = fabricCommitPoint.getDiffDuration();
        long transactionEndDuration = fabricCommitPoint.getTransactionEndDuration();
        long batchExecutionDuration = fabricCommitPoint.getBatchExecutionDuration();
        LongStreamingStats longStreamingStats = DevToolsReactPerfLogger.streamingCommitStats;
        longStreamingStats.add(commitDuration);
        LongStreamingStats longStreamingStats2 = DevToolsReactPerfLogger.streamingLayoutStats;
        longStreamingStats2.add(layoutDuration);
        LongStreamingStats longStreamingStats3 = DevToolsReactPerfLogger.streamingDiffStats;
        longStreamingStats3.add(diffDuration);
        LongStreamingStats longStreamingStats4 = DevToolsReactPerfLogger.streamingTransactionEndStats;
        longStreamingStats4.add(transactionEndDuration);
        LongStreamingStats longStreamingStats5 = DevToolsReactPerfLogger.streamingBatchExecutionStats;
        longStreamingStats5.add(batchExecutionDuration);
        String str = TAG;
        Object[] objArr = {Long.valueOf(fabricCommitPoint.getCommitNumber()), Long.valueOf(commitDuration), Double.valueOf(longStreamingStats.getAverage()), Double.valueOf(longStreamingStats.getMedian()), Long.valueOf(longStreamingStats.getMax()), Long.valueOf(layoutDuration), Double.valueOf(longStreamingStats2.getAverage()), Double.valueOf(longStreamingStats2.getMedian()), Long.valueOf(longStreamingStats2.getMax()), Long.valueOf(diffDuration), Double.valueOf(longStreamingStats3.getAverage()), Double.valueOf(longStreamingStats3.getMedian()), Long.valueOf(longStreamingStats3.getMax()), Long.valueOf(transactionEndDuration), Double.valueOf(longStreamingStats4.getAverage()), Double.valueOf(longStreamingStats4.getMedian()), Long.valueOf(longStreamingStats4.getMax()), Long.valueOf(batchExecutionDuration), Double.valueOf(longStreamingStats5.getAverage()), Double.valueOf(longStreamingStats5.getMedian()), Long.valueOf(longStreamingStats5.getMax())};
        if (AbstractC13498v50.f58836a.m7861m(4)) {
            W81.m7858n(4, str, String.format(null, "Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", objArr));
        }
    }

    private NativeArray measureLines(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2) {
        NativeModule m10469a = this.mViewManagerRegistry.m10469a("RCTText");
        ReactApplicationContext reactApplicationContext = this.mReactApplicationContext;
        float m34703X = AbstractC13263th0.m34703X(f);
        float m34703X2 = AbstractC13263th0.m34703X(f2);
        LC1 lc1 = m10469a instanceof LC1 ? (LC1) m10469a : null;
        C6769ib c6769ib = AbstractC10575d92.f43181a;
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        AbstractC10379bz0.m10865q(readableMapBuffer, "attributedString");
        AbstractC10379bz0.m10865q(readableMapBuffer2, "paragraphAttributes");
        EnumC10372bw2 enumC10372bw2 = EnumC10372bw2.f22165b;
        Layout m28777f = AbstractC10575d92.m28777f(reactApplicationContext, readableMapBuffer, readableMapBuffer2, m34703X, enumC10372bw2, m34703X2, enumC10372bw2, lc1);
        CharSequence text = m28777f.getText();
        AbstractC10379bz0.m10864p(text, "getText(...)");
        return (NativeArray) QF0.m5994z(text, m28777f, reactApplicationContext);
    }

    private void preallocateView(int i, int i2, String str, Object obj, Object obj2, boolean z) {
        this.mMountItemDispatcher.addPreAllocateMountItem(MountItemFactory.createPreAllocateViewMountItem(i, i2, str, (ReadableMap) obj, (InterfaceC13159t02) obj2, z));
    }

    private void scheduleMountItem(MountItem mountItem, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, int i2) {
        long j8;
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean z2 = mountItem instanceof BatchMountItem;
        if (z2) {
            j8 = uptimeMillis;
            BatchMountItem batchMountItem = (BatchMountItem) mountItem;
            R81.m6237n(batchMountItem, "BatchMountItem is null");
            z = !batchMountItem.isBatchEmpty();
        } else {
            j8 = uptimeMillis;
            z = mountItem != null;
        }
        Iterator<UIManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().didScheduleMountItems(this);
            z = z;
        }
        boolean z3 = z;
        if (z2) {
            this.mCommitStartTime = j;
            this.mLayoutTime = j5 - j4;
            this.mFinishTransactionCPPTime = j7 - j6;
            this.mFinishTransactionTime = j8 - j6;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (z3) {
            R81.m6237n(mountItem, "MountItem is null");
            this.mMountItemDispatcher.addMountItem(mountItem);
            GuardedRunnable guardedRunnable = new GuardedRunnable(this.mReactApplicationContext) { // from class: com.facebook.react.fabric.FabricUIManager.3
                @Override // com.facebook.react.bridge.GuardedRunnable
                public void runGuarded() {
                    FabricUIManager.this.mMountItemDispatcher.tryDispatchMountItems();
                }
            };
            if (UiThreadUtil.isOnUiThread()) {
                guardedRunnable.run();
            }
        }
        if (z2) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, i, j);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, i, j6);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, i, j7);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, i, j2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, i, j3);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, i, j4);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, i, j5);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, i, j5, i2);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T t, WritableMap writableMap) {
        String str = TAG;
        ReactSoftExceptionLogger.logSoftException(str, new IllegalViewOperationException("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        EB1 eb1 = (EB1) ((AB1) t);
        int rootViewTag = eb1.getRootViewTag();
        this.mMountingManager.startSurface(rootViewTag, new S92(this.mReactApplicationContext, t.getContext(), eb1.getSurfaceID(), rootViewTag), t);
        String jSModuleName = eb1.getJSModuleName();
        if (AbstractC1676ZI.m8940s()) {
            AbstractC13498v50.m35058d(str, "Starting surface for module: %s and reactTag: %d", jSModuleName, Integer.valueOf(rootViewTag));
        }
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurface(rootViewTag, jSModuleName, (NativeMap) writableMap);
        return rootViewTag;
    }

    public void addUIBlock(UIBlock uIBlock) {
        if (AbstractC1676ZI.m8921U()) {
            getInteropUIBlockListener().addUIBlock(uIBlock);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.add(uIManagerListener);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandlerBinding, View view) {
        this.mMountingManager.attachRootView(surfaceHandlerBinding.getSurfaceId(), view, new S92(this.mReactApplicationContext, view.getContext(), surfaceHandlerBinding.getModuleName(), surfaceHandlerBinding.getSurfaceId()));
        surfaceHandlerBinding.setMountable(true);
    }

    public void clearJSResponder() {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.5
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                mountingManager.clearJSResponder();
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return -1;
            }

            public String toString() {
                return "CLEAR_JS_RESPONDER";
            }
        });
    }

    public DispatchCommandMountItem createDispatchCommandMountItemForInterop(int i, int i2, String str, ReadableArray readableArray) {
        try {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, Integer.parseInt(str), readableArray);
        } catch (NumberFormatException unused) {
            return MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray);
        }
    }

    public void dispatchCommand(int i, int i2, String str, ReadableArray readableArray) {
        if (AbstractC1676ZI.m8921U()) {
            this.mMountItemDispatcher.addViewCommandMountItem(createDispatchCommandMountItemForInterop(i, i2, str, readableArray));
        } else {
            this.mMountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, str, readableArray));
        }
    }

    public void experimental_prefetchResource(String str, int i, int i2, ReadableMapBuffer readableMapBuffer) {
        this.mMountingManager.experimental_prefetchResource(this.mReactApplicationContext, str, i, i2, readableMapBuffer);
    }

    public Integer findNextFocusableElement(int i, int i2, int i3) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return null;
        }
        int i4 = 1;
        if (i3 == 1) {
            i4 = 5;
        } else if (i3 == 2) {
            i4 = 4;
        } else if (i3 == 17) {
            i4 = 3;
        } else if (i3 != 33) {
            if (i3 == 66) {
                i4 = 2;
            } else {
                if (i3 != 130) {
                    return null;
                }
                i4 = 0;
            }
        }
        int findNextFocusableElement = fabricUIManagerBinding.findNextFocusableElement(i, i2, i4);
        if (findNextFocusableElement == -1) {
            return null;
        }
        return Integer.valueOf(findNextFocusableElement);
    }

    public int getColor(int i, String[] strArr) {
        S92 context = this.mMountingManager.getSurfaceManagerEnforced(i, "getColor").getContext();
        if (context == null) {
            return 0;
        }
        for (String str : strArr) {
            Integer resolveResourcePath = ColorPropConverter.resolveResourcePath(context, str);
            if (resolveResourcePath != null) {
                return resolveResourcePath.intValue();
            }
        }
        return 0;
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap hashMap = new HashMap();
        hashMap.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        hashMap.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        hashMap.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        hashMap.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.getRunStartTime()));
        hashMap.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.getBatchedExecutionTime()));
        hashMap.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        hashMap.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return hashMap;
    }

    public int[] getRelativeAncestorList(int i, int i2) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            return fabricUIManagerBinding.getRelativeAncestorList(i, i2);
        }
        return null;
    }

    public boolean getThemeData(int i, float[] fArr) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        S92 context = surfaceManager != null ? surfaceManager.getContext() : null;
        if (context == null) {
            AbstractC13498v50.m35075u(TAG, "Couldn't get context for surfaceId %d in getThemeData", Integer.valueOf(i));
            return false;
        }
        EditText editText = new EditText(context);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        float[] fArr2 = {AbstractC13263th0.m34702W(editText.getPaddingStart()), AbstractC13263th0.m34702W(editText.getPaddingEnd()), AbstractC13263th0.m34702W(editText.getPaddingTop()), AbstractC13263th0.m34702W(editText.getPaddingBottom())};
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        fArr[2] = fArr2[2];
        fArr[3] = fArr2[3];
        return true;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        A50 a50 = this.mEventDispatcher;
        InterfaceC7837on interfaceC7837on = this.mBatchEventDispatchedListener;
        a50.getClass();
        AbstractC10379bz0.m10865q(interfaceC7837on, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        a50.f54d.add(interfaceC7837on);
        if (AbstractC1676ZI.m8940s()) {
            DevToolsReactPerfLogger devToolsReactPerfLogger = new DevToolsReactPerfLogger();
            this.mDevToolsReactPerfLogger = devToolsReactPerfLogger;
            devToolsReactPerfLogger.addDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (AbstractC1676ZI.m8921U()) {
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, new InteropEventEmitter(this.mReactApplicationContext));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        String str = TAG;
        AbstractC13498v50.m35065k(str, "FabricUIManager.invalidate");
        DevToolsReactPerfLogger devToolsReactPerfLogger = this.mDevToolsReactPerfLogger;
        if (devToolsReactPerfLogger != null) {
            devToolsReactPerfLogger.removeDevToolsReactPerfLoggerListener(FABRIC_PERF_LOGGER);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        A50 a50 = this.mEventDispatcher;
        InterfaceC7837on interfaceC7837on = this.mBatchEventDispatchedListener;
        a50.getClass();
        AbstractC10379bz0.m10865q(interfaceC7837on, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        a50.f54d.remove(interfaceC7837on);
        A50 a502 = this.mEventDispatcher;
        a502.f52b.registerFabricEventEmitter(null);
        UiThreadUtil.runOnUiThread(new RunnableC14149z50(a502, 0));
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        this.mViewManagerRegistry.m10471c();
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.unregister();
        }
        this.mBinding = null;
        Yn2.m8679a();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.markActiveTouchForTag(i2);
        }
    }

    public long measure(int i, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, float f2, float f3, float f4) {
        ReactContext reactContext;
        if (i > 0) {
            SurfaceMountingManager surfaceManagerEnforced = this.mMountingManager.getSurfaceManagerEnforced(i, "measure");
            if (surfaceManagerEnforced.isStopped()) {
                return 0L;
            }
            reactContext = surfaceManagerEnforced.getContext();
            R81.m6237n(reactContext, "Context in SurfaceMountingManager is null. surfaceId: " + i);
        } else {
            reactContext = this.mReactApplicationContext;
        }
        return this.mMountingManager.measure(reactContext, str, readableMap, readableMap2, readableMap3, LayoutMetricsConversions.getYogaSize(f, f2), LayoutMetricsConversions.getYogaMeasureMode(f, f2), LayoutMetricsConversions.getYogaSize(f3, f4), LayoutMetricsConversions.getYogaMeasureMode(f3, f4), null);
    }

    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float f, float f2, float f3, float f4) {
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        EnumC10372bw2 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        EnumC10372bw2 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        C6769ib c6769ib = AbstractC10575d92.f43181a;
        AbstractC10379bz0.m10865q(preparedLayout, "preparedLayout");
        AbstractC10379bz0.m10865q(yogaMeasureMode, "widthYogaMeasureMode");
        AbstractC10379bz0.m10865q(yogaMeasureMode2, "heightYogaMeasureMode");
        Layout layout = preparedLayout.f26852a;
        CharSequence text = layout.getText();
        AbstractC10379bz0.m10863o(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int m28774c = AbstractC10575d92.m28774c(layout, preparedLayout.f26853b);
        if (yogaMeasureMode != EnumC10372bw2.f22165b) {
            yogaSize = layout.getWidth();
        }
        float f5 = yogaSize;
        float m28773b = AbstractC10575d92.m28773b(layout, yogaSize2, yogaMeasureMode2, m28774c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(f5)));
        arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(m28773b)));
        C10085a92 c10085a92 = new C10085a92();
        int i = 0;
        while (i < spanned.length()) {
            i = AbstractC10575d92.m28783l(layout, spanned, f5, m28774c, i, preparedLayout.f26854c, c10085a92);
            if (c10085a92.f19860a) {
                arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(c10085a92.f19861b)));
                arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(c10085a92.f19862c)));
                arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(c10085a92.f19863d)));
                arrayList.add(Float.valueOf(AbstractC13263th0.m34702W(c10085a92.f19864e)));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            AbstractC10379bz0.m10864p(obj, "get(...)");
            fArr[i2] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public long measureText(int i, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, float f2, float f3, float f4, float[] fArr) {
        Context context;
        if (i > 0) {
            SurfaceMountingManager surfaceManagerEnforced = this.mMountingManager.getSurfaceManagerEnforced(i, "measureText");
            if (surfaceManagerEnforced.isStopped()) {
                return 0L;
            }
            context = surfaceManagerEnforced.getContext();
            R81.m6237n(context, "Context in SurfaceMountingManager is null. surfaceId: " + i);
        } else {
            context = this.mReactApplicationContext;
        }
        Context context2 = context;
        NativeModule m10469a = this.mViewManagerRegistry.m10469a("RCTText");
        float yogaSize = LayoutMetricsConversions.getYogaSize(f, f2);
        EnumC10372bw2 yogaMeasureMode = LayoutMetricsConversions.getYogaMeasureMode(f, f2);
        float yogaSize2 = LayoutMetricsConversions.getYogaSize(f3, f4);
        EnumC10372bw2 yogaMeasureMode2 = LayoutMetricsConversions.getYogaMeasureMode(f3, f4);
        LC1 lc1 = m10469a instanceof LC1 ? (LC1) m10469a : null;
        C6769ib c6769ib = AbstractC10575d92.f43181a;
        AbstractC10379bz0.m10865q(context2, "context");
        AbstractC10379bz0.m10865q(readableMapBuffer, "attributedString");
        AbstractC10379bz0.m10865q(readableMapBuffer2, "paragraphAttributes");
        AbstractC10379bz0.m10865q(yogaMeasureMode, "widthYogaMeasureMode");
        AbstractC10379bz0.m10865q(yogaMeasureMode2, "heightYogaMeasureMode");
        Layout m28777f = AbstractC10575d92.m28777f(context2, readableMapBuffer, readableMapBuffer2, yogaSize, yogaMeasureMode, yogaSize2, yogaMeasureMode2, lc1);
        int i2 = 0;
        int i3 = readableMapBuffer2.mo1215h(0) ? readableMapBuffer2.getInt(0) : -1;
        CharSequence text = m28777f.getText();
        AbstractC10379bz0.m10863o(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int m28774c = AbstractC10575d92.m28774c(m28777f, i3);
        if (yogaMeasureMode != EnumC10372bw2.f22165b) {
            yogaSize = m28777f.getWidth();
        }
        float m28773b = AbstractC10575d92.m28773b(m28777f, yogaSize2, yogaMeasureMode2, m28774c);
        if (fArr != null) {
            C10085a92 c10085a92 = new C10085a92();
            int i4 = 0;
            while (i2 < spanned.length()) {
                i2 = AbstractC10575d92.m28783l(m28777f, spanned, yogaSize, m28774c, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c10085a92);
                if (c10085a92.f19860a) {
                    fArr[i4] = AbstractC13263th0.m34702W(c10085a92.f19861b);
                    fArr[i4 + 1] = AbstractC13263th0.m34702W(c10085a92.f19862c);
                    i4 += 2;
                }
            }
        }
        return AbstractC11330hp2.m30129b(AbstractC13263th0.m34702W(yogaSize), AbstractC13263th0.m34702W(m28773b));
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mDispatchUIFrameCallback.pause();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mDispatchUIFrameCallback.resume();
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.m82b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a5, code lost:
    
        if (r9.equals("auto") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ae, code lost:
    
        if (r9.equals("top") == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.react.views.text.PreparedLayout prepareTextLayout(int r11, com.facebook.react.common.mapbuffer.ReadableMapBuffer r12, com.facebook.react.common.mapbuffer.ReadableMapBuffer r13, float r14, float r15, float r16, float r17) {
        /*
            r10 = this;
            com.facebook.react.fabric.mounting.MountingManager r0 = r10.mMountingManager
            java.lang.String r1 = "prepareTextLayout"
            com.facebook.react.fabric.mounting.SurfaceMountingManager r11 = r0.getSurfaceManagerEnforced(r11, r1)
            ao2 r0 = r10.mViewManagerRegistry
            java.lang.String r1 = "RCTText"
            com.facebook.react.uimanager.ViewManager r0 = r0.m10469a(r1)
            S92 r11 = r11.getContext()
            r11.getClass()
            float r5 = com.facebook.react.fabric.mounting.LayoutMetricsConversions.getYogaSize(r14, r15)
            bw2 r6 = com.facebook.react.fabric.mounting.LayoutMetricsConversions.getYogaMeasureMode(r14, r15)
            float r7 = com.facebook.react.fabric.mounting.LayoutMetricsConversions.getYogaSize(r16, r17)
            bw2 r8 = com.facebook.react.fabric.mounting.LayoutMetricsConversions.getYogaMeasureMode(r16, r17)
            boolean r1 = r0 instanceof p000.LC1
            r9 = 0
            if (r1 == 0) goto L2f
            LC1 r0 = (p000.LC1) r0
            goto L30
        L2f:
            r0 = r9
        L30:
            ib r1 = p000.AbstractC10575d92.f43181a
            java.lang.String r1 = "attributedString"
            p000.AbstractC10379bz0.m10865q(r12, r1)
            java.lang.String r1 = "paragraphAttributes"
            p000.AbstractC10379bz0.m10865q(r13, r1)
            java.lang.String r1 = "widthYogaMeasureMode"
            p000.AbstractC10379bz0.m10865q(r6, r1)
            java.lang.String r1 = "heightYogaMeasureMode"
            p000.AbstractC10379bz0.m10865q(r8, r1)
            android.text.Spannable r1 = p000.AbstractC10575d92.m28778g(r11, r12, r0)
            r0 = 4
            AV0 r2 = p000.AV0.f243e
            int r0 = r12.m16167d(r0, r2)
            com.facebook.react.common.mapbuffer.ReadableMapBuffer r0 = r12.m16168f(r0)
            T62 r0 = p000.T62.m6933a(r0)
            android.text.TextPaint r2 = new android.text.TextPaint
            r3 = 1
            r2.<init>(r3)
            p000.AbstractC10575d92.m28784m(r2, r0, r11)
            r3 = r12
            r4 = r13
            android.text.Layout r11 = p000.AbstractC10575d92.m28776e(r1, r2, r3, r4, r5, r6, r7, r8)
            r12 = 0
            boolean r0 = r13.mo1215h(r12)
            if (r0 == 0) goto L74
            int r12 = r13.getInt(r12)
            goto L75
        L74:
            r12 = -1
        L75:
            r0 = 8
            boolean r1 = r13.mo1215h(r0)
            if (r1 == 0) goto L81
            java.lang.String r9 = r13.getString(r0)
        L81:
            r13 = 0
            if (r9 != 0) goto L85
            goto Ld6
        L85:
            int r0 = r11.getHeight()
            int r1 = p000.AbstractC10575d92.m28774c(r11, r12)
            float r1 = p000.AbstractC10575d92.m28773b(r11, r7, r8, r1)
            float r0 = (float) r0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L97
            goto Ld6
        L97:
            int r2 = r9.hashCode()
            switch(r2) {
                case -1383228885: goto Lc0;
                case -1364013995: goto Lb1;
                case 115029: goto La8;
                case 3005871: goto L9f;
                default: goto L9e;
            }
        L9e:
            goto Lc8
        L9f:
            java.lang.String r0 = "auto"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto Ld6
            goto Lc8
        La8:
            java.lang.String r0 = "top"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto Ld6
            goto Lc8
        Lb1:
            java.lang.String r2 = "center"
            boolean r2 = r9.equals(r2)
            if (r2 != 0) goto Lba
            goto Lc8
        Lba:
            float r1 = r1 - r0
            r13 = 1073741824(0x40000000, float:2.0)
            float r13 = r1 / r13
            goto Ld6
        Lc0:
            java.lang.String r2 = "bottom"
            boolean r2 = r9.equals(r2)
            if (r2 != 0) goto Ld4
        Lc8:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r0 = r0.concat(r9)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r0)
            goto Ld6
        Ld4:
            float r13 = r1 - r0
        Ld6:
            com.facebook.react.views.text.PreparedLayout r0 = new com.facebook.react.views.text.PreparedLayout
            r0.<init>(r11, r12, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.fabric.FabricUIManager.prepareTextLayout(int, com.facebook.react.common.mapbuffer.ReadableMapBuffer, com.facebook.react.common.mapbuffer.ReadableMapBuffer, float, float, float, float):com.facebook.react.views.text.PreparedLayout");
    }

    public void prependUIBlock(UIBlock uIBlock) {
        if (AbstractC1676ZI.m8921U()) {
            getInteropUIBlockListener().prependUIBlock(uIBlock);
        }
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i, String str, WritableMap writableMap) {
        receiveEvent(-1, i, str, false, writableMap, 2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith("top")) {
            return str;
        }
        return "on" + str.substring(3);
    }

    @Override // com.facebook.react.bridge.UIManager, com.facebook.react.fabric.interop.UIBlockViewResolver
    public View resolveView(int i) {
        UiThreadUtil.assertOnUiThread();
        SurfaceMountingManager surfaceManagerForView = this.mMountingManager.getSurfaceManagerForView(i);
        if (surfaceManagerForView == null) {
            return null;
        }
        return surfaceManagerForView.getView(i);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int i, int i2) {
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(-1, i, i2));
    }

    public void sendAccessibilityEventFromJS(int i, int i2, String str) {
        int i3;
        if ("focus".equals(str)) {
            i3 = 8;
        } else if ("windowStateChange".equals(str)) {
            i3 = 32;
        } else if (C5192n4.f36676d.equals(str)) {
            i3 = 1;
        } else {
            if (!"viewHoverEnter".equals(str)) {
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("sendAccessibilityEventFromJS: invalid eventType ", str));
            }
            i3 = 128;
        }
        this.mMountItemDispatcher.addMountItem(MountItemFactory.createSendAccessibilityEventMountItem(i, i2, i3));
    }

    public void setBinding(FabricUIManagerBinding fabricUIManagerBinding) {
        this.mBinding = fabricUIManagerBinding;
    }

    public void setJSResponder(final int i, final int i2, final int i3, final boolean z) {
        this.mMountItemDispatcher.addMountItem(new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.4
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(i);
                if (surfaceManager != null) {
                    surfaceManager.setJSResponder(i2, i3, z);
                    return;
                }
                AbstractC13498v50.m35062h(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + i + C5126m4.j.f36039e);
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return i;
            }

            @SuppressLint({"DefaultLocale"})
            public String toString() {
                return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(i2), Integer.valueOf(i));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t, String str, WritableMap writableMap, int i, int i2) {
        int rootViewTag = ((EB1) ((AB1) t)).getRootViewTag();
        Context context = t.getContext();
        S92 s92 = new S92(this.mReactApplicationContext, context, str, rootViewTag);
        if (AbstractC1676ZI.m8940s()) {
            AbstractC13498v50.m35058d(TAG, "Starting surface for module: %s and reactTag: %d", str, Integer.valueOf(rootViewTag));
        }
        this.mMountingManager.startSurface(rootViewTag, s92, t);
        Point m29540N = UiThreadUtil.isOnUiThread() ? C10987fk0.m29540N(t) : new Point(0, 0);
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithConstraints(rootViewTag, str, (NativeMap) writableMap, LayoutMetricsConversions.getMinSize(i), LayoutMetricsConversions.getMaxSize(i), LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), m29540N.x, m29540N.y, Y51.m8403J(context), Y51.m8431p(context));
        return rootViewTag;
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandlerBinding) {
        if (!surfaceHandlerBinding.isRunning()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.stopSurface(surfaceHandlerBinding.getSurfaceId());
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandlerBinding);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i, int i2) {
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager != null) {
            surfaceManager.sweepActiveTouchForTag(i2);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(final int i, final ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        int i2 = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = i2 + 1;
        MountItem mountItem = new MountItem() { // from class: com.facebook.react.fabric.FabricUIManager.2
            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public void execute(MountingManager mountingManager) {
                try {
                    mountingManager.updateProps(i, readableMap);
                } catch (Exception unused) {
                }
            }

            @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
            public int getSurfaceId() {
                return -1;
            }

            public String toString() {
                return String.format("SYNC UPDATE PROPS [%d]: %s", Integer.valueOf(i), FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
            }
        };
        if (!this.mMountingManager.getViewExists(i)) {
            this.mMountItemDispatcher.addMountItem(mountItem);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, i2);
        if (AbstractC1676ZI.m8940s()) {
            AbstractC13498v50.m35058d(TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", Integer.valueOf(i), IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
        }
        mountItem.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, i2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i, int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        if (AbstractC1676ZI.m8940s()) {
            AbstractC13498v50.m35055a(Integer.valueOf(i), TAG, "Updating Root Layout Specs for [%d]");
        }
        SurfaceMountingManager surfaceManager = this.mMountingManager.getSurfaceManager(i);
        if (surfaceManager == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalViewOperationException(AbstractC9327Mm1.m4805l(i, "Cannot updateRootLayoutSpecs on surfaceId that does not exist: ")));
            return;
        }
        S92 context = surfaceManager.getContext();
        if (context != null) {
            boolean m8403J = Y51.m8403J(context);
            z2 = Y51.m8431p(context);
            z = m8403J;
        } else {
            z = false;
            z2 = false;
        }
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.setConstraints(i, LayoutMetricsConversions.getMinSize(i2), LayoutMetricsConversions.getMaxSize(i2), LayoutMetricsConversions.getMinSize(i3), LayoutMetricsConversions.getMaxSize(i3), i4, i5, z, z2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i, int i2, String str, WritableMap writableMap) {
        receiveEvent(i, i2, str, false, writableMap, 2);
    }

    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3) {
        receiveEvent(i, i2, str, z, writableMap, i3, false);
    }

    @Override // p000.InterfaceC13660w42
    public void receiveEvent(int i, int i2, String str, boolean z, WritableMap writableMap, int i3, boolean z2) {
        if (this.mDestroyed) {
            AbstractC13498v50.m35062h(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        EventEmitterWrapper eventEmitter = this.mMountingManager.getEventEmitter(i, i2);
        if (eventEmitter == null) {
            if (this.mMountingManager.getViewExists(i2)) {
                this.mMountingManager.enqueuePendingEvent(i, i2, str, z, writableMap, i3);
                return;
            }
            AbstractC13498v50.m35065k(TAG, "Unable to invoke event: " + str + " for reactTag: " + i2);
            return;
        }
        if (z2) {
            UiThreadUtil.assertOnUiThread();
            if (this.mSynchronousEvents.add(new SynchronousEvent(i, i2, str))) {
                eventEmitter.dispatchEventSynchronously(str, writableMap);
                return;
            }
            return;
        }
        if (z) {
            eventEmitter.dispatchUnique(str, writableMap);
        } else {
            eventEmitter.dispatch(str, writableMap, i3);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i) {
        this.mMountingManager.stopSurface(i);
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurface(i);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, int i2, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i, String str, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Deprecated
    public void dispatchCommand(int i, int i2, int i3, ReadableArray readableArray) {
        this.mMountItemDispatcher.addViewCommandMountItem(MountItemFactory.createDispatchCommandMountItem(i, i2, i3, readableArray));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startSurface(SurfaceHandlerBinding surfaceHandlerBinding, Context context, View view) {
        int m2159i0;
        if (view instanceof AB1) {
            m2159i0 = ((EB1) ((AB1) view)).getRootViewTag();
        } else {
            m2159i0 = FB1.m2159i0();
        }
        this.mMountingManager.startSurface(m2159i0, new S92(this.mReactApplicationContext, context, surfaceHandlerBinding.getModuleName(), m2159i0), view);
        R81.m6237n(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithSurfaceHandler(m2159i0, surfaceHandlerBinding, view != 0);
    }
}
