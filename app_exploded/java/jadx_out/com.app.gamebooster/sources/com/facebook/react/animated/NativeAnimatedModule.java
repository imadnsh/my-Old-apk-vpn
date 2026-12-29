package com.facebook.react.animated;

import com.facebook.fbreact.specs.NativeAnimatedModuleSpec;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerModule;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.A41;
import p000.AbstractC0239Dc;
import p000.AbstractC10351bp2;
import p000.AbstractC10379bz0;
import p000.B41;
import p000.Bh2;
import p000.C11599jV0;
import p000.C13659w41;
import p000.C14147z41;
import p000.C41;
import p000.C8364wN;
import p000.C9999Yy1;
import p000.D41;
import p000.E41;
import p000.EnumC13985y41;
import p000.EnumC9945Xy1;
import p000.F41;
import p000.G41;
import p000.H41;
import p000.I41;
import p000.InterfaceC13840xA1;
import p000.J41;
import p000.K41;
import p000.L41;
import p000.LV1;
import p000.N61;
import p000.Ti2;

@InterfaceC13840xA1(name = "NativeAnimatedModule")
@Metadata(m32049d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\b\f*\u0001v\b\u0007\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0005\u007fR_\u0080\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010$J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010$J/\u00102\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\u001e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b4\u0010$J\u001f\u00107\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b7\u0010)J\u001f\u00108\u001a\u00020\n2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020\u001cH\u0016¢\u0006\u0004\b8\u0010)J\u001f\u0010:\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0016¢\u0006\u0004\b:\u0010)J\u001f\u0010;\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0016¢\u0006\u0004\b;\u0010)J\u0017\u0010<\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b<\u0010$J'\u0010@\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u001eH\u0016¢\u0006\u0004\b@\u0010AJ'\u0010C\u001a\u00020\n2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020=2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\n2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u001cH\u0016¢\u0006\u0004\bH\u0010$J\u001f\u0010K\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u000200H\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\u000eJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u001b\u0010T\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bT\u0010UJ\u001b\u0010V\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bV\u0010UJ\u001b\u0010W\u001a\u00020\n2\n\u0010S\u001a\u00060RR\u00020\u0000H\u0002¢\u0006\u0004\bW\u0010UJ\u000f\u0010X\u001a\u00020\nH\u0002¢\u0006\u0004\bX\u0010\u000eJ\u000f\u0010Y\u001a\u00020\nH\u0002¢\u0006\u0004\bY\u0010\u000eJ\u0017\u0010Z\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bZ\u0010\fJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b[\u0010\fR\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u00060_R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u00060_R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR\u001c\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010k\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u0016\u0010n\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010iR\u0016\u0010o\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010iR\u001c\u0010p\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bp\u0010q\u0012\u0004\br\u0010\u000eR\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010qR\u0016\u0010u\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010iR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR(\u0010y\u001a\u0004\u0018\u00010d2\b\u0010y\u001a\u0004\u0018\u00010d8F@GX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}¨\u0006\u0081\u0001"}, m32050d2 = {"Lcom/facebook/react/animated/NativeAnimatedModule;", "Lcom/facebook/fbreact/specs/NativeAnimatedModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/UIManagerListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "viewTag", "LTi2;", "userDrivenScrollEnded", "(I)V", "initialize", "()V", "onHostResume", "Lcom/facebook/react/bridge/UIManager;", "uiManager", "didScheduleMountItems", "(Lcom/facebook/react/bridge/UIManager;)V", "willMountItems", "didMountItems", "didDispatchMountItems", "willDispatchViewUpdates", "onHostPause", "onHostDestroy", "startOperationBatch", "finishOperationBatch", "", "tagDouble", "Lcom/facebook/react/bridge/ReadableMap;", "config", "createAnimatedNode", "(DLcom/facebook/react/bridge/ReadableMap;)V", "updateAnimatedNodeConfig", "startListeningToAnimatedNodeValue", "(D)V", "stopListeningToAnimatedNodeValue", "dropAnimatedNode", "value", "setAnimatedNodeValue", "(DD)V", "setAnimatedNodeOffset", "flattenAnimatedNodeOffset", "extractAnimatedNodeOffset", "animationIdDouble", "animatedNodeTagDouble", "animationConfig", "Lcom/facebook/react/bridge/Callback;", "endCallback", "startAnimatingNode", "(DDLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V", "stopAnimation", "parentNodeTagDouble", "childNodeTagDouble", "connectAnimatedNodes", "disconnectAnimatedNodes", "viewTagDouble", "connectAnimatedNodeToView", "disconnectAnimatedNodeFromView", "restoreDefaultValues", "", C5126m4.i.f35978m0, "eventMapping", "addAnimatedEventToView", "(DLjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "animatedValueTagDouble", "removeAnimatedEventFromView", "(DLjava/lang/String;D)V", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "animatedValueNodeTagDouble", "callback", "getValue", "(DLcom/facebook/react/bridge/Callback;)V", "invalidate", "Lcom/facebook/react/bridge/ReadableArray;", "opsAndArgs", "queueAndExecuteBatchedOperations", "(Lcom/facebook/react/bridge/ReadableArray;)V", "LB41;", "operation", "addOperation", "(LB41;)V", "addUnbatchedOperation", "addPreOperation", "clearFrameCallback", "enqueueFrameCallback", "initializeLifecycleEventListenersForViewTag", "decrementInFlightAnimationsForViewTag", "LYy1;", "reactChoreographer", "LYy1;", "LA41;", "operations", "LA41;", "preOperations", "Ljava/util/concurrent/atomic/AtomicReference;", "LL41;", "nodesManagerRef", "Ljava/util/concurrent/atomic/AtomicReference;", "", "batchingControlledByJS", "Z", "", "currentFrameNumber", "J", "currentBatchNumber", "initializedForFabric", "initializedForNonFabric", "uiManagerType", "I", "getUiManagerType$annotations", "numFabricAnimations", "numNonFabricAnimations", "enqueuedAnimationOnFrame", "D41", "animatedFrameCallback", "LD41;", "nodesManager", "getNodesManager", "()LL41;", "setNodesManager", "(LL41;)V", "Companion", "y41", "z41", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeAnimatedModule extends NativeAnimatedModuleSpec implements LifecycleEventListener, UIManagerListener {
    public static final boolean ANIMATED_MODULE_DEBUG = false;
    public static final C14147z41 Companion = new C14147z41();
    public static final String NAME = "NativeAnimatedModule";
    private final D41 animatedFrameCallback;
    private boolean batchingControlledByJS;
    private volatile long currentBatchNumber;
    private volatile long currentFrameNumber;
    private boolean enqueuedAnimationOnFrame;
    private boolean initializedForFabric;
    private boolean initializedForNonFabric;
    private final AtomicReference<L41> nodesManagerRef;
    private int numFabricAnimations;
    private int numNonFabricAnimations;
    private final A41 operations;
    private final A41 preOperations;
    private final C9999Yy1 reactChoreographer;
    private int uiManagerType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAnimatedModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        this.reactChoreographer = c9999Yy1;
        this.operations = new A41();
        this.preOperations = new A41();
        this.nodesManagerRef = new AtomicReference<>();
        this.uiManagerType = 1;
        this.animatedFrameCallback = new D41(reactApplicationContext, this);
    }

    private final void addOperation(B41 operation) {
        operation.f806a = this.currentBatchNumber;
        this.operations.f45a.add(operation);
    }

    private final void addPreOperation(B41 operation) {
        operation.f806a = this.currentBatchNumber;
        this.preOperations.f45a.add(operation);
    }

    private final void addUnbatchedOperation(B41 operation) {
        operation.f806a = -1L;
        this.operations.f45a.add(operation);
    }

    private final void clearFrameCallback() {
        this.reactChoreographer.m8778d(EnumC9945Xy1.f18156c, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decrementInFlightAnimationsForViewTag(int viewTag) {
        if (AbstractC10351bp2.m10729a(viewTag) == 2) {
            this.numFabricAnimations--;
        } else {
            this.numNonFabricAnimations--;
        }
        int i = this.numNonFabricAnimations;
        if (i == 0 && this.numFabricAnimations > 0 && this.uiManagerType != 2) {
            this.uiManagerType = 2;
        } else {
            if (this.numFabricAnimations != 0 || i <= 0 || this.uiManagerType == 1) {
                return;
            }
            this.uiManagerType = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueueFrameCallback() {
        if (this.enqueuedAnimationOnFrame) {
            return;
        }
        this.reactChoreographer.m8776b(EnumC9945Xy1.f18156c, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = true;
    }

    private static /* synthetic */ void getUiManagerType$annotations() {
    }

    private final void initializeLifecycleEventListenersForViewTag(int viewTag) {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        UIManager m4352H;
        UIManager m4352H2;
        int m10729a = AbstractC10351bp2.m10729a(viewTag);
        this.uiManagerType = m10729a;
        if (m10729a == 2) {
            this.numFabricAnimations++;
        } else {
            this.numNonFabricAnimations++;
        }
        L41 nodesManager = getNodesManager();
        if (nodesManager != null) {
            int i = this.uiManagerType;
            if (!(i == 2 ? nodesManager.f8418h : nodesManager.f8419i) && (m4352H2 = LV1.m4352H(nodesManager.f8411a, i, true)) != null) {
                m4352H2.getEventDispatcher().mo86n(nodesManager);
                if (i == 2) {
                    nodesManager.f8418h = true;
                } else {
                    nodesManager.f8419i = true;
                }
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedModule", new RuntimeException("initializeLifecycleEventListenersForViewTag could not get NativeAnimatedNodesManager"));
        }
        if ((this.uiManagerType == 2 ? this.initializedForFabric : this.initializedForNonFabric) || (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) == null || (m4352H = LV1.m4352H(reactApplicationContextIfActiveOrWarn, this.uiManagerType, true)) == null) {
            return;
        }
        m4352H.addUIManagerEventListener(this);
        if (this.uiManagerType == 2) {
            this.initializedForFabric = true;
        } else {
            this.initializedForNonFabric = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startListeningToAnimatedNodeValue$lambda$6(NativeAnimatedModule nativeAnimatedModule, int i, double d, double d2) {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("tag", i);
        readableMapBuilder.put("value", d);
        readableMapBuilder.put("offset", d2);
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", createMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 userDrivenScrollEnded$lambda$2$lambda$1(Set set, ReadableArrayBuilder readableArrayBuilder) {
        AbstractC10379bz0.m10865q(readableArrayBuilder, "$this$putArray");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            readableArrayBuilder.add(((Number) it.next()).intValue());
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void willDispatchViewUpdates$lambda$3(NativeAnimatedModule nativeAnimatedModule, long j, N61 n61) {
        AbstractC10379bz0.m10865q(n61, "it");
        nativeAnimatedModule.preOperations.m78a(j, nativeAnimatedModule.getNodesManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void willDispatchViewUpdates$lambda$4(NativeAnimatedModule nativeAnimatedModule, long j, N61 n61) {
        AbstractC10379bz0.m10865q(n61, "it");
        nativeAnimatedModule.operations.m78a(j, nativeAnimatedModule.getNodesManager());
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addAnimatedEventToView(double viewTagDouble, String eventName, ReadableMap eventMapping) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(eventMapping, "eventMapping");
        int i = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i);
        addOperation(new C41(i, eventName, eventMapping));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addListener(String eventName) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodeToView(double animatedNodeTagDouble, double viewTagDouble) {
        int i = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i);
        addOperation(new E41((int) animatedNodeTagDouble, i, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new E41((int) parentNodeTagDouble, (int) childNodeTagDouble, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void createAnimatedNode(double tagDouble, ReadableMap config) {
        AbstractC10379bz0.m10865q(config, "config");
        addOperation(new F41((int) tagDouble, config, 0));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        AbstractC10379bz0.m10865q(uiManager, "uiManager");
        if (this.uiManagerType != 2) {
            return;
        }
        long j = this.currentBatchNumber - 1;
        if (!this.batchingControlledByJS) {
            this.currentFrameNumber++;
            if (this.currentFrameNumber - this.currentBatchNumber > 2) {
                this.currentBatchNumber = this.currentFrameNumber;
                j = this.currentBatchNumber;
            }
        }
        this.preOperations.m78a(j, getNodesManager());
        this.operations.m78a(j, getNodesManager());
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        AbstractC10379bz0.m10865q(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        AbstractC10379bz0.m10865q(uiManager, "uiManager");
        this.currentFrameNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodeFromView(double animatedNodeTagDouble, double viewTagDouble) {
        int i = (int) viewTagDouble;
        decrementInFlightAnimationsForViewTag(i);
        addOperation(new E41((int) animatedNodeTagDouble, i, 2));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new E41((int) parentNodeTagDouble, (int) childNodeTagDouble, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void dropAnimatedNode(double tagDouble) {
        addOperation(new G41((int) tagDouble, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void extractAnimatedNodeOffset(double tagDouble) {
        addOperation(new G41((int) tagDouble, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void finishOperationBatch() {
        this.batchingControlledByJS = false;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void flattenAnimatedNodeOffset(double tagDouble) {
        addOperation(new G41((int) tagDouble, 2));
    }

    public final L41 getNodesManager() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        if (this.nodesManagerRef.get() == null && (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) != null) {
            AtomicReference<L41> atomicReference = this.nodesManagerRef;
            L41 l41 = new L41(reactApplicationContextIfActiveOrWarn);
            while (!atomicReference.compareAndSet(null, l41) && atomicReference.get() == null) {
            }
        }
        return this.nodesManagerRef.get();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void getValue(double animatedValueNodeTagDouble, Callback callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        addOperation(new H41((int) animatedValueNodeTagDouble, callback, 0));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        enqueueFrameCallback();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void queueAndExecuteBatchedOperations(ReadableArray opsAndArgs) {
        AbstractC10379bz0.m10865q(opsAndArgs, "opsAndArgs");
        int size = opsAndArgs.size();
        int i = 0;
        while (i < size) {
            C8364wN c8364wN = EnumC13985y41.f60894a;
            int i2 = i + 1;
            int i3 = opsAndArgs.getInt(i);
            c8364wN.getClass();
            EnumC13985y41[] enumC13985y41Arr = EnumC13985y41.f60895b;
            if (enumC13985y41Arr == null) {
                enumC13985y41Arr = EnumC13985y41.values();
            }
            if (EnumC13985y41.f60895b == null) {
                EnumC13985y41.f60895b = enumC13985y41Arr;
            }
            switch (enumC13985y41Arr[i3 - 1].ordinal()) {
                case 0:
                case 1:
                case 5:
                case 6:
                case 9:
                case 10:
                case 14:
                    i += 3;
                    continue;
                case 2:
                case 3:
                case 4:
                case 8:
                case 11:
                case 12:
                case 15:
                case 16:
                case 19:
                case 20:
                    i += 2;
                    continue;
                case 7:
                case 18:
                    break;
                case 13:
                    int i4 = i + 2;
                    i += 3;
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i4));
                    continue;
                case 17:
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i2));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            i += 4;
        }
        startOperationBatch();
        addUnbatchedOperation(new C41(this, size, opsAndArgs));
        finishOperationBatch();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeAnimatedEventFromView(double viewTagDouble, String eventName, double animatedValueTagDouble) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        int i = (int) viewTagDouble;
        decrementInFlightAnimationsForViewTag(i);
        addOperation(new I41(i, eventName, (int) animatedValueTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeListeners(double count) {
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void restoreDefaultValues(double animatedNodeTagDouble) {
        addPreOperation(new G41((int) animatedNodeTagDouble, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeOffset(double tagDouble, double value) {
        addOperation(new J41((int) tagDouble, 0, value));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeValue(double tagDouble, double value) {
        addOperation(new J41((int) tagDouble, 1, value));
    }

    public final void setNodesManager(L41 l41) {
        this.nodesManagerRef.set(l41);
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startAnimatingNode(double animationIdDouble, double animatedNodeTagDouble, ReadableMap animationConfig, Callback endCallback) {
        AbstractC10379bz0.m10865q(animationConfig, "animationConfig");
        AbstractC10379bz0.m10865q(endCallback, "endCallback");
        addUnbatchedOperation(new K41((int) animationIdDouble, animationConfig, endCallback, (int) animatedNodeTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startListeningToAnimatedNodeValue(double tagDouble) {
        int i = (int) tagDouble;
        addOperation(new H41(i, new C13659w41(this, i, 0), 1));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startOperationBatch() {
        this.batchingControlledByJS = true;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopAnimation(double animationIdDouble) {
        addOperation(new G41((int) animationIdDouble, 4));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopListeningToAnimatedNodeValue(double tagDouble) {
        addOperation(new G41((int) tagDouble, 5));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void updateAnimatedNodeConfig(double tagDouble, ReadableMap config) {
        AbstractC10379bz0.m10865q(config, "config");
        addOperation(new F41((int) tagDouble, config, 1));
    }

    public final void userDrivenScrollEnded(int viewTag) {
        int i;
        L41 l41 = this.nodesManagerRef.get();
        if (l41 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = l41.f8415e.iterator();
        while (it.hasNext()) {
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) it.next();
            if ("topScrollEnded".equals(eventAnimationDriver.eventName) && viewTag == (i = eventAnimationDriver.viewTag)) {
                hashSet.add(Integer.valueOf(i));
                ArrayList arrayList = eventAnimationDriver.valueNode.f2782a;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(Integer.valueOf(((AbstractC0239Dc) it2.next()).f2785d));
                    }
                }
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        new ReadableMapBuilder(createMap).putArray("tags", new C11599jV0(hashSet, 4));
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onUserDrivenAnimationEnded", createMap);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        AbstractC10379bz0.m10865q(uiManager, "uiManager");
        if ((this.operations.m79b() && this.preOperations.m79b()) || this.uiManagerType == 2) {
            return;
        }
        final long j = this.currentBatchNumber;
        this.currentBatchNumber = 1 + j;
        final int i = 0;
        Bh2 bh2 = new Bh2(this) { // from class: x41

            /* renamed from: b */
            public final /* synthetic */ NativeAnimatedModule f60122b;

            {
                this.f60122b = this;
            }

            @Override // p000.Bh2
            /* renamed from: d */
            public final void mo717d(N61 n61) {
                switch (i) {
                    case 0:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$3(this.f60122b, j, n61);
                        break;
                    default:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$4(this.f60122b, j, n61);
                        break;
                }
            }
        };
        final int i2 = 1;
        Bh2 bh22 = new Bh2(this) { // from class: x41

            /* renamed from: b */
            public final /* synthetic */ NativeAnimatedModule f60122b;

            {
                this.f60122b = this;
            }

            @Override // p000.Bh2
            /* renamed from: d */
            public final void mo717d(N61 n61) {
                switch (i2) {
                    case 0:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$3(this.f60122b, j, n61);
                        break;
                    default:
                        NativeAnimatedModule.willDispatchViewUpdates$lambda$4(this.f60122b, j, n61);
                        break;
                }
            }
        };
        UIManagerModule uIManagerModule = (UIManagerModule) uiManager;
        uIManagerModule.prependUIBlock(bh2);
        uIManagerModule.addUIBlock(bh22);
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        AbstractC10379bz0.m10865q(uiManager, "uiManager");
    }
}
