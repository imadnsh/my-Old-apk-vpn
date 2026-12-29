package p000;

import android.os.Handler;
import android.os.Trace;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A50 implements EventDispatcher, LifecycleEventListener {

    /* renamed from: h */
    public static final Handler f50h = UiThreadUtil.getUiThreadHandler();

    /* renamed from: a */
    public final ReactApplicationContext f51a;

    /* renamed from: b */
    public final EventEmitterImpl f52b;

    /* renamed from: c */
    public final CopyOnWriteArrayList f53c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f54d;

    /* renamed from: e */
    public final ChoreographerFrameCallbackC10715e20 f55e;

    /* renamed from: f */
    public boolean f56f;

    /* renamed from: g */
    public final RunnableC14149z50 f57g;

    public A50(ReactApplicationContext reactApplicationContext, FabricEventEmitter fabricEventEmitter) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.f51a = reactApplicationContext;
        EventEmitterImpl eventEmitterImpl = new EventEmitterImpl(reactApplicationContext);
        this.f52b = eventEmitterImpl;
        this.f53c = new CopyOnWriteArrayList();
        this.f54d = new CopyOnWriteArrayList();
        int i = 1;
        this.f55e = new ChoreographerFrameCallbackC10715e20(this, i);
        this.f57g = new RunnableC14149z50(this, i);
        reactApplicationContext.addLifecycleEventListener(this);
        eventEmitterImpl.registerFabricEventEmitter(fabricEventEmitter);
    }

    /* renamed from: a */
    public final void m81a() {
        UiThreadUtil.assertOnUiThread();
        if (!((JA1) AbstractC1676ZI.f19141f).useOptimizedEventBatchingOnAndroid()) {
            this.f55e.f43767c = true;
        } else {
            this.f56f = false;
            f50h.removeCallbacks(this.f57g);
        }
    }

    /* renamed from: b */
    public final void m82b() {
        if (((JA1) AbstractC1676ZI.f19141f).useOptimizedEventBatchingOnAndroid()) {
            if (this.f56f) {
                return;
            }
            this.f56f = true;
            f50h.postAtFrontOfQueue(this.f57g);
            return;
        }
        ChoreographerFrameCallbackC10715e20 choreographerFrameCallbackC10715e20 = this.f55e;
        if (choreographerFrameCallbackC10715e20.f43766b) {
            return;
        }
        if (!((A50) choreographerFrameCallbackC10715e20.f43768d).f51a.isOnUiQueueThread()) {
            ((A50) choreographerFrameCallbackC10715e20.f43768d).f51a.runOnUiQueueThread(new RunnableC1027PP(choreographerFrameCallbackC10715e20, 11));
            return;
        }
        if (choreographerFrameCallbackC10715e20.f43766b) {
            return;
        }
        choreographerFrameCallbackC10715e20.f43766b = true;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8776b(EnumC9945Xy1.f18157d, ((A50) choreographerFrameCallbackC10715e20.f43768d).f55e);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: c */
    public final void mo83c(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f53c.remove(interfaceC11041g20);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: e */
    public final void mo84e() {
        this.f52b.registerFabricEventEmitter(null);
        UiThreadUtil.runOnUiThread(new RunnableC14149z50(this, 0));
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: g */
    public final void mo85g(AbstractC10552d20 abstractC10552d20) {
        Iterator it = this.f53c.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC11041g20) it.next()).onEventDispatch(abstractC10552d20);
        }
        if (abstractC10552d20.internal_experimental_isSynchronous$ReactAndroid_release()) {
            AbstractC11621je0.m31682i("FabricEventDispatcher.dispatchSynchronous('" + abstractC10552d20.getEventName() + "')");
            try {
                UIManager m4351G = LV1.m4351G(this.f51a, 2);
                if (m4351G instanceof InterfaceC13660w42) {
                    ((InterfaceC13660w42) m4351G).receiveEvent(abstractC10552d20.getSurfaceId(), abstractC10552d20.getViewTag(), abstractC10552d20.getEventName(), abstractC10552d20.canCoalesce(), abstractC10552d20.internal_getEventData$ReactAndroid_release(), abstractC10552d20.internal_getEventCategory$ReactAndroid_release(), true);
                } else {
                    ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            abstractC10552d20.dispatchModern(this.f52b);
        }
        abstractC10552d20.dispose();
        m82b();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: n */
    public final void mo86n(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f53c.add(interfaceC11041g20);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        m81a();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        m81a();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        m82b();
        if (((JA1) AbstractC1676ZI.f19141f).useOptimizedEventBatchingOnAndroid()) {
            return;
        }
        this.f55e.f43767c = false;
    }
}
