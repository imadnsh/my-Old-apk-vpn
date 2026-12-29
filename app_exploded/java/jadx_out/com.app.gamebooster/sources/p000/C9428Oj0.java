package p000;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Oj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9428Oj0 {

    /* renamed from: g */
    public static final WeakHashMap f11073g = new WeakHashMap();

    /* renamed from: a */
    public final WeakReference f11074a;

    /* renamed from: b */
    public final CopyOnWriteArraySet f11075b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public final AtomicInteger f11076c = new AtomicInteger(0);

    /* renamed from: d */
    public final CopyOnWriteArraySet f11077d = new CopyOnWriteArraySet();

    /* renamed from: e */
    public final ConcurrentHashMap f11078e = new ConcurrentHashMap();

    /* renamed from: f */
    public final SparseArray f11079f = new SparseArray();

    public C9428Oj0(ReactContext reactContext) {
        this.f11074a = new WeakReference(reactContext);
    }

    /* renamed from: a */
    public final synchronized void m5318a(InterfaceC9482Pj0 interfaceC9482Pj0) {
        this.f11075b.add(interfaceC9482Pj0);
        Iterator it = this.f11077d.iterator();
        while (it.hasNext()) {
            ((Number) it.next()).intValue();
            interfaceC9482Pj0.mo5680a();
        }
    }

    /* renamed from: b */
    public final synchronized void m5319b(int i) {
        boolean remove = this.f11077d.remove(Integer.valueOf(i));
        this.f11078e.remove(Integer.valueOf(i));
        SparseArray sparseArray = this.f11079f;
        Runnable runnable = (Runnable) sparseArray.get(i);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            sparseArray.remove(i);
        }
        if (remove) {
            UiThreadUtil.runOnUiThread(new RunnableC9374Nj0(this, i, 0));
        }
    }

    /* renamed from: c */
    public final synchronized void m5320c(C9320Mj0 c9320Mj0, int i) {
        try {
            UiThreadUtil.assertOnUiThread();
            Object obj = this.f11074a.get();
            R81.m6237n(obj, "Tried to start a task on a react context that has already been destroyed");
            ReactContext reactContext = (ReactContext) obj;
            reactContext.getLifecycleState();
            LifecycleState lifecycleState = LifecycleState.f26753a;
            this.f11077d.add(Integer.valueOf(i));
            Integer valueOf = Integer.valueOf(i);
            ConcurrentHashMap concurrentHashMap = this.f11078e;
            WritableMap copy = c9320Mj0.f9581a.copy();
            long j = c9320Mj0.f9582b;
            C6505eZ c6505eZ = c9320Mj0.f9583c;
            if (c6505eZ == null) {
                c6505eZ = null;
            }
            concurrentHashMap.put(valueOf, new C9320Mj0(copy, j, c6505eZ));
            if (reactContext.hasActiveReactInstance()) {
                ((AppRegistry) reactContext.getJSModule(AppRegistry.class)).startHeadlessTask(i, "ReactNativeFirebaseMessagingHeadlessTask", c9320Mj0.f9581a);
            } else {
                ReactSoftExceptionLogger.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
            }
            long j2 = c9320Mj0.f9582b;
            if (j2 > 0) {
                RunnableC9374Nj0 runnableC9374Nj0 = new RunnableC9374Nj0(this, i, 1);
                this.f11079f.append(i, runnableC9374Nj0);
                UiThreadUtil.runOnUiThread(runnableC9374Nj0, j2);
            }
            Iterator it = this.f11075b.iterator();
            while (it.hasNext()) {
                ((InterfaceC9482Pj0) it.next()).mo5680a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
