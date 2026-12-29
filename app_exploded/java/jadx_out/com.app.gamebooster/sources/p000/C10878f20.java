package p000;

import android.util.LongSparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventEmitterImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: f20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10878f20 implements EventDispatcher, LifecycleEventListener {

    /* renamed from: q */
    public static final C8579za f44579q = new C8579za(12);

    /* renamed from: a */
    public final ReactApplicationContext f44580a;

    /* renamed from: b */
    public final Object f44581b = new Object();

    /* renamed from: c */
    public final Object f44582c = new Object();

    /* renamed from: d */
    public final LongSparseArray f44583d = new LongSparseArray();

    /* renamed from: e */
    public final LinkedHashMap f44584e = new LinkedHashMap();

    /* renamed from: f */
    public final RunnableC1464W3 f44585f = new RunnableC1464W3(this, 15);

    /* renamed from: g */
    public final ArrayList f44586g = new ArrayList();

    /* renamed from: h */
    public final CopyOnWriteArrayList f44587h = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final CopyOnWriteArrayList f44588i = new CopyOnWriteArrayList();

    /* renamed from: j */
    public final ChoreographerFrameCallbackC10715e20 f44589j = new ChoreographerFrameCallbackC10715e20(this, 0);

    /* renamed from: k */
    public final AtomicInteger f44590k = new AtomicInteger();

    /* renamed from: l */
    public AbstractC10552d20[] f44591l = new AbstractC10552d20[16];

    /* renamed from: m */
    public int f44592m;

    /* renamed from: n */
    public final EventEmitterImpl f44593n;

    /* renamed from: o */
    public short f44594o;

    /* renamed from: p */
    public volatile boolean f44595p;

    public C10878f20(ReactApplicationContext reactApplicationContext) {
        this.f44580a = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
        this.f44593n = new EventEmitterImpl(reactApplicationContext);
    }

    /* renamed from: a */
    public static final void m29278a(C10878f20 c10878f20) {
        short s;
        synchronized (c10878f20.f44581b) {
            synchronized (c10878f20.f44582c) {
                try {
                    int size = c10878f20.f44586g.size();
                    for (int i = 0; i < size; i++) {
                        Object obj = c10878f20.f44586g.get(i);
                        AbstractC10379bz0.m10864p(obj, "get(...)");
                        AbstractC10552d20 abstractC10552d20 = (AbstractC10552d20) obj;
                        if (abstractC10552d20.canCoalesce()) {
                            int viewTag = abstractC10552d20.getViewTag();
                            String eventName = abstractC10552d20.getEventName();
                            short coalescingKey = abstractC10552d20.getCoalescingKey();
                            LinkedHashMap linkedHashMap = c10878f20.f44584e;
                            Short sh = (Short) linkedHashMap.get(eventName);
                            if (sh != null) {
                                s = sh.shortValue();
                            } else {
                                short s2 = c10878f20.f44594o;
                                c10878f20.f44594o = (short) (s2 + 1);
                                linkedHashMap.put(eventName, Short.valueOf(s2));
                                s = s2;
                            }
                            long j = ((s & 65535) << 32) | viewTag | ((coalescingKey & 65535) << 48);
                            Integer num = (Integer) c10878f20.f44583d.get(j);
                            AbstractC10552d20 abstractC10552d202 = null;
                            if (num == null) {
                                c10878f20.f44583d.put(j, Integer.valueOf(c10878f20.f44592m));
                            } else {
                                AbstractC10552d20 abstractC10552d203 = c10878f20.f44591l[num.intValue()];
                                if (abstractC10552d203 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                AbstractC10552d20 coalesce = abstractC10552d20.coalesce(abstractC10552d203);
                                if (coalesce != abstractC10552d203) {
                                    c10878f20.f44583d.put(j, Integer.valueOf(c10878f20.f44592m));
                                    c10878f20.f44591l[num.intValue()] = null;
                                    abstractC10552d202 = abstractC10552d203;
                                    abstractC10552d20 = coalesce;
                                } else {
                                    abstractC10552d202 = abstractC10552d20;
                                    abstractC10552d20 = null;
                                }
                            }
                            if (abstractC10552d20 != null) {
                                c10878f20.m29279b(abstractC10552d20);
                            }
                            if (abstractC10552d202 != null) {
                                abstractC10552d202.dispose();
                            }
                        } else {
                            c10878f20.m29279b(abstractC10552d20);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c10878f20.f44586g.clear();
        }
    }

    /* renamed from: b */
    public final void m29279b(AbstractC10552d20 abstractC10552d20) {
        int i = this.f44592m;
        AbstractC10552d20[] abstractC10552d20Arr = this.f44591l;
        if (i == abstractC10552d20Arr.length) {
            Object[] copyOf = Arrays.copyOf(abstractC10552d20Arr, abstractC10552d20Arr.length * 2);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f44591l = (AbstractC10552d20[]) copyOf;
        }
        AbstractC10552d20[] abstractC10552d20Arr2 = this.f44591l;
        int i2 = this.f44592m;
        this.f44592m = i2 + 1;
        abstractC10552d20Arr2[i2] = abstractC10552d20;
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: c */
    public final void mo83c(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f44587h.remove(interfaceC11041g20);
    }

    /* renamed from: d */
    public final void m29280d() {
        ChoreographerFrameCallbackC10715e20 choreographerFrameCallbackC10715e20 = this.f44589j;
        if (choreographerFrameCallbackC10715e20.f43766b) {
            return;
        }
        if (!((C10878f20) choreographerFrameCallbackC10715e20.f43768d).f44580a.isOnUiQueueThread()) {
            ((C10878f20) choreographerFrameCallbackC10715e20.f43768d).f44580a.runOnUiQueueThread(new RunnableC1027PP(choreographerFrameCallbackC10715e20, 10));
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
        c9999Yy1.m8776b(EnumC9945Xy1.f18157d, ((C10878f20) choreographerFrameCallbackC10715e20.f43768d).f44589j);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: e */
    public final void mo84e() {
        UiThreadUtil.runOnUiThread(new RunnableC1027PP(this, 9));
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: g */
    public final void mo85g(AbstractC10552d20 abstractC10552d20) {
        if (!abstractC10552d20.isInitialized()) {
            throw new IllegalArgumentException("Dispatched event hasn't been initialized");
        }
        Iterator it = this.f44587h.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC11041g20) it.next()).onEventDispatch(abstractC10552d20);
        }
        synchronized (this.f44581b) {
            this.f44586g.add(abstractC10552d20);
            String eventName = abstractC10552d20.getEventName();
            int uniqueID = abstractC10552d20.getUniqueID();
            AbstractC10379bz0.m10865q(eventName, "sectionName");
            AbstractC13263th0.m34716g(eventName, uniqueID);
        }
        m29280d();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: n */
    public final void mo86n(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f44587h.add(interfaceC11041g20);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        UiThreadUtil.assertOnUiThread();
        this.f44589j.f43767c = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        UiThreadUtil.assertOnUiThread();
        this.f44589j.f43767c = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        m29280d();
    }
}
